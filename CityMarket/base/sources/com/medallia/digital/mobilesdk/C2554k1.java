package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.view.Window;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2554k1 implements A1.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static C2554k1 f24966g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f24969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f24970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24971e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24972f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2572n1 f24967a = new C2572n1();

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k1$a */
    public class a implements M0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f24974b;

        public a(String str, MDEngagementType mDEngagementType) {
            this.f24973a = str;
            this.f24974b = mDEngagementType;
        }

        @Override // com.medallia.digital.mobilesdk.M0
        public void a() {
            C2554k1.this.a(this.f24973a, Reason.formStatusNotAvailable);
        }

        @Override // com.medallia.digital.mobilesdk.M0
        public void onSuccess() {
            if (C2554k1.this.a(this.f24973a)) {
                O0 o0C = X0.e().c(this.f24973a);
                if (o0C != null && !o0C.getFormViewType().equals(FormViewType.custom)) {
                    C2554k1.this.a(this.f24973a, this.f24974b);
                    return;
                }
                C2554k1.this.f24970d = System.currentTimeMillis();
                C2554k1 c2554k1 = C2554k1.this;
                c2554k1.a(this.f24973a, this.f24974b, c2554k1.f24970d);
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k1$b */
    public class b implements MedalliaWebView.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f24977b;

        public b(String str, MDEngagementType mDEngagementType) {
            this.f24976a = str;
            this.f24977b = mDEngagementType;
        }

        @Override // com.medallia.digital.mobilesdk.MedalliaWebView.e
        public void a() {
        }

        @Override // com.medallia.digital.mobilesdk.MedalliaWebView.e
        public void b() {
            C2554k1.this.f24970d = System.currentTimeMillis();
            C2554k1 c2554k1 = C2554k1.this;
            c2554k1.a(this.f24976a, this.f24977b, c2554k1.f24970d);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k1$c */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24979a;

        static {
            int[] iArr = new int[MDEngagementType.values().length];
            f24979a = iArr;
            try {
                iArr[MDEngagementType.appRating.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24979a[MDEngagementType.form.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private C2554k1() {
        A1.b().a(this);
    }

    private void a(int i10) {
        if (S1.c().d().getBaseContext() instanceof Activity) {
            Window window = ((Activity) S1.c().d().getBaseContext()).getWindow();
            if ((i10 & 4) != 0 || (window.getAttributes().flags & 1024) != 0 || (window.getAttributes().flags & 67108864) != 0) {
                if (!this.f24967a.k() || window.getDecorView().getSystemUiVisibility() == 4) {
                    return;
                }
                this.f24971e = true;
                return;
            }
            if (this.f24971e && this.f24967a.l()) {
                this.f24971e = false;
                this.f24972f = true;
                C2572n1 c2572n1 = this.f24967a;
                c2572n1.a(c2572n1.g(), this.f24967a.e(), this.f24968b, this.f24969c, this.f24970d, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MDEngagementType mDEngagementType) {
        O0 o0C = X0.e().c(str);
        if (o0C == null) {
            J1.b(android.support.v4.media.session.c.k("FormId: ", str, " loading failed"));
            return;
        }
        X0.e().e(o0C);
        s4 s4VarB = s4.b();
        b bVar = new b(str, mDEngagementType);
        MedalliaWebView.f fVar = MedalliaWebView.f.invitationProducer;
        Boolean bool = Boolean.TRUE;
        s4VarB.a(o0C, bVar, fVar, bool, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MDEngagementType mDEngagementType, long j10) {
        if (A1.b().f() || !H3.b().c() || this.f24967a.l() || this.f24967a.j()) {
            return;
        }
        if (MDEngagementType.form.equals(mDEngagementType)) {
            CollectorsInfrastructure.getInstance().invitationDisplayedCollector.a(Boolean.TRUE);
        } else if (MDEngagementType.appRating.equals(mDEngagementType) && !r4.b()) {
            J1.e("Device is offline, App Rating prompt won't be displayed");
            return;
        }
        J1.b("Invitation dialog is ready to opened");
        J1.b("displayInvitation called");
        this.f24971e = false;
        this.f24967a.b(str, mDEngagementType, this.f24968b, this.f24969c, j10, this.f24972f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Reason reason) {
        AnalyticsBridge.getInstance().reportInterceptMechanismEvent(this.f24968b, System.currentTimeMillis(), str, reason, AnalyticsBridge.b.failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (!H3.b().c()) {
            a(str, Reason.interceptDisabled);
            return false;
        }
        if (A1.b().f()) {
            a(str, Reason.formInBackground);
            return false;
        }
        if (A1.b().a("com.medallia.digital.mobilesdk.MedalliaFullFormActivity") || A1.b().a("com.medallia.digital.mobilesdk.MedalliaModalFormActivity")) {
            a(str, Reason.formOpened);
            return false;
        }
        if (!this.f24967a.l()) {
            return true;
        }
        a(str, Reason.invitationOpened);
        return false;
    }

    public static C2554k1 d() {
        if (f24966g == null) {
            f24966g = new C2554k1();
        }
        return f24966g;
    }

    private void e() {
        if (this.f24967a.l()) {
            this.f24971e = false;
            this.f24972f = false;
            C2572n1 c2572n1 = this.f24967a;
            c2572n1.a(c2572n1.g(), this.f24967a.e(), this.f24968b, this.f24969c, this.f24970d);
        }
    }

    @Override // com.medallia.digital.mobilesdk.A1.f
    public void a() {
        if (this.f24967a.l()) {
            this.f24967a.c();
        }
    }

    public void a(C2566m1.b bVar) {
        this.f24967a.a(bVar);
    }

    public void a(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        J1.e("Custom Intercept was Triggered with engagementId: " + str + " and action type: " + mDInterceptActionType);
        this.f24967a.a(str, mDInterceptActionType, mDFailureCallback);
    }

    @Override // com.medallia.digital.mobilesdk.A1.f
    public void b() {
        e();
    }

    public void b(String str, MDEngagementType mDEngagementType, long j10) {
        if (mDEngagementType == null) {
            J1.c("Can't show invitation because of type is null");
            return;
        }
        this.f24968b = System.currentTimeMillis();
        this.f24969c = j10;
        int i10 = c.f24979a[mDEngagementType.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            X0.e().a(str, new a(str, mDEngagementType));
        } else if (a(str)) {
            a(str, mDEngagementType, -1L);
        }
    }

    public boolean c() {
        return this.f24967a.a();
    }
}
