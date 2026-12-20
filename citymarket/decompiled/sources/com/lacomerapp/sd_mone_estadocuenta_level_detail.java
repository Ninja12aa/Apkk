package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sd_mone_estadocuenta_level_detail extends y implements b2.g {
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
    private b2.h P;
    private b2.h Q;
    private b2.d R;
    private List S;
    private SdtSD_Mone_EstadoCuenta_Level_DetailSdt[] T;
    private b2.b U;
    private h2.p V;
    private h2.p W;
    private h2.p[] X;
    private h2.p Y;
    private h2.p[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private h2.p f20086a0;

    /* renamed from: b0, reason: collision with root package name */
    private SdtSDT_Mone_Saldo_Header f20087b0;

    /* renamed from: c0, reason: collision with root package name */
    private SdtSDT_Mone_Saldo_Header[] f20088c0;

    /* renamed from: d0, reason: collision with root package name */
    private SdtSD_Mone_EstadoCuenta_Level_DetailSdt f20089d0;

    /* renamed from: i, reason: collision with root package name */
    private short f20090i;

    /* renamed from: j, reason: collision with root package name */
    private int f20091j;

    /* renamed from: k, reason: collision with root package name */
    private int f20092k;

    /* renamed from: l, reason: collision with root package name */
    private int f20093l;

    /* renamed from: m, reason: collision with root package name */
    private long f20094m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f20095n;

    /* renamed from: o, reason: collision with root package name */
    private String f20096o;

    /* renamed from: p, reason: collision with root package name */
    private String f20097p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f20098q;

    /* renamed from: r, reason: collision with root package name */
    private String f20099r;

    /* renamed from: s, reason: collision with root package name */
    private String f20100s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f20101t;

    /* renamed from: u, reason: collision with root package name */
    private boolean[] f20102u;

    /* renamed from: v, reason: collision with root package name */
    private String f20103v;

    /* renamed from: w, reason: collision with root package name */
    private String f20104w;

    /* renamed from: x, reason: collision with root package name */
    private String f20105x;

    /* renamed from: y, reason: collision with root package name */
    private String f20106y;

    /* renamed from: z, reason: collision with root package name */
    private String f20107z;

    public sd_mone_estadocuenta_level_detail(int i10) {
        super(i10, new u0(sd_mone_estadocuenta_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, long j10, String str4, short s10, int i10, SdtSD_Mone_EstadoCuenta_Level_DetailSdt[] sdtSD_Mone_EstadoCuenta_Level_DetailSdtArr) {
        this.f20103v = str;
        this.f20104w = str2;
        this.f20105x = str3;
        this.f20094m = j10;
        this.f20106y = str4;
        this.f20090i = s10;
        this.f20091j = i10;
        this.T = sdtSD_Mone_EstadoCuenta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_EstadoCuenta_Level_DetailSdt[] sdtSD_Mone_EstadoCuenta_Level_DetailSdtArr = {new SdtSD_Mone_EstadoCuenta_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), hVar.k("AutBinW"), d0.lval(hVar.k("ClienteID")), hVar.k("TipoPromocionId"), (short) d0.lval(hVar.k("casillaPromo")), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_EstadoCuenta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_EstadoCuenta_Level_Detail", null);
        SdtSD_Mone_EstadoCuenta_Level_DetailSdt sdtSD_Mone_EstadoCuenta_Level_DetailSdt = sdtSD_Mone_EstadoCuenta_Level_DetailSdtArr[0];
        if (sdtSD_Mone_EstadoCuenta_Level_DetailSdt != null) {
            sdtSD_Mone_EstadoCuenta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.T[0] = this.f20089d0;
        h();
        g();
    }

    public void j(String str, String str2, String str3, long j10, String str4, short s10, int i10, SdtSD_Mone_EstadoCuenta_Level_DetailSdt[] sdtSD_Mone_EstadoCuenta_Level_DetailSdtArr) {
        k(str, str2, str3, j10, str4, s10, i10, sdtSD_Mone_EstadoCuenta_Level_DetailSdtArr);
    }

    public void l() {
        this.f20089d0 = new SdtSD_Mone_EstadoCuenta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20096o = "";
        this.U = b2.a.f5233a.k();
        this.f20107z = "";
        this.f20097p = "";
        this.V = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.W = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.X = new h2.p[1];
        this.f20087b0 = new SdtSDT_Mone_Saldo_Header(this.f28598a, this.f28599b);
        this.f20088c0 = new SdtSDT_Mone_Saldo_Header[1];
        this.Y = new h2.p(SdtSDT_Mone_EstadoCuenta_Linea.class, "SDT_Mone_EstadoCuenta_Linea", "LaComerApp_PerfHorario", this.f28598a);
        this.Z = new h2.p[1];
        this.A = "";
        this.f20098q = new String[1];
        this.f20102u = new boolean[1];
        this.B = "";
        this.f20086a0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.C = "";
        this.M = "";
        this.D = "";
        this.f20095n = h2.k.f28513a;
        this.E = "";
        this.N = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.O = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.f20099r = "";
        this.f20100s = "SD_Mone_EstadoCuenta";
        this.f20099r = d0.time();
        this.f20100s = "SD_Mone_EstadoCuenta";
        this.f20099r = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20091j, 8, 0);
        this.f20096o = str;
        if (d0.strcmp(this.U.b(str), "") == 0) {
            String str2 = this.f20107z;
            this.f20097p = str2;
            this.f20098q[0] = str2;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f20098q);
            String str3 = this.f20098q[0];
            this.f20097p = str3;
            this.f20107z = str3;
            h2.p pVar = this.V;
            this.W = pVar;
            this.X[0] = pVar;
            new dplistatipopromocion(this.f28598a, this.f28599b).j(this.f20105x, this.f20107z, this.f20094m, this.f20103v, this.f20104w, this.X);
            h2.p pVar2 = this.X[0];
            this.W = pVar2;
            this.V = pVar2;
            b2.h m10 = b2.a.f5233a.m();
            this.P = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f20105x));
            this.P.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f20107z));
            this.P.b("2", d0.trim(d0.str(this.f20094m, 10, 0)));
            this.P.b("3", d0.trim(this.f20103v));
            this.P.b("4", d0.trim(this.f20104w));
            this.P.b("5", d0.trim(this.f20106y));
            this.P.b("6", d0.trim(d0.str(this.f20090i, 4, 0)));
            this.f20088c0[0] = this.f20087b0;
            this.Z[0] = this.Y;
            this.f20098q[0] = this.A;
            this.f20102u[0] = this.f20101t;
            b2.h c10 = b2.a.f5233a.c("get_mone_estadocuenta", this.P);
            this.Q = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.R = dVar;
                if (dVar != null) {
                    if (this.f20087b0 == null) {
                        this.f20087b0 = new SdtSDT_Mone_Saldo_Header(this.f28598a, this.f28599b);
                    }
                    this.f20087b0.entitytosdt(this.R);
                }
                this.Y = new h2.p();
                List<b2.d> list = (List) this.Q.a("2");
                this.S = list;
                if (list != null) {
                    for (b2.d dVar2 : list) {
                        SdtSDT_Mone_EstadoCuenta_Linea sdtSDT_Mone_EstadoCuenta_Linea = new SdtSDT_Mone_EstadoCuenta_Linea();
                        sdtSDT_Mone_EstadoCuenta_Linea.entitytosdt(dVar2);
                        this.Y.add(sdtSDT_Mone_EstadoCuenta_Linea);
                    }
                }
                this.A = this.Q.k("3");
                this.f20101t = d0.boolval(this.Q.k("4"));
            }
            this.f20087b0.fromJSonString(this.B, null);
            this.U.setObject(this.f20096o + "gxvar_Arr_sdt_mone_estadocuenta_linea", this.Y);
            this.U.setObject(this.f20096o + "gxvar_Sdtlistaseleccion", this.V);
            this.U.setObject(this.f20096o + "gxvar_Sdt_mone_saldo_header", this.f20087b0);
            this.U.c(this.f20096o, "true");
        } else {
            this.V = (h2.p) this.U.getObject(this.f20096o + "gxvar_Sdtlistaseleccion");
            this.Y = (h2.p) this.U.getObject(this.f20096o + "gxvar_Arr_sdt_mone_estadocuenta_linea");
            this.f20087b0 = (SdtSDT_Mone_Saldo_Header) this.U.getObject(this.f20096o + "gxvar_Sdt_mone_saldo_header");
        }
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Arr_sdt_mone_estadocuenta_linea(this.Y);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20086a0);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdtlistaseleccion(this.V);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Totalarticulos(this.f20092k);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sucursalnombre(this.C);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Flechaseleccion(this.M);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Flechaseleccion_gxi(this.D);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Importetotal(this.f20095n);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Titulo(this.E);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Img_estadocta(this.N);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Img_estadocta_gxi(this.F);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Sdt_mone_saldo_header(this.f20087b0);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Tipopromocion(this.G);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Nota(this.H);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Campobusqueda(this.I);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Alwayson(this.O);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Alwayson_gxi(this.J);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Timercarrito(this.f20093l);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Menuseccion(this.K);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Formatoseleccionado(this.L);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Time(this.f20099r);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Clienteid(this.f20094m);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Pgmname(this.f20100s);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Autbinw(this.f20105x);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Cuentamonedero(this.f20103v);
        this.f20089d0.setgxTv_SdtSD_Mone_EstadoCuenta_Level_DetailSdt_Cuentaemail(this.f20104w);
        i();
    }
}
