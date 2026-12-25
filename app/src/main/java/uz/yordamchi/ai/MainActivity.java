package uz.yordamchi.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.*;
import android.text.InputType;
import java.util.ArrayList;

public class MainActivity extends Activity {
    LinearLayout list; EditText title, details, city; Spinner kind; ArrayList<String> posts = new ArrayList<>();
    int blue = Color.rgb(35,105,220);
    int dp(int n){ return (int)(n*getResources().getDisplayMetrics().density); }
    TextView text(String s,int size){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(Color.rgb(30,40,55)); t.setPadding(0,dp(8),0,dp(8)); return t; }
    public void onCreate(Bundle b){ super.onCreate(b); getWindow().setStatusBarColor(blue); getWindow().setNavigationBarColor(Color.WHITE); getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
      ScrollView scroll=new ScrollView(this); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(20),dp(20),dp(20),dp(24)); root.setBackgroundColor(Color.rgb(247,249,253)); scroll.addView(root); setContentView(scroll);
      TextView head=text("🤝 Yordamchi AI",26); head.setTextColor(blue); head.setTypeface(null,1); root.addView(head); root.addView(text("Yaxshilik ulashamiz — yordam so‘rang yoki yordam taklif qiling.",15));
      TextView h=text("Yangi e’lon joylash",20); h.setTypeface(null,1); root.addView(h);
      kind=new Spinner(this); String[] kinds={"Yordam kerak","Yordam taklif qilaman"}; kind.setAdapter(new ArrayAdapter<String>(this,android.R.layout.simple_spinner_dropdown_item,kinds)); root.addView(kind);
      title=new EditText(this); title.setHint("Sarlavha (masalan: Oziq-ovqat kerak)"); root.addView(title);
      details=new EditText(this); details.setHint("Batafsil ma’lumot"); details.setMinLines(3); details.setGravity(48); root.addView(details);
      city=new EditText(this); city.setHint("Shahar yoki tuman"); root.addView(city);
      Button send=new Button(this); send.setText("E’lonni qo‘shish"); send.setBackgroundTintList(android.content.res.ColorStateList.valueOf(blue)); send.setTextColor(Color.WHITE); root.addView(send);
      root.addView(text("E’lonlar",20)); list=new LinearLayout(this); list.setOrientation(1); root.addView(list); refresh();
      send.setOnClickListener(v->{ String a=title.getText().toString().trim(), d=details.getText().toString().trim(), c=city.getText().toString().trim(); if(a.isEmpty()||d.isEmpty()||c.isEmpty()){ Toast.makeText(this,"Barcha maydonlarni to‘ldiring",Toast.LENGTH_SHORT).show(); return; } posts.add(0,(kind.getSelectedItemPosition()==0?"🆘 YORDAM KERAK":"💙 YORDAM TAKLIFI")+"\n"+a+"\n"+d+"\n📍 "+c); title.setText(""); details.setText(""); city.setText(""); refresh(); Toast.makeText(this,"E’lon ushbu telefonda ko‘rsatildi",Toast.LENGTH_LONG).show(); });
    }
    void refresh(){ list.removeAllViews(); if(posts.isEmpty()){ list.addView(text("Hozircha e’lonlar yo‘q. Birinchi bo‘lib e’lon joylang!",14)); return; } for(String p:posts){ TextView card=text(p,16); card.setBackgroundColor(Color.WHITE); card.setPadding(dp(14),dp(12),dp(14),dp(12)); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(10); list.addView(card,lp); } }
}
