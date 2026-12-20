package com.medallia.digital.mobilesdk;

import android.telephony.TelephonyManager;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class i5 extends w5<String> {

    /* renamed from: k, reason: collision with root package name */
    private static final String f23655k = "UNKNOWN";

    protected i5(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        TelephonyManager j10 = this.f24722g.j();
        if (j10 != null) {
            return j10.getSimOperatorName() == null ? f23655k : j10.getSimOperatorName();
        }
        z3.c("TelephonyManager memory is not available");
        return f23655k;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24298i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format(Locale.US, "Collectors > Network carrier : %s", s10));
        return s10;
    }
}
