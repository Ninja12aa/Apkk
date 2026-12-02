package com.freshchat.consumer.sdk.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.FAQ;
import com.freshchat.consumer.sdk.service.Status;
import java.util.List;

/* loaded from: classes3.dex */
public class s extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final v qO;
    private final List<FAQ> qQ;
    private final b qR;

    /* loaded from: classes3.dex */
    public static class a extends RecyclerView.ViewHolder {
        private TextView cg;

        public a(View view) {
            super(view);
            this.cg = (TextView) view.findViewById(R.id.freshchat_article_listitem_title);
        }

        public TextView iI() {
            return this.cg;
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void d(View view, int i);
    }

    public s(List<FAQ> list, b bVar, com.freshchat.consumer.sdk.f.e eVar) {
        this.qQ = list;
        this.qR = bVar;
        this.qO = new t(this, this, eVar, list);
    }

    private FAQ W(int i) {
        if (com.freshchat.consumer.sdk.j.k.a(this.qQ)) {
            return this.qQ.get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.qO.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.qO.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (!(viewHolder instanceof a)) {
            this.qO.onBindViewHolder(viewHolder, i);
            return;
        }
        FAQ W = W(i);
        if (W != null) {
            a aVar = (a) viewHolder;
            aVar.iI().setText(W.getTitle());
            aVar.iI().setOnClickListener(new u(this, i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i == 0 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.freshchat_listitem_article, viewGroup, false)) : this.qO.onCreateViewHolder(viewGroup, i);
    }

    public void setStatus(Status status) {
        this.qO.setStatus(status);
    }
}
