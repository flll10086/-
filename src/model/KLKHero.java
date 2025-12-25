package model;

import tools.Load;

public class KLKHero extends Hero{

    public KLKHero(int type)
    {
        this.type=type;
        y=550;
        maxHp=500;
        hp=maxHp;
        maxMp=100;
        mp=maxMp;
        speed=70;
        jumpMid=14;
        jumpBackCount=jumpMid;
        icon= Load.loadImage("../img/克拉克头像.png");

        if(type==1){
            x=800-50-w;
        }else x=50;

        enterImages1= Load.changeGifToImg("src/img/克拉克/开场.gif");
        standImages1= Load.changeGifToImg("src/img/克拉克/站立.gif");
        walkForwardImages1= Load.changeGifToImg("src/img/克拉克/前进.gif");
        walkBackImages1= Load.changeGifToImg("src/img/克拉克/后退.gif");
        squatImages1.add(Load.loadImage("../img/克拉克/克拉克下蹲.png"));
        runImages1= Load.changeGifToImg("src/img/克拉克/奔跑.gif");
        walkForwardFastImages1= Load.changeGifToImg("src/img/克拉克/疾进.gif");
        walkBackFastImages1= Load.changeGifToImg("src/img/克拉克/疾退.gif");
        simpleJumpImages1= Load.changeGifToImg("src/img/克拉克/直跳.gif");
        jumpAndMoveImages1= Load.changeGifToImg("src/img/克拉克/斜跳.gif");
        //每一阶段攻击帧切换（从0开始）13 27 41 54
        jumpAttackImages1= Load.changeGifToImg("src/img/克拉克/直跳攻.gif");
        jumpAttackSet=new int[]{14,27,42,58};
        //每一阶段攻击帧切换（从0开始）3,7,16,26
        standAttackImages1= Load.changeGifToImg("src/img/克拉克/站攻.gif");
        standAttackSet=new int[]{3,7,16,26};
        //每一阶段攻击帧切换（从0开始）3，7，12，19
        squatAttackImages1= Load.changeGifToImg("src/img/克拉克/蹲攻.gif");
        squatAttackSet=new int[]{3,7,12,19};
        //防御
        standDefenceImages1= Load.changeGifToImg("src/img/克拉克/站防.gif");
        squatDefenceImages1= Load.changeGifToImg("src/img/克拉克/蹲防.gif");
        jumpDefenceImages1= Load.changeGifToImg("src/img/克拉克/空防.gif");
        beAttackImages1= Load.changeGifToImg("src/img/克拉克/击倒.gif");

        skill1Images1= Load.changeGifToImg("src/img/克拉克/机炮拳.gif");
        skill2Images1= Load.changeGifToImg("src/img/克拉克/凝固汽油弹.gif");
        dieImages1= Load.changeGifToImg("src/img/克拉克/克拉克死亡.gif");


        enterImages2= Load.changeGifToImgConverter ("src/img/克拉克/开场.gif");
        standImages2= Load.changeGifToImgConverter("src/img/克拉克/站立.gif");
        walkForwardImages2= Load.changeGifToImgConverter("src/img/克拉克/前进.gif");
        walkBackImages2= Load.changeGifToImgConverter("src/img/克拉克/后退.gif");
        squatImages2= Load.changeGifToImgConverter("src/img/克拉克/下蹲.gif");
        runImages2= Load.changeGifToImgConverter("src/img/克拉克/奔跑.gif");
        walkForwardFastImages2= Load.changeGifToImgConverter("src/img/克拉克/疾进.gif");
        walkBackFastImages2= Load.changeGifToImgConverter("src/img/克拉克/疾退.gif");
        simpleJumpImages2= Load.changeGifToImgConverter("src/img/克拉克/直跳.gif");
        jumpAndMoveImages2= Load.changeGifToImgConverter("src/img/克拉克/斜跳.gif");
        //每一阶段攻击帧切换（从0开始）13 27 41 54
        jumpAttackImages2= Load.changeGifToImgConverter("src/img/克拉克/直跳攻.gif");
//        jumpAttackSet1=new int[]{14,27,42,58};
        //每一阶段攻击帧切换（从0开始）3,7,16,26
        standAttackImages2= Load.changeGifToImgConverter("src/img/克拉克/站攻.gif");
//        standAttackSet1=new int[]{3,7,16,26};
        //每一阶段攻击帧切换（从0开始）3，7，12，19
        squatAttackImages2= Load.changeGifToImgConverter("src/img/克拉克/蹲攻.gif");
//        squatAttackSet=new int[]{3,7,12,19};
        //防御
        standDefenceImages2= Load.changeGifToImgConverter("src/img/克拉克/站防.gif");
        squatDefenceImages2= Load.changeGifToImgConverter("src/img/克拉克/蹲防.gif");
        jumpDefenceImages2= Load.changeGifToImgConverter("src/img/克拉克/空防.gif");
        beAttackImages2= Load.changeGifToImgConverter("src/img/克拉克/击倒.gif");
        skill1Images2= Load.changeGifToImgConverter("src/img/克拉克/机炮拳.gif");
        skill2Images2= Load.changeGifToImgConverter("src/img/克拉克/凝固汽油弹.gif");
        dieImages2= Load.changeGifToImgConverter("src/img/克拉克/克拉克死亡.gif");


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
        }
        else{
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



        atk=15;
        skill1atk=15;
        skill2atk=20;
        skill1mp=10;
        skill2mp=20;

        beAttackImage=beAttackImages.get(0);
        image=enterImages.get(0);
        defenceImage=standDefenceImages.get(6);

        w=image.getWidth();
        h=image.getHeight();


    }

    public boolean skill2Action()
    {
        skill2Count++;
        if(skill2Count<skill2Images.size()/2){
            if(type==0){
                x+=10;
            }else x-=10;
            if(skill2Count<skill2Images.size()/4){
                y-=20;
            }else{
                y+=20;
                if(y>550)y=550;
            }
            image=skill2Images.get(skill2Count);
            return true;
        }else if(skill2Count<skill2Images.size()){
            if(type==0)x-=10;
            if(type==1)x+=10;
            image=skill2Images.get(skill2Count);
            return true;
        }
        return false;
    }
    public boolean beAttackAction(){
        beAttackCount++;
        if(beAttackCount<beAttackImages.size()){
            System.out.println("我看看"+beAttackCount);
            image=beAttackImages.get(beAttackCount);
            if(beAttackCount<=5)y-=20;
            else{
                y+=10;
                if(y>550)y=550;
            }
            if(type==0)x-=10;
            else x+=10;
            return true;
        } else return false;
    }
    public boolean dieAction(){
        dieCount++;
        if(dieCount<20){
            image=beAttackImages.get(dieCount);
            if(dieCount<=5)y-=20;
            else{
                y+=10;
                if(y>550)y=550;
            }
            if(type==0)x-=10;
            else x+=10;
            return true;
        }else{
            return false;
        }
    }
}
