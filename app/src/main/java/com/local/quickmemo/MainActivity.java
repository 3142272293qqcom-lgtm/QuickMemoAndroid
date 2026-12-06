package com.local.quickmemo;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout rows;
    private int dp(int v){return Math.round(v*getResources().getDisplayMetrics().density);}
    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(18),dp(12),dp(18),dp(12));
        LinearLayout bar=new LinearLayout(this);bar.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=new TextView(this);title.setText("随手备忘");title.setTextSize(25);title.setTextColor(Color.WHITE);
        bar.addView(title,new LinearLayout.LayoutParams(0,dp(56),1));title.setGravity(Gravity.CENTER_VERTICAL);
        Button add=new Button(this);add.setText("＋ 新建");add.setOnClickListener(v->edit(-1));bar.addView(add);
        root.addView(bar);
        ScrollView scroll=new ScrollView(this);rows=new LinearLayout(this);rows.setOrientation(LinearLayout.VERTICAL);scroll.addView(rows);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        TextView hint=new TextView(this);hint.setText("本地保存 · 桌面长按添加「随手备忘」小组件");hint.setTextColor(0xffaaaaaa);hint.setTextSize(12);root.addView(hint);
        setContentView(root);
    }
    @Override protected void onResume(){super.onResume();rows.removeAllViews();
        for(NoteStore.Note n:NoteStore.get(this).all()){
            TextView t=new TextView(this);t.setText(n.body+"\n"+new SimpleDateFormat("yyyy-MM-dd HH:mm",Locale.getDefault()).format(new Date(n.modified)));t.setTextSize(17);t.setTextColor(Color.WHITE);t.setPadding(dp(8),dp(14),dp(8),dp(14));t.setMaxLines(8);t.setEllipsize(android.text.TextUtils.TruncateAt.END);t.setOnClickListener(v->edit(n.id));rows.addView(t,new LinearLayout.LayoutParams(-1,-2));
            android.view.View line=new android.view.View(this);line.setBackgroundColor(0xff333333);rows.addView(line,new LinearLayout.LayoutParams(-1,dp(1)));
        }
        if(rows.getChildCount()==0){TextView t=new TextView(this);t.setText("还没有备忘，点击右上角开始记录。");t.setTextColor(0xffaaaaaa);t.setPadding(0,dp(24),0,0);rows.addView(t);}
    }
    private void edit(long id){startActivity(new Intent(this,EditActivity.class).putExtra(EditActivity.EXTRA_ID,id));}
}
