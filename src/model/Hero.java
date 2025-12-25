package model;

import tools.C;
import tools.Load;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Hero {
    //角色类型，左边还是右边 0为朝右 1为操朝左 左边正常，右边翻转
    public int type;
    //玩家类型，左右玩家 0为左边 1为右边
    public int playerType;
//    角色位置
    public int x;
    public int y;
    //图片宽高
    public int w;
    public int h;
    //角色图片
    public BufferedImage image;
    public BufferedImage icon;
    public BufferedImage tempImage;//站立图片
    public BufferedImage leftImage;
    public BufferedImage rightImage;
    public BufferedImage beAttackImage;
    public BufferedImage defenceImage;


    //站立动画
    public List<BufferedImage>standImages=new ArrayList<>();
    //入场动画
    public List<BufferedImage>enterImages=new ArrayList<>();
    //下蹲动画
    public List<BufferedImage>squatImages=new ArrayList<>();
    //------------------------------
    public List<BufferedImage>standImages1=new ArrayList<>();
    public List<BufferedImage>enterImages1=new ArrayList<>();
    public List<BufferedImage>squatImages1=new ArrayList<>();

    public List<BufferedImage>standImages2=new ArrayList<>();
    public List<BufferedImage>enterImages2=new ArrayList<>();
    public List<BufferedImage>squatImages2=new ArrayList<>();
    //------------------------------


    //移动动画
    //前进动画
    public List<BufferedImage>walkForwardImages=new ArrayList<>();
    //后退动画
    public List<BufferedImage>walkBackImages=new ArrayList<>();
    //奔跑动画
    public List<BufferedImage>runImages=new ArrayList<>();
    //疾进动画
    public List<BufferedImage>walkForwardFastImages=new ArrayList<>();
    //疾退动画
    public List<BufferedImage>walkBackFastImages=new ArrayList<>();

    //------------------------------
    public List<BufferedImage>walkForwardImages1=new ArrayList<>();
    public List<BufferedImage>walkBackImages1=new ArrayList<>();
    public List<BufferedImage>runImages1=new ArrayList<>();
    public List<BufferedImage>walkForwardFastImages1=new ArrayList<>();
    public List<BufferedImage>walkBackFastImages1=new ArrayList<>();

    public List<BufferedImage>walkForwardImages2=new ArrayList<>();
    public List<BufferedImage>walkBackImages2=new ArrayList<>();
    public List<BufferedImage>runImages2=new ArrayList<>();
    public List<BufferedImage>walkForwardFastImages2=new ArrayList<>();
    public List<BufferedImage>walkBackFastImages2=new ArrayList<>();
    //------------------------------

    //跳跃动画
    //直跳动画
    public List<BufferedImage>simpleJumpImages=new ArrayList<>();
    //斜跳动画
    public List<BufferedImage>jumpAndMoveImages=new ArrayList<>();

    //------------------------------
    public List<BufferedImage>simpleJumpImages1=new ArrayList<>();
    public List<BufferedImage>jumpAndMoveImages1=new ArrayList<>();

    public List<BufferedImage>simpleJumpImages2=new ArrayList<>();
    public List<BufferedImage>jumpAndMoveImages2=new ArrayList<>();
    //------------------------------


    //攻击类型  0-站攻 1-蹲攻 2-跳攻
    public int attackType=-1;
    //站攻动画
    public int standAttackType=0;
    public int[] standAttackSet;
    public List<BufferedImage>standAttackImages=new ArrayList<>();
    //蹲攻动画
    public int squatAttackType=0;
    public int[] squatAttackSet;
    public List<BufferedImage>squatAttackImages=new ArrayList<>();
    //跳攻动画
    public int jumpAttackType=0;
    public int[] jumpAttackSet;
    public List<BufferedImage>jumpAttackImages=new ArrayList<>();

    //----------------------------
    public List<BufferedImage>standAttackImages1=new ArrayList<>();
    public List<BufferedImage>squatAttackImages1=new ArrayList<>();
    public List<BufferedImage>jumpAttackImages1=new ArrayList<>();

    public List<BufferedImage>standAttackImages2=new ArrayList<>();
    public List<BufferedImage>squatAttackImages2=new ArrayList<>();
    public List<BufferedImage>jumpAttackImages2=new ArrayList<>();
    //----------------------------

    //防御动画
    //站防动画
    public List<BufferedImage>standDefenceImages=new ArrayList<>();
    //蹲防动画
    public List<BufferedImage>squatDefenceImages=new ArrayList<>();
    //跳防动画，空防？TODO:确定具体防御类型
    public List<BufferedImage>jumpDefenceImages=new ArrayList<>();

    //---------------------------
    public List<BufferedImage>standDefenceImages1=new ArrayList<>();
    public List<BufferedImage>squatDefenceImages1=new ArrayList<>();
    public List<BufferedImage>jumpDefenceImages1=new ArrayList<>();

    public List<BufferedImage>standDefenceImages2=new ArrayList<>();
    public List<BufferedImage>squatDefenceImages2=new ArrayList<>();
    public List<BufferedImage>jumpDefenceImages2=new ArrayList<>();
    //---------------------------

    //受击动画
    public List<BufferedImage>beAttackImages=new ArrayList<>();
    //起身动画
    public List<BufferedImage>riseImages=new ArrayList<>();

    //---------------------------
    public List<BufferedImage>beAttackImages1=new ArrayList<>();
    public List<BufferedImage>riseImages1=new ArrayList<>();

    public List<BufferedImage>beAttackImages2=new ArrayList<>();
    public List<BufferedImage>riseImages2=new ArrayList<>();
    //---------------------------

    //技能动画
    //技能1类型 类型1为近身体攻击，类型2为远程攻击
    public int skill1Type=-1;
    public int skill1atk;
    public double skill1mp;

    //技能1动画
    public List<BufferedImage>skill1Images=new ArrayList<>();
    //技能2类型
    public int skill2Type=-1;
    public int skill2atk;
    public double skill2mp;
    //技能2动画
    public List<BufferedImage>skill2Images=new ArrayList<>();

    //---------------------------
    public List<BufferedImage>skill1Images1=new ArrayList<>();
    public List<BufferedImage>skill2Images1=new ArrayList<>();

    public List<BufferedImage>skill1Images2=new ArrayList<>();
    public List<BufferedImage>skill2Images2=new ArrayList<>();
    //---------------------------


    //死亡击飞动画
    public List<BufferedImage>dieImages=new ArrayList<>();
    //---------------------------
    public List<BufferedImage>dieImages1=new ArrayList<>();
    public List<BufferedImage>dieImages2=new ArrayList<>();
    //---------------------------



    //角色血量
    public double  hp;
    public double maxHp;
    //角色蓝量
    public double mp;
    public double maxMp;
    //角色怒气
    public int bp;
    //角色攻击力
    public int atk;
    //角色移动速度
    public double speed;
    //角色方向判定 向前移动，向后移动
    public boolean isForward=false;
    public boolean isBack=false;
    public boolean isUp=false;
    //角色状态判定
    public boolean isSquat=false;
    public boolean isDefence=false;
    //角色状态判定 0-正常 1-入场 2-移动 3-跳跃 4-下蹲 5-攻击 6-防御 7-受击 8-死亡
    public int status=0;
    //角色当前是否可被攻击
    public boolean canNotBeAttacked=false;
    //角色跳跃高度
    public double jumpHeight=0;
    public double lastJumpHeight=0;
    //跳跃时间
    public double jumpTime=-1;
    //角色当前状态是否可被打断
    public boolean judge=true;
    //角色斜跳素材中间值
    public int jumpMid;
    //当前能否攻击
    public boolean canNOTAttack=false;



    //出场动画
    int enterCount=-1;
    public boolean enterAction(){
        enterCount++;
        if(enterCount<enterImages.size()){
//            System.out.println("出场图片");
            image=enterImages.get(enterCount);
            return true;
        }
        else return false;
    }

    //站立动画
    int standCount=-1;
    public void standAction(){
        standCount++;
//        System.out.println("站立图片");
        image=standImages.get(standCount%(standImages.size()));
    }

    //下蹲动画
    //TODO:调节具体变化
    int squatCount=-1;
    public void squatAction(){
        squatCount++;
        System.out.println("下蹲图片");
        image=squatImages.get(squatCount%(squatImages.size()));
    }

    //前进动画
    public int walkForwardCount=0;
    public void walkForwardAction(){
        walkForwardCount++;
//        System.out.println(System.currentTimeMillis());
//        System.out.println("前进图片");
        image=walkForwardImages.get(walkForwardCount%(walkForwardImages.size()));
        if(type==0){
            x+=12 ;
            if(x+image.getWidth()*2>800)x=800-image.getWidth()*2;
        }
        else {
            x-=12;
            if(x-image.getWidth()*2<0)x=image.getWidth()*2;
        }
    }

    //后退动画
    public int walkBackCount=0;
    public void walkBackAction(){
        walkBackCount++;
        System.out.println("后退图片");
//        System.out.println(System.currentTimeMillis());

        image=walkBackImages.get(walkBackCount%(walkBackImages.size()));
        if(type==0){
            x-=10;
            if(x<0)x=0;
        }
        else {
            x+=10;
            if(x>800)x=800;
        }
    }

    //跳跃动画
    //TODO:调节具体变化
    public int simpleJumpCount=-1;

    public boolean simpleJumpAction(){
        simpleJumpCount++;
        jumpTime++;
        jumpHeight=speed*jumpTime-(C.G*(jumpTime*jumpTime)/2);
        y-= (int) (jumpHeight-lastJumpHeight);
        if(y>550)y=550;
        lastJumpHeight=jumpHeight;
        System.out.println("直跳跳跃图片 ");
        if(simpleJumpCount<simpleJumpImages.size()){
            image=simpleJumpImages.get(simpleJumpCount);
            return true;
        }
        else return false;
    }

    //奔跑动画
    public int runCount=0;
    public void runAction(){
        runCount++;
        System.out.println("奔跑图片");
//        System.out.println(System.currentTimeMillis());
        image=runImages.get(runCount%(runImages.size()));
        if(type==0){
            x+=40 ;
            if(x+image.getWidth()*2>800)x=800-image.getWidth()*2;
        }
        else {
            x-=40;
            if(x-image.getWidth()*2<0)x=image.getWidth()*2;
        }
    }

    //疾进动画
    //TODO:调节具体变化
    public int walkForwardFastCount=-1;
    public boolean walkForwardFastAction(){
        walkForwardFastCount++;
        System.out.println("疾进图片 ");
//        System.out.println(System.currentTimeMillis());
        if(walkForwardFastCount<walkForwardFastImages.size()){
            image=walkForwardFastImages.get(walkForwardFastCount);
            if(walkForwardFastCount<walkForwardFastImages.size()/2){
                y-=15;
                if(type==0){
                    x+=15 ;
                    if(x+image.getWidth()*2>800)x=800-image.getWidth()*2;
                }
                else {
                    x-=15;
                    if(x-image.getWidth()*2<0)x=image.getWidth()*2;
                }
            }else{
                if(y<550)y+=15;
                if(type==0){
                    x+=25 ;
                    if(x+image.getWidth()*2>800)x=800-image.getWidth()*2;
                }
                else {
                    x-=25;
                    if(x-image.getWidth()*2<0)x=image.getWidth()*2;
                }
            }
            return true;
        }
        else return false;
    }

    //疾退动画
    //TODO:调节具体变化
    public int walkBackFastCount=-1;
    public boolean walkBackFastAction(){
        walkBackFastCount++;
        System.out.println("疾退图片 ");
//        System.out.println(System.currentTimeMillis());
        if(walkBackFastCount<walkBackFastImages.size()){
            image=walkBackFastImages.get(walkBackFastCount);
            System.out.println("后退图片 ");
            if(walkBackFastCount<walkBackFastImages.size()/2){
                y-=15;
                if(type==0){
                    x-=15;
                    if(x<0)x=0;
                }
                else {
                    x+=15;
                    if(x>800)x=800;
                }
            }else{
                if(y<550)y+=15;
                if(type==0){
                    x-=20;
                    if(x<0)x=0;
                }
                else {
                    x+=20;
                    if(x>800)x=800;
                }
            }

            return true;
        }
        else return false;
    }



    //斜跳动画
    //向前斜跳
    public int jumpForwardCount=-1;
    public boolean jumpForwardAction(){
        System.out.println("向前斜跳图片 ");
        jumpForwardCount++;
        jumpTime++;
        if(jumpTime<=jumpMid/2){
            jumpHeight+=30;
        }else{
            jumpHeight-=30;
            if(jumpHeight<0)jumpHeight=0;
        }
        y-= (int) (jumpHeight-lastJumpHeight);
        if(y>550)y=550;
        lastJumpHeight=jumpHeight;
        if(playerType==0)x+=12;
        else x-=12;
        if(jumpForwardCount<=jumpMid){
            image=jumpAndMoveImages.get(jumpForwardCount);
            return true;
        }
        else return false;
    }

    //向后斜跳,这个count的赋值其实是在具体子类中，这里赋值没有用，但为了便于阅读，依旧保留
    public int jumpBackCount=jumpMid;
    public boolean jumpBackAction(){
        System.out.println("向后斜跳图片 ");
        jumpBackCount++;
        jumpTime++;
        if(jumpTime<=(jumpAndMoveImages.size()-jumpMid)/2-1) jumpHeight += 30;
        else{
            jumpHeight-=30;
            if(jumpHeight<0)jumpHeight=0;
        }
        y-= (int) (jumpHeight-lastJumpHeight);
        if(y>550)y=550;
        lastJumpHeight=jumpHeight;
        if(playerType==0)x-=14;
        else x+=14;
        if(jumpBackCount<jumpAndMoveImages.size()){
            image=jumpAndMoveImages.get(jumpBackCount);
            return true;
        }
        else return false;
    }

    //站攻动画
    public int standAttackCount=-1;
    public boolean standAttackAction(){
        standAttackCount++;
        if(standAttackCount<=standAttackSet[standAttackType]){
//            System.out.println("站攻图片 "+standAttackCount+" "+standAttackType+" "+standAttackSet[standAttackType]);
//            System.out.println(standAttackImages.size());
            image=standAttackImages.get(standAttackCount);
            return true;
        }
        else return false;
    }

    //跳攻动画 TODO:完善
    public int jumpAttackCount=-1;
    public boolean jumpAttackAction(){
        jumpAttackCount++;
        if(jumpAttackCount<jumpAttackImages.size()){
            image=jumpAttackImages.get(jumpAttackCount);
            return true;
        }
        else return false;
    }

    //蹲攻动画
    public int squatAttackCount=-1;
    public boolean squatAttackAction(){
        squatAttackCount++;
        if(squatAttackCount<=squatAttackSet[squatAttackType]){
            image=squatAttackImages.get(squatAttackCount);
            return true;
        }
        else return false;
    }

    //站防动画
    public int standDefenceCount=-1;
    public boolean standDefenceAction(){
        if(standDefenceCount==6&&isDefence){}
        else {
            standDefenceCount++;
            System.out.println("是否防御"+isDefence);
        }
        if(standDefenceCount<standDefenceImages.size()){
            image=standDefenceImages.get(standDefenceCount);
            return true;
        }
        else return false;
    }

    //蹲防动画
    public int squatDefenceCount=-1;
    public boolean squatDefenceAction(){
        if(squatDefenceCount==6&&isDefence){}
        else {
            squatDefenceCount++;
            System.out.println(squatDefenceCount);
        }
        if(squatDefenceCount<squatDefenceImages.size()){
            image=squatDefenceImages.get(squatDefenceCount);
            return true;
        }
        else return false;
    }

    //击倒和起身动画
    public int beAttackCount=-1;
    public int riseCount=-1;
    public boolean beAttackAction(){
        beAttackCount++;
        if(beAttackCount<beAttackImages.size()){
            image=beAttackImages.get(beAttackCount);
            return true;
        }
        else if(!riseImages.isEmpty()&&hp!=0){
            riseCount++;
            if(riseCount<riseImages.size()){
                image=riseImages.get(riseCount);
                return true;
            }else return false;
        }else return false;
    }

    //技能1动画
    public int skill1Count=-1;
    public boolean skill1Action(){
        skill1Count++;
        if(skill1Count<skill1Images.size()){
            image=skill1Images.get(skill1Count);
            return true;
        }else{
            return false;
        }
    }

    //技能2动画
    public int skill2Count=-1;
    public boolean skill2Action(){
        skill2Count++;
        if(skill2Count<skill2Images.size()){
            image=skill2Images.get(skill2Count);
            return true;
        }else{
            return false;
        }
    }

    public int dieCount=-1;
    public boolean dieAction(){
        dieCount++;
        if(dieCount<dieImages.size()){
            image=dieImages.get(dieCount);
            return true;
        }else{
            return false;
        }
    }

}
