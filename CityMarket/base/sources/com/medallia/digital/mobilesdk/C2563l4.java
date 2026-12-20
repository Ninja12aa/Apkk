package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2563l4 extends D0<String> {
    public C2563l4(M m10) {
        super(m10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public void a(String str) {
        super.a(str);
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > set user id: ", str));
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24332B;
    }
}
