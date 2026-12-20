package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdplantillalogina_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private SdtSDPlantillaLoginA_Level_DetailSdt[] K;
    private h2.p L;
    private SdtSDPlantillaLoginA_Level_DetailSdt M;

    /* renamed from: i, reason: collision with root package name */
    private short f21632i;

    /* renamed from: j, reason: collision with root package name */
    private int f21633j;

    /* renamed from: k, reason: collision with root package name */
    private int f21634k;

    /* renamed from: l, reason: collision with root package name */
    private int f21635l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f21636m;

    /* renamed from: n, reason: collision with root package name */
    private String f21637n;

    /* renamed from: o, reason: collision with root package name */
    private String f21638o;

    /* renamed from: p, reason: collision with root package name */
    private String f21639p;

    /* renamed from: q, reason: collision with root package name */
    private String f21640q;

    /* renamed from: r, reason: collision with root package name */
    private String f21641r;

    /* renamed from: s, reason: collision with root package name */
    private String f21642s;

    /* renamed from: t, reason: collision with root package name */
    private String f21643t;

    /* renamed from: u, reason: collision with root package name */
    private String f21644u;

    /* renamed from: v, reason: collision with root package name */
    private String f21645v;

    /* renamed from: w, reason: collision with root package name */
    private String f21646w;

    /* renamed from: x, reason: collision with root package name */
    private String f21647x;

    /* renamed from: y, reason: collision with root package name */
    private String f21648y;

    /* renamed from: z, reason: collision with root package name */
    private String f21649z;

    public sdplantillalogina_level_detail(int i10) {
        super(i10, new u0(sdplantillalogina_level_detail.class), "");
    }

    private void k(String str, int i10, SdtSDPlantillaLoginA_Level_DetailSdt[] sdtSDPlantillaLoginA_Level_DetailSdtArr) {
        this.f21638o = str;
        this.f21633j = i10;
        this.K = sdtSDPlantillaLoginA_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaLoginA_Level_DetailSdt[] sdtSDPlantillaLoginA_Level_DetailSdtArr = {new SdtSDPlantillaLoginA_Level_DetailSdt()};
        j(hVar.k("Origen"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaLoginA_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaLoginA_Level_Detail", null);
        SdtSDPlantillaLoginA_Level_DetailSdt sdtSDPlantillaLoginA_Level_DetailSdt = sdtSDPlantillaLoginA_Level_DetailSdtArr[0];
        if (sdtSDPlantillaLoginA_Level_DetailSdt != null) {
            sdtSDPlantillaLoginA_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.K[0] = this.M;
        h();
        g();
    }

    public void j(String str, int i10, SdtSDPlantillaLoginA_Level_DetailSdt[] sdtSDPlantillaLoginA_Level_DetailSdtArr) {
        k(str, i10, sdtSDPlantillaLoginA_Level_DetailSdtArr);
    }

    public void l() {
        this.M = new SdtSDPlantillaLoginA_Level_DetailSdt(this.f28598a, this.f28599b);
        this.L = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21639p = "";
        this.G = "";
        this.f21640q = "";
        this.f21636m = h2.k.f28513a;
        this.f21641r = "";
        this.H = "";
        this.f21642s = "";
        this.f21643t = "";
        this.f21644u = "";
        this.f21645v = "";
        this.I = "";
        this.f21646w = "";
        this.f21647x = "";
        this.f21648y = "";
        this.J = "";
        this.f21649z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.f21637n = "SDPlantillaLoginA";
    }

    protected void m() {
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sdtsugerenciabusqueda(this.L);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Totalarticulos(this.f21634k);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sucursalnombre(this.f21639p);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Flechaseleccion(this.G);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Flechaseleccion_gxi(this.f21640q);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Importetotal(this.f21636m);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Titulo(this.f21641r);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logoimage(this.H);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logoimage_gxi(this.f21642s);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Usuario(this.f21643t);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Clave(this.f21644u);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Campobusqueda(this.f21645v);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logo(this.I);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logo_gxi(this.f21646w);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Codigovermn(this.f21647x);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Descripcionmensaje(this.f21648y);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Icon_bio(this.J);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Icon_bio_gxi(this.f21649z);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Biotitle(this.A);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Biodescription(this.B);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Timercarrito(this.f21635l);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Dummy(this.f21632i);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Menuseccion(this.C);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Formatoseleccionado(this.D);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Origenotp(this.E);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Tokenorigen(this.F);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Pgmname(this.f21637n);
        this.M.setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Origen(this.f21638o);
        i();
    }
}
