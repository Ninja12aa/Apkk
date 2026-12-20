package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class a8 extends w5<String> {
    protected a8(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        try {
            return this.f24722g.b().getTimeZone().getDisplayName(false, 0);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24300k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format(Locale.US, "Collectors > Timezone : %s", s10));
        return s10;
    }
}
