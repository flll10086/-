package model;

import tools.Tool;

import java.awt.event.KeyEvent;
import java.util.*;

// AI控制器 - 生成模拟按键指令（支持按键松开）
public class AIPlayer {
    private Hero controlledHero;
    private Random random;
    private int decisionTimer;
    private GameState state;
    private Map<Integer, Boolean> keyStates; // 记录按键状态：keyCode -> 是否按下
    private enum GameState {
        IDLE, ATTACK, DEFEND, MOVING_LEFT, MOVING_RIGHT
    }
    // 按键保持时间（帧）
    private static final int PRESS_DURATION = 10;
    private Map<Integer, Integer> pressTimers; // 记录每个按键已按下的时间

    public AIPlayer(Hero hero) {
        this.controlledHero = hero;
        this.random = new Random();
        this.decisionTimer = 0;
        this.state = GameState.IDLE;
        this.keyStates = new HashMap<>();
        this.pressTimers = new HashMap<>();
    }

    // 更新AI状态并返回按键事件
    public List<AIKeyEvent> updateAI(Hero opponent) {
        List<AIKeyEvent> keyEvents = new ArrayList<>();

        // 处理已按下的按键：检查是否需要松开
        handleKeyReleases(keyEvents);

        // 每30帧重新决策一次
        if (++decisionTimer < 30) {
            return keyEvents;
        }
        decisionTimer = 0;

        // 根据距离和状态选择行为
        double overlapRate = calculateDistance(controlledHero, opponent);

        // 清空之前的决策，准备新的按键
        clearCurrentActions();

        if (controlledHero.hp < opponent.hp * 0.2) {
            // 血量低，有概率防御
            if (random.nextDouble() < 0.1) {
                state = GameState.DEFEND;
                pressKey(keyEvents, KeyEvent.VK_NUMPAD5); // 假设S是防御键
                return keyEvents;
            }
        }else if(controlledHero.hp < opponent.hp * 0.3){
            if (random.nextDouble() < 0.4) {
                state = GameState.DEFEND;
                pressKey(keyEvents, KeyEvent.VK_NUMPAD5); // 假设S是防御键
                return keyEvents;
            }
        }

        if (overlapRate>5) {
            // 距离近，攻击
            state = GameState.ATTACK;
            double ran=random.nextDouble();
            if (ran < 0.5) {
                pressKey(keyEvents, KeyEvent.VK_NUMPAD4); // 普通攻击
            } else if(ran < 0.8&&controlledHero.mp>controlledHero.skill1mp){
                pressKey(keyEvents, KeyEvent.VK_NUMPAD7); // 技能攻击
            }else if(controlledHero.mp>controlledHero.skill2mp){
                pressKey(keyEvents, KeyEvent.VK_NUMPAD8);
            }else{
                pressKey(keyEvents, KeyEvent.VK_NUMPAD4);
            }
        } else if (opponent.x < controlledHero.x) {
            // 对手在左侧，向左移动
            state = GameState.MOVING_LEFT;
            pressKey(keyEvents, KeyEvent.VK_LEFT); // 左移
        } else {
            // 对手在右侧，向右移动
            state = GameState.MOVING_RIGHT;
            pressKey(keyEvents, KeyEvent.VK_RIGHT); // 右移
        }

        return keyEvents;
    }

    // 处理按键松开逻辑
    private void handleKeyReleases(List<AIKeyEvent> keyEvents) {
        Iterator<Map.Entry<Integer, Integer>> it = pressTimers.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Integer> entry = it.next();
            int keyCode = entry.getKey();
            int pressTime = entry.getValue() + 1;

            if (pressTime >= PRESS_DURATION) {
                // 按键持续时间达到阈值，生成松开事件
                keyEvents.add(new AIKeyEvent(keyCode, false));
                keyStates.put(keyCode, false);
                it.remove();
            } else {
                // 继续按住
                entry.setValue(pressTime);
            }
        }
    }

    // 按下指定按键
    private void pressKey(List<AIKeyEvent> keyEvents, int keyCode) {
        if (!keyStates.getOrDefault(keyCode, false)) {
            // 按键未按下，生成按下事件
            keyEvents.add(new AIKeyEvent(keyCode, true));
            keyStates.put(keyCode, true);
            pressTimers.put(keyCode, 0); // 开始计时
        }
    }

    // 清空当前动作（松开所有按键）
    private void clearCurrentActions() {
        for (int keyCode : new ArrayList<>(keyStates.keySet())) {
            if (keyStates.get(keyCode)) {
                pressTimers.remove(keyCode);
                keyStates.put(keyCode, false);
            }
        }
    }

    // AI按键事件类
    public static class AIKeyEvent {
        private int keyCode;
        private boolean isPressed;

        public AIKeyEvent(int keyCode, boolean isPressed) {
            this.keyCode = keyCode;
            this.isPressed = isPressed;
        }

        public int getKeyCode() { return keyCode; }
        public boolean isPressed() { return isPressed; }
    }

    // 计算与对手的距离
    private double calculateDistance(Hero a, Hero b) {
        double overlapRate;
        if(a.type==0&&b.type==1){
            overlapRate= Tool.calculateOverlapRate(a.x,a.y,a.image.getWidth()*2,a.image.getHeight()*2,b.x-b.image.getWidth()*2,b.y,b.image.getWidth()*2,b.image.getHeight()*2);
        }else{
            overlapRate=Tool.calculateOverlapRate(a.x-a.image.getWidth()*2,a.y,a.image.getWidth()*2,a.image.getHeight()*2,b.x,b.y,b.image.getWidth()*2,b.image.getHeight()*2);
        }
        return overlapRate;
    }
}