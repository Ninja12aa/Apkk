package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.WindowManager;
import com.medallia.digital.mobilesdk.Broadcasts;
import com.medallia.digital.mobilesdk.m4;
import com.medallia.digital.mobilesdk.q3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
final class r7 implements q3.f, m4.e, m4.d, DialogInterface.OnCancelListener {

    /* renamed from: m, reason: collision with root package name */
    private static final long f24266m = 300;

    /* renamed from: n, reason: collision with root package name */
    private static final int f24267n = 1;

    /* renamed from: o, reason: collision with root package name */
    private static r7 f24268o;

    /* renamed from: a, reason: collision with root package name */
    private m4 f24269a;

    /* renamed from: b, reason: collision with root package name */
    private h2 f24270b;

    /* renamed from: c, reason: collision with root package name */
    private q7 f24271c;

    /* renamed from: e, reason: collision with root package name */
    private boolean f24273e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f24274f;

    /* renamed from: j, reason: collision with root package name */
    private t5 f24278j;

    /* renamed from: k, reason: collision with root package name */
    private t5 f24279k;

    /* renamed from: l, reason: collision with root package name */
    private MDAppearanceMode f24280l;

    /* renamed from: d, reason: collision with root package name */
    private Handler f24272d = new Handler(Looper.getMainLooper());

    /* renamed from: g, reason: collision with root package name */
    private boolean f24275g = false;

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList<d> f24276h = new ArrayList<>();

    /* renamed from: i, reason: collision with root package name */
    private final ArrayList<e> f24277i = new ArrayList<>();

    class a extends t4 {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            r7.this.i();
            if (r7.this.f24271c == null || r7.this.f24271c.s()) {
                return;
            }
            r7 r7Var = r7.this;
            r7Var.a(r7Var.f24271c.k());
        }
    }

    class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            r7.this.a(true);
            z3.e("Thank You Prompt was closed by timeout");
            return false;
        }
    }

    class c extends t4 {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            r7.this.a(false);
            r7.this.f24269a = new m4(g4.c().d(), r7.this.f24270b, r7.this.f24274f, r7.this.f24278j, r7.this.f24279k, r7.this.f24280l);
            r7.this.f24269a.setOnCancelListener(r7.this);
            r7.this.f24269a.a((m4.e) r7.this);
            r7.this.f24269a.a((m4.d) r7.this);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(r7.this.f24269a.getWindow().getAttributes());
            layoutParams.width = -1;
            r7.this.f24269a.show();
            z3.e("Thank You Prompt was presented");
            r7.this.f24273e = true;
            r7.this.f24269a.getWindow().setAttributes(layoutParams);
        }
    }

    interface d {
        void close();
    }

    interface e {
        void a();
    }

    private r7() {
        q3.b().a(this);
    }

    protected static r7 e() {
        if (f24268o == null) {
            f24268o = new r7();
        }
        return f24268o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        try {
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new c());
            ArrayList<e> arrayList = this.f24277i;
            if (arrayList != null) {
                Iterator<e> it = arrayList.iterator();
                while (it.hasNext()) {
                    e next = it.next();
                    if (next != null) {
                        next.a();
                    }
                }
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.m4.e
    public void close() {
        this.f24275g = true;
        this.f24272d.removeMessages(1);
        a(true);
    }

    public m4 f() {
        return this.f24269a;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        z3.e("Thank You Prompt was closed by tapping outside the view");
        this.f24275g = true;
        this.f24272d.removeMessages(1);
        a(true);
    }

    private boolean c() {
        m4 m4Var = this.f24269a;
        if (m4Var == null || !m4Var.isShowing()) {
            return false;
        }
        this.f24269a.dismiss();
        z3.e("Dismiss ThankYouPrompt Dialog");
        this.f24273e = false;
        this.f24269a = null;
        return true;
    }

    @Override // com.medallia.digital.mobilesdk.q3.f
    public void a() {
    }

    @Override // com.medallia.digital.mobilesdk.q3.f
    public void b() {
        try {
            m4 m4Var = this.f24269a;
            if (m4Var != null && m4Var.isShowing() && this.f24273e) {
                g();
                z3.e("Redisplay ThankYouPrompt Dialog");
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected boolean d() {
        if (!c()) {
            return false;
        }
        AnalyticsBridge.getInstance().reportCloseEngagementEvent(MDEngagementType.form.toString(), x2.THANK_YOU_PROMPT.toString(), this.f24270b.getFormId());
        z3.e("Thank You Prompt Closed successfully");
        return true;
    }

    protected void g() {
        z3.e("Thank You Prompt will present = re display");
        i();
    }

    protected void h() {
        if (this.f24269a != null) {
            a(false);
            z3.e("Dismiss dialog after refresh session");
            this.f24272d.removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j10) {
        Handler handler = new Handler(new b());
        this.f24272d = handler;
        handler.sendEmptyMessageDelayed(1, j10 * 1000);
    }

    void a(h2 h2Var, boolean z10, t5 t5Var, t5 t5Var2, MDAppearanceMode mDAppearanceMode) {
        MDAppearanceMode mDAppearanceMode2;
        MDAppearanceMode mDAppearanceMode3;
        if (h2Var == null) {
            return;
        }
        String formId = h2Var.getFormId();
        this.f24274f = z10;
        this.f24278j = t5Var;
        this.f24270b = h2Var;
        this.f24279k = t5Var2;
        this.f24280l = mDAppearanceMode;
        q7 i10 = h2Var.i();
        this.f24271c = i10;
        if (i10 == null || !i10.r()) {
            return;
        }
        z3.e("Thank You Prompt will presented");
        this.f24272d.postDelayed(new a(), f24266m);
        if (z10) {
            return;
        }
        boolean isDarkModeEnabled = h2Var.isDarkModeEnabled();
        Broadcasts.d.a aVar = Broadcasts.d.a.formThankYouPrompt;
        FormTriggerType formType = h2Var.getFormType();
        FormViewType formViewType = h2Var.getFormViewType();
        boolean p10 = this.f24271c.p();
        boolean q10 = this.f24271c.q();
        if (isDarkModeEnabled) {
            mDAppearanceMode2 = u7.c().b();
            mDAppearanceMode3 = u7.c().a();
        } else {
            mDAppearanceMode2 = MDAppearanceMode.unknown;
            mDAppearanceMode3 = MDAppearanceMode.light;
        }
        Broadcasts.d.a(aVar, formId, formType, formViewType, p10, q10, mDAppearanceMode2, mDAppearanceMode3);
    }

    void b(String str) {
        h2 c10 = p2.f().c(str);
        this.f24270b = c10;
        a(c10, false, null, null, null);
    }

    protected void a(d dVar) {
        this.f24276h.add(dVar);
    }

    protected void a(e eVar) {
        this.f24277i.add(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        ArrayList<d> arrayList;
        c();
        if (z10 && (arrayList = this.f24276h) != null) {
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                d next = it.next();
                if (next != null) {
                    next.close();
                }
            }
        }
        if (!this.f24275g || this.f24274f) {
            return;
        }
        Broadcasts.d.a(Broadcasts.d.a.formClosed, this.f24270b.getFormId(), this.f24270b.getFormType(), this.f24270b.getFormViewType(), -1L, w3.d().b(), this.f24270b.getFormLanguage(), null, null);
        this.f24275g = false;
    }

    @Override // com.medallia.digital.mobilesdk.m4.d
    public boolean a(String str) {
        return o2.a(str, this.f24270b.k(), this.f24270b.e(), this.f24270b.getFormId(), this.f24270b.getFormType());
    }
}
