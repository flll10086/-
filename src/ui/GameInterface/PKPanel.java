package ui.GameInterface;

import model.AIPlayer;
import model.BSAHero;
import model.Hero;
import model.KLKHero;
import tools.C;
import tools.Load;
import tools.Tool;
import ui.GameFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.TimerTask;

import static java.lang.Thread.sleep;
//TODO 角色双向奔赴问题，蓝条，死亡判断，跳防跳击，角色二的对应部分状态判断

// PKPanel 类继承自 JPanel，用于显示游戏界面
public class PKPanel extends JPanel {

    public GameFrame frame;
    public BufferedImage bg;
    public BufferedImage player1Icon;
    public BufferedImage player2Icon;
//    KLKHero player1;
    Hero player1;
    Hero player2;
    AIPlayer aiPlayer;


    // 用于控制角色移动的定时器
    public Timer enterTimer1;
    public Timer standTimer1;
    public Timer moveForwardTimer1;
    public Timer moveBackTimer1;
    public Timer squatTimer1;
    public Timer runTimer1;
    public Timer walkForwardFastTimer1;
    public Timer walkBackFastTimer1;
    public Timer simpleJumpTimer1;
    public Timer jumpAndMoveTimer1;
    public Timer jumpAttackTimer1;
    public Timer standAttackTimer1;
    public Timer squatAttackTimer1;
    public Timer standDefenceTimer1;
    public Timer squatDefenceTimer1;
    public Timer jumpDefenceTimer1;
    public Timer beAttackTimer1;
    public Timer skill1Timer1;
    public Timer skill2Timer1;
    public Timer dieTimer1;
    public Timer normalBeAttackedTimer1;


    public Timer enterTimer2;
    public Timer standTimer2;
    public Timer moveForwardTimer2;
    public Timer moveBackTimer2;
    public Timer squatTimer2;
    public Timer runTimer2;
    public Timer walkForwardFastTimer2;
    public Timer walkBackFastTimer2;
    public Timer simpleJumpTimer2;
    public Timer jumpAndMoveTimer2;
    public Timer jumpAttackTimer2;
    public Timer standAttackTimer2;
    public Timer squatAttackTimer2;
    public Timer standDefenceTimer2;
    public Timer squatDefenceTimer2;
    public Timer jumpDefenceTimer2;
    public Timer beAttackTimer2;
    public Timer skill1Timer2;
    public Timer skill2Timer2;
    public Timer dieTimer2;
    public Timer normalBeAttackedTimer2;


    public long lastPress_D=0;
    public long lastPress_J=0;
    public long lastPress_Left=0;
    public long lastPress_4=0;
    public long lastPress_A=0;
    public long lastPress_RIGHT=0;
    //记录上一次被攻击时间，判断是否连击
    public long lastInjuredTime2=0;
    public long lastInjuredTime1=0;
    //记录上一次角色位置变化时间，
    //记录连击次数
    public int player1InjuredNum=0;
    public int player2InjuredNum=0;
    //防御被按下
    public boolean K_Pressed=false;
    public boolean NUMPAD5_Press=false;
    public int player1x;
    public int player1y;
    public int player2x;
    public int player2y;
    public boolean lastJump1=false;
    public boolean canNotBeHurt1=false;
    public boolean lastJump2=false;
    public boolean canNotBeHurt2=false;

    public boolean isGame=false;
    public int startTime=0;
    public BufferedImage readyImage;
    public boolean gameOver=false;
    public BufferedImage KOImage;
    public boolean  AI;
    public boolean isSkill1=false;
    public boolean isSkill2=false;


    public PKPanel(GameFrame frame,int NO1,int NO2,Boolean AI) {
        setFocusable(true);
        this.frame = frame;
        // 加载背景图片
        bg = Load.loadImage("../img/PK背景图.png");
        readyImage = Load.loadImage("../img/ready图像.png");
        System.out.println("NO1 "+NO1+" NO2 "+NO2);
        KOImage = Load.loadImage("../img/KO.png");
        this.AI = AI;

        playerChooser(NO1,NO2);
        if(AI){
            aiPlayer = new AIPlayer(player2);
        }
//        player1 = new KLKHero(0);
//        player1 = new BSAHero(0);
//        player2 = new KLKHero(1);
        player1.playerType=0;
        player2.playerType=1;

        player1Icon = player1.icon;
        player2Icon = player2.icon;
        start();

    }

    //反复刷新
    class PaintThread extends Thread {
        public void run() {
            while (true) {
                if(player1.type==0&&player2.type==1){
                    if(!isSkill1){
                        if(player1.x<0)player1.x=0;
                        if(player1.x+player1.image.getWidth()*2>800){
                            player1.x=800-player1.image.getWidth()*2;
                        }
                    }
                    if(!isSkill2){
                        if(isSkill1) System.out.println("???????????????????");
                        System.out.println("player2.x "+player2.x);
                        if(player2.x>800)player2.x=800;
                        if(player2.x-player2.image.getWidth()*2<0){
                            player2.x=player2.image.getWidth()*2;
                        }
                        if(player2.x>800) System.out.println("player2.x "+player2.x+"???????????");
                    }
                    if(player1.x>player2.x){
                        if(moveForwardTimer1!=null)moveForwardTimer1.stop();
                        if(player1.isForward&&player1.judge) {
                            if(moveBackTimer1==null){
                                moveBackTimer1 = new Timer(50, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        player1.walkBackAction();
                                        repaint();
                                    }
                                });
                            }
                            moveBackTimer1.start();
                        }
                        if(moveForwardTimer2!=null)moveForwardTimer2.stop();
                        if(player2.isForward&&player2.judge){
                            if(moveBackTimer2==null){
                                moveBackTimer2 = new Timer(50, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        player2.walkBackAction();
                                        repaint();
                                    }
                                });
                            }
                            moveBackTimer2.start();
                        }
                        player1.type=1;
                        player2.type=0;
                        //player2.x是图片左上角
                        //player1.x是图片右上角
                        player2.x-=player2.image.getWidth()*2;
                        player1.x+=player1.image.getWidth()*2;


                        player1.enterImages = player1.enterImages2;
                        player1.standImages = player1.standImages2;
                        player1.walkForwardImages = player1.walkForwardImages2;
                        player1.walkBackImages = player1.walkBackImages2;
                        player1.squatImages = player1.squatImages2;
                        player1.runImages = player1.runImages2;
                        player1.walkForwardFastImages = player1.walkForwardFastImages2;
                        player1.walkBackFastImages = player1.walkBackFastImages2;
                        player1.simpleJumpImages = player1.simpleJumpImages2;
                        player1.jumpAndMoveImages = player1.jumpAndMoveImages2;
                        player1.jumpAttackImages = player1.jumpAttackImages2;
                        player1.standAttackImages = player1.standAttackImages2;
                        player1.squatAttackImages = player1.squatAttackImages2;
                        player1.standDefenceImages = player1.standDefenceImages2;
                        player1.squatDefenceImages = player1.squatDefenceImages2;
                        player1.jumpDefenceImages = player1.jumpDefenceImages2;
                        player1.beAttackImages = player1.beAttackImages2;
                        player1.skill1Images = player1.skill1Images2;
                        player1.skill2Images = player1.skill2Images2;
                        player1.dieImages  = player1.dieImages2;
                        player1.beAttackImage=player1.beAttackImages.get(0);
                        player1.defenceImage=player1.standDefenceImages.get(6);


                        player2.enterImages = player2.enterImages1;
                        player2.standImages = player2.standImages1;
                        player2.walkForwardImages = player2.walkForwardImages1;
                        player2.walkBackImages = player2.walkBackImages1;
                        player2.squatImages = player2.squatImages1;
                        player2.runImages = player2.runImages1;
                        player2.walkForwardFastImages = player2.walkForwardFastImages1;
                        player2.walkBackFastImages = player2.walkBackFastImages1;
                        player2.simpleJumpImages = player2.simpleJumpImages1;
                        player2.jumpAndMoveImages = player2.jumpAndMoveImages1;
                        player2.jumpAttackImages = player2.jumpAttackImages1;
                        player2.standAttackImages = player2.standAttackImages1;
                        player2.squatAttackImages = player2.squatAttackImages1;
                        player2.standDefenceImages = player2.standDefenceImages1;
                        player2.squatDefenceImages = player2.squatDefenceImages1;
                        player2.jumpDefenceImages = player2.jumpDefenceImages1;
                        player2.beAttackImages = player2.beAttackImages1;
                        player2.skill1Images = player2.skill1Images1;
                        player2.skill2Images = player2.skill2Images1;
                        player2.dieImages  = player2.dieImages1;
                        player2.beAttackImage=player2.beAttackImages.get(0);
                        player2.defenceImage=player2.standDefenceImages.get(6);

                    }
                }
                else if(player1.type==1&&player2.type==0){
                    if(!isSkill1){
                        if(player1.x>800)player1.x=800;
                        if(player1.x-player1.image.getWidth()*2<0){
                            player1.x=player1.image.getWidth()*2;
                        }
                    }
                    if(!isSkill2){
                        if(player2.x+player2.image.getWidth()*2>800){
                            player2.x=800-player2.image.getWidth()*2;
                        }
                        if(player2.x<0)player2.x=0;
                    }
                    if(player1.x<player2.x){
                        if(moveForwardTimer1!=null)moveForwardTimer1.stop();
                        if(player1.isBack&&player1.judge) {
                            if(moveBackTimer1==null){
                                moveBackTimer1 = new Timer(50, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        player1.walkBackAction();
                                        repaint();
                                    }
                                });
                            }
                            moveBackTimer1.start();

                        }
                        if(moveForwardTimer2!=null)moveForwardTimer2.stop();
                        if(player2.isBack&&player2.judge){
                            if(moveBackTimer2==null){
                                moveBackTimer2 = new Timer(50, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        player2.walkBackAction();
                                        repaint();
                                    }
                                });
                            }
                            moveBackTimer2.start();
                        }

                        player1.type=0;
                        player2.type=1;
                        player2.x+=player2.image.getWidth()*2;
                        player1.x-=player1.image.getWidth()*2;
                        player1.enterImages = player1.enterImages1;
                        player1.standImages = player1.standImages1;
                        player1.walkForwardImages = player1.walkForwardImages1;
                        player1.walkBackImages = player1.walkBackImages1;
                        player1.squatImages = player1.squatImages1;
                        player1.runImages = player1.runImages1;
                        player1.walkForwardFastImages = player1.walkForwardFastImages1;
                        player1.walkBackFastImages = player1.walkBackFastImages1;
                        player1.simpleJumpImages = player1.simpleJumpImages1;
                        player1.jumpAndMoveImages = player1.jumpAndMoveImages1;
                        player1.jumpAttackImages = player1.jumpAttackImages1;
                        player1.standAttackImages = player1.standAttackImages1;
                        player1.squatAttackImages = player1.squatAttackImages1;
                        player1.standDefenceImages = player1.standDefenceImages1;
                        player1.squatDefenceImages = player1.squatDefenceImages1;
                        player1.jumpDefenceImages = player1.jumpDefenceImages1;
                        player1.beAttackImages = player1.beAttackImages1;
                        player1.skill1Images = player1.skill1Images1;
                        player1.skill2Images = player1.skill2Images1;
                        player1.dieImages  = player1.dieImages1;
                        player1.beAttackImage=player1.beAttackImages.get(0);
                        player1.defenceImage=player1.standDefenceImages.get(6);

                        player2.enterImages = player2.enterImages2;
                        player2.standImages = player2.standImages2;
                        player2.walkForwardImages = player2.walkForwardImages2;
                        player2.walkBackImages = player2.walkBackImages2;
                        player2.squatImages = player2.squatImages2;
                        player2.runImages = player2.runImages2;
                        player2.walkForwardFastImages = player2.walkForwardFastImages2;
                        player2.walkBackFastImages = player2.walkBackFastImages2;
                        player2.simpleJumpImages = player2.simpleJumpImages2;
                        player2.jumpAndMoveImages = player2.jumpAndMoveImages2;
                        player2.jumpAttackImages = player2.jumpAttackImages2;
                        player2.standAttackImages = player2.standAttackImages2;
                        player2.squatAttackImages = player2.squatAttackImages2;
                        player2.standDefenceImages = player2.standDefenceImages2;
                        player2.squatDefenceImages = player2.squatDefenceImages2;
                        player2.jumpDefenceImages = player2.jumpDefenceImages2;
                        player2.beAttackImages = player2.beAttackImages2;
                        player2.skill1Images = player2.skill1Images2;
                        player2.skill2Images = player2.skill2Images2;
                        player2.dieImages  = player2.dieImages2;
                        player2.beAttackImage=player2.beAttackImages.get(0);
                        player2.defenceImage=player2.standDefenceImages.get(6);
                    }
                }

                if(player1.mp<player1.maxMp){
                    player1.mp+=0.02;
                }
                if(player2.mp<player2.maxMp){
                    player2.mp+=0.02;
                }
                updateGameState();
                if(player1.hp<=0||player2.hp<=0){
                    gameOver=true;
                }
                if(player1.judge)player1.y=550;
                if(player2.judge)player2.y=550;

                repaint();
                try {
                    sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 监听键盘操作
    public void createKey() {
        KeyAdapter adapter = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_D&&(player1.status==0||player1.status==2)&&player1.judge&&!player1.isBack) {
                    player1.status = 2;
                    // 如果移动定时器未运行，则启动它
                    if(player1.type==0){
                        if (moveForwardTimer1 == null || !moveForwardTimer1.isRunning()) {
                            stopAllTimers1();
                            player1.status = 2;
                            long currentTime = System.currentTimeMillis();
//                            System.out.println(currentTime-lastPress_D);
                            player1.isForward=true;
                            if(currentTime-lastPress_D>1000){
                                lastPress_D=currentTime;
                                moveForwardTimer1 = new Timer(80, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        // 定时器触发时执行向前移动操作
                                        player1.walkForwardAction();
                                        repaint();
                                    }

                                });
                                moveForwardTimer1.start();
                            }else{
                                moveForwardTimer1 = new Timer(70, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        // 定时器触发时执行向前移动操作
                                        player1.runAction();
                                        repaint();
                                    }
                                });
                                moveForwardTimer1.start();
                            }
                        }
                    }else if(player1.type==1){
                        System.out.println("============================");
                        player1.isForward=true;
                        if (moveBackTimer1 == null || !moveBackTimer1.isRunning()) {
//                            player1.isBack=true;
                            stopAllTimers1();
                            player1.status = 2;
                            moveBackTimer1 = new Timer(50, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    player1.walkBackAction();
                                    repaint();
                                }
                            });
                            moveBackTimer1.start();
                        }
                    }
                }
                //角色1向（左）后移动
                else if(code==KeyEvent.VK_A&&(player1.status==0||player1.status==2)&&player1.judge&&!player1.isForward){
                    System.out.println("在执行向左移动");
                    player1.status = 2;
                    if(player1.type==0){
                        if (moveBackTimer1 == null || !moveBackTimer1.isRunning()) {
                            stopAllTimers1();
                            player1.status = 2;
                            player1.isBack=true;
                            moveBackTimer1 = new Timer(50, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    player1.walkBackAction();
                                    repaint();
                                }
                            });
                            moveBackTimer1.start();
                        }
                    }
                    else if(player1.type==1){

                        if ((moveForwardTimer1 == null || !moveForwardTimer1.isRunning())) {
                            stopAllTimers1();
                            player1.status = 2;
                            long currentTime = System.currentTimeMillis();
                            System.out.println(currentTime-lastPress_A);
                            player1.isBack=true;
                            if(currentTime-lastPress_A>1000){
                                lastPress_A=currentTime;
                                moveForwardTimer1 = new Timer(80, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        // 定时器触发时执行向前移动操作
                                        player1.walkForwardAction();
                                        repaint();
                                    }

                                });
                                moveForwardTimer1.start();
                            }else{
                                System.out.println("快速移动");
                                moveForwardTimer1 = new Timer(70, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        // 定时器触发时执行向前移动操作
                                        player1.runAction();
                                        repaint();
                                    }
                                });
                                moveForwardTimer1.start();
                            }
                        }
                    }
                }
                //角色1向（上）移动，跳跃
                else if(code==KeyEvent.VK_W&&(player1.status==0||player1.status==2)&&player1.judge){
                    if(player1.status==0){
                        System.out.println("在执行直跳");
                        stopAllTimers1();
                        player1.status = 3;
                        player1.judge=false;
                        simpleJumpTimer1 = new Timer(80, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (!player1.simpleJumpAction()) {
                                    repaint();
                                    System.out.println("跳跃 "+player1.status);
                                    initial1();
                                    player1.status = 0;
                                    player1.jumpTime=-1;
                                    player1.lastJumpHeight=0;
                                    player1.judge=true;
                                    player1.jumpHeight=0;
                                    player1.simpleJumpCount=-1;
                                    player1.y=550;
                                    // 停止定时器
                                    ((Timer) e.getSource()).stop();
                                } else {
                                    System.out.println("跳跃 "+player1.y+" "+player1.jumpHeight+" "+player1.jumpTime+" "+player1.speed);
                                    repaint();
                                }
                            }
                        });
                        // 启动定时器
                        simpleJumpTimer1.start();
                    }
                    else if(player1.status==2&&(player1.isForward||player1.isBack)){
                        stopAllTimers1();
                        System.out.println("在执行前跳");
                        player1.status = 3;
                        player1.judge=false;
                        if(player1.isForward){
                            jumpAndMoveTimer1 = new Timer(70, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    if(!player1.jumpForwardAction()){
                                        initial1();
                                        player1.judge=true;
                                        player1.jumpTime=-1;
                                        player1.jumpHeight=0;
                                        player1.lastJumpHeight=0;
                                        player1.jumpForwardCount=-1;
                                        if(player1.type==0){
                                            if(player1.isForward){
                                                player1.status=2;
                                                if(moveBackTimer1!=null)moveForwardTimer1.start();
                                            }else player1.status=0;
                                        }else if(player1.type==1){
                                            if(player1.isForward){
                                                player1.status=2;
                                                if(moveBackTimer1!=null)moveBackTimer1.start();
                                            }else player1.status=0;
                                        }
                                        player1.y=550;
                                        repaint();
                                        // 停止定时器
                                        ((Timer) e.getSource()).stop();
                                    }else {
                                        repaint();
//                                        System.out.println("跳跃 "+player1.jumpForwardCount);
                                    }
                                }
                            });
                            jumpAndMoveTimer1.start();
                        }else if(player1.isBack){
                            jumpAndMoveTimer1 = new Timer(70, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    if(!player1.jumpBackAction()){
                                        initial1();
                                        player1.judge=true;
                                        player1.jumpTime=-1;
                                        player1.lastJumpHeight=0;
                                        player1.jumpHeight=0;
                                        player1.jumpBackCount=player1.jumpMid;

                                        if(player1.type==0){
                                            if(player1.isBack){
                                                player1.status=2;
                                                if(moveBackTimer1!=null)moveBackTimer1.start();
                                            }else player1.status=0;
                                        }else if(player1.type==1){
                                            if(player1.isBack){
                                                player1.status=2;
                                                if(moveBackTimer1!=null)moveForwardTimer1.start();
                                            }else player1.status=0;
                                        }
                                        player1.y=550;
                                        // 停止定时器
                                        repaint();
                                        ((Timer) e.getSource()).stop();
                                    }else {
                                        repaint();
                                        System.out.println("jumpMid"+player1.jumpMid);
                                        System.out.println("跳跃 "+player1.jumpBackCount+" "+player1.jumpHeight);
                                    }
                                }
                            });
                            jumpAndMoveTimer1.start();
                        }
                    }

                }
                //角色1向（下）移动，下蹲
                else if(code==KeyEvent.VK_S&&(player1.status==0||player1.status==2)&&player1.judge){
                    System.out.println("在执行下蹲---------------");
                    stopAllTimers1();
                    player1.isSquat=true;
                    player1.status = 4;
                    if(squatTimer1 == null || !squatTimer1.isRunning()){
                        squatTimer1 = new Timer(80, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
//                                System.out.println("下蹲 "+player1.status);
                                player1.squatAction();
                                repaint();
                            }
                        });
                        squatTimer1.start();
                    }
                }
                //角色1向前(右)疾行
                else if(code==KeyEvent.VK_E&&(player1.status==0||player1.status==2||player1.status==4)&&player1.judge){
                    System.out.println("在执行向右疾行");
                    stopAllTimers1();
                    player1.status = 2;
                    player1.judge=false;
                    canNotBeHurt1=true;
                    if(player1.type==0){
                        walkForwardFastTimer1 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player1.walkForwardFastAction()){
                                    initial1();
                                    player1.judge=true;
                                    canNotBeHurt1=false;
                                    player1.walkForwardFastCount=-1;
                                    player1.status=0;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkForwardFastTimer1.start();
                    }else if(player1.type==1){
                        walkBackFastTimer1 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player1.walkBackFastAction()){
                                    initial1();
                                    player1.judge=true;
                                    player1.walkBackFastCount=-1;
                                    player1.status=0;
                                    canNotBeHurt1=false;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkBackFastTimer1.start();
                    }

                }
                //角色1疾退向(左)
                else if(code==KeyEvent.VK_Q&&(player1.status==0||player1.status==2||player1.status==4)&&player1.judge){
                    System.out.println("在执行向左疾退");
                    stopAllTimers1();
                    player1.judge=false;
                    player1.status = 2;
                    canNotBeHurt1=true;
                    if(player1.type==0){
                        walkBackFastTimer1 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player1.walkBackFastAction()){
                                    initial1();
                                    player1.judge=true;
                                    canNotBeHurt1=false;
                                    player1.walkBackFastCount=-1;
                                    player1.status=0;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkBackFastTimer1.start();
                    }else if(player1.type==1){
                        walkForwardFastTimer1 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player1.walkForwardFastAction()){
                                    initial1();
                                    player1.judge=true;
                                    canNotBeHurt1=false;
                                    player1.walkForwardFastCount=-1;
                                    player1.status=0;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkForwardFastTimer1.start();
                    }
                }
                //角色1攻击
                else if(code==KeyEvent.VK_J){
                    System.out.println("在执行攻击===========");
                    long currentTime = System.currentTimeMillis();
                    System.out.println("(player1.status==0||player1.status==2||player1.attackType==0)  "+(player1.status==0||player1.status==2||player1.attackType==0)+"  "+(player1.canNOTAttack)+" "+player1.judge+" "+player1.standAttackType);
                    if((player1.status==0||player1.status==2||player1.attackType==0)&&!player1.canNOTAttack){
                        player1.attackType=0;
                        if(currentTime-lastPress_J<1000&&player1.standAttackType==0&&player1.standAttackCount>=0)player1.standAttackType++;
                        else if(currentTime-lastPress_J<1000&&player1.standAttackType==1&&player1.standAttackCount>=4)player1.standAttackType++;
                        else if(currentTime-lastPress_J<1000&&player1.standAttackType==2&&player1.standAttackCount>=8)player1.standAttackType++;
                        if(player1.judge){
                            lastPress_J=currentTime;
//                            System.out.println(currentTime);
//                            stopAllTimers1();
//                            player1.status=5;
//                            player1.judge=false;
                            if(player1.standAttackType==0){
                                stopAllTimers1();
//                                System.out.println(">>>>>>>>>>>>>>>>>");
                                player1.status=5;
                                player1.judge=false;
//                                System.out.println("<<<<<<<<<<<<<<<");
                                standAttackTimer1 = new Timer(80, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        if(!player1.standAttackAction()){
                                            initial1();
//                                        System.out.println("这里有几次");
                                            player1.standAttackCount=-1;
                                            player1.standAttackType=0;
                                            if(player1.isForward||player1.isBack){
                                                if(player1.isForward)moveForwardTimer1.start();
                                                else moveBackTimer1.start();
                                                player1.status=2;
                                            }else player1.status=0;
                                            player1.attackType=-1;
                                            player1.judge=true;
                                            repaint();
                                            ((Timer)e.getSource()).stop();
                                        }else {
                                            if(!player2.canNotBeAttacked){
                                                if(player1.standAttackCount%2==0)
                                                    check1(player1.atk);
                                            }
//                                            System.out.println(player1.standAttackCount);
                                            repaint();
                                        }
                                    }
                                });
                                standAttackTimer1.start();
                            }
                        }
//                        if(currentTime-lastPress_J<300&&player1.standAttackType<3)player1.standAttackType++;

                    }
                    else if((player1.status==4||player1.attackType==1)&&!player1.canNOTAttack){
                        System.out.println("蹲攻"+player1.status);
                        player1.attackType=1;
                        if(currentTime-lastPress_J<500&&player1.squatAttackType==0&&player1.squatAttackCount>=0)player1.squatAttackType++;
                        else if(currentTime-lastPress_J<500&&player1.squatAttackType==1&&player1.squatAttackCount>=6)player1.squatAttackType++;
                        else if(currentTime-lastPress_J<500&&player1.squatAttackType==2&&player1.squatAttackCount>=14)player1.squatAttackType++;
                        if(player1.judge){
                            lastPress_J=currentTime;
                            if(player1.squatAttackType==0){
                                stopAllTimers1();
                                player1.status=5;
                                player1.judge=false;
                                squatAttackTimer1 = new Timer(80, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        if(!player1.squatAttackAction()){
                                            initial1();
                                            player1.squatAttackCount=-1;
                                            player1.squatAttackType=0;
                                            if(player1.isSquat){
                                                player1.status=4;
                                                squatTimer1.start();
                                            }
                                            else player1.status=0;
                                            player1.attackType=-1;
                                            player1.judge=true;
                                            repaint();
                                            ((Timer)e.getSource()).stop();
                                        }else{
                                            if(!player2.canNotBeAttacked){
                                                if(player1.squatAttackCount%2==0) check1(player1.atk);
                                            }
//                                        System.out.println(player1.squatAttackCount);
                                            repaint();
                                        }
                                    }
                                });
                                squatAttackTimer1.start();
                            }
                        }
                    }

                }
                //角色1防御
                else if(code==KeyEvent.VK_K&&player1.judge){
                    System.out.println("角色1防御");
                    K_Pressed=true;
                    if(player1.status==0||player1.status==2){
                        stopAllTimers1();
                        player1.status=6;
                        player1.judge=false;
                        player1.isDefence=true;
                        standDefenceTimer1 = new Timer(80, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player1.standDefenceAction()){
                                    initial1();
                                    player1.standDefenceCount=-1;
                                    if(player1.isForward||player1.isBack){
                                        if(player1.isForward) moveForwardTimer1.start();
                                        else moveBackTimer1.start();
                                        player1.status=2;
                                    }else player1.status=0;
                                    player1.judge=true;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else {
                                    if(player1.standDefenceCount==6&&K_Pressed){
                                    }
                                    repaint();
                                }
                            }
                        });
                        standDefenceTimer1.start();
                    }else if(player1.status==4){
                        player1.isSquat=true;
                        stopAllTimers1();
                        player1.status=6;
                        squatDefenceTimer1 = new Timer(80, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player1.squatDefenceAction()){
                                    initial1();
                                    if(player1.isSquat){
                                        player1.status=4;
                                        squatTimer1.start();
                                    }else player1.status=0;
                                    player1.squatDefenceCount=-1;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else{
                                    if(player1.squatDefenceCount==6&&K_Pressed){
                                        player1.isDefence=true;
                                    }
                                    repaint();
                                }
                            }
                        });
                        squatDefenceTimer1.start();
                    }
                }
                //角色1技能1
                else if(code==KeyEvent.VK_U&&(player1.status==0||player1.status==2||player1.status==4)&&player1.judge&&(player1.mp>player1.skill1mp)){
                    player1.mp-=player1.skill1mp;
                    System.out.println("角色1技能1");
                    stopAllTimers1();
                    player1.status=5;
                    player1.judge=false;
                    isSkill1=true;
                    skill1Timer1= new Timer(50, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if(!player1.skill1Action()){
                                initial1();
                                player1.judge=true;
                                isSkill1=false;
                                player1.skill1Count=-1;
                                if(player1.isForward||player1.isBack){
                                    if(player1.isForward) moveForwardTimer1.start();
                                    else moveBackTimer1.start();
                                    player1.status=2;
                                }else player1.status=0;
                                repaint();
                                ((Timer) e.getSource()).stop();
                            }else{
                                if(!player2.canNotBeAttacked){
                                    if(player1.skill1Count%2==0) check1(player1.atk);
                                }
                                repaint();
                            }
                        }
                    });
                    skill1Timer1.start();
                }
                //角色1技能2
                else if(code==KeyEvent.VK_I&&(player1.status==0||player1.status==2||player1.status==4)&&player1.judge&&(player1.mp>player1.skill2mp)){
                    player1.mp-=player1.skill2mp;
                    System.out.println("角色1技能2");
                    stopAllTimers1();
                    player1.status=5;
                    isSkill1=true;
                    player1.judge=false;
                    skill2Timer1 = new Timer(50, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if(!player1.skill2Action()){
                                initial1();
                                isSkill1=false;
                                player1.judge=true;
                                player1.skill2Count=-1;
                                if(player1.isForward||player1.isBack){
                                    if(player1.isForward) moveForwardTimer1.start();
                                    else moveBackTimer1.start();
                                    player1.status=2;
                                }else player1.status=0;
                                repaint();
                                ((Timer) e.getSource()).stop();
                            }else{
                                if(!player2.canNotBeAttacked){
                                    if(player1.skill2Count%2==0) check1(player1.skill2atk);
                                }
                                repaint();
                            }
                        }
                    });
                    skill2Timer1.start();
                }




                //角色2
                else if (code==KeyEvent.VK_LEFT&&(player2.status==0||player2.status==2)&&player2.judge&&!player1.isBack) {
                    player2.status = 2;
                    // 如果移动定时器未运行，则启动它
                    if(player2.type==1){
                        if (moveForwardTimer2 == null || !moveForwardTimer2.isRunning()) {
                            long currentTime = System.currentTimeMillis();
                            stopAllTimers2();
                            player2.status = 2;
                            System.out.println(currentTime-lastPress_Left);
                            player2.isForward=true;
                            if(currentTime-lastPress_Left>1000){
                                lastPress_Left=currentTime;
                                moveForwardTimer2 = new Timer(80, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        // 定时器触发时执行向前移动操作
                                        player2.walkForwardAction();
                                        repaint();
                                    }
                                });
                                moveForwardTimer2.start();
                            }else{
                                moveForwardTimer2 = new Timer(70, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        // 定时器触发时执行向前移动操作
                                        player2.runAction();
                                        repaint();
                                    }
                                });
                                moveForwardTimer2.start();
                            }
                        }
                    }else if(player2.type==0){
                        player2.isForward=true;
                        if(moveBackTimer2==null||!moveBackTimer2.isRunning()){
                            stopAllTimers2();
                            player2.status = 2;
                            moveBackTimer2 = new Timer(50, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    player2.walkBackAction();
                                    repaint();
                                }
                            });
                            moveBackTimer2.start();
                        }
                    }

                }
                //角色2向（左）后移动
                else if(code==KeyEvent.VK_RIGHT&&(player2.status==0||player2.status==2)&&player2.judge&&!player1.isForward){
                    System.out.println("在执行向左移动");
                    player2.status = 2;
                    if(player2.type==1){
                        if (moveBackTimer2 == null || !moveBackTimer2.isRunning()) {
                            stopAllTimers2();
                            player2.status = 2;
                            player2.isBack=true;
                            moveBackTimer2 = new Timer(50, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    player2.walkBackAction();
                                    repaint();
                                }
                            });
                            moveBackTimer2.start();
                        }
                    }else if(player2.type==0){
                        if(moveForwardTimer2==null||!moveForwardTimer2.isRunning()){
                            stopAllTimers2();
                            player2.status = 2;
                            long currentTime = System.currentTimeMillis();
                            player2.isBack=true;
                            if(currentTime-lastPress_Left>1000){
                                lastPress_Left=currentTime;
                                moveForwardTimer2 = new Timer(50, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        player2.walkForwardAction();
                                        repaint();
                                    }
                                });
                                moveForwardTimer2.start();
                            } else{
                                moveForwardTimer2 = new Timer(70, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        player2.runAction();
                                        repaint();
                                    }
                                });
                                moveForwardTimer2.start();
                            }
                        }
                    }

                }
                //角色2向（上）移动，跳跃
                else if(code==KeyEvent.VK_UP&&(player2.status==0||player2.status==2)&&player2.judge){
                    if(player2.status==0){
                        stopAllTimers2();
                        System.out.println("在执行直跳");
                        player2.status = 3;
                        player2.judge=false;
                        simpleJumpTimer2 = new Timer(80, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (!player2.simpleJumpAction()) {
                                    initial2();
                                    System.out.println("跳跃 "+player2.status);
                                    player2.status = 0;
                                    player2.jumpTime=-1;
                                    player2.judge=true;
                                    player2.lastJumpHeight=0;
                                    player2.jumpHeight=0;
                                    player2.simpleJumpCount=-1;
                                    player2.y=550;
                                    // 停止定时器
                                    repaint();
                                    ((Timer) e.getSource()).stop();
                                } else {
                                    repaint();
                                }
                            }
                        });
                        // 启动定时器
                        simpleJumpTimer2.start();
                    }
                    else if(player2.status==2&&(player2.isForward||player2.isBack)){
                        stopAllTimers2();
                        System.out.println("在执行前跳");
                        player2.status = 3;
                        player2.judge=false;
                        if(player2.isForward){
                            jumpAndMoveTimer2 = new Timer(70, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    if(!player2.jumpForwardAction()){
                                        initial2();
                                        player2.judge=true;
                                        player2.jumpTime=-1;
                                        player2.jumpHeight=0;
                                        player2.lastJumpHeight=0;
                                        player2.jumpForwardCount=-1;

                                        if(player2.type==1){
                                            if(player2.isForward){
                                                player2.status=2;
                                                if(moveForwardTimer2!=null)moveForwardTimer2.start();
                                            }else player2.status=0;
                                        }else if(player2.type==0){
                                            if(player2.isForward){
                                                player2.status=2;
                                                if(moveBackTimer2!=null)moveBackTimer2.start();
                                            }else player2.status=0;
                                        }
                                        player2.y=550;
                                        repaint();
                                        // 停止定时器
                                        ((Timer) e.getSource()).stop();
                                    }else {
                                        repaint();
//                                        System.out.println("跳跃 "+player2.jumpForwardCount);
                                    }
                                }
                            });
                            jumpAndMoveTimer2.start();
                        }else if(player2.isBack){
                            jumpAndMoveTimer2 = new Timer(70, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    if(!player2.jumpBackAction()){
                                        initial2();
                                        player2.judge=true;
                                        player2.jumpTime=-1;
                                        player2.jumpHeight=0;
                                        player2.lastJumpHeight=0;
                                        player2.jumpBackCount=player2.jumpMid;
                                        if(player2.type==1){
                                            if(player2.isBack){
                                                player2.status=2;
                                                moveBackTimer2.start();
                                            }else player2.status=0;
                                        }else if(player2.type==0){
                                            if(player2.isBack){
                                                player2.status=2;
                                                moveForwardTimer2.start();
                                            }else player2.status=0;
                                        }
                                        player2.y=550;
                                        repaint();
                                        // 停止定时器
                                        ((Timer) e.getSource()).stop();
                                    }else {
                                        repaint();
                                        System.out.println("jumpMid"+player2.jumpMid);
                                        System.out.println("跳跃 "+player2.jumpBackCount+" "+player2.jumpHeight);
                                    }
                                }
                            });
                            jumpAndMoveTimer2.start();
                        }
                    }

                }
                //角色2向（下）移动，下蹲
                else if(code==KeyEvent.VK_DOWN&&(player2.status==0||player2.status==2)&&player2.judge){
                    System.out.println("在执行下蹲");
                    stopAllTimers2();
                    player2.status = 4;
                    player2.isSquat=true;
                    if(squatTimer2 == null || !squatTimer2.isRunning()){
                        squatTimer2 = new Timer(80, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
//                                System.out.println("下蹲 "+player2.status);
                                player2.squatAction();
                                repaint();
                            }
                        });
                        squatTimer2.start();
                    }
                }
                //角色2向前(左)疾行
                else if(code==KeyEvent.VK_NUMPAD1&&(player2.status==0||player2.status==2||player2.status==4)&&player2.judge){
                    System.out.println("在执行向右疾行");
                    stopAllTimers2();
                    player2.status = 2;
                    player2.judge=false;
                    canNotBeHurt2=true;
                    if(player2.type==1){
                        walkForwardFastTimer2 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player2.walkForwardFastAction()){
                                    initial2();
                                    player2.judge=true;
                                    canNotBeHurt1=false;
                                    player2.walkForwardFastCount=-1;
                                    player2.status=0;
                                    player2.y=550;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkForwardFastTimer2.start();
                    }else if(player2.type==0){
                        walkBackFastTimer2 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player2.walkBackFastAction()){
                                    initial2();
                                    player2.judge=true;
                                    canNotBeHurt1=false;
                                    player2.walkBackFastCount=-1;
                                    player2.status=0;
                                    player2.y=550;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkBackFastTimer2.start();
                    }
                }
                //角色2疾退向(右)
                else if(code==KeyEvent.VK_NUMPAD2&&(player2.status==0||player2.status==2||player2.status==4)&&player2.judge){
                    System.out.println("在执行向左疾退");
                    stopAllTimers2();
                    player2.status = 2;
                    player2.judge=false;
                    canNotBeHurt2=true;
                    if(player2.type==1){
                        walkBackFastTimer2 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player2.walkBackFastAction()){
                                    initial2();
                                    player2.judge=true;
                                    canNotBeHurt2=false;
                                    player2.walkBackFastCount=-1;
                                    player2.status=0;
                                    player2.y=550;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkBackFastTimer2.start();
                    }else if(player2.type==0){
                        walkForwardFastTimer2 = new Timer(20, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player2.walkForwardFastAction()){
                                    initial2();
                                    player2.judge=true;
                                    canNotBeHurt2=false;
                                    player2.walkForwardFastCount=-1;
                                    player2.status=0;
                                    player2.y=550;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else repaint();
                            }
                        });
                        walkForwardFastTimer2.start();
                    }
                }
                //角色2攻击
                else if(code==KeyEvent.VK_NUMPAD4){
                    long currentTime = System.currentTimeMillis();

                    if((player2.status==0||player2.status==2||player2.attackType==0)&&!player2.canNOTAttack){
                        player2.attackType=0;
                        if(currentTime-lastPress_4<1000&&player2.standAttackType==0&&player2.standAttackCount>=0)player2.standAttackType++;
                        else if(currentTime-lastPress_4<1000&&player2.standAttackType==1&&player2.standAttackCount>=4)player2.standAttackType++;
                        else if(currentTime-lastPress_4<1000&&player2.standAttackType==2&&player2.standAttackCount>=8)player2.standAttackType++;
                        if(player2.judge){
                            lastPress_4=currentTime;
//                            System.out.println(currentTime);
                            if(player2.standAttackType==0){
                                stopAllTimers2();
                                player2.status=5;
                                player2.judge=false;
                                standAttackTimer2 = new Timer(80, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        if(!player2.standAttackAction()){
                                            initial2();
//                                        System.out.println("这里有几次");
                                            player2.judge=true;
                                            player2.standAttackCount=-1;
                                            player2.standAttackType=0;
                                            if(player2.isForward||player2.isBack){
                                                if(player2.isForward)moveForwardTimer1.start();
                                                else moveBackTimer1.start();
                                                player2.status=2;
                                            }else player2.status=0;
                                            player2.attackType=-1;
                                            repaint();
                                            ((Timer)e.getSource()).stop();
                                        }else {
                                            if(!player1.canNotBeAttacked){
                                                if(player2.standAttackCount%2==0) check2(player2.atk);
                                            }
                                            repaint();
                                        }
                                    }
                                });
                                standAttackTimer2.start();
                            }
                        }
//                        if(currentTime-lastPress_4<300&&player2.standAttackType<3)player2.standAttackType++;

                    }
                    else if((player2.status==4||player2.attackType==1)&&!player2.canNOTAttack){
                        System.out.println("蹲攻"+player2.status);
                        player2.attackType=1;
                        if(currentTime-lastPress_4<500&&player2.squatAttackType==0&&player2.squatAttackCount>=0)player2.squatAttackType++;
                        else if(currentTime-lastPress_4<500&&player2.squatAttackType==1&&player2.squatAttackCount>=6)player2.squatAttackType++;
                        else if(currentTime-lastPress_4<500&&player2.squatAttackType==2&&player2.squatAttackCount>=14)player2.squatAttackType++;
                        if(player2.judge){
                            lastPress_4=currentTime;
                            if(player2.squatAttackType==0){
                                stopAllTimers2();
                                player2.status=5;
                                player2.judge=false;
                                squatAttackTimer2 = new Timer(80, new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        if(!player2.squatAttackAction()){
                                            initial2();
                                            player2.judge=true;
                                            player2.squatAttackCount=-1;
                                            player2.squatAttackType=0;
                                            if(player2.isSquat){
                                                player2.status=4;
                                                squatTimer2.start();
                                            }
                                            else player2.status=0;
                                            player2.attackType=-1;
                                            repaint();
                                            ((Timer)e.getSource()).stop();
                                        }else{
                                            if(!player1.canNotBeAttacked){
                                                if(player2.squatAttackCount%2==0) check2(player2.atk);
                                            }
//                                        System.out.println(player2.squatAttackCount);
                                            repaint();
                                        }
                                    }
                                });
                                squatAttackTimer2.start();
                            }
                        }
                    }

                }
                //角色2防御
                else if(code==KeyEvent.VK_NUMPAD5&&player2.judge){
                    System.out.println("角色1防御");
                    NUMPAD5_Press=true;
                    if(player2.status==0||player2.status==2){
                        stopAllTimers2();
                        player2.status=6;
                        if(!AI){
                            standDefenceTimer2 = new Timer(80, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    if(!player2.standDefenceAction()){
                                        initial2();
                                        player2.standDefenceCount=-1;
                                        if(player2.isForward||player2.isBack){
                                            if(player2.isForward)moveForwardTimer1.start();
                                            else moveBackTimer1.start();
                                            player2.status=2;
                                        }else player2.status=0;
                                        player2.judge=true;
                                        repaint();
                                        ((Timer)e.getSource()).stop();
                                    }else {
                                        if(player2.standDefenceCount==6&&NUMPAD5_Press){
                                            player2.isDefence=true;
                                            player2.judge=false;
                                        }
                                        repaint();
                                    }
                                }
                            });
                            standDefenceTimer2.start();
                        }else{
                            player2.isDefence=true;
                            long startTime=System.currentTimeMillis();
                            player2.image=player2.defenceImage;
                            Timer timer=new Timer(100, new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    long currentTime=System.currentTimeMillis();
                                    if(currentTime-startTime>300){
                                        initial2();
                                        if(player2.isForward||player2.isBack){
                                            if(player2.isForward)moveForwardTimer1.start();
                                            else moveBackTimer1.start();
                                            player2.status=2;
                                        }else player2.status=0;
                                        player2.judge=true;
                                        player2.isDefence=false;
                                        repaint();
                                        ((Timer)e.getSource()).stop();
                                    }
                                }
                            });
                            timer.start();
                        }
                    }else if(player2.status==4){
                        stopAllTimers2();
                        player2.isSquat=true;
                        player2.status=6;
                        if(squatTimer2!=null)squatTimer2.stop();
                        squatDefenceTimer2 = new Timer(80, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if(!player2.squatDefenceAction()){
                                    initial2();
                                    if(player2.isSquat){
                                        player2.status=4;
                                        squatTimer2.start();
                                    }else player2.status=0;
                                    player2.squatDefenceCount=-1;
                                    player2.judge=true;
                                    repaint();
                                    ((Timer)e.getSource()).stop();
                                }else{
                                    if(player2.squatDefenceCount==6&&NUMPAD5_Press){
                                        player2.isDefence=true;
                                        player2.judge=false;
                                    }
                                    repaint();
                                }
                            }
                        });
                        squatDefenceTimer2.start();
                    }
                }
                //角色2技能1
                else if(code==KeyEvent.VK_NUMPAD7&&(player2.status==0||player2.status==2||player2.status==4)&&player2.judge&&(player2.mp>player2.skill1mp)){
                    player2.mp-=player2.skill1mp;
                    System.out.println("角色1技能1");
                    stopAllTimers2();
                    player2.status=5;
                    isSkill2=true;
                    player2.judge=false;
                    skill1Timer2 = new Timer(50, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if(!player2.skill1Action()){
                                initial2();
                                player2.judge=true;
                                isSkill2=false;
                                player2.skill1Count=-1;
                                if(player2.isForward||player2.isBack){
                                    if(player2.isForward)moveForwardTimer1.start();
                                    else moveBackTimer1.start();
                                    player2.status=2;
                                }else player2.status=0;
                                repaint();
                                ((Timer) e.getSource()).stop();
                            }else{
                                if(!player1.canNotBeAttacked){
                                    if(player2.skill1Count%2==0) check2(player2.atk);
                                }
                                repaint();
                            }
                        }
                    });
                    skill1Timer2.start();
                }
                else if(code==KeyEvent.VK_NUMPAD8&&(player2.status==0||player2.status==2||player2.status==4)&&player2.judge&&(player2.mp>player2.skill2mp)){
                    player2.mp-=player2.skill2mp;
                    System.out.println("角色1技能2");
                    stopAllTimers2();
                    player2.status=5;
                    isSkill2=true;
                    player2.judge=false;
                    skill2Timer2 = new Timer(50, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if(!player2.skill2Action()){
                                initial2();
                                player2.judge=true;
                                isSkill2=false;
                                player2.skill2Count=-1;
                                if(player2.isForward||player2.isBack){
                                    if(player2.isForward)moveForwardTimer1.start();
                                    else moveBackTimer1.start();
                                    player2.status=2;
                                }else player2.status=0;
                                repaint();
                                ((Timer) e.getSource()).stop();
                            }else{
                                if(!player1.canNotBeAttacked){
                                    if(player2.skill2Count%2==0) check2(player2.skill2atk);
                                }
                                repaint();
                            }
                        }
                    });
                    skill2Timer2.start();
                }

// 片段2          //开始新的一局游戏
                else if(code==KeyEvent.VK_ENTER&&(player1.status==9||player2.status==9)){
                    frame.showPanel(new PlayerPanel(frame,AI));
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_D && player1.isForward) {
                    player1.isForward = false;
                    // 释放按键时停止移动定时器
                    if(player1.type==0){
                        if (moveForwardTimer1 != null && moveForwardTimer1.isRunning()) {
                            moveForwardTimer1.stop();
                        }
                    }else if(player1.type==1){
                        if (moveBackTimer1 != null && moveBackTimer1.isRunning()) {
                            moveBackTimer1.stop();
                        }
                    }
                    //这一行代码的作用？
                    if(player1.judge){
                        player1.status = 0;
                    }
                }
                else if (code == KeyEvent.VK_A && player1.isBack) {
                    if(player1.judge){
                        player1.status = 0;
                    }
                    player1.isBack = false;
                    if(player1.type==0){
                        if (moveBackTimer1 != null && moveBackTimer1.isRunning()) {
                            moveBackTimer1.stop();
                        }
                    }else if(player1.type==1){
                        if (moveForwardTimer1 != null && moveForwardTimer1.isRunning()) {
                            moveForwardTimer1.stop();
                        }
                    }

                }
                else if (code == KeyEvent.VK_S) {
                    if(player1.status==4) {
                        if(player1.isForward||player1.isBack){
                            if(player1.isForward)moveForwardTimer1.start();
                            else moveBackTimer1.start();
                            player1.status=2;
                        }else player1.status=0;
                    }
                    player1.isSquat=false;
                    if (squatTimer1 != null && squatTimer1.isRunning()) {
                        squatTimer1.stop();
                    }
                }
                else if (code == KeyEvent.VK_K) {
                    player1.judge=true;
                    player1.isDefence = false;
                    K_Pressed = false;

                }


                //角色2
                else if (code == KeyEvent.VK_LEFT && player2.isForward) {

                    player2.isForward = false;
                    // 释放按键时停止移动定时器
                    if(player2.type==1){
                        if (moveForwardTimer2 != null && moveForwardTimer2.isRunning()) {
                            moveForwardTimer2.stop();
                        }
                    }else if(player2.type==0){
                        if (moveBackTimer2 != null && moveBackTimer2.isRunning()) {
                            moveBackTimer2.stop();
                        }
                    }
                    if(player2.judge){
                        player2.status = 0;
                    }
                }
                else if (code == KeyEvent.VK_RIGHT && player2.isBack) {
                    if(player2.judge){
                        player2.status = 0;
                    }
                    player2.isBack = false;
                    if(player2.type==1){
                        if (moveBackTimer2 != null && moveBackTimer2.isRunning()) {
                            moveBackTimer2.stop();
                        }
                    }else if(player2.type==0){
                        if (moveForwardTimer2 != null && moveForwardTimer2.isRunning()) {
                            moveForwardTimer2.stop();
                        }
                    }
                }
                else if (code == KeyEvent.VK_DOWN) {
                    if (player2.status == 4) {
                        if(player2.isForward||player2.isBack){
                            if(player2.isForward)moveForwardTimer2.start();
                            else moveBackTimer2.start();
                            player2.status = 2;
                        }else player2.status = 0;
                    }
                    player2.isSquat=false;
                    if (squatTimer2 != null && squatTimer2.isRunning()) {
                        squatTimer2.stop();
                    }
                }
                else if (code == KeyEvent.VK_NUMPAD5) {
                    player2.isDefence = false;
                    NUMPAD5_Press = false;
                    player2.judge=true;
                }
            }
        };
        this.addKeyListener(adapter);
    }

    //判断角色1对角色2是否造成伤害
    public void check1(int atk){
        System.out.println("角色2可能要被攻击");
        long currentTime = System.currentTimeMillis();
        int x1=player1x;
        int y1=player1y;
        int x2=player2x;
        int y2=player2y;
        int width1=player1.image.getWidth()*2;
        int height1=player1.image.getHeight()*2;
        int width2=player2.image.getWidth()*2;
        int height2=player2.image.getHeight()*2;
        double overlapRate;
        if(player1.type==0&&player2.type==1){
            overlapRate=Tool.calculateOverlapRate(x1,y1,width1,height1,x2,y2,width2,height2);
        }else{
            overlapRate=Tool.calculateOverlapRate(x1,y1,width1,height1,x2,y2,width2,height2);
        }
        if(overlapRate>5&&currentTime-lastInjuredTime2>200){
            System.out.println("角色2真的被攻击了");
            if(!canNotBeHurt2){
                if(player2.status==3){
                    lastJump2=true;
                }
                if(player2.isDefence){
                    player2.hp-=atk/5;
                }else{
                    player2.status=7;
                    if(currentTime-lastInjuredTime2<500)player2InjuredNum++;
                    else player2InjuredNum=1;
                    if(player2InjuredNum<=5){
                        player2.hp-=atk;
                        if(player2.hp<=0)player2.hp=0;
                    }
                    beAttacked2(player2InjuredNum);
                    lastInjuredTime2=currentTime;
                }
            }
        }
    }
    //判断角色2对角色1是否造成伤害
    public void check2(int atk){
        System.out.println("角色1被攻击");
        long currentTime = System.currentTimeMillis();
        int x1=player1x;
        int y1=player1y;
        int x2=player2x;
        int y2=player2y;
        int width1=player1.image.getWidth()*2;
        int height1=player1.image.getHeight()*2;
        int width2=player2.image.getWidth()*2;
        int height2=player2.image.getHeight()*2;
        double overlapRate;
        if(player1.type==0&&player2.type==1){
            overlapRate=Tool.calculateOverlapRate(x1,y1,width1,height1,x2,y2,width2,height2);
        }else{
            overlapRate=Tool.calculateOverlapRate(x1,y1,width1,height1,x2,y2,width2,height2);
        }
        if(overlapRate>5&&currentTime-lastInjuredTime1>200){
            if(!canNotBeHurt1){
                if(player1.status==3){
                    lastJump1=true;
                }
                if(player1.isDefence){
                    player1.hp-=atk/5;
                }else{
                    player1.status=7;
                    if(currentTime-lastInjuredTime1<500)player1InjuredNum++;
                    else player1InjuredNum=1;
                    if(player1InjuredNum<=5){
                        player1.hp-=atk;
                        if(player1.hp<0)player1.hp=0;
                    }
                    beAttacked1(player1InjuredNum);
                    System.out.println("------------------"+player1InjuredNum+"----------");
                    lastInjuredTime1=currentTime;
                }
            }

        }
    }

    //角色1被攻击后退

    public void beAttacked1(int num) {

        System.out.println("角色1被攻击");
        if(player1.hp==0&&player1.status!=8){
            player1.canNotBeAttacked=true;
            player1.canNOTAttack=true;
            stopAllTimers1();
            player1.judge=false;
            player1.status=8;
            dieTimer1 = new Timer(40, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (!player1.dieAction()) {
                            repaint();
                            player1.y=550;
                            ((Timer) e.getSource()).stop();
                        }else repaint();
                    }
            });
            dieTimer1.start();

        }else if (num==5) {
            stopAllTimers1();
            player1.judge=false;
            player1.status=7;
            player1.canNotBeAttacked=true;
            player1.canNOTAttack=true;
            beAttackTimer1 = new Timer(40, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (!player1.beAttackAction()) {
                        initial1();
                        player1.beAttackCount = -1;
                        player1.riseCount = -1;
                        player1.status = 0;
                        player1.judge=true;
                        player1InjuredNum=0;
                        player1.standAttackType = 0;
                        player1.squatAttackType  = 0;
                        player1.y=550;
                        player1.canNOTAttack=false;
                        player1.canNotBeAttacked=false;
                        repaint();
                        ((Timer) e.getSource()).stop();
                    } else repaint();
                }
            });
            beAttackTimer1.start();
        } else if(num<=4){
            long startTime = System.currentTimeMillis();
            player1.image = player1.beAttackImage;
            //TODO
            if(player1.type==0){
                player1.x -= 15;
            }else player1.x += 15;
            player1.y -= 10;
            stopAllTimers1();
            player1.judge=false;
            player1.status=7;
            player1.canNOTAttack=true;
            normalBeAttackedTimer1 = new Timer(50, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    long currentTime = System.currentTimeMillis();
                    if (currentTime - startTime >= 200) {
                        //下面这一句好像没有用
                        initial1();
                        player1.image=player1.beAttackImage;
                        player1.y += 10;
                        player1.canNOTAttack=false;
                        player1.standAttackType = 0;
                        player1.squatAttackType  = 0;
                        player1.judge=true;
                        System.out.println("lastJump "+lastJump1);
                        if(lastJump1){
                            if(player1.simpleJumpCount!=-1){
                                simpleJumpTimer1.start();
                            }else if(player1.jumpForwardCount!=-1||player1.jumpBackCount!=player1.jumpMid){
                                jumpAndMoveTimer1.start();
                            }
                            if(player1.simpleJumpCount==-1&&player1.jumpForwardCount==-1&&player1.jumpBackCount==player1.jumpMid){
                                lastJump1=false;
                            }
                        }
                        if(!lastJump1){
                            if(!player1.canNotBeAttacked)player1.status=0;
                        }

                        repaint();
                        ((Timer) e.getSource()).stop();
                    }
                }
            });
            normalBeAttackedTimer1.start();
        }
    }


    //角色2被攻击后退
    public void beAttacked2(int num){
        System.out.println("角色2被攻击");
        player2.judge=false;
        if(player2.hp==0&&player2.status!=8){
            player2.canNotBeAttacked=true;
            player2.canNOTAttack=true;
            System.out.println("/////////////////////");
            stopAllTimers2();
            player2.judge=false;
            player2.status=8;
            dieTimer2 = new Timer(40, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (!player2.dieAction()) {
                        repaint();
                        player2.y=550;
                        ((Timer) e.getSource()).stop();
                    } else repaint();
                }
            });
            dieTimer2.start();
        }
        else if(num==5){
            player2.canNotBeAttacked=true;
            player2.canNOTAttack=true;
            stopAllTimers2();
            player2.status=7;
            player2.judge=false;
            beAttackTimer2 = new Timer(40, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(!player2.beAttackAction()){
                        System.out.println("到了嘛----------------------");
                        initial2();
                        player2.beAttackCount = -1;
                        player2.riseCount = -1;
                        player2.y=550;
                        player2.status = 0;
                        player2InjuredNum=0;
                        player2.squatAttackType  = 0;
                        player2.standAttackType = 0;
                        player2.judge=true;
                        player2.canNOTAttack=false;
                        player2.canNotBeAttacked=false;
                        repaint();
                        ((Timer) e.getSource()).stop();
                    }else {
                        System.out.println("player2Hp"+player2.hp);
                        repaint();
                    }
                }
            });
            beAttackTimer2.start();
        }else if(num<=4){
            long startTime=System.currentTimeMillis();
            player2.image=player2.beAttackImage;
            //TODO
            if(player2.type==1){
                player2.x+=15;
            }else player2.x-=15;
            player2.y-=10;
            stopAllTimers2();
            player2.judge=false;
            player2.status=7;
            player2.canNOTAttack=true;
            normalBeAttackedTimer2 = new Timer(200, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    long  currentTime=System.currentTimeMillis();
                    if(currentTime-startTime>=200){
                        initial2();
                        player2.y+=10;
                        player2.judge=true;
                        player2.canNOTAttack=false;
                        player2.squatAttackType  = 0;
                        player2.standAttackType = 0;
                        if(lastJump2){
                            if(player2.simpleJumpCount!=-1){
                                simpleJumpTimer2.start();
                            }else if(player2.jumpForwardCount!=-1||player2.jumpBackCount!=player2.jumpMid){
                                jumpAndMoveTimer2.start();
                            }
                            if(player2.jumpAttackCount==-1&&player2.jumpForwardCount==-1&&player2.jumpForwardCount==player2.jumpMid){
                                lastJump2=false;
                            }
                        }
                        if(!lastJump2){
                            if(!player2.canNotBeAttacked)player2.status=0;
                        }
                        repaint();
                        ((Timer) e.getSource()).stop();
                    }
                }
            });
            normalBeAttackedTimer2.start();
        }
    }

    public void start(){
        isGame=true;
        startTime =3;
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startTime--;
                repaint();
                if (startTime == -1) {
                    isGame = false;
                    enterAction();
                }
            }
        });
        // 启动定时器
        timer.start();
    }

    public void enterAction() {
        player1.status = 1;
        // 创建一个 javax.swing.Timer 定时器，每隔 80 毫秒执行一次动作
        Timer timer = new Timer(80, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!player1.enterAction()) {
                    repaint();
                    player1.status = 0;
                    // 停止定时器
                    standAction1();
                    player2.status=1;
                    Timer timer2 = new Timer(80, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (!player2.enterAction()) {
                                repaint();
                                player2.status = 0;
                                standAction2();
                                createKey();
                                new PaintThread().start();
                                ((Timer) e.getSource()).stop();
                            } else {
                                repaint();
                            }
                        }
                    });
                    timer2.start();
                    ((Timer) e.getSource()).stop();
                } else {
                    repaint();
                }
            }
        });
        // 启动定时器
        timer.start();
    }

    public void standAction1() {
        // 创建一个 javax.swing.Timer 定时器，每隔 80 毫秒执行一次动作
        Timer timer = new Timer(80, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player1.status == 0) {
//                    System.out.println("在执行站立");
                    player1.standAction();
                    repaint();
                }
            }
        });
        // 启动定时器
        timer.start();
    }
    public void standAction2() {
        // 创建一个 javax.swing.Timer 定时器，每隔 80 毫秒执行一次动作
        Timer timer = new Timer(80, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player2.status == 0) {
                    player2.standAction();
                    repaint();
                }
            }
        });
        // 启动定时器
        timer.start();
    }


    public void playerChooser(int NO1,int NO2){
        switch (NO1){
            case 0:
                this.player1=new BSAHero(0);
                break;
            case 1:
                this.player1=new KLKHero(0);
                break;
        }
        switch (NO2){
            case 0:
                this.player2=new BSAHero(1);
                break;
            case 1:
                this.player2=new KLKHero(1);
                break;
        }
    }

    // 更新游戏状态
    private void updateGameState() {
        // 处理AI按键
        if (aiPlayer != null) {
            java.util.List<AIPlayer.AIKeyEvent> aiEvents = aiPlayer.updateAI(player1);
            for (AIPlayer.AIKeyEvent event : aiEvents) {
                if (event.isPressed()) {
                    simulateKeyPress(event.getKeyCode());
                } else {
                    simulateKeyRelease(event.getKeyCode());
                }
            }
        }
    }

    // 模拟按键按下
    private void simulateKeyPress(int keyCode) {
        KeyEvent pressEvent = new KeyEvent(
                this,
                KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(),
                0,
                keyCode,
                KeyEvent.CHAR_UNDEFINED
        );
        processKeyEvent(pressEvent);
    }

    // 模拟按键松开
    private void simulateKeyRelease(int keyCode) {
        KeyEvent releaseEvent = new KeyEvent(
                this,
                KeyEvent.KEY_RELEASED,
                System.currentTimeMillis(),
                0,
                keyCode,
                KeyEvent.CHAR_UNDEFINED
        );
        processKeyEvent(releaseEvent);
    }

    //停止所有计时器
    public void stopAllTimers1() {
        if(enterTimer1!=null)enterTimer1.stop();
        if(standTimer1!=null)standTimer1.stop();
        if(moveForwardTimer1!=null)moveForwardTimer1.stop();
        if(moveBackTimer1!=null)moveBackTimer1.stop();
        if(squatTimer1!=null)squatTimer1.stop();
        if(runTimer1!=null)runTimer1.stop();
        if(walkForwardFastTimer1!=null)walkForwardFastTimer1.stop();
        if(walkBackFastTimer1!=null)walkBackFastTimer1.stop();
        if(simpleJumpTimer1!=null)simpleJumpTimer1.stop();
        if(jumpAndMoveTimer1!=null)jumpAndMoveTimer1.stop();
        if(jumpAttackTimer1!=null)jumpAttackTimer1.stop();
        if(standAttackTimer1!=null)standAttackTimer1.stop();
        if(squatAttackTimer1!=null)squatAttackTimer1.stop();
        if(standDefenceTimer1!=null)standDefenceTimer1.stop();
        if(squatDefenceTimer1!=null)squatDefenceTimer1.stop();
        if(jumpDefenceTimer1!=null)jumpDefenceTimer1.stop();
        if(beAttackTimer1!=null)beAttackTimer1.stop();
        if(skill1Timer1!=null)skill1Timer1.stop();
        if(skill2Timer1!=null)skill2Timer1.stop();
        if(dieTimer1!=null)dieTimer1.stop();
        if(normalBeAttackedTimer1!=null)normalBeAttackedTimer1.stop();
        player1.status=0;
        player1.judge=true;
        isSkill1=false;
    }
    public void initial1(){
        player1.status=0;
        player1.judge=true;
        isSkill1=false;
        player1.standAttackType=0;
        player1.squatAttackType=0;
    }
    public void initial2(){
        player2.status=0;
        player2.judge=true;
        isSkill2=false;
        player2.standAttackType=0;
        player2.squatAttackType=0;
    }

    public void stopAllTimers2() {
        if(enterTimer2!=null)enterTimer2.stop();
        if(standTimer2!=null)standTimer2.stop();
        if(moveForwardTimer2!=null)moveForwardTimer2.stop();
        if(moveBackTimer2!=null)moveBackTimer2.stop();
        if(squatTimer2!=null)squatTimer2.stop();
        if(runTimer2!=null)runTimer2.stop();
        if(walkForwardFastTimer2!=null)walkForwardFastTimer2.stop();
        if(walkBackFastTimer2!=null)walkBackFastTimer2.stop();
        if(simpleJumpTimer2!=null)simpleJumpTimer2.stop();
        if(jumpAndMoveTimer2!=null)jumpAndMoveTimer2.stop();
        if(jumpAttackTimer2!=null)jumpAttackTimer2.stop();
        if(standAttackTimer2!=null)standAttackTimer2.stop();
        if(squatAttackTimer2!=null)squatAttackTimer2.stop();
        if(standDefenceTimer2!=null)standDefenceTimer2.stop();
        if(squatDefenceTimer2!=null)squatDefenceTimer2.stop();
        if(jumpDefenceTimer2!=null)jumpDefenceTimer2.stop();
        if(beAttackTimer2!=null)beAttackTimer2.stop();
        if(skill1Timer2!=null)skill1Timer2.stop();
        if(skill2Timer2!=null)skill2Timer2.stop();
        if(dieTimer2!=null)dieTimer2.stop();
        if(normalBeAttackedTimer2!=null)normalBeAttackedTimer2.stop();
        player2.status=0;
        player2.judge=true;
        isSkill2=false;
        player2.standAttackType=0;
        player2.squatAttackType=0;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        // 绘制背景图片
        g.drawImage(bg, 0, 0, C.W, C.H, null);
        // 绘制图标
        g.drawImage(player1Icon, 2, 2, 100, 100, null);
        g.drawImage(player2Icon, 698, 2, 100, 100, null);
        // 设置画笔颜色
        g.setColor(Color.white);
        // 绘制矩形框
        g.drawRect(112, 24, 200, 20);
        g.drawRect(112, 48, 200, 20);
        g.drawRect(112, 72, 200, 10);
        // 填充矩形框
        g.setColor(Color.green);
        g.fillRect(112, 24, (int)(player1.hp * 200 / player1.maxHp), 20);
        g.setColor(Color.yellow);
        g.fillRect(112, 48, (int)(player1.mp * 200 / player1.maxMp), 20);

//        g.setColor(Color.LIGHT_GRAY);
        g.setColor(new Color(173, 216, 230));
        g.setFont(new Font("微软雅黑",Font.PLAIN,15));
        g.drawString((int)(player1.hp*100/player1.maxHp)+"%", 250, 39);

        // 绘制游戏玩家1
            if(player1.type==0){
                g.drawImage(player1.image, player1.x, player1.y - player1.image.getHeight() * 2, player1.image.getWidth() * 2, player1.image.getHeight() * 2, null);
                player1x=player1.x;
                player1y=player1.y - player1.image.getHeight() * 2;
            }else if(player1.type==1){
                g.drawImage(player1.image, player1.x-player1.image.getWidth() * 2, player1.y - player1.image.getHeight() * 2, player1.image.getWidth() * 2, player1.image.getHeight() * 2, null);
                player1x=player1.x-player1.image.getWidth() * 2;
                player1y=player1.y - player1.image.getHeight() * 2;
            }


        //设置画笔颜色
        g.setColor(Color.white);
        //绘制矩形框
        g.drawRect(486, 24, 200, 20);
        g.drawRect(486, 48, 200, 20);
        g.drawRect(486, 72, 200, 10);
        //填充矩形框
        g.setColor(Color.green);
        g.fillRect(487, 24,  (int)(player2.hp * 200 / player2.maxHp), 20);
        g.setColor(Color.yellow);
        g.fillRect(487, 48, (int)(player2.mp * 200 / player2.maxMp), 20);

        g.setColor(new Color(173, 216, 230));
        g.setFont(new Font("微软雅黑",Font.PLAIN,15));
        g.drawString((int)(player2.hp*100/player2.maxHp)+"%", 495, 39);

        // 绘制游戏玩家2
        if(player2.type==0){
            g.drawImage(player2.image, player2.x, player2.y - player2.image.getHeight() * 2, player2.image.getWidth() * 2, player2.image.getHeight() * 2, null);
            player2x=player2.x;
            player2y=player2.y - player2.image.getHeight() * 2;
        }else if(player2.type==1){
            g.drawImage(player2.image, player2.x-player2.image.getWidth() * 2, player2.y - player2.image.getHeight() * 2, player2.image.getWidth() * 2, player2.image.getHeight() * 2, null);
            player2x=player2.x-player2.image.getWidth() * 2;
            player2y=player2.y - player2.image.getHeight() * 2;
        }

        //绘制准备的图片
        if(isGame){
            g.setColor(Color.yellow);
            g.drawImage(readyImage,200,100,readyImage.getWidth()/5,readyImage.getHeight()/5,null);
            g.setFont(new Font("楷体",Font.BOLD,80));
            g.drawString("0"+startTime,350,280);
        }

        if(gameOver){
            g.setColor(Color.YELLOW);
            g.setFont(new Font("楷体",Font.BOLD,40));
            g.drawImage(KOImage,80,100,KOImage.getWidth()/2,KOImage.getHeight()/2,null);
            if(player1.status==8){
                player2.status=9;
                g.drawString("PLAYER2 WIN!!!",270,370);
            }else{
                player1.status=9;
                g.drawString("PLAYER1 WIN!!!",270,370);
            }
            g.setColor(new Color(173, 216, 230));
            g.setFont(new Font("楷体",Font.BOLD,30));
            g.drawString("Press enter to continue!",230,420);
        }

    }
}