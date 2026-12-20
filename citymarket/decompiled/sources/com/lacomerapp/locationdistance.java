package com.lacomerapp;

import com.genexuscore.genexus.common.SdtMaps;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.math.MathContext;

/* loaded from: classes3.dex */
public final class locationdistance extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private BigDecimal f18645i;

    /* renamed from: j, reason: collision with root package name */
    private String f18646j;

    /* renamed from: k, reason: collision with root package name */
    private String f18647k;

    /* renamed from: l, reason: collision with root package name */
    private String f18648l;

    /* renamed from: m, reason: collision with root package name */
    private h2.s f18649m;

    /* renamed from: n, reason: collision with root package name */
    private h2.s f18650n;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal[] f18651o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f18652p;

    public locationdistance(int i10) {
        super(i10, new u0(locationdistance.class), "");
    }

    private void k(String str, String str2, BigDecimal[] bigDecimalArr, String[] strArr) {
        this.f18646j = str;
        this.f18647k = str2;
        this.f18651o = bigDecimalArr;
        this.f18652p = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal[] bigDecimalArr = {h2.k.f28513a};
        String[] strArr = {""};
        j(hVar.k("aGeolocation"), hVar.k("bGeolocation"), bigDecimalArr, strArr);
        hVar.b("Distancia", d0.trim(d0.str(bigDecimalArr[0], 8, 2)));
        hVar.b("cDistancia", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18651o[0] = this.f18645i;
        this.f18652p[0] = this.f18648l;
        h();
        g();
    }

    public void j(String str, String str2, BigDecimal[] bigDecimalArr, String[] strArr) {
        k(str, str2, bigDecimalArr, strArr);
    }

    public void l() {
        this.f18645i = h2.k.f28513a;
        this.f18648l = "";
        this.f18649m = new h2.s();
        this.f18650n = new h2.s();
    }

    protected void m() {
        if (d0.strcmp("", this.f18646j) != 0 && d0.strcmp("", this.f18647k) != 0) {
            this.f18649m = new h2.s(this.f18646j);
            this.f18650n = new h2.s(this.f18647k);
            BigDecimal k10 = new SdtMaps(this.f28598a, this.f28599b).k(this.f18649m, this.f18650n);
            this.f18645i = k10;
            this.f18645i = k10.divide(h2.k.d(1000L), MathContext.DECIMAL128);
        }
        this.f18648l = d0.trim(d0.str(this.f18645i, 8, 2)) + " km";
        i();
    }

    public locationdistance(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
