package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2510d {

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d$a */
    public class a implements InterfaceC2532g3<W> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2570n f24642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2570n f24643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24644d;

        public a(String str, C2570n c2570n, C2570n c2570n2, MDResultCallback mDResultCallback) {
            this.f24641a = str;
            this.f24642b = c2570n;
            this.f24643c = c2570n2;
            this.f24644d = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            StringBuilder sb2 = new StringBuilder("Migration getConfiguration Error: ");
            sb2.append(r10 != null ? r10.getMessage() : "");
            J1.c(sb2.toString());
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(W w10) {
            C2555k2.f().a(w10.a());
            C2510d.c(this.f24641a, this.f24642b, this.f24643c, this.f24644d);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d$b */
    public class b implements K0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2570n f24646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2570n f24647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f24648d;

        public b(String str, C2570n c2570n, C2570n c2570n2, MDResultCallback mDResultCallback) {
            this.f24645a = str;
            this.f24646b = c2570n;
            this.f24647c = c2570n2;
            this.f24648d = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.K0.b
        public void a() {
            J1.c("Migration Submit Stored feedbacks Error");
        }

        @Override // com.medallia.digital.mobilesdk.K0.b
        public void onSuccess() {
            J1.e("Migration Stored feedbacks have been submitted successfully");
            C2510d.a(this.f24645a, this.f24646b, this.f24647c, this.f24648d);
        }
    }

    public static void a(String str, MDResultCallback mDResultCallback) {
        C2570n c2570nCreateApiToken = ModelFactory.getInstance().createApiToken(C2561l2.c().a(C2638z3.a.API_TOKEN));
        C2570n c2570nCreateApiToken2 = ModelFactory.getInstance().createApiToken(str);
        if (c2570nCreateApiToken == null || c2570nCreateApiToken2 == null) {
            return;
        }
        J1.e("Migration between accounts has started from propertyId " + c2570nCreateApiToken.c() + " to propertyId " + c2570nCreateApiToken2.c());
        C2518e1.c().a(c2570nCreateApiToken);
        b(str, c2570nCreateApiToken, c2570nCreateApiToken2, mDResultCallback);
    }

    public static void a(String str, C2570n c2570n, C2570n c2570n2, MDResultCallback mDResultCallback) {
        J1.e("Migration between accounts has ended from propertyId " + c2570n.c() + " to propertyId " + c2570n2.c());
        MDLogLevel mDLogLevelB = J1.a().b();
        MedalliaDigital.getMedalliaDigitalBrain().clearAndDisconnect();
        J1.a().a(mDLogLevelB);
        MedalliaDigital.updateBrainOnMigration();
        MedalliaDigital.getMedalliaDigitalBrain().b(str, mDResultCallback);
    }

    public static boolean a(String str) {
        C2570n c2570nCreateApiToken = ModelFactory.getInstance().createApiToken(C2561l2.c().a(C2638z3.a.API_TOKEN));
        return (c2570nCreateApiToken == null || TextUtils.isEmpty(c2570nCreateApiToken.a()) || str == null || str.isEmpty() || c2570nCreateApiToken.a().equals(str) || c2570nCreateApiToken.c() == new C2570n(str).c()) ? false : true;
    }

    private static void b(String str, C2570n c2570n, C2570n c2570n2, MDResultCallback mDResultCallback) {
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.Feedback, new Object[0]);
        if (arrayListC == null || arrayListC.isEmpty()) {
            a(str, c2570n, c2570n2, mDResultCallback);
        } else if (r4.b()) {
            C2555k2.f().a("2.0.0", new a(str, c2570n, c2570n2, mDResultCallback));
        } else {
            J1.c("Migration Error: there are feedbacks to submit but no internet connection");
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.NO_INTERNET_CONNECTION_AVAILABLE_12));
        }
    }

    public static void c(String str, C2570n c2570n, C2570n c2570n2, MDResultCallback mDResultCallback) {
        MedalliaDigital.getMedalliaDigitalBrain().c().a(new b(str, c2570n, c2570n2, mDResultCallback));
    }
}
