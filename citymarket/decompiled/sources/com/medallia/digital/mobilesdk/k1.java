package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes3.dex */
class k1 extends w5<String> {
    protected k1(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String r() {
        c7 i10 = this.f24722g.i();
        if (i10 == null) {
            z3.c("Storage is null");
            return null;
        }
        c7.a aVar = c7.a.DEVICE_ID;
        String a10 = i10.a(aVar, (String) null);
        if (a10 != null) {
            return a10;
        }
        String uuid = UUID.randomUUID().toString();
        i10.b(aVar, uuid);
        return uuid;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24303n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public String j() {
        String r10 = r();
        z3.b(String.format(Locale.US, "Collectors > Device id : %s", r10));
        return r10;
    }
}
