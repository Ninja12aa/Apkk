package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2574n3 extends D0<MDSdkFrameworkType> {
    public C2574n3(M m10) {
        super(m10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public void a(MDSdkFrameworkType mDSdkFrameworkType) {
        super.a(mDSdkFrameworkType);
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > set SDK Framework : ", mDSdkFrameworkType.toString()));
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24346P;
    }
}
