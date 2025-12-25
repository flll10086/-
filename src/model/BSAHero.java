package model;

import tools.Load;

public class BSAHero extends Hero{

    public BSAHero(int type) {

        this.type=type;
        y=550;
        maxHp=500;
        maxMp=100;
        hp=maxHp;
        mp=maxMp;
        speed=70;
        jumpMid=16;
        jumpBackCount=jumpMid;
        icon=Load.loadImage("../img/八神庵头像.png");

        if(type==0)x=50;
        else x=750;

        enterImages1= Load.changeGifToImg("src/img/八神庵/开场　.gif");
        standImages1= Load.changeGifToImg("src/img/八神庵/站立.gif");
        walkForwardImages1= Load.changeGifToImg("src/img/八神庵/前进.gif");
        walkBackImages1= Load.changeGifToImg("src/img/八神庵/后退.gif");
        squatImages1= Load.changeGifToImg("src/img/八神庵/下蹲.gif");
        runImages1= Load.changeGifToImg("src/img/八神庵/奔跑　.gif");
        walkForwardFastImages1= Load.changeGifToImg("src/img/八神庵/疾进.gif");
        walkBackFastImages1= Load.changeGifToImg("src/img/八神庵/疾退　.gif");
        simpleJumpImages1= Load.changeGifToImg("src/img/八神庵/直跳　.gif");
        jumpAndMoveImages1= Load.changeGifToImg("src/img/八神庵/斜跳.gif");
        //每一阶段攻击帧切换（从0开始）14 27 42 58
        jumpAttackImages1= Load.changeGifToImg("src/img/八神庵/跳攻.gif");
        jumpAttackSet=new int[]{14,27,42,58};
        //每一阶段攻击帧切换（从0开始）4,10,17,26
        standAttackImages1= Load.changeGifToImg("src/img/八神庵/近攻　.gif");
        standAttackSet=new int[]{4,10,17,26};
        //每一阶段攻击帧切换（从0开始）6，14，24，36
        squatAttackImages1= Load.changeGifToImg("src/img/八神庵/蹲攻.gif");
        squatAttackSet=new int[]{6,14,24,36};
        //防御
        standDefenceImages1= Load.changeGifToImg("src/img/八神庵/站防.gif");
        squatDefenceImages1= Load.changeGifToImg("src/img/八神庵/蹲防.gif");
        jumpDefenceImages1= Load.changeGifToImg("src/img/八神庵/空防.gif");
        beAttackImages1= Load.changeGifToImg("src/img/八神庵/击倒.gif");
        riseImages1= Load.changeGifToImg("src/img/八神庵/起身.gif");
        skill1Images1= Load.changeGifToImg("src/img/八神庵/百式·鬼烧.gif");
        skill2Images1= Load.changeGifToImg("src/img/八神庵/MAX 里百八式·八酒杯.gif");
        dieImages1= Load.changeGifToImg("src/img/八神庵/击倒.gif");


        enterImages2= Load.changeGifToImgConverter("src/img/八神庵/开场　.gif");
        standImages2= Load.changeGifToImgConverter("src/img/八神庵/站立.gif");
        walkForwardImages2= Load.changeGifToImgConverter("src/img/八神庵/前进.gif");
        walkBackImages2= Load.changeGifToImgConverter("src/img/八神庵/后退.gif");
        squatImages2= Load.changeGifToImgConverter("src/img/八神庵/下蹲.gif");
        runImages2= Load.changeGifToImgConverter("src/img/八神庵/奔跑　.gif");
        walkForwardFastImages2= Load.changeGifToImgConverter("src/img/八神庵/疾进.gif");
        walkBackFastImages2= Load.changeGifToImgConverter("src/img/八神庵/疾退　.gif");
        simpleJumpImages2= Load.changeGifToImgConverter("src/img/八神庵/直跳　.gif");
        jumpAndMoveImages2= Load.changeGifToImgConverter("src/img/八神庵/斜跳.gif");
        //每一阶段攻击帧切换（从0开始）14 27 42 58
        jumpAttackImages2= Load.changeGifToImgConverter("src/img/八神庵/跳攻.gif");
        //每一阶段攻击帧切换（从0开始）4,10,17,26
        standAttackImages2= Load.changeGifToImgConverter("src/img/八神庵/近攻　.gif");
        //每一阶段攻击帧切换（从0开始）6，14，24，36
        squatAttackImages2= Load.changeGifToImgConverter("src/img/八神庵/蹲攻.gif");
        //防御
        standDefenceImages2= Load.changeGifToImgConverter("src/img/八神庵/站防.gif");
        squatDefenceImages2= Load.changeGifToImgConverter("src/img/八神庵/蹲防.gif");
        jumpDefenceImages2= Load.changeGifToImgConverter("src/img/八神庵/空防.gif");
        beAttackImages2= Load.changeGifToImgConverter("src/img/八神庵/击倒.gif");
        riseImages2= Load.changeGifToImgConverter("src/img/八神庵/起身.gif");
        skill1Images2= Load.changeGifToImgConverter("src/img/八神庵/百式·鬼烧.gif");
        skill2Images2= Load.changeGifToImgConverter("src/img/八神庵/MAX 里百八式·八酒杯.gif");
        dieImages2= Load.changeGifToImgConverter("src/img/八神庵/击倒.gif");

        if(type==0){
            enterImages=enterImages1;
            standImages=standImages1;
            walkForwardImages=walkForwardImages1;
            walkBackImages=walkBackImages1;
            squatImages=squatImages1;
            runImages=runImages1;
            walkForwardFastImages=walkForwardFastImages1;
            walkBackFastImages=walkBackFastImages1;
            simpleJumpImages=simpleJumpImages1;
            jumpAndMoveImages=jumpAndMoveImages1;
            jumpAttackImages=jumpAttackImages1;
            standAttackImages=standAttackImages1;
            squatAttackImages=squatAttackImages1;
            standDefenceImages=standDefenceImages1;
            squatDefenceImages=squatDefenceImages1;
            jumpDefenceImages=jumpDefenceImages1;
            beAttackImages=beAttackImages1;
            skill1Images=skill1Images1;
            skill2Images=skill2Images1;
            dieImages=dieImages1;
        }else{
            enterImages=enterImages2;
            standImages=standImages2;
            walkForwardImages=walkForwardImages2;
            walkBackImages=walkBackImages2;
            squatImages=squatImages2;
            runImages=runImages2;
            walkForwardFastImages=walkForwardFastImages2;
            walkBackFastImages=walkBackFastImages2;
            simpleJumpImages=simpleJumpImages2;
            jumpAndMoveImages=jumpAndMoveImages2;
            jumpAttackImages=jumpAttackImages2;
            standAttackImages=standAttackImages2;
            squatAttackImages=squatAttackImages2;
            standDefenceImages=standDefenceImages2;
            squatDefenceImages=squatDefenceImages2;
            jumpDefenceImages=jumpDefenceImages2;
            beAttackImages=beAttackImages2;
            skill1Images=skill1Images2;
            skill2Images=skill2Images2;
            dieImages=dieImages2;
        }

        image=enterImages.get(0);
        beAttackImage=beAttackImages.get(0);
        defenceImage=standDefenceImages.get(6);

        skill1Type=1;
        skill2Type=2;
        atk=10;
        skill1atk=14;
        skill2atk=20;
        skill1mp=10;
        skill2mp=50;

        w=image.getWidth()*2;
        h=image.getHeight()*2;
    }

    public boolean beAttackAction(){
        beAttackCount++;
        if(beAttackCount<beAttackImages.size()){
            System.out.println("我看看"+beAttackCount);
            image=beAttackImages.get(beAttackCount);
            if(beAttackCount<=8)y-=20;
            else{
                y+=10;
                if(y>550)y=550;
            }
            if(type==0)x-=10;
            else x+=10;
            return true;
        }
        else if(!riseImages.isEmpty()){
            riseCount++;
            System.out.println("我瞅瞅"+riseCount);
            if(riseCount<riseImages.size()){
                image=riseImages.get(riseCount);
                return true;
            }else return false;
        }else return false;
    }


    public boolean dieAction(){
        dieCount++;
        if(dieCount<dieImages.size()){
            image=dieImages.get(dieCount);
            if(dieCount<=8)y-=20;
            else{
                y+=10;
                if(y>550)y=550;
            }
            if(type==0)x-=10;
            else x+=10;
            return true;
        }else return false;
    }
//    public boolean skill2Action(){
//
//    }

//    public Fire makeFire(){
//        Fire fire=new Fire("src/img/八神庵/火球.gif",x,y,50,50,dir);
//        return fire;
//    }
}
