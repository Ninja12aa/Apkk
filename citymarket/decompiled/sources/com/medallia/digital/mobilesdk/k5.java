package com.medallia.digital.mobilesdk;

import android.telephony.TelephonyManager;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class k5 extends w5<String> {

    /* renamed from: k, reason: collision with root package name */
    private static final String f23767k = "UNKNOWN";

    protected k5(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        TelephonyManager j10 = this.f24722g.j();
        if (j10 != null) {
            return j10.getNetworkOperatorName() == null ? f23767k : j10.getNetworkOperatorName();
        }
        z3.c("TelephonyManager memory is not available");
        return f23767k;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24297h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format(Locale.US, "Collectors > Network provider : %s", s10));
        return s10;
    }
}
