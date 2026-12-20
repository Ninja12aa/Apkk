package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.view.Window;
import com.medallia.digital.mobilesdk.AnalyticsBridge;
import com.medallia.digital.mobilesdk.MedalliaWebView;
import com.medallia.digital.mobilesdk.c3;
import com.medallia.digital.mobilesdk.q3;

/* loaded from: classes3.dex */
final class a3 implements q3.f {

    /* renamed from: g, reason: collision with root package name */
    private static a3 f22981g;

    /* renamed from: b, reason: collision with root package name */
    private long f22983b;

    /* renamed from: c, reason: collision with root package name */
    private long f22984c;

    /* renamed from: d, reason: collision with root package name */
    private long f22985d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f22986e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f22987f = false;

    /* renamed from: a, reason: collision with root package name */
    private final d3 f22982a = new d3();

    class a implements f2 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22988a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f22989b;

        a(String str, MDEngagementType mDEngagementType) {
            this.f22988a = str;
            this.f22989b = mDEngagementType;
        }

        @Override // com.medallia.digital.mobilesdk.f2
        public void a() {
            a3.this.a(this.f22988a, Reason.formStatusNotAvailable);
        }

        @Override // com.medallia.digital.mobilesdk.f2
        public void onSuccess() {
            if (a3.this.a(this.f22988a)) {
                a3.this.a(this.f22988a, this.f22989b);
            }
        }
    }

    class b implements MedalliaWebView.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22991a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f22992b;

        b(String str, MDEngagementType mDEngagementType) {
            this.f22991a = str;
            this.f22992b = mDEngagementType;
        }

        @Override // com.medallia.digital.mobilesdk.MedalliaWebView.e
        public void a() {
            a3.this.f22985d = System.currentTimeMillis();
            a3 a3Var = a3.this;
            a3Var.a(this.f22991a, this.f22992b, a3Var.f22985d);
        }

        @Override // com.medallia.digital.mobilesdk.MedalliaWebView.e
        public void b() {
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22994a;

        static {
            int[] iArr = new int[MDEngagementType.values().length];
            f22994a = iArr;
            try {
                iArr[MDEngagementType.appRating.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22994a[MDEngagementType.form.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private a3() {
        q3.b().a(this);
    }

    protected static a3 d() {
        if (f22981g == null) {
            f22981g = new a3();
        }
        return f22981g;
    }

    private void e() {
        if (this.f22982a.l()) {
            this.f22986e = false;
            this.f22987f = false;
            d3 d3Var = this.f22982a;
            d3Var.a(d3Var.g(), this.f22982a.e(), this.f22983b, this.f22984c, this.f22985d);
        }
    }

    @Override // com.medallia.digital.mobilesdk.q3.f
    public void b() {
        e();
    }

    protected boolean c() {
        return this.f22982a.a();
    }

    protected void b(String str, MDEngagementType mDEngagementType, long j10) {
        if (mDEngagementType == null) {
            z3.c("Can't show invitation because of type is null");
            return;
        }
        this.f22983b = System.currentTimeMillis();
        this.f22984c = j10;
        int i10 = c.f22994a[mDEngagementType.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            p2.f().a(str, new a(str, mDEngagementType));
        } else if (a(str)) {
            a(str, mDEngagementType, -1L);
        }
    }

    @Override // com.medallia.digital.mobilesdk.q3.f
    public void a() {
        if (this.f22982a.l()) {
            this.f22982a.c();
        }
    }

    private void a(int i10) {
        if (g4.c().d().getBaseContext() instanceof Activity) {
            Window window = ((Activity) g4.c().d().getBaseContext()).getWindow();
            if ((i10 & 4) != 0 || (window.getAttributes().flags & 1024) != 0 || (window.getAttributes().flags & 67108864) != 0) {
                if (!this.f22982a.k() || window.getDecorView().getSystemUiVisibility() == 4) {
                    return;
                }
                this.f22986e = true;
                return;
            }
            if (this.f22986e && this.f22982a.l()) {
                this.f22986e = false;
                this.f22987f = true;
                d3 d3Var = this.f22982a;
                d3Var.a(d3Var.g(), this.f22982a.e(), this.f22983b, this.f22984c, this.f22985d, true);
            }
        }
    }

    protected void a(c3.b bVar) {
        this.f22982a.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MDEngagementType mDEngagementType) {
        h2 c10 = p2.f().c(str);
        if (c10 != null) {
            p2.f().b(c10);
            v8.b().a(c10, new b(str, mDEngagementType), MedalliaWebView.f.invitationProducer);
            return;
        }
        z3.b("FormId: " + str + " loading failed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MDEngagementType mDEngagementType, long j10) {
        if (q3.b().f() || !j7.b().c() || this.f22982a.l() || this.f22982a.j()) {
            return;
        }
        if (MDEngagementType.form.equals(mDEngagementType)) {
            CollectorsInfrastructure.getInstance().invitationDisplayedCollector.a(Boolean.TRUE);
        } else if (MDEngagementType.appRating.equals(mDEngagementType) && !u8.b()) {
            z3.e("Device is offline, App Rating prompt won't be displayed");
            return;
        }
        z3.b("Invitation dialog is ready to opened");
        z3.b("displayInvitation called");
        this.f22986e = false;
        this.f22982a.b(str, mDEngagementType, this.f22983b, this.f22984c, j10, this.f22987f);
    }

    protected void a(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        z3.e("Custom Intercept was Triggered with engagementId: " + str + " and action type: " + mDInterceptActionType);
        this.f22982a.a(str, mDInterceptActionType, mDFailureCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Reason reason) {
        AnalyticsBridge.getInstance().reportInterceptMechanismEvent(this.f22983b, System.currentTimeMillis(), str, reason, AnalyticsBridge.c.failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        Reason reason;
        if (!j7.b().c()) {
            reason = Reason.interceptDisabled;
        } else if (q3.b().f()) {
            reason = Reason.formInBackground;
        } else if (q3.b().a("com.medallia.digital.mobilesdk.MedalliaFullFormActivity") || q3.b().a("com.medallia.digital.mobilesdk.MedalliaModalFormActivity")) {
            reason = Reason.formOpened;
        } else {
            if (!this.f22982a.l()) {
                return true;
            }
            reason = Reason.invitationOpened;
        }
        a(str, reason);
        return false;
    }
}
