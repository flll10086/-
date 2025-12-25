package ui.GameInterface;

import tools.C;
import tools.Load;
import ui.GameFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class PlayerPanel extends JPanel {

    public BufferedImage bg;
    public GameFrame frame;
    public List<BufferedImage>HeroIcons=new ArrayList<>();
    public List<BufferedImage>HeroImages=new ArrayList<>();
    public List<BufferedImage>HeroInfo=new ArrayList<>();
    public BufferedImage player1Image;
    public BufferedImage player2Image;
    boolean isRectVisible1=true;
    boolean isRectVisible2=true;
    int x1=240;
    int y1=248;
    int x2=294;
    int y2=248;
//    角色1和角色2的角色号
    int NO1;
    int NO2;

    boolean AI;
    public PlayerPanel(GameFrame frame,Boolean AI){
        setFocusable(true);
        this.frame = frame;
        this.AI=AI;

        bg= Load.loadImage("../img/角色选择界面背景.png");
        HeroIcons.add(Load.loadImage("../img/八神庵头像.png"));
        HeroIcons.add(Load.loadImage("../img/克拉克头像1.png"));
        HeroImages.add(Load.loadImage("../img/八神庵立绘.png"));
        HeroImages.add(Load.loadImage("../img/克拉克立绘.png"));


        HeroIcons.add(Load.loadImage("../img/角色头像1.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像2.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像3.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像4.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像5.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像6.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像7.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像8.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像9.jpg"));
        HeroIcons.add(Load.loadImage("../img/角色头像10.jpg"));

        HeroInfo.add(Load.loadImage("../img/八神庵简介.png"));
        HeroInfo.add(Load.loadImage("../img/克拉克简介.png"));


        player1Image=HeroImages.get(0);
        player2Image=HeroImages.get(1);


        createKey();
        flashRect1();
        flashRect2();
    }

    //监听键盘事件
    public void createKey(){
        KeyAdapter adapter = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e){
                int code=e.getKeyCode();
                if(code==KeyEvent.VK_ENTER){
                    NO1=(x1-240)/54;
                    NO2=(x2-240)/54;
                    frame.showPanel(new LoadPKPanel(frame,NO1,NO2,AI));
                }else if(code==KeyEvent.VK_D){
                    if(x1==294)x1=240;
                    else x1+=54;
                }else if(code==KeyEvent.VK_A){
                    if(x1==240)x1=294;
                    else x1-=54;
                }else if(code==KeyEvent.VK_LEFT){
                    if(x2==240)x2=294;
                    else x2-=54;
                }else if(code==KeyEvent.VK_RIGHT){
                    if(x2==294)x2=240;
                    else x2+=54;
                }
                player1Image=HeroImages.get((x1-240)/54);
                player2Image=HeroImages.get((x2-240)/54);
                repaint();

            }
            @Override
            public void keyReleased(KeyEvent e){


            }


        };
        //将监听器添加到当前面板中
        this.addKeyListener(adapter);
    }

    public void flashRect1(){
        Timer  flashTimer= new Timer(300, e -> {
            isRectVisible1 = !isRectVisible1;
            repaint();
        });
        flashTimer.start();
    }
    public void flashRect2(){
        Timer  flashTimer= new Timer(300, e -> {
            isRectVisible2 = !isRectVisible2;
            repaint();
        });
        flashTimer.setInitialDelay(150);
        flashTimer.start();
    }


    @Override
    public void paint(Graphics g1){
        super.paint(g1);
        Graphics2D g=(Graphics2D)g1;
        g.drawImage(bg,0,0, C.W,C.H,null);
        g.drawImage(player1Image, 20, 100, 200, 500, null);
        g.drawImage(player2Image, 580, 100, 200, 500, null);

        g.drawImage(HeroIcons.get(0), 240, 248, 50, 50, null);
        g.drawImage(HeroIcons.get(1), 294, 248, 50, 50, null);
        g.drawImage(HeroIcons.get(2), 348, 248, 50, 50, null);
        g.drawImage(HeroIcons.get(3), 402, 248, 50, 50, null);
        g.drawImage(HeroIcons.get(4), 456, 248, 50, 50, null);
        g.drawImage(HeroIcons.get(5), 510, 248, 50, 50, null);
        g.drawImage(HeroIcons.get(6), 240, 302, 50, 50, null);
        g.drawImage(HeroIcons.get(7), 294, 302, 50, 50, null);
        g.drawImage(HeroIcons.get(8), 348, 302, 50, 50, null);
        g.drawImage(HeroIcons.get(9), 402, 302, 50, 50, null);
        g.drawImage(HeroIcons.get(10), 456, 302, 50, 50, null);
        g.drawImage(HeroIcons.get(11), 510, 302, 50, 50, null);

        g.setStroke(new BasicStroke(2));
        g.setColor(Color.RED);
        if(isRectVisible1){
            g.drawRect(x1,y1,50,50);
        }
        g.setColor(Color.yellow);
        if(!isRectVisible2){
            g.drawRect(x2,y2,50,50);
        }

        g.drawImage(HeroInfo.get((x1-240)/54), 220, 14, 360, 220, null);
        g.drawImage(HeroInfo.get((x2-240)/54), 220, 366, 360, 220, null);


    }
}
