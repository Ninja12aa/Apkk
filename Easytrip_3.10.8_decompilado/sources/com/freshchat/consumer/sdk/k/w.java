package com.freshchat.consumer.sdk.k;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.freshchat.consumer.sdk.activity.FAQDetailsActivity;
import com.freshchat.consumer.sdk.beans.FAQ;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.al;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.bg;
import com.freshchat.consumer.sdk.service.Status;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class w extends o {
    private Bundle h;
    private final int rB;
    private final com.freshchat.consumer.sdk.i.d rC;
    private final List<FAQ> ri;
    private String rj;

    public w(Context context) {
        super(context);
        this.h = null;
        this.rB = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        this.ri = new ArrayList();
        this.rC = new x(this, 250L);
    }

    private boolean jI() {
        return bz(this.rj);
    }

    public void C(boolean z) {
        bg.a(getContext(), this.rj, com.freshchat.consumer.sdk.j.k.b(this.ri), z);
    }

    @Override // com.freshchat.consumer.sdk.k.o
    protected void aa(int i) {
        List<String> jj = jj();
        ai.d("FAQSearchViewModel", "fetchPageData called for search term : " + this.rj + " page index : " + i);
        com.freshchat.consumer.sdk.j.b.a(getContext(), this.rj, i, jj);
    }

    public Intent ac(int i) {
        FAQ faq = iV().get(i);
        if (faq == null) {
            return null;
        }
        Intent intent = new Intent(getContext(), (Class<?>) FAQDetailsActivity.class);
        Bundle bundle = this.h;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.putExtra("article_id", faq.getId());
        intent.putExtra("category_id", faq.getCategoryId());
        intent.putExtra("EXTRA_FAQ_VIEW_TITLE", faq.getTitle());
        return intent;
    }

    public boolean bA(String str) {
        String aH = as.aH(str);
        this.rj = aH;
        return bz(aH);
    }

    public boolean bB(String str) {
        return as.o(this.rj, as.aH(str));
    }

    public void bC(String str) {
        if (as.a(this.rj) && this.rj.length() != 1 && as.isEmpty(str)) {
            C(false);
        }
    }

    public boolean bz(String str) {
        return as.b(str) >= 3;
    }

    public Status g(Bundle bundle) {
        Status status;
        if (!jI()) {
            return null;
        }
        ai.d("FAQSearchViewModel", "processResponse called for search string  : " + this.rj);
        try {
        } catch (Exception e) {
            status = Status.ERROR;
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        if (bundle == null) {
            throw new IllegalArgumentException("bundle cannot be null in FAQSearchViewModel::processResponse()");
        }
        if (as.p(bundle.getString("SEARCH_TERM"), this.rj)) {
            return null;
        }
        com.freshchat.consumer.sdk.service.e.ai aiVar = (com.freshchat.consumer.sdk.service.e.ai) bundle.getParcelable("RESPONSE");
        if (aiVar == null) {
            throw new IllegalArgumentException("faqListFetchResponse cannot be null in FAQSearchViewModel::processResponse()");
        }
        status = aiVar.getStatus();
        if (status == Status.SUCCESS) {
            if (com.freshchat.consumer.sdk.j.k.isEmpty(aiVar.iV())) {
                status = Status.COMPLETE;
            } else {
                this.ri.addAll(aiVar.iV());
                ai.d("FAQSearchViewModel", " process result list size  : " + aiVar.iV().size());
                jn();
            }
        }
        return c(status);
    }

    public List<FAQ> iV() {
        return this.ri;
    }

    @Override // com.freshchat.consumer.sdk.k.n
    public void j(Intent intent) {
        super.j(intent);
        this.h = intent.getExtras();
        this.rj = intent.getStringExtra("search_key");
    }

    public Status jH() {
        Status status;
        if (al.aS(getContext())) {
            this.rC.run();
            status = Status.INIT_LOADING;
        } else {
            status = Status.NO_INTERNET;
        }
        return c(status);
    }

    public void jJ() {
        jo();
        this.ri.clear();
        je();
    }

    public boolean jK() {
        return jk() && this.rr == Status.COMPLETE;
    }

    @Override // com.freshchat.consumer.sdk.k.n
    protected void jc() {
        jo();
        this.ri.clear();
    }

    @Override // com.freshchat.consumer.sdk.k.o
    public boolean jk() {
        return com.freshchat.consumer.sdk.j.k.isEmpty(this.ri);
    }
}
