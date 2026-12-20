package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdplantillaloginbio_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private SdtSDPlantillaLoginBio_Level_DetailSdt[] G;
    private h2.p H;
    private SdtSDPlantillaLoginBio_Level_DetailSdt I;

    /* renamed from: i, reason: collision with root package name */
    private short f21650i;

    /* renamed from: j, reason: collision with root package name */
    private short f21651j;

    /* renamed from: k, reason: collision with root package name */
    private int f21652k;

    /* renamed from: l, reason: collision with root package name */
    private int f21653l;

    /* renamed from: m, reason: collision with root package name */
    private int f21654m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f21655n;

    /* renamed from: o, reason: collision with root package name */
    private String f21656o;

    /* renamed from: p, reason: collision with root package name */
    private String f21657p;

    /* renamed from: q, reason: collision with root package name */
    private String f21658q;

    /* renamed from: r, reason: collision with root package name */
    private String f21659r;

    /* renamed from: s, reason: collision with root package name */
    private String f21660s;

    /* renamed from: t, reason: collision with root package name */
    private String f21661t;

    /* renamed from: u, reason: collision with root package name */
    private String f21662u;

    /* renamed from: v, reason: collision with root package name */
    private String f21663v;

    /* renamed from: w, reason: collision with root package name */
    private String f21664w;

    /* renamed from: x, reason: collision with root package name */
    private String f21665x;

    /* renamed from: y, reason: collision with root package name */
    private String f21666y;

    /* renamed from: z, reason: collision with root package name */
    private String f21667z;

    public sdplantillaloginbio_level_detail(int i10) {
        super(i10, new u0(sdplantillaloginbio_level_detail.class), "");
    }

    private void k(String str, int i10, SdtSDPlantillaLoginBio_Level_DetailSdt[] sdtSDPlantillaLoginBio_Level_DetailSdtArr) {
        this.f21657p = str;
        this.f21652k = i10;
        this.G = sdtSDPlantillaLoginBio_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaLoginBio_Level_DetailSdt[] sdtSDPlantillaLoginBio_Level_DetailSdtArr = {new SdtSDPlantillaLoginBio_Level_DetailSdt()};
        j(hVar.k("Origen"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaLoginBio_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaLoginBio_Level_Detail", null);
        SdtSDPlantillaLoginBio_Level_DetailSdt sdtSDPlantillaLoginBio_Level_DetailSdt = sdtSDPlantillaLoginBio_Level_DetailSdtArr[0];
        if (sdtSDPlantillaLoginBio_Level_DetailSdt != null) {
            sdtSDPlantillaLoginBio_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.G[0] = this.I;
        h();
        g();
    }

    public void j(String str, int i10, SdtSDPlantillaLoginBio_Level_DetailSdt[] sdtSDPlantillaLoginBio_Level_DetailSdtArr) {
        k(str, i10, sdtSDPlantillaLoginBio_Level_DetailSdtArr);
    }

    public void l() {
        this.I = new SdtSDPlantillaLoginBio_Level_DetailSdt(this.f28598a, this.f28599b);
        this.H = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21658q = "";
        this.D = "";
        this.f21659r = "";
        this.f21655n = h2.k.f28513a;
        this.f21660s = "";
        this.E = "";
        this.f21661t = "";
        this.f21662u = "";
        this.f21663v = "";
        this.f21664w = "";
        this.f21665x = "";
        this.F = "";
        this.f21666y = "";
        this.f21667z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.f21656o = "SDPlantillaLoginBio";
    }

    protected void m() {
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Sdtsugerenciabusqueda(this.H);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Totalarticulos(this.f21653l);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Sucursalnombre(this.f21658q);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Flechaseleccion(this.D);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Flechaseleccion_gxi(this.f21659r);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Importetotal(this.f21655n);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Titulo(this.f21660s);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Logoimage(this.E);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Logoimage_gxi(this.f21661t);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Usuario(this.f21662u);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_User_email_mask(this.f21663v);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Clave(this.f21664w);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Campobusqueda(this.f21665x);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Logo(this.F);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Logo_gxi(this.f21666y);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Codigovermn(this.f21667z);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Descripcionmensaje(this.A);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Timer(this.f21650i);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Timercarrito(this.f21654m);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Dummy(this.f21651j);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Menuseccion(this.B);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Formatoseleccionado(this.C);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Pgmname(this.f21656o);
        this.I.setgxTv_SdtSDPlantillaLoginBio_Level_DetailSdt_Origen(this.f21657p);
        i();
    }
}
