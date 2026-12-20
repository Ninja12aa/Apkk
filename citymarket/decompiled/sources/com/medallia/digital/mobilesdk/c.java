package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.d2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
class c {

    static class a implements m6<u0> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23095a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f23096b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ n f23097c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23098d;

        a(String str, n nVar, n nVar2, MDResultCallback mDResultCallback) {
            this.f23095a = str;
            this.f23096b = nVar;
            this.f23097c = nVar2;
            this.f23098d = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Migration getConfiguration Error: ");
            sb2.append(f4Var != null ? f4Var.getMessage() : "");
            z3.c(sb2.toString());
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(u0 u0Var) {
            q4.h().a(u0Var.a());
            c.c(this.f23095a, this.f23096b, this.f23097c, this.f23098d);
        }
    }

    static class b implements d2.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23099a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f23100b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ n f23101c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23102d;

        b(String str, n nVar, n nVar2, MDResultCallback mDResultCallback) {
            this.f23099a = str;
            this.f23100b = nVar;
            this.f23101c = nVar2;
            this.f23102d = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.d2.b
        public void a() {
            z3.c("Migration Submit Stored feedbacks Error");
        }

        @Override // com.medallia.digital.mobilesdk.d2.b
        public void onSuccess() {
            z3.e("Migration Stored feedbacks have been submitted successfully");
            c.a(this.f23099a, this.f23100b, this.f23101c, this.f23102d);
        }
    }

    c() {
    }

    protected static void a(String str, MDResultCallback mDResultCallback) {
        n createApiToken = ModelFactory.getInstance().createApiToken(r4.f().a(c7.a.API_TOKEN));
        n createApiToken2 = ModelFactory.getInstance().createApiToken(str);
        if (createApiToken == null || createApiToken2 == null) {
            return;
        }
        z3.e("Migration between accounts has started from propertyId " + createApiToken.c() + " to propertyId " + createApiToken2.c());
        u2.c().a(createApiToken);
        b(str, createApiToken, createApiToken2, mDResultCallback);
    }

    private static void b(String str, n nVar, n nVar2, MDResultCallback mDResultCallback) {
        ArrayList<? extends a0> c10 = e1.a().c(a0.a.Feedback, new Object[0]);
        if (c10 == null || c10.isEmpty()) {
            a(str, nVar, nVar2, mDResultCallback);
        } else if (u8.b()) {
            q4.h().a("2.0.0", new a(str, nVar, nVar2, mDResultCallback));
        } else {
            z3.c("Migration Error: there are feedbacks to submit but no internet connection");
            mDResultCallback.onError(new MDExternalError(MDExternalError.ExternalError.NO_INTERNET_CONNECTION_AVAILABLE_12));
        }
    }

    protected static void c(String str, n nVar, n nVar2, MDResultCallback mDResultCallback) {
        MedalliaDigital.getMedalliaDigitalBrain().c().a(new b(str, nVar, nVar2, mDResultCallback));
    }

    protected static void a(String str, n nVar, n nVar2, MDResultCallback mDResultCallback) {
        z3.e("Migration between accounts has ended from propertyId " + nVar.c() + " to propertyId " + nVar2.c());
        MDLogLevel b10 = z3.a().b();
        MedalliaDigital.getMedalliaDigitalBrain().clearAndDisconnect();
        z3.a().a(b10);
        MedalliaDigital.updateBrainOnMigration();
        MedalliaDigital.getMedalliaDigitalBrain().b(str, mDResultCallback);
    }

    protected static boolean a(String str) {
        n createApiToken = ModelFactory.getInstance().createApiToken(r4.f().a(c7.a.API_TOKEN));
        return (createApiToken == null || TextUtils.isEmpty(createApiToken.a()) || str == null || str.isEmpty() || createApiToken.a().equals(str) || createApiToken.c() == new n(str).c()) ? false : true;
    }
}
