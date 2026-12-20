package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class servobtenerpromocionesconcodigo extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f22532i;

    /* renamed from: j, reason: collision with root package name */
    private long f22533j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f22534k;

    /* renamed from: l, reason: collision with root package name */
    private String f22535l;

    /* renamed from: m, reason: collision with root package name */
    private String f22536m;

    /* renamed from: n, reason: collision with root package name */
    private String f22537n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p[] f22538o;

    /* renamed from: p, reason: collision with root package name */
    private boolean[] f22539p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p f22540q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p f22541r;

    /* renamed from: s, reason: collision with root package name */
    private SdtsdtPromocionEnvioGratis_Promocion f22542s;

    public servobtenerpromocionesconcodigo(int i10) {
        super(i10, new u0(servobtenerpromocionesconcodigo.class), "");
    }

    private void k(String str, String str2, long j10, String str3, h2.p[] pVarArr, boolean[] zArr) {
        this.f22535l = str;
        this.f22536m = str2;
        this.f22533j = j10;
        this.f22537n = str3;
        this.f22538o = pVarArr;
        this.f22539p = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a)};
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteId")), hVar.k("Json"), pVarArr, zArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtPromocionEnvioGratis_Promocion sdtsdtPromocionEnvioGratis_Promocion = (SdtsdtPromocionEnvioGratis_Promocion) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPromocionEnvioGratis.Promocion", null, f10);
                sdtsdtPromocionEnvioGratis_Promocion.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtPromocionEnvioGratis", f10);
        hVar.b("ExistenPromociones", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22538o[0] = this.f22540q;
        this.f22539p[0] = this.f22534k;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, h2.p[] pVarArr, boolean[] zArr) {
        k(str, str2, j10, str3, pVarArr, zArr);
    }

    public void l() {
        this.f22540q = new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.f22541r = new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.f22542s = new SdtsdtPromocionEnvioGratis_Promocion(this.f28598a, this.f28599b);
    }

    protected void m() {
        if (d0.strcmp("", this.f22537n) != 0) {
            this.f22541r.H(this.f22537n, null);
            this.f22532i = 1;
            while (this.f22532i <= this.f22541r.size()) {
                SdtsdtPromocionEnvioGratis_Promocion sdtsdtPromocionEnvioGratis_Promocion = (SdtsdtPromocionEnvioGratis_Promocion) this.f22541r.elementAt(this.f22532i - 1);
                this.f22542s = sdtsdtPromocionEnvioGratis_Promocion;
                if (sdtsdtPromocionEnvioGratis_Promocion.getgxTv_SdtsdtPromocionEnvioGratis_Promocion_Concupon()) {
                    this.f22540q.l(this.f22542s, 0);
                }
                this.f22532i++;
            }
            if (this.f22540q.size() != 0) {
                this.f22534k = true;
                i();
            }
        }
        this.f22534k = false;
        i();
    }

    public servobtenerpromocionesconcodigo(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
