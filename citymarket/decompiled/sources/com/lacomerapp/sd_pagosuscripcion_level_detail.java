package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_pagosuscripcion_level_detail extends y implements b2.g {
    private h2.p A;
    private SdtcSuscripciones B;
    private Sdtsd_PagoSuscripcion_Level_DetailSdt C;

    /* renamed from: i, reason: collision with root package name */
    private int f20295i;

    /* renamed from: j, reason: collision with root package name */
    private int f20296j;

    /* renamed from: k, reason: collision with root package name */
    private int f20297k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20298l;

    /* renamed from: m, reason: collision with root package name */
    private String f20299m;

    /* renamed from: n, reason: collision with root package name */
    private String f20300n;

    /* renamed from: o, reason: collision with root package name */
    private String f20301o;

    /* renamed from: p, reason: collision with root package name */
    private String f20302p;

    /* renamed from: q, reason: collision with root package name */
    private String f20303q;

    /* renamed from: r, reason: collision with root package name */
    private String f20304r;

    /* renamed from: s, reason: collision with root package name */
    private String f20305s;

    /* renamed from: t, reason: collision with root package name */
    private String f20306t;

    /* renamed from: u, reason: collision with root package name */
    private String f20307u;

    /* renamed from: v, reason: collision with root package name */
    private String f20308v;

    /* renamed from: w, reason: collision with root package name */
    private String f20309w;

    /* renamed from: x, reason: collision with root package name */
    private Sdtsd_PagoSuscripcion_Level_DetailSdt[] f20310x;

    /* renamed from: y, reason: collision with root package name */
    private b0 f20311y;

    /* renamed from: z, reason: collision with root package name */
    private h2.p f20312z;

    public sd_pagosuscripcion_level_detail(int i10) {
        super(i10, new u0(sd_pagosuscripcion_level_detail.class), "");
    }

    private void k(String str, int i10, Sdtsd_PagoSuscripcion_Level_DetailSdt[] sdtsd_PagoSuscripcion_Level_DetailSdtArr) {
        this.f20300n = str;
        this.f20295i = i10;
        this.f20310x = sdtsd_PagoSuscripcion_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsd_PagoSuscripcion_Level_DetailSdt[] sdtsd_PagoSuscripcion_Level_DetailSdtArr = {new Sdtsd_PagoSuscripcion_Level_DetailSdt()};
        j(hVar.k("SeleccionMembresiaJSON"), (int) d0.lval(hVar.k("gxid")), sdtsd_PagoSuscripcion_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sd_PagoSuscripcion_Level_Detail", null);
        Sdtsd_PagoSuscripcion_Level_DetailSdt sdtsd_PagoSuscripcion_Level_DetailSdt = sdtsd_PagoSuscripcion_Level_DetailSdtArr[0];
        if (sdtsd_PagoSuscripcion_Level_DetailSdt != null) {
            sdtsd_PagoSuscripcion_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20310x[0] = this.C;
        h();
        g();
    }

    public void j(String str, int i10, Sdtsd_PagoSuscripcion_Level_DetailSdt[] sdtsd_PagoSuscripcion_Level_DetailSdtArr) {
        k(str, i10, sdtsd_PagoSuscripcion_Level_DetailSdtArr);
    }

    public void l() {
        this.C = new Sdtsd_PagoSuscripcion_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20311y = new b0(String.class, "internal", "");
        this.f20312z = new h2.p(Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem.class, "sdt_OpcionesPagoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.A = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20301o = "";
        this.f20309w = "";
        this.f20302p = "";
        this.f20298l = h2.k.f28513a;
        this.f20303q = "";
        this.B = new SdtcSuscripciones(this.f28598a, this.f28599b);
        this.f20304r = "";
        this.f20305s = "";
        this.f20306t = "";
        this.f20307u = "";
        this.f20308v = "";
        this.f20299m = "sd_PagoSuscripcion";
    }

    protected void m() {
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Cbeneficios(this.f20311y);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdt_opcionespago(this.f20312z);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sdtsugerenciabusqueda(this.A);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Totalarticulos(this.f20296j);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Sucursalnombre(this.f20301o);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Flechaseleccion(this.f20309w);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Flechaseleccion_gxi(this.f20302p);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Importetotal(this.f20298l);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Titulo(this.f20303q);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Csuscripciones(this.B);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Component(this.f20304r);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Descripcionmensaje(this.f20305s);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Campobusqueda(this.f20306t);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Timercarrito(this.f20297k);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Formatoseleccionado(this.f20307u);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Menuseccion(this.f20308v);
        this.C.setgxTv_Sdtsd_PagoSuscripcion_Level_DetailSdt_Pgmname(this.f20299m);
        i();
    }
}
