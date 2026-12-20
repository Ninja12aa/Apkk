package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class U3 extends A0<Long> implements A1.g {
    public U3(M m10) {
        super(m10);
    }

    @Override // com.medallia.digital.mobilesdk.A1.g
    public void a(long j10) {
        a(Long.valueOf(j10));
        Locale locale = Locale.US;
        J1.b(E.z.j(j10, "Collectors > Time in background was: "));
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24337G;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        try {
            A1.b().a(this);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            A1.b().b(this);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long j() {
        return f();
    }

    @Override // com.medallia.digital.mobilesdk.L
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long f() {
        if (super.f() == null) {
            return 0L;
        }
        return (Long) super.f();
    }

    public void p() {
        a(0L);
    }
}
