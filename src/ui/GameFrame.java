package ui;

import tools.C;
import ui.GameInterface.PKPanel;
import ui.GameInterface.PlayerPanel;
import ui.GameInterface.StartPanel;

import javax.swing.*;

//设置游戏窗口
public class GameFrame extends JFrame {

    private JPanel currentPanel;

    public GameFrame() {
        setTitle("拳皇游戏");
        //设置界面尺寸
        setSize(C.W,C.H);
        //设置窗体的同时终止程序运行
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //设置界面居中
        setLocationRelativeTo(null);

        // 显示加载界面
        showPanel(new StartPanel(this));
//        showPanel(new PKPanel(this,0,0,true));
//        showPanel(new PlayerPanel(this));
    }

    //更换显示界面
    public void showPanel(JPanel panel) {
        if (currentPanel != null) {
            getContentPane().remove(currentPanel);
        }
        currentPanel = panel;
        getContentPane().add(currentPanel);
        //让界面重新获取焦点
        currentPanel.requestFocusInWindow();
        //重置界面和框架
        revalidate();
        repaint();
    }
}
