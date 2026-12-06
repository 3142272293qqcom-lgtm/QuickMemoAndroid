package com.local.quickmemo;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;

public class MemoWidget extends AppWidgetProvider {
    @Override public void onUpdate(Context c, AppWidgetManager manager, int[] ids) {
        for(int id:ids) {
            RemoteViews rv=new RemoteViews(c.getPackageName(),R.layout.widget_memo);
            Intent service=new Intent(c,MemoWidgetService.class).putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id);
            service.setData(Uri.parse(service.toUri(Intent.URI_INTENT_SCHEME)));
            rv.setRemoteAdapter(R.id.widget_list,service);
            rv.setEmptyView(R.id.widget_list,R.id.widget_empty);
            Intent add=new Intent(c,EditActivity.class).setAction("com.local.quickmemo.ADD").setData(Uri.parse("quickmemo://add/"+id));
            rv.setOnClickPendingIntent(R.id.widget_add,PendingIntent.getActivity(c,id,add,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
            Intent open=new Intent(c,MainActivity.class).setAction("com.local.quickmemo.OPEN");
            rv.setOnClickPendingIntent(R.id.widget_title,PendingIntent.getActivity(c,0,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
            Intent edit=new Intent(c,EditActivity.class).setAction("com.local.quickmemo.EDIT").setData(Uri.parse("quickmemo://edit/"+id));
            int flags=PendingIntent.FLAG_UPDATE_CURRENT|(Build.VERSION.SDK_INT>=31?PendingIntent.FLAG_MUTABLE:0);
            rv.setPendingIntentTemplate(R.id.widget_list,PendingIntent.getActivity(c,id,edit,flags));
            manager.updateAppWidget(id,rv);
        }
        manager.notifyAppWidgetViewDataChanged(ids,R.id.widget_list);
    }
    static void refresh(Context c) {
        AppWidgetManager m=AppWidgetManager.getInstance(c);
        int[] ids=m.getAppWidgetIds(new ComponentName(c,MemoWidget.class));
        if(ids.length>0) m.notifyAppWidgetViewDataChanged(ids,R.id.widget_list);
    }
}
