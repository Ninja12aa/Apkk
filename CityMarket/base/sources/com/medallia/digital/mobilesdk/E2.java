package com.medallia.digital.mobilesdk;

import android.telephony.TelephonyManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class E2 extends R2<String> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f23492k = "UNKNOWN";

    public E2(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        TelephonyManager telephonyManagerK = this.f24278g.k();
        if (telephonyManagerK != null) {
            return telephonyManagerK.getNetworkOperatorName() == null ? "UNKNOWN" : telephonyManagerK.getNetworkOperatorName();
        }
        J1.c("TelephonyManager memory is not available");
        return "UNKNOWN";
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24361h;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > Network provider : ", strS));
        return strS;
    }
}
