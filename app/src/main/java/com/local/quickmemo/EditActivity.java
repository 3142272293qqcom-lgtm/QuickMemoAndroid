package com.local.quickmemo;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.*;

public class EditActivity extends Activity {
    static final String EXTRA_ID="note_id";
    private long id=-1; private String original=""; private EditText input;
    private int dp(int v){return Math.round(v*getResources().getDisplayMetrics().density);}
    @Override public void onCreate(Bundle b){super.onCreate(b);
        id=getIntent().getLongExtra(EXTRA_ID,-1);
        if(id>=0){NoteStore.Note n=NoteStore.get(this).find(id);if(n==null){Toast.makeText(this,"备忘已删除",Toast.LENGTH_SHORT).show();finish();return;}original=n.body;}
        LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(16),dp(8),dp(16),dp(12));
        LinearLayout bar=new LinearLayout(this);bar.setGravity(Gravity.CENTER_VERTICAL);
        Button cancel=new Button(this);cancel.setText("返回");cancel.setOnClickListener(v->onBackPressed());bar.addView(cancel);
        TextView title=new TextView(this);title.setText(id<0?"新建备忘":"编辑备忘");title.setTextSize(18);title.setGravity(Gravity.CENTER);bar.addView(title,new LinearLayout.LayoutParams(0,dp(48),1));
        Button save=new Button(this);save.setText("保存");save.setOnClickListener(v->save());bar.addView(save);root.addView(bar);
        input=new EditText(this);input.setId(0x12340001);input.setText(original);input.setTextSize(19);input.setTextColor(Color.WHITE);input.setHintTextColor(0xff888888);input.setHint("第一行作为标题，下面写正文…");input.setGravity(Gravity.TOP|Gravity.START);input.setInputType(android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE|android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);input.setBackgroundColor(Color.TRANSPARENT);input.setPadding(dp(4),dp(12),dp(4),dp(8));root.addView(input,new LinearLayout.LayoutParams(-1,0,1));
        if(id>=0){Button del=new Button(this);del.setText("删除此备忘");del.setOnClickListener(v->new AlertDialog.Builder(this).setMessage("确定删除这条备忘？").setNegativeButton("取消",null).setPositiveButton("删除",(d,w)->{NoteStore.get(this).delete(id);MemoWidget.refresh(this);finish();}).show());root.addView(del);}
        setContentView(root);input.requestFocus();input.setSelection(input.length());getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE|WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
    }
    private void save(){String body=input.getText().toString().trim();if(body.isEmpty()){if(id<0){finish();}else Toast.makeText(this,"内容不能为空；如需清除请使用删除按钮",Toast.LENGTH_SHORT).show();return;}try{if(!body.equals(original)){id=NoteStore.get(this).save(id,body);MemoWidget.refresh(this);}finish();}catch(RuntimeException e){Toast.makeText(this,"保存失败，请重试",Toast.LENGTH_LONG).show();}}
    @Override public void onBackPressed(){if(input==null||input.getText().toString().trim().equals(original)){finish();return;}new AlertDialog.Builder(this).setMessage("保存本次修改？").setPositiveButton("保存",(d,w)->save()).setNegativeButton("不保存",(d,w)->finish()).setNeutralButton("继续编辑",null).show();}
}
