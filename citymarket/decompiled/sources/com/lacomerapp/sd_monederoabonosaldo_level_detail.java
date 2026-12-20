package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_monederoabonosaldo_level_detail extends y implements b2.g {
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
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private Sdtsd_MonederoAbonoSaldo_Level_DetailSdt[] f20203a0;

    /* renamed from: b0, reason: collision with root package name */
    private b2.b f20204b0;

    /* renamed from: c0, reason: collision with root package name */
    private h2.p f20205c0;

    /* renamed from: d0, reason: collision with root package name */
    private h2.p f20206d0;

    /* renamed from: e0, reason: collision with root package name */
    private h2.p[] f20207e0;

    /* renamed from: f0, reason: collision with root package name */
    private h2.p f20208f0;

    /* renamed from: g0, reason: collision with root package name */
    private h2.p f20209g0;

    /* renamed from: h0, reason: collision with root package name */
    private h2.p[] f20210h0;

    /* renamed from: i, reason: collision with root package name */
    private short f20211i;

    /* renamed from: i0, reason: collision with root package name */
    private h2.p f20212i0;

    /* renamed from: j, reason: collision with root package name */
    private int f20213j;

    /* renamed from: j0, reason: collision with root package name */
    private SdtsdtListaSeleccion_sdtListaSeleccionItem f20214j0;

    /* renamed from: k, reason: collision with root package name */
    private int f20215k;

    /* renamed from: k0, reason: collision with root package name */
    private SdtSDTListadoTarjetas_SDTListadoTarjetasItem f20216k0;

    /* renamed from: l, reason: collision with root package name */
    private int f20217l;

    /* renamed from: l0, reason: collision with root package name */
    private Sdtsd_MonederoAbonoSaldo_Level_DetailSdt f20218l0;

    /* renamed from: m, reason: collision with root package name */
    private int f20219m;

    /* renamed from: n, reason: collision with root package name */
    private long f20220n;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal f20221o;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal f20222p;

    /* renamed from: q, reason: collision with root package name */
    private String f20223q;

    /* renamed from: r, reason: collision with root package name */
    private String f20224r;

    /* renamed from: s, reason: collision with root package name */
    private String f20225s;

    /* renamed from: t, reason: collision with root package name */
    private String f20226t;

    /* renamed from: u, reason: collision with root package name */
    private String f20227u;

    /* renamed from: v, reason: collision with root package name */
    private String f20228v;

    /* renamed from: w, reason: collision with root package name */
    private String f20229w;

    /* renamed from: x, reason: collision with root package name */
    private String f20230x;

    /* renamed from: y, reason: collision with root package name */
    private String f20231y;

    /* renamed from: z, reason: collision with root package name */
    private String f20232z;

    public sd_monederoabonosaldo_level_detail(int i10) {
        super(i10, new u0(sd_monederoabonosaldo_level_detail.class), "");
    }

    private void k(String str, long j10, String str2, String str3, String str4, String str5, int i10, Sdtsd_MonederoAbonoSaldo_Level_DetailSdt[] sdtsd_MonederoAbonoSaldo_Level_DetailSdtArr) {
        this.f20227u = str;
        this.f20220n = j10;
        this.f20228v = str2;
        this.f20229w = str3;
        this.f20230x = str4;
        this.f20226t = str5;
        this.f20213j = i10;
        this.f20203a0 = sdtsd_MonederoAbonoSaldo_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsd_MonederoAbonoSaldo_Level_DetailSdt[] sdtsd_MonederoAbonoSaldo_Level_DetailSdtArr = {new Sdtsd_MonederoAbonoSaldo_Level_DetailSdt()};
        j(hVar.k("CuentaMOnedero"), d0.lval(hVar.k("ClienteID")), hVar.k("FormatoSeleccionado"), hVar.k("succFmt"), hVar.k("WallestJSON"), hVar.k("TarjetasJSON"), (int) d0.lval(hVar.k("gxid")), sdtsd_MonederoAbonoSaldo_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sd_MonederoAbonoSaldo_Level_Detail", null);
        Sdtsd_MonederoAbonoSaldo_Level_DetailSdt sdtsd_MonederoAbonoSaldo_Level_DetailSdt = sdtsd_MonederoAbonoSaldo_Level_DetailSdtArr[0];
        if (sdtsd_MonederoAbonoSaldo_Level_DetailSdt != null) {
            sdtsd_MonederoAbonoSaldo_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20203a0[0] = this.f20218l0;
        h();
        g();
    }

    public void j(String str, long j10, String str2, String str3, String str4, String str5, int i10, Sdtsd_MonederoAbonoSaldo_Level_DetailSdt[] sdtsd_MonederoAbonoSaldo_Level_DetailSdtArr) {
        k(str, j10, str2, str3, str4, str5, i10, sdtsd_MonederoAbonoSaldo_Level_DetailSdtArr);
    }

    public void l() {
        this.f20218l0 = new Sdtsd_MonederoAbonoSaldo_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20223q = "";
        this.f20204b0 = b2.a.f5233a.k();
        this.f20205c0 = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20208f0 = new h2.p(SdtSDTListadoTarjetas_SDTListadoTarjetasItem.class, "SDTListadoTarjetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20231y = "";
        this.f20232z = "";
        this.A = "";
        this.f20206d0 = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20207e0 = new h2.p[1];
        this.f20214j0 = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
        this.f20209g0 = new h2.p(SdtSDTListadoTarjetas_SDTListadoTarjetasItem.class, "SDTListadoTarjetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20210h0 = new h2.p[1];
        this.f20216k0 = new SdtSDTListadoTarjetas_SDTListadoTarjetasItem(this.f28598a, this.f28599b);
        this.R = "";
        this.B = "";
        this.S = "";
        this.C = "";
        this.T = "";
        this.D = "";
        this.U = "";
        this.E = "";
        this.V = "";
        this.F = "";
        this.f20212i0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.G = "";
        this.W = "";
        this.H = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f20221o = bigDecimal;
        this.I = "";
        this.X = "";
        this.J = "";
        this.K = "";
        this.Y = "";
        this.L = "";
        this.M = "";
        this.f20222p = bigDecimal;
        this.N = "";
        this.O = "";
        this.Z = "";
        this.P = "";
        this.Q = "";
        this.f20224r = "";
        this.f20225s = "";
        this.f20225s = d0.time();
        this.f20224r = "sd_MonederoAbonoSaldo";
        this.f20225s = d0.time();
        this.f20224r = "sd_MonederoAbonoSaldo";
    }

    protected void m() {
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f20213j, 8, 0);
        this.f20223q = str2;
        if (d0.strcmp(this.f20204b0.b(str2), "") == 0) {
            this.f20204b0.setObject(this.f20223q + "gxvar_Sdtlistaseleccion", this.f20205c0);
            this.f20204b0.setObject(this.f20223q + "gxvar_Sdtlistadotarjetas", this.f20208f0);
            this.f20204b0.c(this.f20223q + "gxvar_Monederos", this.f20231y);
            this.f20204b0.c(this.f20223q + "gxvar_Formatoseleccionado", this.f20228v);
            this.f20204b0.c(this.f20223q + "gxvar_Clienteid", d0.str(this.f20220n, 10, 0));
            this.f20204b0.c(this.f20223q + "gxvar_Succfmt", this.f20229w);
            this.f20204b0.c(this.f20223q + "gxvar_Auxmonederos", this.f20232z);
            this.f20204b0.c(this.f20223q, "true");
        } else {
            this.f20220n = d0.lval(this.f20204b0.b(this.f20223q + "gxvar_Clienteid"));
            this.f20229w = this.f20204b0.b(this.f20223q + "gxvar_Succfmt");
            this.f20228v = this.f20204b0.b(this.f20223q + "gxvar_Formatoseleccionado");
            this.f20231y = this.f20204b0.b(this.f20223q + "gxvar_Monederos");
            this.f20232z = this.f20204b0.b(this.f20223q + "gxvar_Auxmonederos");
            this.f20205c0 = (h2.p) this.f20204b0.getObject(this.f20223q + "gxvar_Sdtlistaseleccion");
            this.f20208f0 = (h2.p) this.f20204b0.getObject(this.f20223q + "gxvar_Sdtlistadotarjetas");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.A);
        sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
        sb2.append("[\"Componentmenulateral\",\"Object\",\"sd:sdmenulateral?");
        sb2.append(d0.URLEncode(d0.rtrim(this.f20228v)));
        sb2.append("\"]");
        this.A = sb2.toString();
        h2.p pVar = this.f20205c0;
        this.f20206d0 = pVar;
        this.f20207e0[0] = pVar;
        new dplistamonederoscliente(this.f28598a, this.f28599b).j(this.f20230x, this.f20207e0);
        h2.p pVar2 = this.f20207e0[0];
        this.f20206d0 = pVar2;
        this.f20205c0 = pVar2;
        this.f20211i = (short) 1;
        this.f20215k = 1;
        while (true) {
            if (this.f20215k > this.f20205c0.size()) {
                break;
            }
            SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = (SdtsdtListaSeleccion_sdtListaSeleccionItem) this.f20205c0.elementAt(this.f20215k - 1);
            this.f20214j0 = sdtsdtListaSeleccion_sdtListaSeleccionItem;
            if (this.f20211i == 1) {
                this.f20232z = sdtsdtListaSeleccion_sdtListaSeleccionItem.getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador();
            }
            if (d0.strcmp(this.f20214j0.getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0) {
                this.f20231y = this.f20214j0.getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador();
                break;
            } else {
                this.f20211i = (short) (this.f20211i + 1);
                this.f20215k++;
            }
        }
        if (d0.strcmp("", this.f20231y) == 0) {
            this.f20231y = this.f20232z;
        }
        h2.p pVar3 = this.f20208f0;
        this.f20209g0 = pVar3;
        this.f20210h0[0] = pVar3;
        new dplistatarjetasporcliente(this.f28598a, this.f28599b).j(this.f20226t, this.f20210h0);
        h2.p pVar4 = this.f20210h0[0];
        this.f20209g0 = pVar4;
        this.f20208f0 = pVar4;
        this.f20217l = 1;
        while (this.f20217l <= this.f20208f0.size()) {
            SdtSDTListadoTarjetas_SDTListadoTarjetasItem sdtSDTListadoTarjetas_SDTListadoTarjetasItem = (SdtSDTListadoTarjetas_SDTListadoTarjetasItem) this.f20208f0.elementAt(this.f20217l - 1);
            this.f20216k0 = sdtSDTListadoTarjetas_SDTListadoTarjetasItem;
            if (d0.strcmp(sdtSDTListadoTarjetas_SDTListadoTarjetasItem.getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tipo(), "VISA") == 0 || d0.strcmp(this.f20216k0.getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tipo(), "MASTERCARD") == 0) {
                this.f20216k0.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo(this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g()));
                this.f20216k0.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo_gxi(h2.r.d(this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g()), this.f28599b.j()));
            } else if (d0.strcmp(this.f20216k0.getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tipo(), "AMEX") == 0) {
                this.f20216k0.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo(this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g()));
                this.f20216k0.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Logo_gxi(h2.r.d(this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g()), this.f28599b.j()));
            }
            this.f20216k0.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check(this.f28599b.j().c("adedc240-44dc-466f-a429-f2c671ce0bfc", "", this.f28599b.j().g()));
            this.f20216k0.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check_gxi(h2.r.d(this.f28599b.j().c("adedc240-44dc-466f-a429-f2c671ce0bfc", "", this.f28599b.j().g()), this.f28599b.j()));
            this.R = this.f20216k0.getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check();
            this.B = this.f20216k0.getgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Check_gxi();
            this.f20217l++;
        }
        if (d0.strcmp(this.f20228v, "LC") == 0) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "9c2ff49f-f4a7-45ed-ac23-ff10d9927064";
        } else {
            if (d0.strcmp(this.f20228v, "CM") != 0) {
                if (d0.strcmp(this.f20228v, "F") == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "dcf25e54-9eab-4b74-8f66-337dca83c3de";
                }
                this.R = this.f28599b.j().c("adedc240-44dc-466f-a429-f2c671ce0bfc", "", this.f28599b.j().g());
                this.B = h2.r.d(this.f28599b.j().c("adedc240-44dc-466f-a429-f2c671ce0bfc", "", this.f28599b.j().g()), this.f28599b.j());
                this.T = this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g());
                this.D = h2.r.d(this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g()), this.f28599b.j());
                this.U = this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g());
                this.E = h2.r.d(this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g()), this.f28599b.j());
                this.V = this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g());
                this.F = h2.r.d(this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g()), this.f28599b.j());
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20212i0);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Sdtlistaseleccion(this.f20205c0);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Totalarticulos(this.f20219m);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Sucursalnombre(this.G);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Flechaseleccion(this.W);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Flechaseleccion_gxi(this.H);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Importetotal(this.f20221o);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Titulo(this.I);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Imageabono(this.X);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Imageabono_gxi(this.J);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Monederos(this.f20231y);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Tarjetas(this.K);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Addimage(this.Y);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Addimage_gxi(this.L);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Simbolopesos(this.M);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Cantidad(this.f20222p);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Campobusqueda(this.N);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Detallemensaje(this.O);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Alwayson(this.Z);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Alwayson_gxi(this.P);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Menuseccion(this.Q);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Formatoseleccionado(this.f20228v);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Cuentamonedero(this.f20227u);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Clienteid(this.f20220n);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Pgmname(this.f20224r);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Succfmt(this.f20229w);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Visaimage(this.T);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Visaimage_gxi(this.D);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Masterimage(this.U);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Masterimage_gxi(this.E);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Ameximage(this.V);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Ameximage_gxi(this.F);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Offradioimage(this.R);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Offradioimage_gxi(this.B);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Onradioimage(this.S);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Onradioimage_gxi(this.C);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Time(this.f20225s);
                this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Gxdynprop("[ " + this.A + " ]");
                this.A = "";
                this.f20204b0.c(this.f20223q + "gxvar_Clienteid", d0.str(this.f20220n, 10, 0));
                this.f20204b0.c(this.f20223q + "gxvar_Succfmt", this.f20229w);
                this.f20204b0.c(this.f20223q + "gxvar_Formatoseleccionado", this.f20228v);
                this.f20204b0.c(this.f20223q + "gxvar_Monederos", this.f20231y);
                this.f20204b0.c(this.f20223q + "gxvar_Auxmonederos", this.f20232z);
                this.f20204b0.setObject(this.f20223q + "gxvar_Sdtlistaseleccion", this.f20205c0);
                this.f20204b0.setObject(this.f20223q + "gxvar_Sdtlistadotarjetas", this.f20208f0);
                i();
            }
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "a0444aa6-b1d7-4db2-9200-1d08eafcd7c3";
        }
        this.S = j10.c(str, "", g10);
        this.C = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        this.R = this.f28599b.j().c("adedc240-44dc-466f-a429-f2c671ce0bfc", "", this.f28599b.j().g());
        this.B = h2.r.d(this.f28599b.j().c("adedc240-44dc-466f-a429-f2c671ce0bfc", "", this.f28599b.j().g()), this.f28599b.j());
        this.T = this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g());
        this.D = h2.r.d(this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g()), this.f28599b.j());
        this.U = this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g());
        this.E = h2.r.d(this.f28599b.j().c("16be8715-cd3e-4f67-916c-486a54b600bc", "", this.f28599b.j().g()), this.f28599b.j());
        this.V = this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g());
        this.F = h2.r.d(this.f28599b.j().c("d68c7bd8-c8b5-4603-9fa7-925bf325968d", "", this.f28599b.j().g()), this.f28599b.j());
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20212i0);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Sdtlistaseleccion(this.f20205c0);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Totalarticulos(this.f20219m);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Sucursalnombre(this.G);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Flechaseleccion(this.W);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Flechaseleccion_gxi(this.H);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Importetotal(this.f20221o);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Titulo(this.I);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Imageabono(this.X);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Imageabono_gxi(this.J);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Monederos(this.f20231y);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Tarjetas(this.K);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Addimage(this.Y);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Addimage_gxi(this.L);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Simbolopesos(this.M);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Cantidad(this.f20222p);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Campobusqueda(this.N);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Detallemensaje(this.O);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Alwayson(this.Z);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Alwayson_gxi(this.P);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Menuseccion(this.Q);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Formatoseleccionado(this.f20228v);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Cuentamonedero(this.f20227u);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Clienteid(this.f20220n);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Pgmname(this.f20224r);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Succfmt(this.f20229w);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Visaimage(this.T);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Visaimage_gxi(this.D);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Masterimage(this.U);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Masterimage_gxi(this.E);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Ameximage(this.V);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Ameximage_gxi(this.F);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Offradioimage(this.R);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Offradioimage_gxi(this.B);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Onradioimage(this.S);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Onradioimage_gxi(this.C);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Time(this.f20225s);
        this.f20218l0.setgxTv_Sdtsd_MonederoAbonoSaldo_Level_DetailSdt_Gxdynprop("[ " + this.A + " ]");
        this.A = "";
        this.f20204b0.c(this.f20223q + "gxvar_Clienteid", d0.str(this.f20220n, 10, 0));
        this.f20204b0.c(this.f20223q + "gxvar_Succfmt", this.f20229w);
        this.f20204b0.c(this.f20223q + "gxvar_Formatoseleccionado", this.f20228v);
        this.f20204b0.c(this.f20223q + "gxvar_Monederos", this.f20231y);
        this.f20204b0.c(this.f20223q + "gxvar_Auxmonederos", this.f20232z);
        this.f20204b0.setObject(this.f20223q + "gxvar_Sdtlistaseleccion", this.f20205c0);
        this.f20204b0.setObject(this.f20223q + "gxvar_Sdtlistadotarjetas", this.f20208f0);
        i();
    }
}
