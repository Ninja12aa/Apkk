package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c7;

/* loaded from: classes3.dex */
public class p8 implements l8 {

    /* renamed from: c, reason: collision with root package name */
    private static p8 f24131c;

    /* renamed from: a, reason: collision with root package name */
    private String f24132a = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f24133b;

    class a implements MDResultCallback {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback, com.medallia.digital.mobilesdk.MDCallback
        public void onError(MDExternalError mDExternalError) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("OCQValidationRules failed ");
            sb2.append(mDExternalError != null ? mDExternalError.getMessage() : "");
            z3.c(sb2.toString());
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onSuccess() {
            z3.b("OCQValidationRules success after set user id");
        }
    }

    private void a() {
        e1 a10 = e1.a();
        a0.a aVar = a0.a.QuarantineRule;
        if (a10.c(aVar) > 0) {
            e1.a().a(aVar);
        }
        c7.b().b(c7.a.C_UUID, (String) null);
        c7.b().b(c7.a.OCQ_UUID_URL, (String) null);
        CollectorsInfrastructure.getInstance().isOCQRulesValidCollector.a(Boolean.FALSE);
    }

    protected static p8 b() {
        if (f24131c == null) {
            f24131c = new p8();
        }
        return f24131c;
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        f24131c = null;
        this.f24132a = null;
        this.f24133b = false;
    }

    private void a(String str) {
        r4.f().a(c7.a.OCQ_PREVIOUS_USER_ID, str);
        r4.f().a(c7.a.OCQ_USER_ID, this.f24132a);
        CollectorsInfrastructure.getInstance().isOCQUserSetCollector.a(Boolean.valueOf(!this.f24133b));
    }

    private void a(String str, boolean z10) {
        this.f24132a = str;
        this.f24133b = z10;
    }

    public void a(String str, boolean z10, boolean z11) {
        a(str, z10);
        a(z11, false);
    }

    private void a(boolean z10) {
        if (z10) {
            return;
        }
        n5.a().b(new a());
    }

    protected void a(boolean z10, boolean z11) {
        String str;
        if ((this.f24133b || !((str = this.f24132a) == null || str.isEmpty())) && CollectorsInfrastructure.getInstance() != null && CollectorsInfrastructure.getInstance().isInitialized() && c7.b().d() && z10) {
            String str2 = this.f24132a;
            String a10 = r4.f().a(c7.a.OCQ_USER_ID);
            String a11 = r4.f().a(c7.a.OCQ_PREVIOUS_USER_ID);
            if ((str2 != null && str2.equals(a10)) || ((str2 == null || str2.isEmpty()) && a10 == null)) {
                z3.b("new user id is equal to the one is storage");
                return;
            }
            if (str2 == null || str2.isEmpty()) {
                z3.b("new user id is null or empty");
                a(a10);
            } else {
                if (a10 == null && str2.equals(a11)) {
                    z3.b("new user id is equal to previous");
                    a((String) null);
                } else if (!str2.equals(a10)) {
                    z3.b("new user id is not equal to previous");
                    a((String) null);
                    a();
                }
                a(z11);
            }
            this.f24133b = false;
            this.f24132a = null;
        }
    }
}
