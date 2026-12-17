package com.lumo.pet;
import android.content.*;import android.graphics.*;import android.os.*;import android.view.*;import java.util.Random;
interface GameEnd{void finish(int score);}
public class CatchView extends View{
 final Paint p=new Paint(3);final Random rand=new Random();final GameEnd end;float x,y,r;int score,miss;long start=0,spawn,lastHit;boolean done=false;final Handler h=new Handler(Looper.getMainLooper());
 public CatchView(Context c,GameEnd e){super(c);end=e;setContentDescription("星光捕手：点击星星收集星币");setLayerType(View.LAYER_TYPE_SOFTWARE,null);}
 float d(float n){return n*getResources().getDisplayMetrics().density;}
 void next(long now){r=d(28);x=r+rand.nextFloat()*Math.max(1,getWidth()-2*r);float top=d(108);y=top+r+rand.nextFloat()*Math.max(1,getHeight()-top-2*r-d(30));spawn=now;}
 void text(Canvas c,String s,float x,float y,float size,int color,boolean center){p.setShader(null);p.setColor(color);p.setStyle(Paint.Style.FILL);p.setTextSize(d(size));p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));p.setTextAlign(center?Paint.Align.CENTER:Paint.Align.LEFT);c.drawText(s,x,y,p);}
 void star(Canvas c,float x,float y,float radius){Path path=new Path();for(int i=0;i<10;i++){double a=-Math.PI/2+i*Math.PI/5;float rad=i%2==0?radius:radius*.44f;float xx=x+(float)Math.cos(a)*rad,yy=y+(float)Math.sin(a)*rad;if(i==0)path.moveTo(xx,yy);else path.lineTo(xx,yy);}path.close();p.setColor(0xffffe699);p.setShadowLayer(d(13),0,0,0x99ffd47c);c.drawPath(path,p);p.clearShadowLayer();}
 protected void onDraw(Canvas c){super.onDraw(c);long now=SystemClock.uptimeMillis();if(start==0){start=now;next(now);}long elapsed=now-start;float left=Math.max(0,1-elapsed/20000f);
 p.setShader(new LinearGradient(0,0,getWidth(),getHeight(),0xff232d55,0xff10172d,Shader.TileMode.CLAMP));c.drawRoundRect(0,0,getWidth(),getHeight(),d(20),d(20),p);p.setShader(null);
 p.setColor(0x4dffffff);Random dots=new Random(26);for(int i=0;i<45;i++)c.drawCircle(dots.nextFloat()*getWidth(),dots.nextFloat()*getHeight(),d(1+dots.nextFloat()),p);
 text(c,"收集 "+score+" 颗星星",d(17),d(36),20,0xffffffff,false);text(c,Math.max(0,(20000-elapsed+999)/1000)+" 秒",getWidth()-d(43),d(36),16,0xffffce7d,true);
 p.setColor(0xff394569);c.drawRoundRect(d(17),d(53),getWidth()-d(17),d(61),d(5),d(5),p);p.setColor(0xff7cf0d5);c.drawRoundRect(d(17),d(53),d(17)+(getWidth()-d(34))*left,d(61),d(5),d(5),p);
 text(c,"点击亮星 · 每次 +2 星币",getWidth()/2f,d(87),13,0xffa4b4d0,true);
 if(elapsed>=20000){if(!done){done=true;h.post(()->{if(isAttachedToWindow())end.finish(score);});}return;}
 if(now-spawn>1400){next(now);}float pulse=.9f+.1f*(float)Math.sin((now-spawn)/90f);p.setColor(0x2effcf80);c.drawCircle(x,y,r*1.5f,p);star(c,x,y,r*pulse);
 if(now-lastHit<420){text(c,"+1",getWidth()/2f,getHeight()-d(20),23,0xff7cf0d5,true);}
 postInvalidateDelayed(32);}
 public boolean onTouchEvent(MotionEvent e){if(e.getAction()==MotionEvent.ACTION_DOWN&&!done&&start>0){long now=SystemClock.uptimeMillis();if(now-start>=20000)return true;double dx=e.getX()-x,dy=e.getY()-y;if(dx*dx+dy*dy<r*r*2.0){score++;lastHit=now;performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);next(now);invalidate();}else miss++;return true;}return true;}
 protected void onDetachedFromWindow(){h.removeCallbacksAndMessages(null);super.onDetachedFromWindow();}
}
