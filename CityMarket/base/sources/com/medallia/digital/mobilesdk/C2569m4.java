package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2569m4 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C2569m4 f25113c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25114a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25115b;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m4$a */
    public class a implements MDResultCallback {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onError(MDExternalError mDExternalError) {
            StringBuilder sb2 = new StringBuilder("OCQValidationRules failed ");
            sb2.append(mDExternalError != null ? mDExternalError.getMessage() : "");
            J1.c(sb2.toString());
        }

        @Override // com.medallia.digital.mobilesdk.MDResultCallback
        public void onSuccess() {
            J1.b("OCQValidationRules success after set user id");
        }
    }

    private void a() {
        C2541i0 c2541i0A = C2541i0.a();
        A.a aVar = A.a.QuarantineRule;
        if (c2541i0A.c(aVar) > 0) {
            C2541i0.a().a(aVar);
        }
        C2638z3.b().b(C2638z3.a.C_UUID, (String) null);
        C2638z3.b().b(C2638z3.a.OCQ_UUID_URL, (String) null);
        CollectorsInfrastructure.getInstance().isOCQRulesValidCollector.a(Boolean.FALSE);
    }

    private void a(String str) {
        C2561l2.c().a(C2638z3.a.OCQ_PREVIOUS_USER_ID, str);
        C2561l2.c().a(C2638z3.a.OCQ_USER_ID, this.f25114a);
        CollectorsInfrastructure.getInstance().isOCQUserSetCollector.a(Boolean.valueOf(!this.f25115b));
    }

    private void a(String str, boolean z10) {
        this.f25114a = str;
        this.f25115b = z10;
    }

    private void a(boolean z10) {
        if (z10) {
            return;
        }
        I2.a().b(new a());
    }

    public static C2569m4 b() {
        if (f25113c == null) {
            f25113c = new C2569m4();
        }
        return f25113c;
    }

    public void a(String str, boolean z10, boolean z11) {
        a(str, z10);
        a(z11, false);
    }

    public void a(boolean z10, boolean z11) {
        String str;
        if ((this.f25115b || !((str = this.f25114a) == null || str.isEmpty())) && CollectorsInfrastructure.getInstance() != null && CollectorsInfrastructure.getInstance().isInitialized() && C2638z3.b().d() && z10) {
            String str2 = this.f25114a;
            String strA = C2561l2.c().a(C2638z3.a.OCQ_USER_ID);
            String strA2 = C2561l2.c().a(C2638z3.a.OCQ_PREVIOUS_USER_ID);
            if ((str2 != null && str2.equals(strA)) || ((str2 == null || str2.isEmpty()) && strA == null)) {
                J1.b("new user id is equal to the one is storage");
                return;
            }
            if (str2 == null || str2.isEmpty()) {
                J1.b("new user id is null or empty");
                a(strA);
            } else if (strA == null && str2.equals(strA2)) {
                J1.b("new user id is equal to previous");
                a((String) null);
                a(z11);
            } else if (!str2.equals(strA)) {
                J1.b("new user id is not equal to previous");
                a((String) null);
                a();
                a(z11);
            }
            this.f25115b = false;
            this.f25114a = null;
        }
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        f25113c = null;
        this.f25114a = null;
        this.f25115b = false;
    }
}
