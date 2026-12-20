package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class actualizarmonederosaldo extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f17101i;

    /* renamed from: j, reason: collision with root package name */
    private short f17102j;

    /* renamed from: k, reason: collision with root package name */
    private short f17103k;

    /* renamed from: l, reason: collision with root package name */
    private short f17104l;

    /* renamed from: m, reason: collision with root package name */
    private int f17105m;

    /* renamed from: n, reason: collision with root package name */
    private String f17106n;

    /* renamed from: o, reason: collision with root package name */
    private String f17107o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f17108p;

    /* renamed from: q, reason: collision with root package name */
    private short[] f17109q;

    /* renamed from: r, reason: collision with root package name */
    private short[] f17110r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f17111s;

    /* renamed from: t, reason: collision with root package name */
    private SdtClienteMonedero f17112t;

    /* renamed from: u, reason: collision with root package name */
    private SdtClienteMonedero_Promocion f17113u;

    public actualizarmonederosaldo(int i10) {
        super(i10, new u0(actualizarmonederosaldo.class), "");
    }

    private void k(SdtClienteMonedero sdtClienteMonedero, short s10, short s11, String[] strArr, short[] sArr, short[] sArr2, String[] strArr2) {
        this.f17112t = sdtClienteMonedero;
        this.f17101i = s10;
        this.f17102j = s11;
        this.f17108p = strArr;
        this.f17109q = sArr;
        this.f17110r = sArr2;
        this.f17111s = strArr2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtClienteMonedero sdtClienteMonedero = new SdtClienteMonedero();
        String[] strArr = {""};
        short[] sArr = {0};
        short[] sArr2 = {0};
        String[] strArr2 = {""};
        b2.d dVar = (b2.d) hVar.a("ClienteMonedero");
        if (dVar != null) {
            sdtClienteMonedero.entitytosdt(dVar);
        }
        j(sdtClienteMonedero, (short) d0.lval(hVar.k("TimbresUsados")), (short) d0.lval(hVar.k("Casilla")), strArr, sArr, sArr2, strArr2);
        hVar.b("Monedero", d0.trim(strArr[0]));
        hVar.b("Timbres", d0.trim(d0.str(sArr[0], 4, 0)));
        hVar.b("TimbresRestantes", d0.trim(d0.str(sArr2[0], 4, 0)));
        hVar.b("PromocionDescripcion", d0.trim(strArr2[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17108p[0] = this.f17106n;
        this.f17109q[0] = this.f17103k;
        this.f17110r[0] = this.f17104l;
        this.f17111s[0] = this.f17107o;
        h();
        g();
    }

    public void j(SdtClienteMonedero sdtClienteMonedero, short s10, short s11, String[] strArr, short[] sArr, short[] sArr2, String[] strArr2) {
        k(sdtClienteMonedero, s10, s11, strArr, sArr, sArr2, strArr2);
    }

    public void l() {
        this.f17106n = "";
        this.f17107o = "";
        this.f17113u = new SdtClienteMonedero_Promocion(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f17106n = this.f17112t.getgxTv_SdtClienteMonedero_Monedero();
        this.f17105m = 1;
        while (true) {
            if (this.f17105m > this.f17112t.getgxTv_SdtClienteMonedero_Promociones().size()) {
                break;
            }
            SdtClienteMonedero_Promocion sdtClienteMonedero_Promocion = (SdtClienteMonedero_Promocion) this.f17112t.getgxTv_SdtClienteMonedero_Promociones().elementAt(this.f17105m - 1);
            this.f17113u = sdtClienteMonedero_Promocion;
            if (sdtClienteMonedero_Promocion.getgxTv_SdtClienteMonedero_Promocion_Promocionid() == this.f17102j) {
                this.f17107o = this.f17113u.getgxTv_SdtClienteMonedero_Promocion_Promociondescripcion();
                this.f17104l = (short) (this.f17113u.getgxTv_SdtClienteMonedero_Promocion_Timbres() - this.f17101i);
                this.f17103k = this.f17113u.getgxTv_SdtClienteMonedero_Promocion_Timbres();
                break;
            }
            this.f17105m++;
        }
        i();
    }
}
