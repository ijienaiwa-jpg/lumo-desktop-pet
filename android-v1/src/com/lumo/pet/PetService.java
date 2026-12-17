package com.lumo.pet;
import android.app.*;import android.content.*;import android.graphics.PixelFormat;import android.os.*;import android.provider.Settings;import android.view.*;
public class PetService extends Service {
 static PetView current;static PetService instance;static boolean inApp=false;WindowManager wm;WindowManager.LayoutParams lp;PetState state;Handler h=new Handler(Looper.getMainLooper());long lastTouch,lastTick;int dir=1;
 Runnable roamTask=new Runnable(){public void run(){if(current!=null){long now=SystemClock.uptimeMillis();if(now-lastTick>20000){state.tick();lastTick=now;}if(state.roam()&&!state.sleep()&&!inApp&&SystemClock.uptimeMillis()-lastTouch>4500){int limit=Math.max(0,getResources().getDisplayMetrics().widthPixels-lp.width);lp.x+=dir*2;if(lp.x>=limit){lp.x=limit;dir=-1;}else if(lp.x<=0){lp.x=0;dir=1;}try{wm.updateViewLayout(current,lp);}catch(Exception e){}}}h.postDelayed(this,100);}};
 public IBinder onBind(Intent i){return null;}
 public int onStartCommand(Intent i,int flags,int id){
 if(i!=null&&"STOP".equals(i.getAction())){stopSelf();return START_NOT_STICKY;}
 if(!Settings.canDrawOverlays(this)){stopSelf();return START_NOT_STICKY;}
 instance=this;state=new PetState(this);
 NotificationManager nm=getSystemService(NotificationManager.class);nm.createNotificationChannel(new NotificationChannel("pet","桌宠悬浮",NotificationManager.IMPORTANCE_LOW));
 PendingIntent open=PendingIntent.getActivity(this,1,new Intent(this,MainActivity.class),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
 PendingIntent stop=PendingIntent.getService(this,2,new Intent(this,PetService.class).setAction("STOP"),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
 Notification n=new Notification.Builder(this,"pet").setContentTitle("浮光 · 星球伙伴").setContentText("桌宠正在陪伴你 · 点按打开控制中心").setSmallIcon(R.drawable.lumo).setContentIntent(open).addAction(0,"关闭",stop).setOngoing(true).build();
 if(Build.VERSION.SDK_INT>=34)startForeground(1,n,android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);else startForeground(1,n);
 if(current==null){wm=(WindowManager)getSystemService(WINDOW_SERVICE);int size=px(state.size());
 lp=new WindowManager.LayoutParams(size,size,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,PixelFormat.TRANSLUCENT);lp.gravity=Gravity.TOP|Gravity.LEFT;lp.x=getResources().getDisplayMetrics().widthPixels-size;lp.y=getResources().getDisplayMetrics().heightPixels/2;
 current=new PetView(this);current.compact=true;current.setVisibility(inApp?View.GONE:View.VISIBLE);
 current.setOnTouchListener(new View.OnTouchListener(){float x,y;int ix,iy;long ts;boolean dragged;public boolean onTouch(View v,MotionEvent e){lastTouch=SystemClock.uptimeMillis();switch(e.getActionMasked()){case MotionEvent.ACTION_DOWN:x=e.getRawX();y=e.getRawY();ix=lp.x;iy=lp.y;ts=SystemClock.uptimeMillis();dragged=false;return true;case MotionEvent.ACTION_MOVE:float dx=e.getRawX()-x,dy=e.getRawY()-y;if(Math.abs(dx)+Math.abs(dy)>12)dragged=true;if(dragged){lp.x=Math.max(0,Math.min(getResources().getDisplayMetrics().widthPixels-lp.width,ix+(int)dx));lp.y=Math.max(0,Math.min(getResources().getDisplayMetrics().heightPixels-lp.height,iy+(int)dy));wm.updateViewLayout(current,lp);}return true;case MotionEvent.ACTION_UP:if(!dragged){if(SystemClock.uptimeMillis()-ts>700){try{startActivity(new Intent(PetService.this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));}catch(Exception ex){current.happy("从通知栏打开");}}else{current.happy(state.pet());current.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);}}return true;}return true;}});
 try{wm.addView(current,lp);h.removeCallbacks(roamTask);h.postDelayed(roamTask,100);}catch(RuntimeException e){current=null;stopSelf();return START_NOT_STICKY;}
 }return START_NOT_STICKY;}
 int px(int v){return Math.round(v*getResources().getDisplayMetrics().density);}
 void resize(){if(current!=null){lp.width=lp.height=px(state.size());lp.x=Math.max(0,Math.min(lp.x,getResources().getDisplayMetrics().widthPixels-lp.width));lp.y=Math.max(0,Math.min(lp.y,getResources().getDisplayMetrics().heightPixels-lp.height));wm.updateViewLayout(current,lp);}}
 void setAppVisible(boolean visible){if(current!=null){current.setVisibility(visible?View.GONE:View.VISIBLE);if(!visible)current.invalidate();}}
 public void onDestroy(){h.removeCallbacksAndMessages(null);if(current!=null){try{wm.removeView(current);}catch(Exception ignored){}current=null;}instance=null;stopForeground(true);super.onDestroy();}
}


