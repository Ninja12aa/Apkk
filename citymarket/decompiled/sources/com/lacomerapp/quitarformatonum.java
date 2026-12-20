package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class quitarformatonum extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private BigDecimal f19819i;

    /* renamed from: j, reason: collision with root package name */
    private String f19820j;

    /* renamed from: k, reason: collision with root package name */
    private String f19821k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal[] f19822l;

    public quitarformatonum(int i10) {
        super(i10, new u0(quitarformatonum.class), "");
    }

    private void k(String str, BigDecimal[] bigDecimalArr) {
        this.f19820j = str;
        this.f19822l = bigDecimalArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal[] bigDecimalArr = {h2.k.f28513a};
        j(hVar.k("varcharNum"), bigDecimalArr);
        hVar.b("numerosinformato", d0.trim(d0.str(bigDecimalArr[0], 15, 2)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19822l[0] = this.f19819i;
        h();
        g();
    }

    public void j(String str, BigDecimal[] bigDecimalArr) {
        k(str, bigDecimalArr);
    }

    public void l() {
        this.f19819i = h2.k.f28513a;
        this.f19821k = "";
    }

    protected void m() {
        String trim = d0.trim(this.f19820j);
        this.f19821k = trim;
        String strReplace = d0.strReplace(trim, "$", "");
        this.f19821k = strReplace;
        String strReplace2 = d0.strReplace(strReplace, ",", "");
        this.f19821k = strReplace2;
        String trim2 = d0.trim(strReplace2);
        this.f19821k = trim2;
        this.f19819i = h2.g.a0(trim2, ".");
        i();
    }
}
