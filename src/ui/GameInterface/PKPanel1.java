package ui.GameInterface;

import model.AIPlayer;
import model.Hero;
import tools.Load;
import ui.GameFrame;

import javax.swing.*;
import java.awt.image.BufferedImage;

public class PKPanel1 extends JPanel {
    public GameFrame frame;
    public BufferedImage bg;
    public BufferedImage player1Icon;
    public BufferedImage player2Icon;
    //    KLKHero player1;
    Hero player1;
    Hero player2;
    AIPlayer aiPlayer;


    public Timer moveForwardTimer1;
    public Timer moveBackTimer1;
    public Timer squatTimer1;

    public PKPanel1(GameFrame frame,int NO1,int NO2,Boolean AI) {
        setFocusable(true);
        this.frame = frame;
        // 加载背景图片
        bg = Load.loadImage("../img/PK背景图.png");
        System.out.println("NO1 "+NO1+" NO2 "+NO2);

//        playerChooser(NO1,NO2);
        if(AI){
            aiPlayer = new AIPlayer(player2);
        }

        player1.playerType=0;
        player2.playerType=1;

        player1Icon = player1.icon;
        player2Icon = player2.icon;
//        enterAction();
//        standAction1();
//        createKey();
//        new PaintThread().start();
    }

}
