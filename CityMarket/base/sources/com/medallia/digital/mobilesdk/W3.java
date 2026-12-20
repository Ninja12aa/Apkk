package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class W3 extends A0<Long> implements A1.h, A1.g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f24426g;

    public W3(M m10) {
        super(m10);
        this.f24426g = Long.valueOf(System.currentTimeMillis());
    }

    private Long p() {
        if (this.f24426g == null || !h()) {
            return null;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f24426g.longValue());
    }

    @Override // com.medallia.digital.mobilesdk.A1.g
    public void a(long j10) {
        this.f24426g = Long.valueOf(this.f24426g.longValue() + j10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24338H;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        try {
            A1.b().a((A1.g) this);
            A1.b().a((A1.h) this);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            A1.b().b((A1.g) this);
            A1.b().b((A1.h) this);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long j() {
        return f();
    }

    public B o() {
        return new B(f().toString(), GroupType.collector, d(), g(), e());
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        a(f());
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
    }

    @Override // com.medallia.digital.mobilesdk.L
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Long f() {
        Long lP = p();
        Locale locale = Locale.US;
        J1.b("Collectors > Time in foreground: " + lP);
        return lP;
    }

    public void r() {
        this.f24426g = Long.valueOf(System.currentTimeMillis());
    }
}
