package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class obtenertotal extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private BigDecimal f19284i;

    /* renamed from: j, reason: collision with root package name */
    private BigDecimal f19285j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f19286k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal[] f19287l;

    public obtenertotal(int i10) {
        super(i10, new u0(obtenertotal.class), "");
    }

    private void k(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal[] bigDecimalArr) {
        this.f19284i = bigDecimal;
        this.f19285j = bigDecimal2;
        this.f19287l = bigDecimalArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal[] bigDecimalArr = {h2.k.f28513a};
        j(h2.k.f(hVar.k("CostoEnvio")), h2.k.f(hVar.k("Total")), bigDecimalArr);
        hVar.b("TotalPedido", d0.trim(d0.str(bigDecimalArr[0], 18, 2)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19287l[0] = this.f19286k;
        h();
        g();
    }

    public void j(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal[] bigDecimalArr) {
        k(bigDecimal, bigDecimal2, bigDecimalArr);
    }

    public void l() {
        this.f19286k = h2.k.f28513a;
    }

    protected void m() {
        this.f19286k = this.f19285j.add(this.f19284i);
        i();
    }
}
