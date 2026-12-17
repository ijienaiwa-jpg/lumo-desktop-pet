package com.lumo.pet;
import android.content.*;import android.graphics.*;import android.view.*;import android.os.SystemClock;
public class PetView extends View {
 final Paint p=new Paint(3);final PetState state;int skinOverride=-1,accOverride=-1;long happyUntil;String message="";boolean compact=false;boolean animations=true;
 public PetView(Context c){super(c);state=new PetState(c);setLayerType(View.LAYER_TYPE_SOFTWARE,null);}
 public void happy(String m){message=m;happyUntil=SystemClock.uptimeMillis()+2200;invalidate();}
 void fill(int color){p.setShader(null);p.setColor(color);p.setStyle(Paint.Style.FILL);}
 void oval(Canvas c,int color,float x,float y,float w,float h){fill(color);c.drawOval(x,y,x+w,y+h,p);}
 void line(Canvas c,int color,float width,float x,float y,float a,float b){fill(color);p.setStrokeWidth(width);p.setStrokeCap(Paint.Cap.ROUND);c.drawLine(x,y,a,b,p);}
 void stroke(Canvas c,int color,float width,float x,float y,float w,float h){fill(color);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(width);c.drawOval(x,y,x+w,y+h,p);p.setStyle(Paint.Style.FILL);}
 void star(Canvas c,float x,float y,float r,int col){Path a=new Path();for(int i=0;i<8;i++){double ang=-Math.PI/2+i*Math.PI/4;float rr=i%2==0?r:r*.28f;float xx=x+(float)Math.cos(ang)*rr,yy=y+(float)Math.sin(ang)*rr;if(i==0)a.moveTo(xx,yy);else a.lineTo(xx,yy);}a.close();fill(col);c.drawPath(a,p);}
 int mix(int a,int b,float f){return Color.rgb((int)(Color.red(a)*(1-f)+Color.red(b)*f),(int)(Color.green(a)*(1-f)+Color.green(b)*f),(int)(Color.blue(a)*(1-f)+Color.blue(b)*f));}
 void gradientOval(Canvas c,float l,float t,float r,float b,int a,int z){p.setStyle(Paint.Style.FILL);p.setColor(0xffffffff);p.setShader(new LinearGradient(l,t,r,b,a,z,Shader.TileMode.CLAMP));c.drawOval(l,t,r,b,p);p.setShader(null);}
 protected void onDraw(Canvas c){super.onDraw(c);float k=Math.min(getWidth(),getHeight())/180f;c.save();c.translate((getWidth()-180*k)/2,(getHeight()-180*k)/2);c.scale(k,k);
 float t=SystemClock.uptimeMillis()/1000f;boolean sleep=state.sleep();boolean happy=SystemClock.uptimeMillis()<happyUntil;boolean blink=sleep||t%4.8f>4.6f;int col=PetState.COLORS[skinOverride>=0?skinOverride:state.skin()];int acc=accOverride>=0?accOverride:state.accessory();
 oval(c,0x260f2035,44,155,92,8);float bob=animations&&!sleep?(float)Math.sin(t*2.6)*3.5f:0;if(happy)bob+=(float)Math.sin(t*11)*3;c.translate(0,bob);
 if(acc==2){stroke(c,0xa2f5d98a,2,12,48,156,97);star(c,25,88,5,0xffffd77a);star(c,155,88,5,0xffffd77a);}
 // delicate aura, antenna
 stroke(c,(col&0xffffff)|0x23000000,1.2f,19,30,142,128);
 line(c,mix(col,Color.WHITE,.4f),4,90,61,108,29);oval(c,(col&0xffffff)|0x34000000,100,17,25,25);oval(c,0xfffaffff,107,24,11,11);
 // gradient ears
 for(int i=0;i<2;i++){c.save();if(i==1){c.translate(180,0);c.scale(-1,1);}
 Path e=new Path();e.moveTo(49,80);e.cubicTo(20,22,45,21,67,55);e.cubicTo(80,75,63,87,49,80);e.close();p.setColor(0xffffffff);p.setShader(new LinearGradient(34,30,67,85,mix(col,Color.WHITE,.45f),col,Shader.TileMode.CLAMP));c.drawPath(e,p);p.setShader(null);oval(c,0xaaffffff,43,45,13,28);c.restore();}
 oval(c,(col&0xffffff)|0x22000000,19,64,142,87);
 gradientOval(c,34,51,146,150,mix(col,Color.WHITE,.82f),mix(col,0xff283055,.24f));
 stroke(c,0xaaffffff,1.6f,34,51,112,99);oval(c,0x98ffffff,49,61,35,10);oval(c,0x44ffffff,51,74,13,5);
 // legs
 gradientOval(c,58,138,80,151,col,mix(col,0xff283055,.4f));gradientOval(c,100,138,122,151,col,mix(col,0xff283055,.4f));
 int ink=0xff202c42;
 if(blink||happy){line(c,ink,3,63,94,76,94);line(c,ink,3,104,94,117,94);}
 else{oval(c,ink,63,82,14,22);oval(c,ink,103,82,14,22);oval(c,-1,66,84,4,7);oval(c,-1,106,84,4,7);oval(c,0x88ffffff,70,96,3,3);oval(c,0x88ffffff,110,96,3,3);}
 oval(c,happy?0xfff2a0b8:0x99fff0f0,48,104,14,7);oval(c,happy?0xfff2a0b8:0x99fff0f0,118,104,14,7);
 fill(ink);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2.5f);p.setStrokeCap(Paint.Cap.ROUND);c.drawArc(82,99,98,111,10,160,false,p);p.setStyle(Paint.Style.FILL);
 if(acc==1){Path crown=new Path();crown.moveTo(72,55);crown.lineTo(68,39);crown.lineTo(81,46);crown.lineTo(90,32);crown.lineTo(99,46);crown.lineTo(112,39);crown.lineTo(108,55);crown.close();fill(0xffffca60);c.drawPath(crown,p);oval(c,0xfffef4c0,87,43,6,6);}
 if(happy){star(c,137,35,8,0xffffdd81);star(c,23,78,6,0xffefffff);star(c,151,109,5,0xffffec9b);}
 if(sleep){fill(0xffe4d6ff);p.setTextSize(16);p.setTypeface(Typeface.DEFAULT_BOLD);c.drawText("z Z",128,47,p);}
 c.restore();
 if(happy&&!message.isEmpty()&&compact){p.setTypeface(Typeface.DEFAULT_BOLD);p.setTextSize(Math.max(11,k*11));float w=p.measureText(message)+16*k;float x=(getWidth()-w)/2;fill(0xe923304d);c.drawRoundRect(x,0,x+w,22*k,9*k,9*k,p);fill(0xffffffff);c.drawText(message,x+8*k,15*k,p);}
 if(animations&&isShown())postInvalidateDelayed(40);}
}
