package com.freshchat.consumer.sdk.activity;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.k.n;
import com.freshchat.consumer.sdk.service.Status;

/* loaded from: classes3.dex */
public abstract class ah<T extends com.freshchat.consumer.sdk.k.n> extends b {
    private View Q;
    private ViewStub eS;
    private View eV;
    private View gK;
    private View lG;
    private AppCompatImageView lO;
    private AppCompatImageView mt;
    private AppCompatImageView oT;
    private TextView pd;
    protected T pe;
    private BroadcastReceiver pg = new aj(this);

    private void iz() {
        if (ig().length > 0) {
            IntentFilter intentFilter = new IntentFilter();
            for (String str : ig()) {
                intentFilter.addAction(str);
            }
            D().registerReceiver(this.pg, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void U(int i) {
        int i2;
        int i3;
        if (i == 2) {
            i2 = com.freshchat.consumer.sdk.j.aq.o(this, R.dimen.freshchat_error_image_height_landscape);
            i3 = com.freshchat.consumer.sdk.j.aq.o(this, R.dimen.freshchat_error_image_width_landscape);
        } else {
            i2 = -2;
            i3 = -2;
        }
        com.freshchat.consumer.sdk.b.i.a(this.lO, i2, i3);
        com.freshchat.consumer.sdk.b.i.a(this.mt, i2, i3);
        com.freshchat.consumer.sdk.b.i.a(this.oT, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Status status) {
        View view;
        if (status == null) {
            return;
        }
        int i = ak.pi[status.ordinal()];
        if (i == 1) {
            view = this.eV;
        } else if (i == 2) {
            view = this.gK;
        } else if (i == 3) {
            hP();
            return;
        } else if (i == 4) {
            bv(hV());
            return;
        } else if (i != 5) {
            return;
        } else {
            view = this.lG;
        }
        h(view);
    }

    public void a(boolean z, View.OnClickListener onClickListener) {
        View findViewById;
        if (z) {
            return;
        }
        View inflate = this.eS.inflate();
        inflate.bringToFront();
        if (inflate == null || (findViewById = inflate.findViewById(R.id.freshchat_contact_us_btn)) == null) {
            return;
        }
        findViewById.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bv(String str) {
        h(this.Q);
        this.pd.setText(com.freshchat.consumer.sdk.j.as.fromHtml(str));
    }

    protected abstract String dA();

    protected abstract void dh();

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(View view) {
        com.freshchat.consumer.sdk.b.i.c(this.eV);
        com.freshchat.consumer.sdk.b.i.c(this.gK);
        com.freshchat.consumer.sdk.b.i.c(this.lG);
        com.freshchat.consumer.sdk.b.i.c(mo4248if());
        com.freshchat.consumer.sdk.b.i.c(this.Q);
        com.freshchat.consumer.sdk.b.i.b(view);
    }

    protected abstract void hP();

    protected abstract String hV();

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(View view) {
        h(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void ie();

    /* renamed from: if */
    protected abstract View mo4248if();

    protected abstract String[] ig();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        U(configuration.orientation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        iz();
        dh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (ig().length > 0) {
            D().unregisterReceiver(this.pg);
        }
        super.onDestroy();
    }

    @Override // com.freshchat.consumer.sdk.activity.a, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.freshchat_menu_item_search_faq) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.pe.jh();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.b, com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        a(this.pe.jf());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void u() {
        e(dA());
        C();
        this.eS = (ViewStub) findViewById(R.id.freshchat_contact_us_stub);
        this.eV = findViewById(R.id.faq_loading);
        this.gK = findViewById(R.id.faq_no_internet);
        this.lG = findViewById(R.id.faq_error);
        this.Q = findViewById(R.id.faq_empty);
        this.pd = (TextView) findViewById(R.id.faq_empty_description);
        TextView textView = (TextView) findViewById(R.id.faq_retry);
        this.oT = (AppCompatImageView) findViewById(R.id.freshchat_empty_image);
        this.mt = (AppCompatImageView) findViewById(R.id.freshchat_no_internet_image);
        this.lO = (AppCompatImageView) findViewById(R.id.freshchat_error_image);
        textView.setOnClickListener(new ai(this));
        U(getResources().getConfiguration().orientation);
    }
}
