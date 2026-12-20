package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.q3;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class z7 extends u1<Long> implements q3.h, q3.g {

    /* renamed from: g, reason: collision with root package name */
    private Long f24838g;

    protected z7(n0 n0Var) {
        super(n0Var);
        this.f24838g = Long.valueOf(System.currentTimeMillis());
    }

    private Long p() {
        if (this.f24838g == null || !h()) {
            return null;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f24838g.longValue());
    }

    @Override // com.medallia.digital.mobilesdk.q3.g
    public void a(long j10) {
        this.f24838g = Long.valueOf(this.f24838g.longValue() + j10);
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.I;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        try {
            q3.b().a((q3.g) this);
            q3.b().a((q3.h) this);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            q3.b().b((q3.g) this);
            q3.b().b((q3.h) this);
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

    protected b0 o() {
        return new b0(f().toString(), GroupType.collector, d(), g(), e());
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onBackground() {
        a((z7) f());
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onForeground() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.m0
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Long f() {
        Long p10 = p();
        z3.b(String.format(Locale.US, "Collectors > Time in foreground: %d", p10));
        return p10;
    }

    protected void r() {
        this.f24838g = Long.valueOf(System.currentTimeMillis());
    }
}
