package com.local.quickmemo;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MemoWidgetService extends RemoteViewsService {
    @Override public RemoteViewsFactory onGetViewFactory(Intent intent) { return new Factory(getApplicationContext()); }
    static final class Factory implements RemoteViewsFactory {
        final Context c; List<NoteStore.Note> notes=Collections.emptyList();
        Factory(Context c) { this.c=c; }
        public void onCreate() {}
        public void onDataSetChanged() { notes=NoteStore.get(c).all(); }
        public void onDestroy() { notes=Collections.emptyList(); }
        public int getCount() { return notes.size(); }
        public RemoteViews getViewAt(int p) {
            if(p<0||p>=notes.size()) return null;
            NoteStore.Note n=notes.get(p);
            RemoteViews rv=new RemoteViews(c.getPackageName(),R.layout.widget_row);
            rv.setTextViewText(R.id.note_title,n.title());
            String date=new SimpleDateFormat("MM/dd",Locale.getDefault()).format(new Date(n.modified));
            rv.setTextViewText(R.id.note_preview,date+(n.rest().isEmpty()?"":"   "+n.rest()));
            rv.setOnClickFillInIntent(R.id.widget_row,new Intent().putExtra(EditActivity.EXTRA_ID,n.id));
            return rv;
        }
        public RemoteViews getLoadingView() { return null; }
        public int getViewTypeCount() { return 1; }
        public long getItemId(int p) { return p>=0&&p<notes.size()?notes.get(p).id:-1; }
        public boolean hasStableIds() { return true; }
    }
}
