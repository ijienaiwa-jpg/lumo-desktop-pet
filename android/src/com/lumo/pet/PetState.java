package com.lumo.pet;
import android.content.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class PetState {
 final SharedPreferences p;
 public static final String[] SKINS={"薄荷星","薰衣草","蜜桃光","深海蓝","樱花雾","银河金"};
 public static final int[] COLORS={0xff63e9cb,0xffb5a0ff,0xffffbe91,0xff64c9ff,0xffff8fb8,0xffffd06b};
 public static final int[] PRICES={0,0,0,65,90,120};
 public static final String[] ACCESSORIES={"无装饰","小王冠","星环"};
 public static final int[] ACCESSORY_PRICES={0,80,110};
 public PetState(Context c){p=c.getSharedPreferences("lumo",0);tick();}
 public int n(String k,int d){return p.getInt(k,d);}
 public int hunger(){return n("hunger",80);} public int mood(){return n("mood",85);} public int energy(){return n("energy",90);}
 public int coins(){return n("coins",45);} public int xp(){return n("xp",0);} public int level(){return 1+xp()/100;}
 public int skin(){return Math.max(0,Math.min(5,n("skin",0)));} public int accessory(){return Math.max(0,Math.min(2,n("acc",0)));}
 public boolean sleep(){return p.getBoolean("sleep",false);} public boolean roam(){return p.getBoolean("roam",false);}
 public int size(){return n("size",138);} public int pets(){return n("pets",0);} public int feeds(){return n("feeds",0);} public int games(){return n("games",0);}
 public boolean claimed(){return p.getBoolean("claim",false);}
 public int best(){return n("best",0);} public int memoryBest(){return n("memoryBest",0);}
 public int clamp(int v){return Math.max(0,Math.min(100,v));}
 String day(){return new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date());}
 public void tick(){long now=System.currentTimeMillis();long old=p.getLong("clock",now);int min=(int)Math.min(24*60,Math.max(0,(now-old)/60000));
 SharedPreferences.Editor e=p.edit();if(!p.getString("day","").equals(day()))e.putString("day",day()).putInt("pets",0).putInt("feeds",0).putInt("games",0).putBoolean("claim",false);
 if(!p.contains("clock"))e.putLong("clock",now);
 if(min>=5){int steps=min/5;e.putInt("hunger",clamp(hunger()-steps)).putInt("mood",clamp(mood()-steps/2)).putInt("energy",clamp(energy()+(sleep()?steps*3:-steps))).putLong("clock",old+steps*300000L);}
 e.apply();}
 public String pet(){tick();long now=System.currentTimeMillis();if(now-p.getLong("lastPet",0)<2500)return "嘿嘿～";p.edit().putLong("lastPet",now).putInt("mood",clamp(mood()+5)).putInt("pets",pets()+1).putInt("xp",xp()+3).putInt("coins",coins()+1).apply();return "亲密度 +5";}
 public String feed(){tick();if(hunger()>=96)return "已经吃饱啦";if(coins()<5)return "星币不足，去玩游戏吧";p.edit().putInt("hunger",clamp(hunger()+25)).putInt("mood",clamp(mood()+4)).putInt("coins",coins()-5).putInt("feeds",feeds()+1).putInt("xp",xp()+8).apply();return "饱腹 +25";}
 public String toggleSleep(){tick();boolean next=!sleep();p.edit().putBoolean("sleep",next).apply();return next?"晚安，做个好梦":"早安，继续探险吧";}
 public void reward(int score,boolean memory){tick();int gain=memory?score*5:score*2;int xpGain=memory?score*8:score*3;SharedPreferences.Editor e=p.edit().putInt("coins",coins()+gain).putInt("xp",xp()+xpGain).putInt("mood",clamp(mood()+12)).putInt("energy",clamp(energy()-8)).putInt("games",games()+1);
 if(memory)e.putInt("memoryBest",Math.max(memoryBest(),score));else e.putInt("best",Math.max(best(),score));e.apply();}
 public boolean unlocked(int i){return PRICES[i]==0||p.getBoolean("skin_"+i,false);}
 public String useSkin(int i){if(!unlocked(i)){if(coins()<PRICES[i])return "星币还不够哦";p.edit().putInt("coins",coins()-PRICES[i]).putBoolean("skin_"+i,true).apply();}p.edit().putInt("skin",i).apply();return "换装成功";}
 public boolean accUnlocked(int i){return i==0||p.getBoolean("accessory_"+i,false);}
 public String useAccessory(int i){if(!accUnlocked(i)){if(coins()<ACCESSORY_PRICES[i])return "星币还不够哦";p.edit().putInt("coins",coins()-ACCESSORY_PRICES[i]).putBoolean("accessory_"+i,true).apply();}p.edit().putInt("acc",i).apply();return "装饰已更换";}
 public boolean dailyReady(){return pets()>=4&&feeds()>=2&&games()>=1&&!claimed();}
 public String claim(){tick();if(!dailyReady())return claimed()?"今天已经领取":"完成三个任务后领取";p.edit().putBoolean("claim",true).putInt("coins",coins()+35).putInt("xp",xp()+25).apply();return "领取成功 · 35 星币 + 25 XP";}
 public void setRoam(boolean value){p.edit().putBoolean("roam",value).apply();}
 public void setSize(int value){p.edit().putInt("size",value).apply();}
}
