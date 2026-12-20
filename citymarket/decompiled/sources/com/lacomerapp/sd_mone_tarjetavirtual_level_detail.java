package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_tarjetavirtual_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private SdtSD_Mone_TarjetaVirtual_Level_DetailSdt[] I;
    private h2.p J;
    private SdtSD_Mone_TarjetaVirtual_Level_DetailSdt K;

    /* renamed from: i, reason: collision with root package name */
    private short f20185i;

    /* renamed from: j, reason: collision with root package name */
    private short f20186j;

    /* renamed from: k, reason: collision with root package name */
    private int f20187k;

    /* renamed from: l, reason: collision with root package name */
    private int f20188l;

    /* renamed from: m, reason: collision with root package name */
    private int f20189m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f20190n;

    /* renamed from: o, reason: collision with root package name */
    private String f20191o;

    /* renamed from: p, reason: collision with root package name */
    private String f20192p;

    /* renamed from: q, reason: collision with root package name */
    private String f20193q;

    /* renamed from: r, reason: collision with root package name */
    private String f20194r;

    /* renamed from: s, reason: collision with root package name */
    private String f20195s;

    /* renamed from: t, reason: collision with root package name */
    private String f20196t;

    /* renamed from: u, reason: collision with root package name */
    private String f20197u;

    /* renamed from: v, reason: collision with root package name */
    private String f20198v;

    /* renamed from: w, reason: collision with root package name */
    private String f20199w;

    /* renamed from: x, reason: collision with root package name */
    private String f20200x;

    /* renamed from: y, reason: collision with root package name */
    private String f20201y;

    /* renamed from: z, reason: collision with root package name */
    private String f20202z;

    public sd_mone_tarjetavirtual_level_detail(int i10) {
        super(i10, new u0(sd_mone_tarjetavirtual_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSD_Mone_TarjetaVirtual_Level_DetailSdt[] sdtSD_Mone_TarjetaVirtual_Level_DetailSdtArr) {
        this.f20194r = str;
        this.f20195s = str2;
        this.f20187k = i10;
        this.I = sdtSD_Mone_TarjetaVirtual_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_TarjetaVirtual_Level_DetailSdt[] sdtSD_Mone_TarjetaVirtual_Level_DetailSdtArr = {new SdtSD_Mone_TarjetaVirtual_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_TarjetaVirtual_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_TarjetaVirtual_Level_Detail", null);
        SdtSD_Mone_TarjetaVirtual_Level_DetailSdt sdtSD_Mone_TarjetaVirtual_Level_DetailSdt = sdtSD_Mone_TarjetaVirtual_Level_DetailSdtArr[0];
        if (sdtSD_Mone_TarjetaVirtual_Level_DetailSdt != null) {
            sdtSD_Mone_TarjetaVirtual_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.I[0] = this.K;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSD_Mone_TarjetaVirtual_Level_DetailSdt[] sdtSD_Mone_TarjetaVirtual_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSD_Mone_TarjetaVirtual_Level_DetailSdtArr);
    }

    public void l() {
        this.K = new SdtSD_Mone_TarjetaVirtual_Level_DetailSdt(this.f28598a, this.f28599b);
        this.J = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20196t = "";
        this.G = "";
        this.f20197u = "";
        this.f20190n = h2.k.f28513a;
        this.f20198v = "";
        this.f20199w = "";
        this.f20200x = "";
        this.f20201y = "";
        this.f20193q = "";
        this.f20202z = "";
        this.H = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.f20191o = "";
        this.f20192p = "SD_Mone_TarjetaVirtual";
        this.f20191o = d0.time();
        this.f20192p = "SD_Mone_TarjetaVirtual";
        this.f20191o = d0.time();
    }

    protected void m() {
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda(this.J);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Totalarticulos(this.f20188l);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sucursalnombre(this.f20196t);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Flechaseleccion(this.G);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Flechaseleccion_gxi(this.f20197u);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Importetotal(this.f20190n);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Titulo(this.f20198v);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Puntos(this.f20199w);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timbres(this.f20200x);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Saldo(this.f20201y);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timer2(this.f20185i);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timer1(this.f20186j);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Imghtml(this.f20193q);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Campobusqueda(this.f20202z);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Logo(this.H);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Logo_gxi(this.A);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Monederocodigo(this.B);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timercarrito(this.f20189m);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Menuseccion(this.C);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Formatoseleccionado(this.D);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Origenotp(this.E);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Tokenorigen(this.F);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Time(this.f20191o);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Pgmname(this.f20192p);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Cuentamonedero(this.f20194r);
        this.K.setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Cuentaemail(this.f20195s);
        i();
    }
}
