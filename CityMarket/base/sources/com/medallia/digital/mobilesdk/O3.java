package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.WindowManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class O3 implements A1.f, DialogC2531g2.g, DialogC2531g2.f, DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f24136m = 300;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f24137n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static O3 f24138o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DialogC2531g2 f24139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O0 f24140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private N3 f24141c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24144f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O2 f24148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private O2 f24149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MDAppearanceMode f24150l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f24142d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24145g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList<d> f24146h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ArrayList<e> f24147i = new ArrayList<>();

    public class a extends RunnableC2573n2 {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            O3.this.k();
            N3 n10 = O3.this.f24141c;
            if (n10 == null || n10.s()) {
                return;
            }
            O3 o10 = O3.this;
            o10.a(o10.f24141c.k());
        }
    }

    public class b implements Handler.Callback {
        public b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            O3.this.a(true);
            J1.e("Thank You Prompt was closed by timeout");
            return false;
        }
    }

    public class c extends RunnableC2573n2 {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            O3.this.a(false);
            O3 o10 = O3.this;
            MutableContextWrapper mutableContextWrapperD = S1.c().d();
            O3 o11 = O3.this;
            o10.f24139a = new DialogC2531g2(mutableContextWrapperD, o11.f24140b, o11.f24144f, o11.f24148j, o11.f24149k, o11.f24150l);
            O3 o12 = O3.this;
            o12.f24139a.setOnCancelListener(o12);
            O3 o13 = O3.this;
            o13.f24139a.a((DialogC2531g2.g) o13);
            O3 o14 = O3.this;
            o14.f24139a.a((DialogC2531g2.f) o14);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(O3.this.f24139a.getWindow().getAttributes());
            layoutParams.width = -1;
            O3.this.f24139a.show();
            J1.e("Thank You Prompt was presented");
            O3 o15 = O3.this;
            o15.f24143e = true;
            o15.f24139a.getWindow().setAttributes(layoutParams);
        }
    }

    public interface d {
        void close();
    }

    public interface e {
        void a();
    }

    private O3() {
        A1.b().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j10) {
        Handler handler = new Handler(new b());
        this.f24142d = handler;
        handler.sendEmptyMessageDelayed(1, j10 * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        ArrayList<d> arrayList;
        c();
        if (z10 && (arrayList = this.f24146h) != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                d dVar = arrayList.get(i10);
                i10++;
                d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.close();
                }
            }
        }
        if (!this.f24145g || this.f24144f) {
            return;
        }
        Broadcasts.e.a(Broadcasts.e.a.formClosed, this.f24140b.getFormId(), this.f24140b.getFormType(), this.f24140b.getFormViewType(), -1L, G1.e().b(), this.f24140b.getFormLanguage(), null, null);
        this.f24145g = false;
    }

    private boolean c() {
        DialogC2531g2 dialogC2531g2 = this.f24139a;
        if (dialogC2531g2 == null || !dialogC2531g2.isShowing()) {
            return false;
        }
        this.f24139a.dismiss();
        J1.e("Dismiss ThankYouPrompt Dialog");
        this.f24143e = false;
        this.f24139a = null;
        return true;
    }

    public static O3 e() {
        if (f24138o == null) {
            f24138o = new O3();
        }
        return f24138o;
    }

    private boolean f() {
        if (this.f24144f) {
            return this.f24140b.j();
        }
        if (V.c().a() != null && V.c().a().sdkConfiguration != null && V.c().a().sdkConfiguration.getMedalliaDigitalClientConfig() != null) {
            return V.c().a().sdkConfiguration.getMedalliaDigitalClientConfig().getBlockNetworkInForm().booleanValue();
        }
        J1.b("Can't get configuration's value of BlockNetworkInForm");
        return true;
    }

    private ArrayList<String> g() {
        if (V.c().a() != null && V.c().a().sdkConfiguration != null && V.c().a().sdkConfiguration.getFormConfigurations() != null) {
            return V.c().a().sdkConfiguration.getFormConfigurations().getRedirectLinks();
        }
        J1.b("Can't get configuration's value of RedirectLinks");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        try {
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new c());
            ArrayList<e> arrayList = this.f24147i;
            if (arrayList != null) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    e eVar = arrayList.get(i10);
                    i10++;
                    e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                }
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.A1.f
    public void a() {
    }

    public void a(O0 o10, boolean z10, O2 o11, O2 o12, MDAppearanceMode mDAppearanceMode) {
        if (o10 == null) {
            return;
        }
        String formId = o10.getFormId();
        this.f24144f = z10;
        this.f24148j = o11;
        this.f24140b = o10;
        this.f24149k = o12;
        this.f24150l = mDAppearanceMode;
        N3 n3I = o10.i();
        this.f24141c = n3I;
        if (n3I == null || !n3I.r()) {
            return;
        }
        J1.e("Thank You Prompt will presented");
        this.f24142d.postDelayed(new a(), f24136m);
        if (z10) {
            return;
        }
        if (o10.isDarkModeEnabled()) {
            Broadcasts.e.a(Broadcasts.e.a.formThankYouPrompt, formId, o10.getFormType(), o10.getFormViewType(), this.f24141c.p(), this.f24141c.q(), R3.c().b(), R3.c().a());
        } else {
            Broadcasts.e.a(Broadcasts.e.a.formThankYouPrompt, formId, o10.getFormType(), o10.getFormViewType(), this.f24141c.p(), this.f24141c.q(), MDAppearanceMode.unknown, MDAppearanceMode.light);
        }
    }

    public void a(d dVar) {
        this.f24146h.add(dVar);
    }

    public void a(e eVar) {
        this.f24147i.add(eVar);
    }

    @Override // com.medallia.digital.mobilesdk.DialogC2531g2.f
    public boolean a(String str) {
        return W0.a(str, f(), g(), this.f24140b.getFormId(), this.f24140b.getFormType());
    }

    @Override // com.medallia.digital.mobilesdk.A1.f
    public void b() {
        try {
            DialogC2531g2 dialogC2531g2 = this.f24139a;
            if (dialogC2531g2 != null && dialogC2531g2.isShowing() && this.f24143e) {
                i();
                J1.e("Redisplay ThankYouPrompt Dialog");
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void b(String str) {
        O0 o0C = X0.e().c(str);
        this.f24140b = o0C;
        a(o0C, false, null, null, null);
    }

    @Override // com.medallia.digital.mobilesdk.DialogC2531g2.g
    public void close() {
        this.f24145g = true;
        this.f24142d.removeMessages(1);
        a(true);
    }

    public boolean d() {
        if (!c()) {
            return false;
        }
        AnalyticsBridge.getInstance().reportCloseEngagementEvent(MDEngagementType.form.toString(), EnumC2536h1.THANK_YOU_PROMPT.toString(), this.f24140b.getFormId());
        J1.e("Thank You Prompt Closed successfully");
        return true;
    }

    public DialogC2531g2 h() {
        return this.f24139a;
    }

    public void i() {
        J1.e("Thank You Prompt will present = re display");
        k();
    }

    public void j() {
        if (this.f24139a != null) {
            a(false);
            J1.e("Dismiss dialog after refresh session");
            this.f24142d.removeMessages(1);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        J1.e("Thank You Prompt was closed by tapping outside the view");
        this.f24145g = true;
        this.f24142d.removeMessages(1);
        a(true);
    }
}
