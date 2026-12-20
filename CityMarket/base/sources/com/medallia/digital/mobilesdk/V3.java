package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class V3 extends A0<Long> implements A1.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f24412g;

    public V3(M m10) {
        super(m10);
        this.f24412g = Long.valueOf(System.currentTimeMillis());
        J1.b("timeInCurrentForeground field set: " + this.f24412g);
    }

    private Long p() {
        if (this.f24412g == null || !h()) {
            return null;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f24412g.longValue());
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public /* bridge */ /* synthetic */ void a(N n10) {
        super.a(n10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24349S;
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

    public B o() {
        return new B(f() != null ? f().toString() : "null", GroupType.collector, d(), g(), e());
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        this.f24412g = null;
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
        this.f24412g = Long.valueOf(System.currentTimeMillis());
        J1.b("TimeInCurrentForeground value set: " + this.f24412g);
    }

    @Override // com.medallia.digital.mobilesdk.L
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Long f() {
        Long lP = p();
        Locale locale = Locale.US;
        J1.b("Collectors > TimeInCurrentForeground : " + lP);
        a(lP);
        return lP;
    }
}
