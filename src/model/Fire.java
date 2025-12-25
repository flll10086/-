package model;

import tools.Load;

import java.awt.image.BufferedImage;
import java.io.IOException;

//远程攻击子弹
public class Fire {
    //技能的效果图片
    public BufferedImage img;
    //位置
    public int x;
    public int y;
    //尺寸
    public int w;
    public int h;
    //方向
    public int dir;
    //不同方向的图片
    public BufferedImage leftImg;
    public BufferedImage rightImg;

    public Fire(){}

    public Fire(String path,int x,int y,int w,int h,int dir){
        this.img= Load.loadImage(path);
        this.x=x;
        this.y=y;
        this.w=w;
        this.h=h;
        this.dir=dir;

    }
}
