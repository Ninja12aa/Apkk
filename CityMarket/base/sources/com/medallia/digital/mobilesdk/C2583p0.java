package com.medallia.digital.mobilesdk;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2583p0 extends R2<String> {
    public C2583p0(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String r() {
        C2638z3 c2638z3J = this.f24278g.j();
        if (c2638z3J == null) {
            J1.c("Storage is null");
            return null;
        }
        C2638z3.a aVar = C2638z3.a.DEVICE_ID;
        String strA = c2638z3J.a(aVar, (String) null);
        if (strA != null) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        c2638z3J.b(aVar, string);
        return string;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24367n;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strR = r();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > Device id : ", strR));
        return strR;
    }
}
