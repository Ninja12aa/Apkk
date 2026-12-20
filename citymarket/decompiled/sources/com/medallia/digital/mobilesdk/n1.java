package com.medallia.digital.mobilesdk;

import android.graphics.Point;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class n1 extends w5<String> {
    protected n1(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        Point e10 = this.f24722g.e();
        if (e10 == null) {
            e10 = new Point();
        }
        return String.format(Locale.US, "%d*%d", Integer.valueOf(e10.x), Integer.valueOf(e10.y));
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24292c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format("Collectors > Resolution: %s", s10));
        return s10;
    }
}
