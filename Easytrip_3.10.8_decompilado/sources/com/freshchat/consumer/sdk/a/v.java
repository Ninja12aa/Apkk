package com.freshchat.consumer.sdk.a;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.service.Status;

/* loaded from: classes3.dex */
public abstract class v {
    private final com.freshchat.consumer.sdk.f.e po;
    private final RecyclerView.Adapter qU;
    private Status status = Status.INIT_LOADING;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(RecyclerView.Adapter adapter, com.freshchat.consumer.sdk.f.e eVar) {
        this.qU = adapter;
        this.po = eVar;
    }

    private boolean iJ() {
        return this.status == Status.ERROR || this.status == Status.NO_INTERNET || this.status == Status.LOADING_MORE || this.status == Status.SUCCESS;
    }

    public int getItemCount() {
        int iH = iH();
        return iH > 0 ? iH + (iJ() ? 1 : 0) : iH;
    }

    public int getItemViewType(int i) {
        if (i == iH()) {
            return (this.status == Status.ERROR || this.status == Status.NO_INTERNET) ? 2 : 1;
        }
        return 0;
    }

    public abstract int iH();

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.freshchat.consumer.sdk.a.a.a) {
            this.status = Status.LOADING_MORE;
        } else if (viewHolder instanceof com.freshchat.consumer.sdk.a.a.b) {
            ((com.freshchat.consumer.sdk.a.a.b) viewHolder).a(this.status, this.po);
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (i == 2 || this.status == Status.NO_INTERNET) ? new com.freshchat.consumer.sdk.a.a.b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.freshchat_li_pagination_error_with_retry, viewGroup, false)) : new com.freshchat.consumer.sdk.a.a.a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.freshchat_faq_load_more, viewGroup, false));
    }

    public void setStatus(Status status) {
        if (this.status != status) {
            this.status = status;
            this.qU.notifyDataSetChanged();
        }
    }
}
