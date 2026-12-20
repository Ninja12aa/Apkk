package com.medallia.digital.mobilesdk;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.medallia.digital.mobilesdk.Broadcasts;
import com.medallia.digital.mobilesdk.InviteData;
import com.medallia.digital.mobilesdk.MedalliaWebView;
import com.medallia.digital.mobilesdk.c3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
abstract class l4 extends androidx.appcompat.app.d implements g2, MedalliaWebView.e {

    /* renamed from: a, reason: collision with root package name */
    protected h2 f23812a;

    /* renamed from: d, reason: collision with root package name */
    private long f23815d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f23816e;

    /* renamed from: f, reason: collision with root package name */
    private MedalliaWebView f23817f;

    /* renamed from: g, reason: collision with root package name */
    private long f23818g;

    /* renamed from: h, reason: collision with root package name */
    boolean f23819h;

    /* renamed from: i, reason: collision with root package name */
    t5 f23820i;

    /* renamed from: j, reason: collision with root package name */
    private BaseFormCommunicator f23821j;

    /* renamed from: b, reason: collision with root package name */
    private boolean f23813b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f23814c = false;

    /* renamed from: k, reason: collision with root package name */
    private Handler f23822k = new Handler();

    /* renamed from: l, reason: collision with root package name */
    private t4 f23823l = new a();

    class a extends t4 {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (l4.this.f23817f.isRenderFinished() || l4.this.isFinishing()) {
                return;
            }
            if (!l4.this.f23819h) {
                AnalyticsBridge.getInstance().reportFormLoadSpinnerEvent(l4.this.f23812a.getFormId(), Long.valueOf(l4.this.f23815d), l4.this.f23812a.getFormViewType(), l4.this.f23812a.getFormType());
            }
            l4.this.a(true);
        }
    }

    class b extends t4 {
        b() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            l4.this.f23813b = false;
            l4.this.e();
        }
    }

    class c extends t4 {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            l4.this.a(false);
        }
    }

    class d extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l4 f23827a;

        d(l4 l4Var) {
            this.f23827a = l4Var;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            l4.this.f23817f.setFormCommunicatorListener(this.f23827a);
            l4.this.f23817f.setLoadingListener(this.f23827a);
            if (l4.this.f23817f.isRenderFinished()) {
                l4.this.a(false);
            }
            l4.this.f23817f.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            if (l4.this.f23817f.getParent() != null) {
                ((ViewGroup) l4.this.f23817f.getParent()).removeView(l4.this.f23817f);
            }
            ((RelativeLayout) l4.this.findViewById(R.id.medallia_form_webview_layout)).addView(l4.this.f23817f);
            if (l4.this.f23817f.isRenderFinished()) {
                l4.this.f23814c = true;
                l4 l4Var = l4.this;
                if (l4Var.f23819h) {
                    return;
                }
                l4Var.g();
            }
        }
    }

    l4() {
    }

    private MedalliaWebView.f a(h2 h2Var, boolean z10) {
        return h2Var.l() ? MedalliaWebView.f.preload : z10 ? MedalliaWebView.f.showForm : MedalliaWebView.f.invitationProducer;
    }

    private void c() {
        runOnUiThread(new d(this));
    }

    private void d() {
        if (this.f23812a != null) {
            z3.e("FormId: " + this.f23812a.getFormId() + " close was called");
            if (this.f23817f != null) {
                ((RelativeLayout) findViewById(R.id.medallia_form_webview_layout)).removeView(this.f23817f);
                if (this.f23817f.getParent() != null) {
                    ((ViewGroup) this.f23817f.getParent()).removeView(this.f23817f);
                }
                v8.b().a(this.f23817f);
            }
            if (this.f23819h) {
                return;
            }
            if (!this.f23814c) {
                g();
            }
            if (this.f23813b) {
                Broadcasts.d.a(Broadcasts.d.a.formDismissed, this.f23812a.getFormId(), this.f23812a.getFormType(), this.f23812a.getFormViewType(), 0L, w3.d().b(), this.f23812a.getFormLanguage(), null, null);
            } else if (this.f23812a.i().r()) {
                return;
            }
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f23812a.isDarkModeEnabled()) {
            Broadcasts.d.a(Broadcasts.d.a.formDisplayed, this.f23812a.getFormId(), this.f23812a.getFormType(), this.f23812a.getFormViewType(), System.currentTimeMillis() - this.f23818g, w3.d().b(), this.f23812a.getFormLanguage(), u7.c().b(), u7.c().a());
        } else {
            Broadcasts.d.a(Broadcasts.d.a.formDisplayed, this.f23812a.getFormId(), this.f23812a.getFormType(), this.f23812a.getFormViewType(), System.currentTimeMillis() - this.f23818g, w3.d().b(), this.f23812a.getFormLanguage(), MDAppearanceMode.unknown, MDAppearanceMode.light);
        }
    }

    protected void e() {
        ActivityManager activityManager;
        int i10;
        t4 t4Var;
        Handler handler = this.f23822k;
        if (handler != null && (t4Var = this.f23823l) != null) {
            handler.removeCallbacks(t4Var);
            this.f23822k.removeCallbacksAndMessages(null);
            this.f23822k = null;
            this.f23823l = null;
        }
        if (this.f23816e && (activityManager = (ActivityManager) getSystemService("activity")) != null) {
            List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
            int taskId = getTaskId();
            for (ActivityManager.AppTask appTask : appTasks) {
                if (appTask.getTaskInfo().id == taskId) {
                    i10 = appTask.getTaskInfo().numActivities;
                    if (i10 == 1) {
                        finishAndRemoveTask();
                        z3.e("FormActivity finished and removed the task");
                        return;
                    }
                }
            }
        }
        finish();
    }

    protected abstract void f();

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n2 b10 = c8.b(this.f23812a.j());
        overridePendingTransition(b10.a(), b10.b());
    }

    protected void h() {
        Broadcasts.d.a(Broadcasts.d.a.formClosed, this.f23812a.getFormId(), this.f23812a.getFormType(), this.f23812a.getFormViewType(), -1L, w3.d().b(), this.f23812a.getFormLanguage(), null, null);
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (intent != null) {
            try {
                this.f23821j.handleVideoMediaCapture(intent);
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        e();
    }

    public void onClose() {
        runOnUiThread(new b());
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        t5 a10;
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("com.medallia.digital.mobilesdk.form_data")) {
            e();
            return;
        }
        this.f23818g = System.currentTimeMillis();
        this.f23812a = (h2) intent.getSerializableExtra("com.medallia.digital.mobilesdk.form_data");
        boolean booleanExtra = intent.getBooleanExtra("com.medallia.digital.mobilesdk.is_show_form", false);
        this.f23819h = intent.getBooleanExtra("com.medallia.digital.mobilesdk.form_is_preview_app", false);
        String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_invite_type");
        InviteData.a aVar = InviteData.a.LOCAL_NOTIFICATION;
        if (aVar.name().equals(stringExtra)) {
            AnalyticsBridge.getInstance().reportInvitationAcceptedEvent(this.f23812a.getFormId(), aVar.name(), new c3((c3.c) null, c3.b.closed, false));
        }
        if (this.f23819h) {
            this.f23817f = v8.b().c(MedalliaWebView.f.preview);
            a10 = (t5) intent.getSerializableExtra("com.medallia.digital.mobilesdk.form_header_palette");
        } else {
            this.f23817f = v8.b().c(a(this.f23812a, booleanExtra));
            a10 = u7.c().a(this.f23812a.getHeaderThemeName());
        }
        this.f23820i = a10;
        MedalliaWebView medalliaWebView = this.f23817f;
        if (medalliaWebView != null) {
            this.f23821j = medalliaWebView.getFormCommunicator();
        }
        boolean booleanExtra2 = intent.getBooleanExtra("com.medallia.digital.mobilesdk.vuln_enabled", true);
        long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.spinner_delay", q6.f24201d.longValue());
        this.f23815d = longExtra;
        if (booleanExtra) {
            this.f23822k.postDelayed(this.f23823l, longExtra);
        }
        setRequestedOrientation(intent.getBooleanExtra("com.medallia.digital.mobilesdk.inherit_orientation", false) ? 3 : 10);
        this.f23816e = intent.getBooleanExtra("com.medallia.digital.mobilesdk.remove_task", false);
        if (!this.f23819h && booleanExtra2 && getWindow() != null) {
            getWindow().addFlags(8192);
        }
        n2 a11 = c8.a(this.f23812a.j());
        overridePendingTransition(a11.a(), a11.b());
        super.onCreate(bundle);
        f();
        c();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BaseFormCommunicator baseFormCommunicator = this.f23821j;
        if (baseFormCommunicator != null && !baseFormCommunicator.getHasMediaData() && this.f23821j.getMediaData() != null) {
            e2.c(this.f23821j.getMediaData().e());
        }
        if (isFinishing()) {
            d();
            MedalliaWebView medalliaWebView = this.f23817f;
            if (medalliaWebView == null || !medalliaWebView.isPreload()) {
                return;
            }
            this.f23817f.reloadWebView();
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        super.onPause();
        MedalliaWebView medalliaWebView = this.f23817f;
        if (medalliaWebView != null) {
            medalliaWebView.setFormCommunicatorListener(null);
            this.f23817f.setLoadingListener(null);
        }
    }

    public void onReady() {
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        ArrayList<String> arrayList = new ArrayList<>();
        super.onRequestPermissionsResult(i10, strArr, iArr);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] == 0) {
                arrayList.add(strArr[i11]);
            }
        }
        BaseFormCommunicator baseFormCommunicator = this.f23821j;
        if (baseFormCommunicator != null) {
            baseFormCommunicator.checkWhichPermissionsGranted(arrayList);
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        MedalliaWebView medalliaWebView = this.f23817f;
        if (medalliaWebView != null) {
            medalliaWebView.setFormCommunicatorListener(this);
            this.f23817f.setLoadingListener(this);
        }
    }

    public void b() {
        if (this.f23814c) {
            return;
        }
        this.f23814c = true;
        if (this.f23819h) {
            return;
        }
        g();
    }

    public void a() {
        runOnUiThread(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        findViewById(R.id.medallia_progress_bar).setVisibility(z10 ? 0 : 8);
    }
}
