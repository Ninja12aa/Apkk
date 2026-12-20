package com.medallia.digital.mobilesdk;

import android.os.Handler;
import com.medallia.digital.mobilesdk.AnalyticsBridge;
import com.medallia.digital.mobilesdk.InviteData;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.MedalliaWebView;
import com.medallia.digital.mobilesdk.c3;
import com.medallia.digital.mobilesdk.h2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
class g0 {

    /* renamed from: g, reason: collision with root package name */
    private static final long f23443g = 7000;

    /* renamed from: a, reason: collision with root package name */
    private MDResultCallback f23444a;

    /* renamed from: b, reason: collision with root package name */
    private g f23445b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f23446c;

    /* renamed from: d, reason: collision with root package name */
    private t4 f23447d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f23448e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f23449f;

    class a implements f2 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f23450a;

        a(ConfigurationContract configurationContract) {
            this.f23450a = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.f2
        public void a() {
            g0.this.a();
            g0.this.a(new MDExternalError(MDExternalError.ExternalError.FORM_NOT_EXISTS_OR_NOT_PUBLISH), g0.this.f23444a);
        }

        @Override // com.medallia.digital.mobilesdk.f2
        public void onSuccess() {
            if (g0.this.b(this.f23450a)) {
                g0.this.a();
                g0.this.c();
            } else {
                g0 g0Var = g0.this;
                g0Var.a(true, g0Var.f23445b.f23464a, g0.this.f23445b.f23465b, g0.this.f23444a);
            }
        }
    }

    class b implements f2 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f23452a;

        b(h2 h2Var) {
            this.f23452a = h2Var;
        }

        @Override // com.medallia.digital.mobilesdk.f2
        public void a() {
            z3.c("Preload form failed on promoting = " + this.f23452a.getFormId());
        }

        @Override // com.medallia.digital.mobilesdk.f2
        public void onSuccess() {
            h2 c10 = p2.f().c(this.f23452a.getFormId());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Preload form SUCCESS = ");
            sb2.append(c10 != null ? c10.c() : com.google.maps.android.BuildConfig.TRAVIS);
            z3.b(sb2.toString());
            if (c10 == null || c10.c() != h2.a.AVAILABLE) {
                return;
            }
            p2.f().b(this.f23452a);
            v8.b().a(this.f23452a, (MedalliaWebView.e) null, MedalliaWebView.f.preload);
        }
    }

    class c implements MDResultCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f23454a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ FormDisplayType f23455b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23456c;

        c(h2 h2Var, FormDisplayType formDisplayType, String str) {
            this.f23454a = h2Var;
            this.f23455b = formDisplayType;
            this.f23456c = str;
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback, com.medallia.digital.mobilesdk.MDCallback
        public void onError(MDExternalError mDExternalError) {
            if (this.f23455b == FormDisplayType.NOTIFICATION) {
                AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
                String str = this.f23456c;
                h2 h2Var = this.f23454a;
                analyticsBridge.reportHandleNotificationEvent(str, h2Var != null ? h2Var.getFormViewType() : FormViewType.none, g0.this.f23445b != null, AnalyticsBridge.c.failure, mDExternalError);
                if (this.f23454a.getInviteData() != null && this.f23454a.getInviteData().getType() == InviteData.a.LOCAL_NOTIFICATION) {
                    g0.this.a(this.f23456c);
                }
            }
            g0.this.f23445b = null;
            g0.this.a();
            g0 g0Var = g0.this;
            g0Var.a(mDExternalError, g0Var.f23444a);
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onSuccess() {
            if (this.f23454a != null) {
                FormDisplayType formDisplayType = this.f23455b;
                if (formDisplayType == FormDisplayType.CODE) {
                    AnalyticsBridge.getInstance().reportShowFormEvent(this.f23456c, this.f23454a.getFormViewType(), this.f23454a.l());
                } else if (formDisplayType == FormDisplayType.NOTIFICATION) {
                    AnalyticsBridge.getInstance().reportHandleNotificationEvent(this.f23456c, this.f23454a.getFormViewType(), g0.this.f23445b != null, AnalyticsBridge.c.success, null);
                    if (this.f23454a.getInviteData() != null && this.f23454a.getInviteData().getType() == InviteData.a.LOCAL_NOTIFICATION) {
                        g0.this.a(this.f23456c);
                    }
                }
            }
            g0.this.f23445b = null;
            g0.this.a();
            g0 g0Var = g0.this;
            g0Var.a(g0Var.f23444a);
        }
    }

    class d extends t4 {
        d() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (g0.this.f23444a != null) {
                g0.this.c();
            }
        }
    }

    class e extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23459a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f23460b;

        e(MDResultCallback mDResultCallback, MDExternalError mDExternalError) {
            this.f23459a = mDResultCallback;
            this.f23460b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f23459a.onError(this.f23460b);
        }
    }

    class f extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23462a;

        f(MDResultCallback mDResultCallback) {
            this.f23462a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f23462a.onSuccess();
        }
    }

    private static final class g {

        /* renamed from: a, reason: collision with root package name */
        private final FormDisplayType f23464a;

        /* renamed from: b, reason: collision with root package name */
        private final String f23465b;

        /* renamed from: c, reason: collision with root package name */
        private final Long f23466c;

        private g(FormDisplayType formDisplayType, String str, Long l10) {
            this.f23464a = formDisplayType;
            this.f23465b = str;
            this.f23466c = l10;
        }

        /* synthetic */ g(FormDisplayType formDisplayType, String str, Long l10, a aVar) {
            this(formDisplayType, str, l10);
        }
    }

    g0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f23445b = null;
        if (this.f23444a != null) {
            a((this.f23449f || this.f23448e) ? new MDExternalError(MDExternalError.ExternalError.FORM_DISPLAY_TIMEOUT) : new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), this.f23444a);
        }
        z3.c("Form Display Timeout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            this.f23446c.removeCallbacks(this.f23447d);
            this.f23446c.removeCallbacksAndMessages(null);
            this.f23446c = null;
            this.f23447d = null;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void b() {
        if (this.f23446c != null) {
            a();
        }
        this.f23446c = new Handler();
        d dVar = new d();
        this.f23447d = dVar;
        this.f23446c.postDelayed(dVar, f23443g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(ConfigurationContract configurationContract) {
        Long formDisplayTimeout;
        return (configurationContract == null || this.f23445b == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null || (formDisplayTimeout = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getFormDisplayTimeout()) == null || formDisplayTimeout.longValue() >= f23443g || formDisplayTimeout.longValue() <= this.f23445b.f23466c.longValue()) ? false : true;
    }

    void a(ConfigurationContract configurationContract) {
        if (this.f23445b != null) {
            if (!b(configurationContract)) {
                p2.f().a(this.f23445b.f23465b, new a(configurationContract));
            } else {
                a();
                c();
            }
        }
    }

    protected void a(FormDisplayType formDisplayType, String str, MDResultCallback mDResultCallback) {
        a3.d().a(formDisplayType == FormDisplayType.CODE ? c3.b.showForm : c3.b.handleNotification);
        r7.e().h();
        a(false, formDisplayType, str, mDResultCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        v7.b().c().execute(new e(mDResultCallback, mDExternalError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        v7.b().c().execute(new f(mDResultCallback));
    }

    private void a(h2 h2Var) {
        if (h2Var == null) {
            return;
        }
        p2.f().a(h2Var.getFormId(), new b(h2Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        CollectorsInfrastructure.getInstance().invitationDisplayedCollector.a(Boolean.TRUE);
        AnalyticsBridge.getInstance().reportInvitationAcceptedEvent(str, InviteData.a.LOCAL_NOTIFICATION.toString(), null);
    }

    protected void a(ArrayList<h2> arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator<h2> it = arrayList.iterator();
        while (it.hasNext()) {
            h2 next = it.next();
            if (next.l()) {
                z3.e("Preload form loaded = " + next.getFormId());
                a(next);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10, FormDisplayType formDisplayType, String str, MDResultCallback mDResultCallback) {
        try {
            this.f23444a = mDResultCallback;
            if (mDResultCallback == null) {
                z3.f("Missing listener, however, method will run regardless");
            }
            if (!z10) {
                b();
            }
            h2 c10 = p2.f().c(str);
            a aVar = null;
            if (this.f23448e && p2.f().j()) {
                if (q3.b().f()) {
                    MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.APP_IS_IN_BG);
                    if (formDisplayType == FormDisplayType.NOTIFICATION) {
                        AnalyticsBridge.getInstance().reportHandleNotificationEvent(str, c10 != null ? c10.getFormViewType() : FormViewType.none, this.f23445b != null, AnalyticsBridge.c.failure, mDExternalError);
                    }
                    a(mDExternalError, mDResultCallback);
                    return;
                }
                if (c10 == null || p2.f().a(c10) || formDisplayType != FormDisplayType.NOTIFICATION) {
                    p2.f().a(str, new c(c10, formDisplayType, str));
                    return;
                }
                this.f23445b = null;
                a();
                a(new MDExternalError(MDExternalError.ExternalError.FORM_INCORRECT_INVITATION_TYPE), this.f23444a);
                return;
            }
            this.f23445b = new g(formDisplayType, str, Long.valueOf(System.currentTimeMillis()), aVar);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(boolean z10, boolean z11) {
        this.f23448e = z10;
        this.f23449f = z11;
    }
}
