package com.museaihub.app;

import android.Manifest;
import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.webkit.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
  int bg=0xFF0C1F1B, panel=0xFF18332C, gold=0xFFD3AE6F, cream=0xFFF7F3E9, muted=0xFFACBEB4;
  LinearLayout root, body, header;
  SharedPreferences prefs;
  ArrayList<String> slots=new ArrayList<>();
  String provider="Muse";
  String[] providers={"Muse","ChatGPT","Gemini","Claude","Other AI"};
  String[] urls={"","https://chatgpt.com","https://gemini.google.com","https://claude.ai","https://www.google.com"};
  WebView web;
  PermissionRequest pending;
  float touchX;

  public void onCreate(Bundle b){ super.onCreate(b); prefs=getSharedPreferences("musehub",0); String raw=prefs.getString("slots",""); if(raw.isEmpty()){for(int i=1;i<=50;i++)slots.add("Muse Account "+i);save();}else slots.addAll(Arrays.asList(raw.split("\\n",-1))); urls[0]=prefs.getString("muse_url",""); getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);home(); }
  void save(){prefs.edit().putString("slots",android.text.TextUtils.join("\n",slots)).apply();}
  GradientDrawable shape(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
  TextView label(String s,int z,int c,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(c);if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
  void gap(LinearLayout l,int h){View v=new View(this);l.addView(v,new LinearLayout.LayoutParams(1,h));}
  TextView chip(String s,boolean active){TextView t=label(s,13,active?bg:cream,true);t.setPadding(14,11,14,11);t.setBackground(shape(active?gold:panel,28));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-2,-2);p.setMargins(0,0,8,0);t.setLayoutParams(p);return t;}
  void base(String sub){root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(bg);setContentView(root);header=new LinearLayout(this);header.setOrientation(1);header.setPadding(20,18,20,14);header.setBackgroundColor(panel);root.addView(header);header.addView(label("✦  MUSE AI HUB",18,cream,true));gap(header,4);header.addView(label(sub,11,muted,false));body=new LinearLayout(this);body.setOrientation(1);body.setPadding(16,16,16,24);ScrollView sc=new ScrollView(this);sc.addView(body);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));}
  void home(){if(web!=null){web.destroy();web=null;}base("YOUR AI WORKSPACE  •  ACCOUNT SWITCHER");body.addView(label("Your accounts",23,cream,true));gap(body,5);body.addView(label("Choose an account slot to open its AI website.",13,muted,false));gap(body,14);
    HorizontalScrollView hsv=new HorizontalScrollView(this);LinearLayout tabs=new LinearLayout(this);for(String p:providers){TextView t=chip(p,p.equals(provider));t.setOnClickListener(v->{provider=p;home();});tabs.addView(t);}hsv.addView(tabs);body.addView(hsv);gap(body,14);
    LinearLayout line=new LinearLayout(this);line.addView(label(provider+"  •  "+(provider.equals("Muse")?slots.size()+" slots":"Quick access"),14,gold,true),new LinearLayout.LayoutParams(0,-2,1));TextView add=chip("+ Add",false);add.setOnClickListener(v->addSlot());line.addView(add);body.addView(line);gap(body,12);
    if(provider.equals("Muse")){GridLayout grid=new GridLayout(this);grid.setColumnCount(2);body.addView(grid);for(int i=0;i<slots.size();i++){final int n=i;LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(14,15,10,14);c.setBackground(shape(panel,18));c.addView(label(String.format(Locale.US,"%02d",i+1),11,gold,true));gap(c,7);c.addView(label(slots.get(i),15,cream,true));gap(c,4);c.addView(label("Tap to open  ›",11,muted,false));c.setOnClickListener(v->openMuse(n));c.setOnLongClickListener(v->{editSlot(n);return true;});GridLayout.LayoutParams lp=new GridLayout.LayoutParams();lp.width=0;lp.height=-2;lp.columnSpec=GridLayout.spec(GridLayout.UNDEFINED,1f);lp.setMargins(4,4,4,8);grid.addView(c,lp);}}
    else {for(int i=1;i<=10;i++){final int n=i;TextView t=chip(provider+" Account "+i+"   ›",false);t.setPadding(16,17,16,17);t.setOnClickListener(v->open(urls[index()],provider+" Account "+n));body.addView(t);gap(body,8);}}
    gap(body,15);body.addView(label("Long-press a Muse slot to rename or remove it. Swipe sideways in a session to return.",11,muted,false));
  }
  int index(){for(int i=0;i<providers.length;i++)if(providers[i].equals(provider))return i;return 1;}
  void addSlot(){EditText e=new EditText(this);e.setSingleLine();e.setHint("Account name");new AlertDialog.Builder(this).setTitle("Add account slot").setView(e).setPositiveButton("Add",(d,w)->{String s=e.getText().toString().trim();slots.add(s.isEmpty()?"Muse Account "+(slots.size()+1):s);save();home();}).setNegativeButton("Cancel",null).show();}
  void editSlot(int i){EditText e=new EditText(this);e.setSingleLine();e.setText(slots.get(i));new AlertDialog.Builder(this).setTitle("Edit slot").setView(e).setPositiveButton("Save",(d,w)->{String s=e.getText().toString().trim();if(!s.isEmpty())slots.set(i,s);save();home();}).setNeutralButton("Remove",(d,w)->new AlertDialog.Builder(this).setMessage("Remove this slot?").setPositiveButton("Remove",(a,b)->{slots.remove(i);save();home();}).setNegativeButton("Cancel",null).show()).setNegativeButton("Cancel",null).show();}
  void openMuse(int i){String u=prefs.getString("muse_url","");if(u.isEmpty()){EditText e=new EditText(this);e.setSingleLine();e.setHint("https://your-muse-site");new AlertDialog.Builder(this).setTitle("Muse website address").setMessage("Enter the official Muse website address.").setView(e).setPositiveButton("Save",(d,w)->{String s=e.getText().toString().trim();if(!s.isEmpty()){prefs.edit().putString("muse_url",s).apply();open(s,slots.get(i));}}).setNegativeButton("Cancel",null).show();}else open(u,slots.get(i));}
  void open(String url,String title){base(title+"  •  SESSION");TextView back=chip("‹  All accounts",false);back.setOnClickListener(v->home());header.addView(back);root.removeViewAt(1);web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setMediaPlaybackRequiresUserGesture(false);web.setWebViewClient(new WebViewClient());web.setWebChromeClient(new WebChromeClient(){public void onPermissionRequest(PermissionRequest r){runOnUiThread(()->{boolean audio=false;for(String x:r.getResources())if(PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(x))audio=true;if(audio&&Build.VERSION.SDK_INT>=23&&checkSelfPermission(Manifest.permission.RECORD_AUDIO)!=PackageManager.PERMISSION_GRANTED){pending=r;requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO},44);}else r.grant(r.getResources());});}});web.setOnTouchListener((v,e)->{if(e.getAction()==0)touchX=e.getX();if(e.getAction()==1&&Math.abs(e.getX()-touchX)>130){home();return true;}return false;});root.addView(web,new LinearLayout.LayoutParams(-1,0,1));web.loadUrl(url.startsWith("http")?url:"https://"+url);}
  public void onRequestPermissionsResult(int r,String[] p,int[] g){super.onRequestPermissionsResult(r,p,g);if(r==44&&pending!=null){if(g.length>0&&g[0]==0)pending.grant(new String[]{PermissionRequest.RESOURCE_AUDIO_CAPTURE});else pending.deny();pending=null;}}
  public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else home();}
  protected void onDestroy(){if(web!=null)web.destroy();super.onDestroy();}
}