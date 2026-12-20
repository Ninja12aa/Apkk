package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdcuerpoaltatarjeta_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f20688i;

    /* renamed from: j, reason: collision with root package name */
    private byte f20689j;

    /* renamed from: k, reason: collision with root package name */
    private byte f20690k;

    /* renamed from: l, reason: collision with root package name */
    private short f20691l;

    /* renamed from: m, reason: collision with root package name */
    private int f20692m;

    /* renamed from: n, reason: collision with root package name */
    private String f20693n;

    /* renamed from: o, reason: collision with root package name */
    private String f20694o;

    /* renamed from: p, reason: collision with root package name */
    private String f20695p;

    /* renamed from: q, reason: collision with root package name */
    private String f20696q;

    /* renamed from: r, reason: collision with root package name */
    private String f20697r;

    /* renamed from: s, reason: collision with root package name */
    private String f20698s;

    /* renamed from: t, reason: collision with root package name */
    private SdtSDCuerpoAltaTarjeta_Level_DetailSdt[] f20699t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSDCuerpoAltaTarjeta_Level_DetailSdt f20700u;

    public sdcuerpoaltatarjeta_level_detail(int i10) {
        super(i10, new u0(sdcuerpoaltatarjeta_level_detail.class), "");
    }

    private void k(byte b10, int i10, SdtSDCuerpoAltaTarjeta_Level_DetailSdt[] sdtSDCuerpoAltaTarjeta_Level_DetailSdtArr) {
        this.f20688i = b10;
        this.f20692m = i10;
        this.f20699t = sdtSDCuerpoAltaTarjeta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDCuerpoAltaTarjeta_Level_DetailSdt[] sdtSDCuerpoAltaTarjeta_Level_DetailSdtArr = {new SdtSDCuerpoAltaTarjeta_Level_DetailSdt()};
        j((byte) d0.lval(hVar.k("TipoTarjeta")), (int) d0.lval(hVar.k("gxid")), sdtSDCuerpoAltaTarjeta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDCuerpoAltaTarjeta_Level_Detail", null);
        SdtSDCuerpoAltaTarjeta_Level_DetailSdt sdtSDCuerpoAltaTarjeta_Level_DetailSdt = sdtSDCuerpoAltaTarjeta_Level_DetailSdtArr[0];
        if (sdtSDCuerpoAltaTarjeta_Level_DetailSdt != null) {
            sdtSDCuerpoAltaTarjeta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20699t[0] = this.f20700u;
        h();
        g();
    }

    public void j(byte b10, int i10, SdtSDCuerpoAltaTarjeta_Level_DetailSdt[] sdtSDCuerpoAltaTarjeta_Level_DetailSdtArr) {
        k(b10, i10, sdtSDCuerpoAltaTarjeta_Level_DetailSdtArr);
    }

    public void l() {
        this.f20700u = new SdtSDCuerpoAltaTarjeta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20694o = "";
        this.f20695p = "";
        this.f20698s = "";
        this.f20696q = "";
        this.f20697r = "";
        this.f20693n = "";
        this.f20693n = d0.time();
        this.f20693n = d0.time();
    }

    protected void m() {
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Nombre(this.f20694o);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Numerotarjeta(this.f20695p);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Imagentarjeta(this.f20698s);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Imagentarjeta_gxi(this.f20696q);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Mes(this.f20689j);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Anio(this.f20690k);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Cvv(this.f20697r);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Timer(this.f20691l);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Tipotarjeta(this.f20688i);
        this.f20700u.setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Time(this.f20693n);
        i();
    }
}
