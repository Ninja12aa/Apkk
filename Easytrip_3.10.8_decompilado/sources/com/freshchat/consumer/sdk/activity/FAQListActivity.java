package com.freshchat.consumer.sdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.a.s;
import com.freshchat.consumer.sdk.beans.FAQ;
import com.freshchat.consumer.sdk.service.Status;

/* loaded from: classes3.dex */
public class FAQListActivity extends ah<com.freshchat.consumer.sdk.k.v> {
    private RecyclerView pT;
    private com.freshchat.consumer.sdk.a.s ql;
    private final View.OnClickListener ac = new aw(this);
    private final s.b qm = new ax(this);
    private com.freshchat.consumer.sdk.f.e po = new ay(this);

    /* JADX INFO: Access modifiers changed from: private */
    public void s(boolean z) {
        a(((com.freshchat.consumer.sdk.k.v) this.pe).B(z));
    }

    public void V(int i) {
        try {
            if (com.freshchat.consumer.sdk.j.k.a(((com.freshchat.consumer.sdk.k.v) this.pe).iV())) {
                FAQ faq = ((com.freshchat.consumer.sdk.k.v) this.pe).iV().get(i);
                startActivity(((com.freshchat.consumer.sdk.k.v) this.pe).y(faq.getId(), faq.getTitle()));
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public void a(Context context, Intent intent) {
        Status jm;
        if ("com.freshchat.consumer.sdk.actions.FAQListFetched".equals(intent.getAction())) {
            jm = ((com.freshchat.consumer.sdk.k.v) this.pe).g(intent.getExtras());
        } else if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            return;
        } else {
            jm = ((com.freshchat.consumer.sdk.k.v) this.pe).jm();
        }
        a(jm);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah
    public void a(Status status) {
        if (status == null) {
            return;
        }
        if (((com.freshchat.consumer.sdk.k.v) this.pe).b(status)) {
            super.a(status);
        } else {
            this.ql.setStatus(status);
        }
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public String[] a() {
        return new String[]{"com.freshchat.consumer.sdk.actions.TokenWaitTimeout", "com.freshchat.consumer.sdk.actions.FAQApiVersionChanged"};
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected String dA() {
        return ((com.freshchat.consumer.sdk.k.v) this.pe).jE();
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected void dh() {
        this.pe = new com.freshchat.consumer.sdk.k.v(getContext());
        ((com.freshchat.consumer.sdk.k.v) this.pe).j(getIntent());
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected void hP() {
        this.ql.setStatus(Status.SUCCESS);
        i(this.pT);
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected String hV() {
        return ((com.freshchat.consumer.sdk.k.v) this.pe).jF();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah
    public void ie() {
        s(false);
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    /* renamed from: if */
    protected View mo4248if() {
        return this.pT;
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected String[] ig() {
        return new String[]{"com.freshchat.consumer.sdk.actions.FAQListFetched"};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah, com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.freshchat_activity_faq_list);
        u();
        ((com.freshchat.consumer.sdk.k.v) this.pe).jG();
        s(false);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.freshchat_faq, menu);
        MenuItem findItem = menu.findItem(R.id.freshchat_menu_item_contact_us);
        boolean z = ((com.freshchat.consumer.sdk.k.v) this.pe).shouldShowContactUsOnFaqScreens() && ((com.freshchat.consumer.sdk.k.v) this.pe).shouldShowContactUsOnAppBar();
        if (findItem != null) {
            findItem.setVisible(z);
        }
        return true;
    }

    @Override // com.freshchat.consumer.sdk.activity.ah, com.freshchat.consumer.sdk.activity.a, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.freshchat_menu_item_contact_us) {
            return super.onOptionsItemSelected(menuItem);
        }
        ((com.freshchat.consumer.sdk.k.v) this.pe).jg();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah
    public void u() {
        super.u();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        this.pT = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.pT.addOnScrollListener(new av(this));
        com.freshchat.consumer.sdk.a.s sVar = new com.freshchat.consumer.sdk.a.s(((com.freshchat.consumer.sdk.k.v) this.pe).iV(), this.qm, this.po);
        this.ql = sVar;
        this.pT.setAdapter(sVar);
        if (((com.freshchat.consumer.sdk.k.v) this.pe).shouldShowContactUsOnFaqScreens()) {
            a(((com.freshchat.consumer.sdk.k.v) this.pe).shouldShowContactUsOnAppBar(), this.ac);
        }
    }
}
