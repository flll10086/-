package ui.GameInterface;

import tools.C;
import tools.Load;
import ui.GameFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public class StartPanel extends JPanel {


    BufferedImage bg;
    GameFrame frame;
    int x,y;
    public Color normalColor=Color.GRAY;
    public Color selectedColor=Color.DARK_GRAY;
    boolean  isTextVisible = true;
    boolean textType=true;

    public StartPanel(GameFrame frame) {
        this.frame = frame;
        //设置面板可获取焦点
        setFocusable(true);
        x=300;
        y=240;

        bg= Load.loadImage("../img/拳皇封面.png");

        //监听键盘操作
        start();
        flashText();
    }


    //监听键盘操作，并切换到加载界面
    public void start(){
        KeyAdapter adapter = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e){
                int code=e.getKeyCode();
                if(code==KeyEvent.VK_ENTER){
//                    System.out.println("///");
                    boolean AI=false;
                    if(y==300)AI=true;
                    frame.showPanel(new LoadPanel(frame,AI));
                }else if(code==KeyEvent.VK_W){
                    System.out.println("---------------");
                    y-=60;
                    if(y<240)y=300;
                    repaint();
                }else if(code==KeyEvent.VK_S){
                    y+=60;
                    if(y>300)y=240;
                    repaint();
                }
            }
        };

        this.addKeyListener(adapter);
    }

    public void flashText(){
        Timer flashTimer= new Timer(500, e -> {
            isTextVisible = !isTextVisible;
            if(isTextVisible)textType=!textType;
            repaint();
        });
        flashTimer.start();
    }

    @Override
    public void paint(Graphics g1) {
        super.paint(g1);
        Graphics2D g = (Graphics2D) g1;
        //绘制背景
        g.drawImage(bg, 0, 0,C.W, C.H, null);
        if(y==240){
            g.setColor(selectedColor);
            g.fillRect(300,240,200,50);
            g.setColor(normalColor);
            g.fillRect(300,300,200,50);
        }else if(y==300){
            g.setColor(selectedColor);
            g.fillRect(300,300,200,50);
            g.setColor(normalColor);
            g.fillRect(300,240,200,50);
        }
        g.setColor(Color.BLACK);
        g.setFont(new Font("微软雅黑",Font.BOLD,40));
        g.drawString("人机对战", 315, 340);
        g.drawString("双人对战", 315, 280);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(3));
        g.drawRect(x,y,200,50);
        drawTopShadow(g);
        drawFlashingText(g);
    }

    public void drawTopShadow(Graphics2D g2d){
        int shadowHeight=80;
        // 创建渐变
        GradientPaint gp = new GradientPaint(
                0, 0, new Color(0, 0, 0, 240),
                0, shadowHeight, new Color(0, 0, 0, 100)
        );

        g2d.setPaint(gp);
        g2d.fillRect(0, 0, C.W, shadowHeight);
    }

    public void drawFlashingText(Graphics2D g2d){
        if ( isTextVisible) {
            Font font = new Font("SimHei", Font.BOLD, 32);
            g2d.setFont(font);
            FontMetrics fm = g2d.getFontMetrics();
            String text1 = "Press W and S to select";
            String text2 = "Press Enter to start";
            int textX ;
            if (textType) {
                textX = (C.W - fm.stringWidth(text1)) / 2;
            } else {
                textX = (C.W - fm.stringWidth(text2)) / 2;
            }
            int textY = 50;

            // 绘制发光效果
            g2d.setColor(new Color(255, 215, 0, 180));
            if(textType){
                g2d.drawString(text1, textX + 2, textY + 2);
            }else{
                g2d.drawString(text2, textX + 2, textY + 2);
            }

            // 绘制主要文本
            g2d.setColor(Color.YELLOW);
            if(textType){
                g2d.drawString(text1, textX, textY);
            } else{
                g2d.drawString(text2, textX, textY);
            }
        }
    }
}
