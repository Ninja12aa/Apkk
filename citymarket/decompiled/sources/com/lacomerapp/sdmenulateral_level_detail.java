package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdmenulateral_level_detail extends y implements b2.g {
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
    private String K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private SdtSDMenuLateral_Level_DetailSdt[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private SdtSDMenuLateral_Level_DetailSdt f21236a0;

    /* renamed from: i, reason: collision with root package name */
    private int f21237i;

    /* renamed from: j, reason: collision with root package name */
    private String f21238j;

    /* renamed from: k, reason: collision with root package name */
    private String f21239k;

    /* renamed from: l, reason: collision with root package name */
    private String f21240l;

    /* renamed from: m, reason: collision with root package name */
    private String f21241m;

    /* renamed from: n, reason: collision with root package name */
    private String f21242n;

    /* renamed from: o, reason: collision with root package name */
    private String f21243o;

    /* renamed from: p, reason: collision with root package name */
    private String f21244p;

    /* renamed from: q, reason: collision with root package name */
    private String f21245q;

    /* renamed from: r, reason: collision with root package name */
    private String f21246r;

    /* renamed from: s, reason: collision with root package name */
    private String f21247s;

    /* renamed from: t, reason: collision with root package name */
    private String f21248t;

    /* renamed from: u, reason: collision with root package name */
    private String f21249u;

    /* renamed from: v, reason: collision with root package name */
    private String f21250v;

    /* renamed from: w, reason: collision with root package name */
    private String f21251w;

    /* renamed from: x, reason: collision with root package name */
    private String f21252x;

    /* renamed from: y, reason: collision with root package name */
    private String f21253y;

    /* renamed from: z, reason: collision with root package name */
    private String f21254z;

    public sdmenulateral_level_detail(int i10) {
        super(i10, new u0(sdmenulateral_level_detail.class), "");
    }

    private void k(String str, int i10, SdtSDMenuLateral_Level_DetailSdt[] sdtSDMenuLateral_Level_DetailSdtArr) {
        this.f21239k = str;
        this.f21237i = i10;
        this.Z = sdtSDMenuLateral_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDMenuLateral_Level_DetailSdt[] sdtSDMenuLateral_Level_DetailSdtArr = {new SdtSDMenuLateral_Level_DetailSdt()};
        j(hVar.k("Formato"), (int) d0.lval(hVar.k("gxid")), sdtSDMenuLateral_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDMenuLateral_Level_Detail", null);
        SdtSDMenuLateral_Level_DetailSdt sdtSDMenuLateral_Level_DetailSdt = sdtSDMenuLateral_Level_DetailSdtArr[0];
        if (sdtSDMenuLateral_Level_DetailSdt != null) {
            sdtSDMenuLateral_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.Z[0] = this.f21236a0;
        h();
        g();
    }

    public void j(String str, int i10, SdtSDMenuLateral_Level_DetailSdt[] sdtSDMenuLateral_Level_DetailSdtArr) {
        k(str, i10, sdtSDMenuLateral_Level_DetailSdtArr);
    }

    public void l() {
        this.f21236a0 = new SdtSDMenuLateral_Level_DetailSdt(this.f28598a, this.f28599b);
        this.G = "";
        this.f21240l = "";
        this.f21241m = "";
        this.f21242n = "";
        this.H = "";
        this.f21243o = "";
        this.I = "";
        this.f21244p = "";
        this.J = "";
        this.f21245q = "";
        this.K = "";
        this.f21246r = "";
        this.L = "";
        this.f21247s = "";
        this.M = "";
        this.f21248t = "";
        this.N = "";
        this.f21249u = "";
        this.O = "";
        this.f21250v = "";
        this.P = "";
        this.f21251w = "";
        this.Q = "";
        this.f21252x = "";
        this.R = "";
        this.f21253y = "";
        this.S = "";
        this.f21254z = "";
        this.T = "";
        this.A = "";
        this.U = "";
        this.B = "";
        this.V = "";
        this.C = "";
        this.W = "";
        this.D = "";
        this.X = "";
        this.E = "";
        this.Y = "";
        this.F = "";
        this.f21238j = "SDMenuLateral";
    }

    protected void m() {
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imglogo(this.G);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imglogo_gxi(this.f21240l);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Url(this.f21241m);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Nombrecliente(this.f21242n);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageprincipal(this.H);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageprincipal_gxi(this.f21243o);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageflecha(this.I);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageflecha_gxi(this.f21244p);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagesucursales(this.J);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagesucursales_gxi(this.f21245q);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagedepartamentos(this.K);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagedepartamentos_gxi(this.f21246r);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageregistrate(this.L);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageregistrate_gxi(this.f21247s);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagelista(this.M);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagelista_gxi(this.f21248t);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Mispedimage(this.N);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Mispedimage_gxi(this.f21249u);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagemicuenta(this.O);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagemicuenta_gxi(this.f21250v);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Formaspagoimage(this.P);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Formaspagoimage_gxi(this.f21251w);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageticket(this.Q);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageticket_gxi(this.f21252x);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageplus(this.R);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imageplus_gxi(this.f21253y);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgsf(this.S);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgsf_gxi(this.f21254z);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagemonederon(this.T);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagemonederon_gxi(this.A);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgnotificaciones(this.U);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgnotificaciones_gxi(this.B);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgbiometrico(this.V);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgbiometrico_gxi(this.C);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagesesion(this.W);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imagesesion_gxi(this.D);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgusarapp(this.X);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgusarapp_gxi(this.E);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgcontactanos(this.Y);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Imgcontactanos_gxi(this.F);
        this.f21236a0.setgxTv_SdtSDMenuLateral_Level_DetailSdt_Pgmname(this.f21238j);
        i();
    }
}
