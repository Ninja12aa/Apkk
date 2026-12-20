package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.q3;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
public class y7 extends u1<Long> implements q3.h {

    /* renamed from: g, reason: collision with root package name */
    private Long f24809g;

    protected y7(n0 n0Var) {
        super(n0Var);
        this.f24809g = Long.valueOf(System.currentTimeMillis());
        z3.b("timeInCurrentForeground field set: " + this.f24809g);
    }

    private Long p() {
        if (this.f24809g == null || !h()) {
            return null;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f24809g.longValue());
    }

    @Override // com.medallia.digital.mobilesdk.u1
    public /* bridge */ /* synthetic */ void a(o0 o0Var) {
        super.a(o0Var);
    }

    @Override // com.medallia.digital.mobilesdk.m0
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.U;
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

    protected b0 o() {
        return new b0(f() != null ? f().toString() : com.google.maps.android.BuildConfig.TRAVIS, GroupType.collector, d(), g(), e());
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onBackground() {
        this.f24809g = null;
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onForeground() {
        this.f24809g = Long.valueOf(System.currentTimeMillis());
        z3.b("TimeInCurrentForeground value set: " + this.f24809g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.m0
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Long f() {
        Long p10 = p();
        z3.b(String.format(Locale.US, "Collectors > TimeInCurrentForeground : %d", p10));
        a((y7) p10);
        return p10;
    }
}
