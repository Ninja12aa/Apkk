package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.q3;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class x7 extends u1<Long> implements q3.g {
    protected x7(n0 n0Var) {
        super(n0Var);
    }

    @Override // com.medallia.digital.mobilesdk.q3.g
    public void a(long j10) {
        a((x7) Long.valueOf(j10));
        z3.b(String.format(Locale.US, "Collectors > Time in background was: %d", Long.valueOf(j10)));
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.H;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        try {
            q3.b().a(this);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            q3.b().b(this);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.u1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long j() {
        return f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.m0
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long f() {
        if (super.f() == null) {
            return 0L;
        }
        return (Long) super.f();
    }

    protected void p() {
        a((x7) 0L);
    }
}
