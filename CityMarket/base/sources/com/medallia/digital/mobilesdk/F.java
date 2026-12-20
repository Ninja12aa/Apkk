package com.medallia.digital.mobilesdk;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
class F {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f23507g = 7000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDResultCallback f23508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f23509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f23510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RunnableC2573n2 f23511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23513f;

    public class a implements M0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConfigurationContract f23514a;

        public a(ConfigurationContract configurationContract) {
            this.f23514a = configurationContract;
        }

        @Override // com.medallia.digital.mobilesdk.M0
        public void a() {
            F.this.a();
            F.this.a(new MDExternalError(MDExternalError.ExternalError.FORM_NOT_EXISTS_OR_NOT_PUBLISH), F.this.f23508a);
        }

        @Override // com.medallia.digital.mobilesdk.M0
        public void onSuccess() {
            if (F.this.b(this.f23514a)) {
                F.this.a();
                F.this.c();
            } else {
                F f10 = F.this;
                h hVar = f10.f23509b;
                f10.a(true, hVar.f23529a, hVar.f23530b, f10.f23508a);
            }
        }
    }

    public class b implements M0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O0 f23516a;

        public b(O0 o10) {
            this.f23516a = o10;
        }

        @Override // com.medallia.digital.mobilesdk.M0
        public void a() {
            J1.c("Preload form failed on promoting = " + this.f23516a.getFormId());
        }

        @Override // com.medallia.digital.mobilesdk.M0
        public void onSuccess() {
            O0 o0C = X0.e().c(this.f23516a.getFormId());
            StringBuilder sb2 = new StringBuilder("Preload form SUCCESS = ");
            sb2.append(o0C != null ? o0C.c() : "null");
            J1.b(sb2.toString());
            if (o0C == null || o0C.c() != O0.a.AVAILABLE) {
                return;
            }
            X0.e().e(this.f23516a);
            s4 s4VarB = s4.b();
            O0 o10 = this.f23516a;
            MedalliaWebView.f fVar = MedalliaWebView.f.preload;
            Boolean bool = Boolean.TRUE;
            s4VarB.a(o10, null, fVar, bool, bool);
        }
    }

    public class c extends RunnableC2573n2 {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            F.this.b();
        }
    }

    public class d implements MDResultCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O0 f23519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FormDisplayType f23520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23521c;

        public d(O0 o10, FormDisplayType formDisplayType, String str) {
            this.f23519a = o10;
            this.f23520b = formDisplayType;
            this.f23521c = str;
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onError(MDExternalError mDExternalError) {
            if (this.f23520b == FormDisplayType.NOTIFICATION) {
                AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
                String str = this.f23521c;
                O0 o10 = this.f23519a;
                analyticsBridge.reportHandleNotificationEvent(str, o10 != null ? o10.getFormViewType() : FormViewType.none, F.this.f23509b != null, AnalyticsBridge.b.failure, mDExternalError);
                if (this.f23519a.getInviteData() != null && this.f23519a.getInviteData().getType() == InviteData.a.LOCAL_NOTIFICATION) {
                    F.this.a(this.f23521c);
                }
            }
            F f10 = F.this;
            f10.f23509b = null;
            f10.a();
            F f11 = F.this;
            f11.a(mDExternalError, f11.f23508a);
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onSuccess() {
            if (this.f23519a != null) {
                FormDisplayType formDisplayType = this.f23520b;
                if (formDisplayType == FormDisplayType.CODE) {
                    AnalyticsBridge.getInstance().reportShowFormEvent(this.f23521c, this.f23519a.getFormViewType(), this.f23519a.k());
                } else if (formDisplayType == FormDisplayType.NOTIFICATION) {
                    AnalyticsBridge.getInstance().reportHandleNotificationEvent(this.f23521c, this.f23519a.getFormViewType(), F.this.f23509b != null, AnalyticsBridge.b.success, null);
                    if (this.f23519a.getInviteData() != null && this.f23519a.getInviteData().getType() == InviteData.a.LOCAL_NOTIFICATION) {
                        F.this.a(this.f23521c);
                    }
                }
            }
            F f10 = F.this;
            f10.f23509b = null;
            f10.a();
            F f11 = F.this;
            f11.a(f11.f23508a);
        }
    }

    public class e extends RunnableC2573n2 {
        public e() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            F f10 = F.this;
            if (f10.f23508a != null) {
                f10.c();
            }
        }
    }

    public class f extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDExternalError f23525b;

        public f(MDResultCallback mDResultCallback, MDExternalError mDExternalError) {
            this.f23524a = mDResultCallback;
            this.f23525b = mDExternalError;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f23524a.onError(this.f23525b);
        }
    }

    public class g extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23527a;

        public g(MDResultCallback mDResultCallback) {
            this.f23527a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f23527a.onSuccess();
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FormDisplayType f23529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Long f23531c;

        private h(FormDisplayType formDisplayType, String str, Long l9) {
            this.f23529a = formDisplayType;
            this.f23530b = str;
            this.f23531c = l9;
        }

        public /* synthetic */ h(FormDisplayType formDisplayType, String str, Long l9, int i10) {
            this(formDisplayType, str, l9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            this.f23510c.removeCallbacks(this.f23511d);
            this.f23510c.removeCallbacksAndMessages(null);
            this.f23510c = null;
            this.f23511d = null;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MDExternalError mDExternalError, MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        S3.b().c().execute(new f(mDResultCallback, mDExternalError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MDResultCallback mDResultCallback) {
        if (mDResultCallback == null) {
            return;
        }
        S3.b().c().execute(new g(mDResultCallback));
    }

    private void a(O0 o10) {
        if (o10 == null) {
            return;
        }
        X0.e().a(o10.getFormId(), new b(o10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        CollectorsInfrastructure.getInstance().invitationDisplayedCollector.a(Boolean.TRUE);
        AnalyticsBridge.getInstance().reportInvitationAcceptedEvent(str, InviteData.a.LOCAL_NOTIFICATION.toString(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(boolean z10, FormDisplayType formDisplayType, String str, MDResultCallback mDResultCallback) {
        try {
            this.f23508a = mDResultCallback;
            if (mDResultCallback == null) {
                J1.f("Missing listener, however, method will run regardless");
            }
            if (!z10) {
                S3.b().c().execute(new c());
            }
            O0 o0C = X0.e().c(str);
            if (o0C != null && o0C.getFormViewType().equals(FormViewType.custom)) {
                MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.CUSTOM_FORM_NOT_SUPPORTED);
                J1.c(mDExternalError.getMessage());
                a(mDExternalError, mDResultCallback);
                return;
            }
            int i10 = 0;
            if (this.f23512e && X0.e().i()) {
                if (A1.b().f()) {
                    MDExternalError mDExternalError2 = new MDExternalError(MDExternalError.ExternalError.APP_IS_IN_BG);
                    if (formDisplayType == FormDisplayType.NOTIFICATION) {
                        AnalyticsBridge.getInstance().reportHandleNotificationEvent(str, o0C != null ? o0C.getFormViewType() : FormViewType.none, this.f23509b != null ? 1 : 0, AnalyticsBridge.b.failure, mDExternalError2);
                    }
                    a(mDExternalError2, mDResultCallback);
                    return;
                }
                if (o0C == null || X0.e().c(o0C) || formDisplayType != FormDisplayType.NOTIFICATION) {
                    X0.e().a(str, new d(o0C, formDisplayType, str));
                    return;
                }
                this.f23509b = null;
                a();
                a(new MDExternalError(MDExternalError.ExternalError.FORM_INCORRECT_INVITATION_TYPE), this.f23508a);
                return;
            }
            this.f23509b = new h(formDisplayType, str, Long.valueOf(System.currentTimeMillis()), i10);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f23510c != null) {
            a();
        }
        this.f23510c = new Handler();
        e eVar = new e();
        this.f23511d = eVar;
        this.f23510c.postDelayed(eVar, f23507g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(ConfigurationContract configurationContract) {
        Long formDisplayTimeout;
        return (configurationContract == null || this.f23509b == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null || (formDisplayTimeout = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getFormDisplayTimeout()) == null || formDisplayTimeout.longValue() >= f23507g || formDisplayTimeout.longValue() <= this.f23509b.f23531c.longValue()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f23509b = null;
        if (this.f23508a != null) {
            if (this.f23513f || this.f23512e) {
                a(new MDExternalError(MDExternalError.ExternalError.FORM_DISPLAY_TIMEOUT), this.f23508a);
            } else {
                a(new MDExternalError(MDExternalError.ExternalError.SDK_NOT_INITIALIZED), this.f23508a);
            }
        }
        J1.c("Form Display Timeout");
    }

    public void a(ConfigurationContract configurationContract) {
        if (this.f23509b != null) {
            if (!b(configurationContract)) {
                X0.e().a(this.f23509b.f23530b, new a(configurationContract));
            } else {
                a();
                c();
            }
        }
    }

    public void a(FormDisplayType formDisplayType, String str, MDResultCallback mDResultCallback) {
        C2554k1.d().a(formDisplayType == FormDisplayType.CODE ? C2566m1.b.showForm : C2566m1.b.handleNotification);
        O3.e().j();
        a(false, formDisplayType, str, mDResultCallback);
    }

    public void a(ArrayList<O0> arrayList) {
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            O0 o10 = arrayList.get(i10);
            i10++;
            O0 o11 = o10;
            if (o11.k()) {
                J1.e("Preload form loaded = " + o11.getFormId());
                a(o11);
                return;
            }
        }
    }

    public void a(boolean z10, boolean z11) {
        this.f23512e = z10;
        this.f23513f = z11;
    }
}
