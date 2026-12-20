package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdatencion_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private SdtSDAtencion_Level_DetailSdt[] C;
    private b2.b D;
    private h2.p E;
    private h2.p F;
    private SdtSDAtencion_Level_DetailSdt G;

    /* renamed from: i, reason: collision with root package name */
    private short f20548i;

    /* renamed from: j, reason: collision with root package name */
    private int f20549j;

    /* renamed from: k, reason: collision with root package name */
    private int f20550k;

    /* renamed from: l, reason: collision with root package name */
    private long f20551l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f20552m;

    /* renamed from: n, reason: collision with root package name */
    private String f20553n;

    /* renamed from: o, reason: collision with root package name */
    private String f20554o;

    /* renamed from: p, reason: collision with root package name */
    private String f20555p;

    /* renamed from: q, reason: collision with root package name */
    private String f20556q;

    /* renamed from: r, reason: collision with root package name */
    private String f20557r;

    /* renamed from: s, reason: collision with root package name */
    private String f20558s;

    /* renamed from: t, reason: collision with root package name */
    private String f20559t;

    /* renamed from: u, reason: collision with root package name */
    private String f20560u;

    /* renamed from: v, reason: collision with root package name */
    private String f20561v;

    /* renamed from: w, reason: collision with root package name */
    private String f20562w;

    /* renamed from: x, reason: collision with root package name */
    private String f20563x;

    /* renamed from: y, reason: collision with root package name */
    private String f20564y;

    /* renamed from: z, reason: collision with root package name */
    private String f20565z;

    public sdatencion_level_detail(int i10) {
        super(i10, new u0(sdatencion_level_detail.class), "");
    }

    private void k(String str, long j10, int i10, SdtSDAtencion_Level_DetailSdt[] sdtSDAtencion_Level_DetailSdtArr) {
        this.f20556q = str;
        this.f20551l = j10;
        this.f20549j = i10;
        this.C = sdtSDAtencion_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDAtencion_Level_DetailSdt[] sdtSDAtencion_Level_DetailSdtArr = {new SdtSDAtencion_Level_DetailSdt()};
        j(hVar.k("Aux_Pgmname"), d0.lval(hVar.k("PedidoId")), (int) d0.lval(hVar.k("gxid")), sdtSDAtencion_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDAtencion_Level_Detail", null);
        SdtSDAtencion_Level_DetailSdt sdtSDAtencion_Level_DetailSdt = sdtSDAtencion_Level_DetailSdtArr[0];
        if (sdtSDAtencion_Level_DetailSdt != null) {
            sdtSDAtencion_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.C[0] = this.G;
        h();
        g();
    }

    public void j(String str, long j10, int i10, SdtSDAtencion_Level_DetailSdt[] sdtSDAtencion_Level_DetailSdtArr) {
        k(str, j10, i10, sdtSDAtencion_Level_DetailSdtArr);
    }

    public void l() {
        this.G = new SdtSDAtencion_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20553n = "";
        this.D = b2.a.f5233a.k();
        this.f20554o = "";
        this.f20557r = "";
        this.E = new h2.p(SdtSDTHistorialSF_SDTHistorialSFItem.class, "SDTHistorialSFItem", "LaComerApp_PerfHorario", this.f28598a);
        this.F = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20558s = "";
        this.B = "";
        this.f20559t = "";
        this.f20552m = h2.k.f28513a;
        this.f20560u = "";
        this.f20561v = "";
        this.f20562w = "";
        this.f20563x = "";
        this.f20564y = "";
        this.f20565z = "";
        this.A = "";
        this.f20555p = "SDAtencion";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20549j, 8, 0);
        this.f20553n = str;
        if (d0.strcmp(this.D.b(str), "") == 0) {
            if (this.f20551l > 0) {
                this.f20554o = "PEDIDO " + d0.trim(d0.str(this.f20551l, 10, 0));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f20557r);
                sb2.append(d0.strcmp(this.f20557r, "") == 0 ? "" : ", ");
                sb2.append("[\"Txttitulo2\",\"Caption\",\"");
                sb2.append(d0.encodeJSON(this.f20554o));
                sb2.append("\"]");
                this.f20557r = sb2.toString();
            }
            this.D.c(this.f20553n, "true");
        }
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Sdthistorialsf(this.E);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Sdtsugerenciabusqueda(this.F);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Totalarticulos(this.f20548i);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Sucursalnombre(this.f20558s);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Flechaseleccion(this.B);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Flechaseleccion_gxi(this.f20559t);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Importetotal(this.f20552m);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Titulo(this.f20560u);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Descripcionmensaje(this.f20561v);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Campobusqueda(this.f20562w);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Timercarrito(this.f20550k);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Etiquetasjson(this.f20563x);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Historialjson(this.f20564y);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Formatoseleccionado(this.f20565z);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Menuseccion(this.A);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Aux_pgmname(this.f20556q);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Pedidoid(this.f20551l);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Pgmname(this.f20555p);
        this.G.setgxTv_SdtSDAtencion_Level_DetailSdt_Gxdynprop("[ " + this.f20557r + " ]");
        this.f20557r = "";
        i();
    }
}
