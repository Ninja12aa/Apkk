package com.medallia.digital.mobilesdk;

import android.graphics.Point;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2600s0 extends R2<String> {
    public C2600s0(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        Point pointE = this.f24278g.e();
        if (pointE == null) {
            pointE = new Point();
        }
        Locale locale = Locale.US;
        return pointE.x + "*" + pointE.y;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24356c;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        J1.b(B.l.k("Collectors > Resolution: ", strS));
        return strS;
    }
}
