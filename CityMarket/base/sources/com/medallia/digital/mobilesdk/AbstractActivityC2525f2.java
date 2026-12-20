package com.medallia.digital.mobilesdk;

import E0.InterfaceC0600v;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.Layout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractActivityC2525f2 extends p158k.d implements N0, MedalliaWebView.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f24700p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f24701q = 60;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected O0 f24702a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f24705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MedalliaWebView f24708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f24709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f24710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    O2 f24711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected TextView f24712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnLayoutChangeListener f24713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private BaseFormCommunicator f24714m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24703b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24704c = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Handler f24715n = new Handler();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RunnableC2573n2 f24716o = new a();

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f2$a */
    public class a extends RunnableC2573n2 {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (AbstractActivityC2525f2.this.f24708g.isRenderFinished() || AbstractActivityC2525f2.this.isFinishing()) {
                return;
            }
            if (!AbstractActivityC2525f2.this.f24710i) {
                AnalyticsBridge.getInstance().reportFormLoadSpinnerEvent(AbstractActivityC2525f2.this.f24702a.getFormId(), Long.valueOf(AbstractActivityC2525f2.this.f24705d), AbstractActivityC2525f2.this.f24702a.getFormViewType(), AbstractActivityC2525f2.this.f24702a.getFormType());
            }
            AbstractActivityC2525f2.this.a(true);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f2$b */
    public class b extends RunnableC2573n2 {
        public b() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            AbstractActivityC2525f2 abstractActivityC2525f2 = AbstractActivityC2525f2.this;
            abstractActivityC2525f2.f24703b = false;
            abstractActivityC2525f2.e();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f2$c */
    public class c extends RunnableC2573n2 {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            AbstractActivityC2525f2.this.a(false);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f2$d */
    public class d extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractActivityC2525f2 f24720a;

        public d(AbstractActivityC2525f2 abstractActivityC2525f2) {
            this.f24720a = abstractActivityC2525f2;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            AbstractActivityC2525f2.this.f24708g.setFormCommunicatorListener(this.f24720a);
            AbstractActivityC2525f2.this.f24708g.setLoadingListener(this.f24720a);
            if (AbstractActivityC2525f2.this.f24708g.isRenderFinished()) {
                AbstractActivityC2525f2.this.a(false);
            }
            AbstractActivityC2525f2.this.f24708g.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            if (AbstractActivityC2525f2.this.f24708g.getParent() != null) {
                ((ViewGroup) AbstractActivityC2525f2.this.f24708g.getParent()).removeView(AbstractActivityC2525f2.this.f24708g);
            }
            ((RelativeLayout) AbstractActivityC2525f2.this.findViewById(R.id.medallia_form_webview_layout)).addView(AbstractActivityC2525f2.this.f24708g);
            if (AbstractActivityC2525f2.this.f24708g.isRenderFinished()) {
                AbstractActivityC2525f2 abstractActivityC2525f2 = AbstractActivityC2525f2.this;
                abstractActivityC2525f2.f24704c = true;
                if (abstractActivityC2525f2.f24710i) {
                    return;
                }
                abstractActivityC2525f2.l();
            }
        }
    }

    private int a(Context context, int i10) {
        return context == null ? i10 : (i10 * context.getResources().getDisplayMetrics().densityDpi) / 160;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E0.a0 a(View view, E0.a0 a0Var) {
        int i10;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        p318u0.b bVarG = a0Var.f1528a.g(1);
        E0.a0.l lVar = a0Var.f1528a;
        p318u0.b bVarG2 = lVar.g(2);
        p318u0.b bVarG3 = lVar.g(8);
        marginLayoutParams.topMargin = bVarG.f36477b + g();
        int iG = n() ? bVarG2.f36479d + g() : 0;
        if (lVar.p(8) && (i10 = bVarG3.f36479d) > 0) {
            iG += i10;
        }
        marginLayoutParams.bottomMargin = iG;
        marginLayoutParams.leftMargin = bVarG2.f36476a + g();
        marginLayoutParams.rightMargin = bVarG2.f36478c + g();
        view.setLayoutParams(marginLayoutParams);
        return a0Var;
    }

    private MedalliaWebView.f a(O0 o10, boolean z10) {
        return o10.k() ? MedalliaWebView.f.preload : z10 ? MedalliaWebView.f.showForm : MedalliaWebView.f.invitationProducer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Layout layout;
        int lineCount;
        if ((i10 == i14 && i12 == i16 && i11 == i15 && i13 == i17) || (layout = this.f24712k.getLayout()) == null || (lineCount = layout.getLineCount()) <= 0) {
            return;
        }
        if (layout.getEllipsisCount(lineCount - 1) <= 0) {
            TextView textView = this.f24712k;
            WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
            E0.L.f.p(textView, null);
            O0 o10 = this.f24702a;
            if (o10 == null || !FormViewType.modal.equals(o10.getFormViewType())) {
                return;
            }
            this.f24712k.setPaddingRelative(a(S1.c().b(), 60), this.f24712k.getPaddingTop(), this.f24712k.getPaddingEnd(), this.f24712k.getPaddingBottom());
            return;
        }
        TextView textView2 = this.f24712k;
        CharSequence text = textView2.getText();
        WeakHashMap<View, E0.V> weakHashMap2 = E0.L.f1469a;
        E0.L.f.p(textView2, text);
        O0 o11 = this.f24702a;
        if (o11 != null && FormViewType.modal.equals(o11.getFormViewType())) {
            this.f24712k.setPaddingRelative(a(S1.c().b(), 15), this.f24712k.getPaddingTop(), this.f24712k.getPaddingEnd(), this.f24712k.getPaddingBottom());
        }
        J1.b("tooltip was set");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        findViewById(R.id.medallia_progress_bar).setVisibility(z10 ? 0 : 8);
    }

    private void d() {
        if (this.f24702a != null) {
            J1.e("FormId: " + this.f24702a.getFormId() + " close was called");
            if (this.f24708g != null) {
                ((RelativeLayout) findViewById(R.id.medallia_form_webview_layout)).removeView(this.f24708g);
                if (this.f24708g.getParent() != null) {
                    ((ViewGroup) this.f24708g.getParent()).removeView(this.f24708g);
                }
                s4.b().a(this.f24708g);
            }
            if (this.f24710i) {
                return;
            }
            if (!this.f24704c) {
                l();
            }
            if (!this.f24703b) {
                if (this.f24702a.i().r()) {
                    return;
                }
                o();
                return;
            }
            Broadcasts.e.a(Broadcasts.e.a.formDismissed, this.f24702a.getFormId(), this.f24702a.getFormType(), this.f24702a.getFormViewType(), 0L, G1.e().b(), this.f24702a.getFormLanguage(), null, null);
            o();
            h();
            if (!k() || this.f24706e) {
                return;
            }
            AnalyticsBridge.getInstance().reportLoadingIndicatorClosedEvent(this.f24702a.getFormId(), this.f24702a.getFormType(), this.f24702a.getFormViewType());
        }
    }

    private void h() {
        X0.e().b(this.f24702a);
    }

    private void i() {
        View viewF = f();
        InterfaceC0600v interfaceC0600v = new InterfaceC0600v() { // from class: com.medallia.digital.mobilesdk.I4
            @Override // E0.InterfaceC0600v
            public final E0.a0 onApplyWindowInsets(View view, E0.a0 a0Var) {
                return this.f23854a.a(view, a0Var);
            }
        };
        WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
        E0.L.d.u(viewF, interfaceC0600v);
    }

    private boolean k() {
        return findViewById(R.id.medallia_progress_bar).getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.f24702a.isDarkModeEnabled()) {
            Broadcasts.e.a(Broadcasts.e.a.formDisplayed, this.f24702a.getFormId(), this.f24702a.getFormType(), this.f24702a.getFormViewType(), System.currentTimeMillis() - this.f24709h, G1.e().b(), this.f24702a.getFormLanguage(), R3.c().b(), R3.c().a());
        } else {
            Broadcasts.e.a(Broadcasts.e.a.formDisplayed, this.f24702a.getFormId(), this.f24702a.getFormType(), this.f24702a.getFormViewType(), System.currentTimeMillis() - this.f24709h, G1.e().b(), this.f24702a.getFormLanguage(), MDAppearanceMode.unknown, MDAppearanceMode.light);
        }
    }

    public void a() {
        if (this.f24704c) {
            return;
        }
        this.f24704c = true;
        if (this.f24710i) {
            return;
        }
        l();
    }

    public void b() {
        runOnUiThread(new c());
    }

    public void c() {
        runOnUiThread(new d(this));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        J1.b("Activity dispatchTouchEvent");
        Broadcasts.k.a(Broadcasts.k.a.TouchEvent, motionEvent.getAction());
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e() {
        ActivityManager activityManager;
        RunnableC2573n2 runnableC2573n2;
        Handler handler = this.f24715n;
        if (handler != null && (runnableC2573n2 = this.f24716o) != null) {
            handler.removeCallbacks(runnableC2573n2);
            this.f24715n.removeCallbacksAndMessages(null);
            this.f24715n = null;
            this.f24716o = null;
        }
        if (this.f24707f && (activityManager = (ActivityManager) getSystemService("activity")) != null) {
            List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
            int taskId = getTaskId();
            for (ActivityManager.AppTask appTask : appTasks) {
                if (appTask.getTaskInfo().id == taskId && appTask.getTaskInfo().numActivities == 1) {
                    finishAndRemoveTask();
                    J1.e("FormActivity finished and removed the task");
                    return;
                }
            }
        }
        finish();
    }

    public abstract View f();

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.medallia_from_fade_out, R.anim.medallia_to_fade_in);
    }

    public abstract int g();

    public abstract void j();

    public void m() {
        TextView textView = this.f24712k;
        if (textView == null) {
            return;
        }
        View.OnLayoutChangeListener onLayoutChangeListener = this.f24713l;
        if (onLayoutChangeListener != null) {
            textView.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        G4 g10 = new G4(this, 1);
        this.f24713l = g10;
        this.f24712k.addOnLayoutChangeListener(g10);
    }

    public boolean n() {
        return true;
    }

    public void o() {
        Broadcasts.e.a(Broadcasts.e.a.formClosed, this.f24702a.getFormId(), this.f24702a.getFormType(), this.f24702a.getFormViewType(), -1L, G1.e().b(), this.f24702a.getFormLanguage(), null, null);
    }

    @Override // androidx.fragment.app.ActivityC1473j, p079f.j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (intent != null) {
            try {
                this.f24714m.handleVideoMediaCapture(intent);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    @Override // p079f.j, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        e();
    }

    public void onClose() {
        runOnUiThread(new b());
    }

    @Override // p158k.d, p079f.j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f24712k != null) {
            m();
        }
    }

    @Override // androidx.fragment.app.ActivityC1473j, p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        if (intent == null) {
            super.onCreate(bundle);
            J1.c("Intent is null - can't display the form");
            e();
            return;
        }
        this.f24709h = System.currentTimeMillis();
        boolean booleanExtra = intent.getBooleanExtra("com.medallia.digital.mobilesdk.form_is_preview_app", false);
        this.f24710i = booleanExtra;
        if (booleanExtra) {
            this.f24702a = (O0) r4.a(intent, "com.medallia.digital.mobilesdk.form_data", O0.class);
        } else {
            this.f24702a = X0.e().c(intent.getStringExtra("com.medallia.digital.mobilesdk.form_id"));
        }
        if (this.f24702a == null) {
            super.onCreate(bundle);
            J1.c("Form Data is null - can't display the form");
            e();
            return;
        }
        boolean booleanExtra2 = intent.getBooleanExtra("com.medallia.digital.mobilesdk.is_show_form", false);
        this.f24706e = intent.getBooleanExtra("com.medallia.digital.mobilesdk.is_form_available", false);
        String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_invite_type");
        InviteData.a aVar = InviteData.a.LOCAL_NOTIFICATION;
        if (aVar.name().equals(stringExtra)) {
            AnalyticsBridge.getInstance().reportInvitationAcceptedEvent(this.f24702a.getFormId(), aVar.name(), new C2566m1((C2566m1.c) null, C2566m1.b.closed, false));
        }
        if (this.f24710i) {
            this.f24708g = s4.b().c(MedalliaWebView.f.preview);
            this.f24711j = (O2) r4.a(intent, "com.medallia.digital.mobilesdk.form_header_palette", O2.class);
        } else {
            this.f24708g = s4.b().c(a(this.f24702a, booleanExtra2));
            this.f24711j = R3.c().a(this.f24702a.getHeaderThemeName());
        }
        MedalliaWebView medalliaWebView = this.f24708g;
        if (medalliaWebView != null) {
            this.f24714m = medalliaWebView.getFormCommunicator();
        }
        boolean booleanExtra3 = intent.getBooleanExtra("com.medallia.digital.mobilesdk.vuln_enabled", true);
        long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.spinner_delay", C2562l3.f25071d.longValue());
        this.f24705d = longExtra;
        if (booleanExtra2) {
            if (!this.f24706e) {
                longExtra = 0;
            }
            this.f24715n.postDelayed(this.f24716o, longExtra);
        }
        if (intent.getBooleanExtra("com.medallia.digital.mobilesdk.inherit_orientation", false)) {
            setRequestedOrientation(3);
        } else {
            setRequestedOrientation(10);
        }
        this.f24707f = intent.getBooleanExtra("com.medallia.digital.mobilesdk.remove_task", false);
        if (!this.f24710i && booleanExtra3 && getWindow() != null) {
            getWindow().addFlags(Segment.SIZE);
        }
        overridePendingTransition(R.anim.medallia_from_fade_in, R.anim.medallia_to_fade_out);
        O0 o10 = this.f24702a;
        if (o10 != null && o10.isDarkModeEnabled() && MDAppearanceMode.dark.equals(R3.c().a())) {
            getDelegate().z(2);
        } else {
            getDelegate().z(1);
        }
        super.onCreate(bundle);
        j();
        i();
        c();
    }

    @Override // p158k.d, androidx.fragment.app.ActivityC1473j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BaseFormCommunicator baseFormCommunicator = this.f24714m;
        if (baseFormCommunicator != null && !baseFormCommunicator.getHasMediaData() && this.f24714m.getMediaData() != null) {
            L0.c(this.f24714m.getMediaData().e());
        }
        if (isFinishing()) {
            d();
            MedalliaWebView medalliaWebView = this.f24708g;
            if (medalliaWebView == null || !medalliaWebView.isPreload()) {
                return;
            }
            this.f24708g.reloadWebView();
        }
    }

    @Override // p158k.d, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 111) {
            return super.onKeyDown(i10, keyEvent);
        }
        e();
        return true;
    }

    @Override // androidx.fragment.app.ActivityC1473j, android.app.Activity
    public void onPause() {
        super.onPause();
        MedalliaWebView medalliaWebView = this.f24708g;
        if (medalliaWebView != null) {
            medalliaWebView.setFormCommunicatorListener(null);
            this.f24708g.setLoadingListener(null);
        }
    }

    public void onReady() {
    }

    @Override // androidx.fragment.app.ActivityC1473j, p079f.j, android.app.Activity
    public void onRequestPermissionsResult(int i10, @NotNull String[] strArr, @NotNull int[] iArr) {
        ArrayList<String> arrayList = new ArrayList<>();
        super.onRequestPermissionsResult(i10, strArr, iArr);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] == 0) {
                arrayList.add(strArr[i11]);
            }
        }
        BaseFormCommunicator baseFormCommunicator = this.f24714m;
        if (baseFormCommunicator != null) {
            baseFormCommunicator.checkWhichPermissionsGranted(arrayList);
        }
    }

    @Override // androidx.fragment.app.ActivityC1473j, android.app.Activity
    public void onResume() {
        super.onResume();
        MedalliaWebView medalliaWebView = this.f24708g;
        if (medalliaWebView != null) {
            medalliaWebView.setFormCommunicatorListener(this);
            this.f24708g.setLoadingListener(this);
        }
    }
}
