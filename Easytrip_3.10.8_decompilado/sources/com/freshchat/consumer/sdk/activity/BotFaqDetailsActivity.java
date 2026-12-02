package com.freshchat.consumer.sdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.activity.c;
import com.freshchat.consumer.sdk.beans.fragment.CallbackButtonFragment;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.service.Status;
import java.util.List;

/* loaded from: classes3.dex */
public class BotFaqDetailsActivity extends ah<com.freshchat.consumer.sdk.k.y> implements c.b {
    private TextView iB;
    private TextView ji;
    private View n;
    private c pH;
    private boolean x = false;
    private final WebViewClient C = new bi(this);

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CallbackButtonFragment callbackButtonFragment) {
        ((com.freshchat.consumer.sdk.k.y) this.pe).c(callbackButtonFragment);
        com.freshchat.consumer.sdk.b.i.a(getContext(), R.string.freshchat_bot_faq_feedback_success);
        finish();
    }

    private void hH() {
        a(((com.freshchat.consumer.sdk.k.y) this.pe).jv());
    }

    private void iG() {
        Toast.makeText(this, R.string.freshchat_faq_failed_to_load, 0).show();
        finish();
    }

    private void m() {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.freshchat_slide_up);
        this.n.bringToFront();
        this.n.startAnimation(loadAnimation);
        com.freshchat.consumer.sdk.b.i.b(this.n);
    }

    private void n() {
        if (com.freshchat.consumer.sdk.b.i.f(this.n)) {
            this.n.startAnimation(AnimationUtils.loadAnimation(this, R.anim.freshchat_slide_down));
            com.freshchat.consumer.sdk.b.i.c(this.n);
        }
    }

    private void o() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }

    private void q() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().show();
        }
    }

    private void s() {
        this.pH.postDelayed(new bk(this), 500L);
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public void a(Context context, Intent intent) {
        Status jm;
        if ("com.freshchat.consumer.sdk.actions.BotFAQFetched".equals(intent.getAction())) {
            jm = ((com.freshchat.consumer.sdk.k.y) this.pe).g(intent.getExtras());
        } else if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            return;
        } else {
            jm = ((com.freshchat.consumer.sdk.k.y) this.pe).jm();
        }
        a(jm);
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public String[] a() {
        return new String[]{"com.freshchat.consumer.sdk.actions.TokenWaitTimeout"};
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected String dA() {
        return ((com.freshchat.consumer.sdk.k.y) this.pe).jw();
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected void dh() {
        this.pe = new com.freshchat.consumer.sdk.k.y(getContext());
        if (((com.freshchat.consumer.sdk.k.y) this.pe).h(getIntent().getExtras())) {
            ((com.freshchat.consumer.sdk.k.y) this.pe).j(getIntent());
        } else {
            iG();
        }
    }

    @Override // com.freshchat.consumer.sdk.activity.c.b
    public void h() {
        m();
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected void hP() {
        String jx = ((com.freshchat.consumer.sdk.k.y) this.pe).jx();
        if (com.freshchat.consumer.sdk.j.as.isEmpty(jx)) {
            a(Status.ERROR);
        } else {
            this.pH.loadDataWithBaseURL(null, jx, "text/html", "utf-8", null);
            i(this.pH);
        }
        List<MessageFragment> callbacks = ((com.freshchat.consumer.sdk.k.y) this.pe).getCallbacks();
        if (com.freshchat.consumer.sdk.j.k.a(callbacks)) {
            CallbackButtonFragment callbackButtonFragment = (CallbackButtonFragment) callbacks.get(0);
            this.iB.setText(callbackButtonFragment.getLabel());
            this.iB.setOnClickListener(new bg(this, callbackButtonFragment));
            if (com.freshchat.consumer.sdk.j.k.b(callbacks) <= 1) {
                com.freshchat.consumer.sdk.b.i.c(this.ji);
                return;
            }
            CallbackButtonFragment callbackButtonFragment2 = (CallbackButtonFragment) callbacks.get(1);
            this.ji.setText(callbackButtonFragment2.getLabel());
            this.ji.setOnClickListener(new bh(this, callbackButtonFragment2));
        }
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected String hV() {
        return ((com.freshchat.consumer.sdk.k.y) this.pe).hV();
    }

    @Override // com.freshchat.consumer.sdk.activity.c.b
    public void i() {
        n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah
    public void ie() {
        hH();
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    /* renamed from: if, reason: not valid java name */
    protected View mo4248if() {
        return this.pH;
    }

    @Override // com.freshchat.consumer.sdk.activity.ah
    protected String[] ig() {
        return new String[]{"com.freshchat.consumer.sdk.actions.BotFAQFetched"};
    }

    @Override // com.freshchat.consumer.sdk.activity.c.b
    public void j() {
        o();
        this.x = true;
        this.n.setVisibility(8);
    }

    @Override // com.freshchat.consumer.sdk.activity.c.b
    public void k() {
        q();
        s();
        this.x = false;
    }

    @Override // com.freshchat.consumer.sdk.activity.ah, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.x) {
            return;
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah, com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.freshchat_activity_bot_faq_details);
        u();
        if (bundle != null) {
            this.pH.restoreState(bundle);
        }
        ((com.freshchat.consumer.sdk.k.y) this.pe).kc();
        hH();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c cVar = this.pH;
        if (cVar != null) {
            cVar.destroy();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !this.pH.az()) {
            return super.onKeyDown(i, keyEvent);
        }
        this.pH.aA();
        return true;
    }

    @Override // com.freshchat.consumer.sdk.activity.b, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (com.freshchat.consumer.sdk.j.aw.fb() && com.freshchat.consumer.sdk.j.aw.eS()) {
            this.pH.onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah, com.freshchat.consumer.sdk.activity.b, com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.freshchat.consumer.sdk.j.aw.fb() && com.freshchat.consumer.sdk.j.aw.eS()) {
            this.pH.onResume();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (com.freshchat.consumer.sdk.j.aw.fc()) {
            this.pH.onResume();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (com.freshchat.consumer.sdk.j.aw.fc()) {
            this.pH.onPause();
        }
        this.pH.stopLoading();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.ah
    public void u() {
        super.u();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10, -1);
        c cVar = new c(this);
        this.pH = cVar;
        cVar.setVisibility(8);
        this.pH.setWebViewClient(this.C);
        this.pH.a(this, 85);
        this.n = findViewById(R.id.freshchat_voting_view);
        this.iB = (TextView) findViewById(R.id.freshchat_downvote);
        this.ji = (TextView) findViewById(R.id.freshchat_upvote);
        ((RelativeLayout) findViewById(R.id.freshchat_bot_faq_root_layout)).addView(this.pH.getLayout(), layoutParams);
    }
}
