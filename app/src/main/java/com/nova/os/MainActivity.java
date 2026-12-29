package com.nova.os;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    final int bg = Color.rgb(13,16,22), panel = Color.rgb(25,30,39),
        panel2 = Color.rgb(34,40,51), white = Color.rgb(241,244,249),
        muted = Color.rgb(153,164,181), accent = Color.rgb(176,190,207);
    LinearLayout root, content;
    TextView navHome, navExplore, navSettings;

    int dp(float v){ return (int)(v*getResources().getDisplayMetrics().density+0.5f); }
    GradientDrawable shape(int color, int radius){
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    TextView text(String s,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return t;
    }
    LinearLayout vertical(){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); return l; }
    LinearLayout horizontal(){ LinearLayout l=new LinearLayout(this); l.setOrientation(0); l.setGravity(Gravity.CENTER_VERTICAL); return l; }
    void pad(View v,int a){ v.setPadding(dp(a),dp(a),dp(a),dp(a)); }
    void gap(LinearLayout l,int h){ View v=new View(this); l.addView(v,new LinearLayout.LayoutParams(1,dp(h))); }

    @Override public void onCreate(Bundle b){ super.onCreate(b); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); show("home"); }

    void base(String page){
        root=vertical(); root.setBackgroundColor(bg); setContentView(root);
        LinearLayout top=horizontal(); pad(top,22);
        TextView brand=text("NOVA",20,white,true); top.addView(brand);
        TextView version=text("   /   OS EXPERIENCE",10,muted,true); top.addView(version);
        root.addView(top);
        content=vertical(); content.setPadding(dp(20),dp(8),dp(20),dp(12));
        ScrollView scroll=new ScrollView(this); scroll.setFillViewport(true); scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav=horizontal(); nav.setBackgroundColor(Color.rgb(19,23,31)); nav.setPadding(dp(12),dp(10),dp(12),dp(10));
        navHome=navItem("⌂","Home","home",page); navExplore=navItem("◈","Explore","explore",page); navSettings=navItem("⚙","Settings","settings",page);
        nav.addView(navHome,new LinearLayout.LayoutParams(0,-2,1)); nav.addView(navExplore,new LinearLayout.LayoutParams(0,-2,1)); nav.addView(navSettings,new LinearLayout.LayoutParams(0,-2,1));
        root.addView(nav);
    }
    TextView navItem(String icon,String label,String target,String page){
        TextView t=text(icon+"\n"+label,11,target.equals(page)?white:muted,true); t.setGravity(Gravity.CENTER);
        t.setOnClickListener(v->show(target)); return t;
    }
    void card(LinearLayout parent,View child){
        LinearLayout box=vertical(); box.setBackground(shape(panel,20)); pad(box,17);
        box.addView(child); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.bottomMargin=dp(12); parent.addView(box,p);
    }
    void show(String page){
        base(page);
        if(page.equals("home")) home(); else if(page.equals("explore")) explore(); else settings();
    }
    void home(){
        TextView date=text(new SimpleDateFormat("EEEE, d MMMM",Locale.getDefault()).format(new Date()).toUpperCase(),11,muted,true);
        content.addView(date); gap(content,8);
        TextView hello=text("Your space.\nYour pace.",32,white,true); content.addView(hello); gap(content,6);
        TextView sub=text("A calmer way to use your Android device.",14,muted,false); content.addView(sub); gap(content,20);
        LinearLayout hero=vertical(); hero.setBackground(shape(panel2,24)); pad(hero,20);
        TextView time=text(new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date()),48,white,true);
        hero.addView(time); hero.addView(text("NOVA • PERSONAL SPACE",10,accent,true));
        card(content,hero);
        TextView title=text("QUICK ACCESS",11,muted,true); content.addView(title); gap(content,10);
        LinearLayout row=horizontal();
        quick(row,"◉","Browser",()->launch("com.android.chrome"));
        quick(row,"▦","Settings",()->startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS)));
        quick(row,"＋","Calculator",()->launch("com.android.calculator2"));
        content.addView(row); gap(content,16);
        TextView st=text("YOUR DEVICE",11,muted,true); content.addView(st); gap(content,10);
        LinearLayout info=vertical();
        info.addView(text("A simple home for your everyday tools",16,white,true));
        gap(info,5); info.addView(text("NOVA is currently running as an app. It does not replace Android or control system-wide settings.",12,muted,false));
        card(content,info);
    }
    void quick(LinearLayout row,String icon,String name,Runnable action){
        LinearLayout item=vertical(); item.setGravity(Gravity.CENTER); item.setBackground(shape(panel,17)); pad(item,13);
        item.addView(text(icon,23,accent,true)); item.addView(text(name,11,white,true));
        item.setOnClickListener(v->action.run());
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(88),1); p.setMargins(0,0,dp(8),0); row.addView(item,p);
    }
    void explore(){
        content.addView(text("Explore",30,white,true)); gap(content,6);
        content.addView(text("A small collection of useful places.",14,muted,false)); gap(content,18);
        feature("◉","Web","Open your default browser",()->launch("com.android.chrome"));
        feature("⚙","Device settings","Open Android settings",()->startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS)));
        feature("✉","Messages","Open your messaging app",()->launch("com.google.android.apps.messaging"));
        feature("▣","Photos","Open your photo gallery",()->launch("com.google.android.apps.photos"));
    }
    void feature(String icon,String title,String desc,Runnable action){
        LinearLayout box=horizontal(); box.setBackground(shape(panel,18)); pad(box,16);
        TextView ic=text(icon,24,accent,true); box.addView(ic,new LinearLayout.LayoutParams(dp(42),-2));
        LinearLayout labels=vertical(); labels.addView(text(title,15,white,true)); labels.addView(text(desc,11,muted,false));
        box.addView(labels,new LinearLayout.LayoutParams(0,-2,1)); box.addView(text("›",26,muted,false));
        box.setOnClickListener(v->action.run()); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(10);content.addView(box,p);
    }
    void settings(){
        content.addView(text("Settings",30,white,true)); gap(content,6);
        content.addView(text("NOVA app preferences",14,muted,false)); gap(content,18);
        feature("◐","Appearance","Dark graphite theme",()->new AlertDialog.Builder(this).setMessage("NOVA currently uses the Graphite theme.").setPositiveButton("OK",null).show());
        feature("文","Language","Uses your device language where supported",()->new AlertDialog.Builder(this).setItems(new String[]{"Device default","English","العربية"},(d,w)->Toast.makeText(this,"Language option selected",Toast.LENGTH_SHORT).show()).show());
        feature("ⓘ","About NOVA","Version 1.0 • Android app experience",()->new AlertDialog.Builder(this).setTitle("NOVA OS 1.0").setMessage("An independent Android app experience. Not a replacement operating system.").setPositiveButton("OK",null).show());
    }
    void launch(String pkg){
        Intent i=getPackageManager().getLaunchIntentForPackage(pkg);
        if(i!=null) startActivity(i); else Toast.makeText(this,"This app isn't installed on this device.",Toast.LENGTH_SHORT).show();
    }
}
