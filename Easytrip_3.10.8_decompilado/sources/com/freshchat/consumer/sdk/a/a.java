package com.freshchat.consumer.sdk.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.Article;
import java.util.List;

/* loaded from: classes3.dex */
public class a extends BaseAdapter {
    private final LayoutInflater ce;
    private List<Article> cf;
    private final Context context;

    /* renamed from: com.freshchat.consumer.sdk.a.a$a, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    static class C0053a {
        TextView cg;

        C0053a() {
        }
    }

    public a(Context context, List<Article> list) {
        this.context = context;
        this.cf = list;
        this.ce = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Article getItem(int i) {
        List<Article> list = this.cf;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Article> list = this.cf;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return Long.parseLong(this.cf.get(i).getId());
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        C0053a c0053a;
        if (view == null) {
            c0053a = new C0053a();
            view2 = this.ce.inflate(R.layout.freshchat_listitem_article, viewGroup, false);
            c0053a.cg = (TextView) view2.findViewById(R.id.freshchat_article_listitem_title);
            view2.setTag(c0053a);
        } else {
            view2 = view;
            c0053a = (C0053a) view.getTag();
        }
        c0053a.cg.setText(this.cf.get(i).getTitle());
        return view2;
    }
}
