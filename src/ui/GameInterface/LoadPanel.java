package ui.GameInterface;

import tools.C;
import tools.Load;
import ui.GameFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

public class LoadPanel extends JPanel {

    public BufferedImage bg;
    public BufferedImage processBg;
    public GameFrame frame;
    private JProgressBar progressBar;
    private Timer timer;
    private int progressValue = 0;

    public LoadPanel(GameFrame frame,boolean AI) {
        setFocusable(true);
        this.frame = frame;

        System.out.println("yes");
        bg = Load.loadImage("../img/加载界面背景.png");
        processBg = Load.loadImage("../img/进度条背景.png");

        // 初始化进度条
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true); // 显示进度百分比
        progressBar.setBounds(30, C.H / 2 + 200, 740, 20); // 设置进度条的位置和大小
        this.setLayout(null); // 设置布局管理器为 null，以便使用绝对定位
        this.add(progressBar); // 将进度条添加到面板中

        // 创建定时器，用于模拟任务进度更新
        timer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (progressValue < 100) {
                    progressValue+=2;
                    progressBar.setValue(progressValue);
                } else {
                    timer.stop(); // 进度达到 100% 时停止定时器
                    // 这里可以添加加载完成后的操作，例如切换到下一个界面
                    frame.showPanel(new PlayerPanel(frame,AI));
                }
            }
        });

        // 启动定时器
        timer.start();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawImage(bg, 0, 0, C.W, C.H, null);
        g.drawImage(processBg, 0, C.H / 2 + 145, 800, 140, null);
    }
}