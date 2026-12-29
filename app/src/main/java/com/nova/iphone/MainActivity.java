package com.nova.iphone;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private final int ink=Color.rgb(34,40,49), muted=Color.rgb(126,135,147), paper=Color.rgb(245,247,250), accent=Color.rgb(91,108,128);
    private LinearLayout root, content; private EditText search; private boolean drawer=false;
    @Override public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(paper); getWindow().setNavigationBarColor(paper); getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR|View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR); showHome();}
    private GradientDrawable bg(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
    private TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);t.setGravity(Gravity.CENTER);return t;}
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    private LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER);return l;}
    private void base(){root=column();root.setBackgroundColor(paper);root.setPadding(dp(20),dp(14),dp(20),dp(12));setContentView(root);}
    private int dp(int x){return (int)(x*getResources().getDisplayMetrics().density+.5f);}
    private void showHome(){drawer=false;base();TextView date=text("MONDAY  •  YOUR SPACE",11,muted,true);root.addView(date,new LinearLayout.LayoutParams(-1,dp(28)));TextView clock=text(new java.text.SimpleDateFormat("h:mm",Locale.getDefault()).format(new Date()),48,ink,false);root.addView(clock,new LinearLayout.LayoutParams(-1,dp(65)));TextView sub=text(new java.text.SimpleDateFormat("EEEE, d MMMM",Locale.getDefault()).format(new Date()),14,muted,false);root.addView(sub);
        TextView island=text("N O V A",12,Color.WHITE,true);island.setBackground(bg(Color.rgb(28,31,37),dp(24)));LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(dp(142),dp(38));ip.gravity=Gravity.CENTER;ip.topMargin=dp(18);ip.bottomMargin=dp(22);root.addView(island,ip);
        TextView hint=text("Your apps, in one calm place",15,ink,true);hint.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);root.addView(hint,new LinearLayout.LayoutParams(-1,dp(42)));
        LinearLayout grid=row();grid.setGravity(Gravity.TOP);grid.setPadding(0,dp(8),0,dp(8));String[][] apps={{"Phone","☎","tel:"},{"Messages","✉","sms:"},{"Camera","◉","camera:"},{"Settings","⚙","settings"},{"Chrome","🌐","http://"},{"Photos","▧","content://media"},{"Calendar","▦","calendar"},{"Clock","◷","clock"}};
        LinearLayout g1=column(),g2=column(),g3=column(),g4=column();LinearLayout[] cols={g1,g2,g3,g4};for(int i=0;i<apps.length;i++){final String label=apps[i][0];LinearLayout tile=column();tile.setGravity(Gravity.CENTER);TextView icon=text(apps[i][1],25,ink,false);icon.setBackground(bg(Color.WHITE,dp(19)));LinearLayout.LayoutParams a=new LinearLayout.LayoutParams(dp(57),dp(57));tile.addView(icon,a);TextView name=text(label,11,ink,false);LinearLayout.LayoutParams n=new LinearLayout.LayoutParams(-1,dp(27));tile.addView(name,n);tile.setOnClickListener(v->launch(label));cols[i%4].addView(tile,new LinearLayout.LayoutParams(-1,dp(92)));}for(LinearLayout c:cols)grid.addView(c,new LinearLayout.LayoutParams(0,-2,1));root.addView(grid);
        TextView dock=text("  Phone        Messages        Browser        Apps  ",13,ink,true);dock.setBackground(bg(Color.WHITE,dp(25)));LinearLayout.LayoutParams dockp=new LinearLayout.LayoutParams(-1,dp(58));dockp.topMargin=dp(12);root.addView(dock,dockp);dock.setOnClickListener(v->showDrawer());TextView open=text("Swipe up  •  Tap to open app library",11,muted,false);root.addView(open,new LinearLayout.LayoutParams(-1,dp(42)));open.setOnClickListener(v->showDrawer());root.setOnTouchListener(new View.OnTouchListener(){float y;public boolean onTouch(View v,android.view.MotionEvent e){if(e.getAction()==0){y=e.getY();return true;}if(e.getAction()==1){if(y-e.getY()>dp(45))showDrawer();return true;}return true;}});
    }
    private void showDrawer(){drawer=true;base();TextView title=text("App Library",28,ink,true);title.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);root.addView(title,new LinearLayout.LayoutParams(-1,dp(58)));search=new EditText(this);search.setSingleLine(true);search.setTextSize(15);search.setHint("Search apps");search.setPadding(dp(16),0,dp(16),0);search.setBackground(bg(Color.WHITE,dp(16)));root.addView(search,new LinearLayout.LayoutParams(-1,dp(48)));ScrollView scroll=new ScrollView(this);content=column();content.setPadding(0,dp(12),0,0);scroll.addView(content);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));renderApps("");search.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){renderApps(s.toString());}public void afterTextChanged(android.text.Editable e){}});TextView back=text("‹   Home",14,accent,true);root.addView(back,new LinearLayout.LayoutParams(-1,dp(48)));back.setOnClickListener(v->showHome());}
    private void renderApps(String q){content.removeAllViews();ArrayList<String> names=new ArrayList<>();PackageManager pm=getPackageManager();for(android.content.pm.ApplicationInfo ai:pm.getInstalledApplications(0)){String n=pm.getApplicationLabel(ai).toString();if(n.toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))names.add(n);}Collections.sort(names,String.CASE_INSENSITIVE_ORDER);for(String n:names){TextView item=text("◉     "+n+"     ›",15,ink,false);item.setGravity(Gravity.CENTER_VERTICAL);item.setPadding(dp(16),0,dp(16),0);item.setBackground(bg(Color.WHITE,dp(14)));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(52));p.bottomMargin=dp(7);content.addView(item,p);item.setOnClickListener(v->launch(n));}}
    private void launch(String name){PackageManager pm=getPackageManager();for(android.content.pm.ApplicationInfo ai:pm.getInstalledApplications(0)){if(pm.getApplicationLabel(ai).toString().equalsIgnoreCase(name)){Intent i=pm.getLaunchIntentForPackage(ai.packageName);if(i!=null){startActivity(i);return;}}}if(name.equals("Settings")){startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));return;}if(name.equals("Phone")){startActivity(new Intent(Intent.ACTION_DIAL));return;}if(name.equals("Messages")){startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_MESSAGING));return;}if(name.equals("Chrome")){startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://www.google.com")));return;}Toast.makeText(this,"App not available",Toast.LENGTH_SHORT).show();}
    @Override public void onBackPressed(){if(drawer)showHome();else super.onBackPressed();}
}
