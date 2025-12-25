package ui.GameInterface;

import tools.C;
import tools.Load;
import ui.GameFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class LoadPKPanel extends JPanel {
    public GameFrame frame;
    public List<BufferedImage> player1Bg=new ArrayList<>();
    public List<BufferedImage> player2Bg=new ArrayList<>();
    public BufferedImage processBg;
    private JProgressBar progressBar;
    private Timer timer;
    private int progressValue = 0;
    int NO1,NO2;
    public LoadPKPanel(GameFrame frame,int NO1,int NO2,Boolean AI) {
        setFocusable(true);
        this.frame=frame;
        this.NO1=NO1;
        this.NO2=NO2;
        player1Bg.add(Load.loadImage("../img/八神庵加载界面左.png"));
        player2Bg.add(Load.loadImage("../img/八神庵加载界面右.png"));
        player1Bg.add(Load.loadImage("../img/克拉克加载界面左.png"));
        player2Bg.add(Load.loadImage("../img/克拉克加载界面右.png"));

        processBg=Load.loadImage("../img/进度条背景.png");

        // 初始化进度条
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true); // 显示进度百分比
        progressBar.setBounds(30, C.H / 2 + 200, 340, 20); // 设置进度条的位置和大小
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
                    frame.showPanel(new PKPanel(frame, NO1, NO2,AI));
                }
            }
        });

        // 启动定时器
        timer.start();

    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawImage(player1Bg.get(NO1), 0, 0, 500, 600, null);
        g.drawImage(player2Bg.get(NO2), 300, 0, 500, 600, null);
        g.drawImage(processBg, 0, C.H / 2 + 145, 400, 140, null);
    }

}
