package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2524f1 extends D0<Boolean> {
    public C2524f1(M m10) {
        super(m10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public void a(Boolean bool) {
        super.a(bool);
        Locale locale = Locale.US;
        J1.b("Collectors > Intercept Disabled : " + bool);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24340J;
    }
}
