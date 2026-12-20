package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sd_mone_saldo_level_detail extends y implements b2.g {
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
    private b2.h R;
    private b2.h S;
    private b2.d T;
    private List U;
    private h2.p V;
    private SdtSD_Mone_Saldo_Level_DetailSdt[] W;
    private b2.b X;
    private b0 Y;
    private b0 Z;

    /* renamed from: a0, reason: collision with root package name */
    private h2.p f20162a0;

    /* renamed from: b0, reason: collision with root package name */
    private h2.p[] f20163b0;

    /* renamed from: c0, reason: collision with root package name */
    private SdtSDT_Mone_Saldo_Header f20164c0;

    /* renamed from: d0, reason: collision with root package name */
    private SdtSDT_Mone_Saldo_Header[] f20165d0;

    /* renamed from: e0, reason: collision with root package name */
    private SdtSD_Mone_Saldo_Level_DetailSdt f20166e0;

    /* renamed from: i, reason: collision with root package name */
    private int f20167i;

    /* renamed from: j, reason: collision with root package name */
    private int f20168j;

    /* renamed from: k, reason: collision with root package name */
    private int f20169k;

    /* renamed from: l, reason: collision with root package name */
    private int f20170l;

    /* renamed from: m, reason: collision with root package name */
    private int f20171m;

    /* renamed from: n, reason: collision with root package name */
    private long f20172n;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal f20173o;

    /* renamed from: p, reason: collision with root package name */
    private String f20174p;

    /* renamed from: q, reason: collision with root package name */
    private String f20175q;

    /* renamed from: r, reason: collision with root package name */
    private String f20176r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f20177s;

    /* renamed from: t, reason: collision with root package name */
    private String f20178t;

    /* renamed from: u, reason: collision with root package name */
    private String f20179u;

    /* renamed from: v, reason: collision with root package name */
    private String f20180v;

    /* renamed from: w, reason: collision with root package name */
    private String f20181w;

    /* renamed from: x, reason: collision with root package name */
    private String f20182x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f20183y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f20184z;

    public sd_mone_saldo_level_detail(int i10) {
        super(i10, new u0(sd_mone_saldo_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, String str4, long j10, String str5, int i10, SdtSD_Mone_Saldo_Level_DetailSdt[] sdtSD_Mone_Saldo_Level_DetailSdtArr) {
        this.A = str;
        this.B = str2;
        this.f20174p = str3;
        this.C = str4;
        this.f20172n = j10;
        this.D = str5;
        this.f20167i = i10;
        this.W = sdtSD_Mone_Saldo_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_Saldo_Level_DetailSdt[] sdtSD_Mone_Saldo_Level_DetailSdtArr = {new SdtSD_Mone_Saldo_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), hVar.k("pOrigen"), hVar.k("AutBinW"), d0.lval(hVar.k("ClienteID")), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_Saldo_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_Saldo_Level_Detail", null);
        SdtSD_Mone_Saldo_Level_DetailSdt sdtSD_Mone_Saldo_Level_DetailSdt = sdtSD_Mone_Saldo_Level_DetailSdtArr[0];
        if (sdtSD_Mone_Saldo_Level_DetailSdt != null) {
            sdtSD_Mone_Saldo_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.W[0] = this.f20166e0;
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, long j10, String str5, int i10, SdtSD_Mone_Saldo_Level_DetailSdt[] sdtSD_Mone_Saldo_Level_DetailSdtArr) {
        k(str, str2, str3, str4, j10, str5, i10, sdtSD_Mone_Saldo_Level_DetailSdtArr);
    }

    public void l() {
        this.f20166e0 = new SdtSD_Mone_Saldo_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20175q = "";
        this.X = b2.a.f5233a.k();
        this.f20162a0 = new h2.p(SdtSDT_Mone_Saldo_Linea.class, "SDT_Mone_Saldo_Linea", "LaComerApp_PerfHorario", this.f28598a);
        this.f20164c0 = new SdtSDT_Mone_Saldo_Header(this.f28598a, this.f28599b);
        this.E = "";
        this.f20176r = "";
        this.f20165d0 = new SdtSDT_Mone_Saldo_Header[1];
        this.f20163b0 = new h2.p[1];
        this.F = "";
        this.f20177s = new String[1];
        this.f20184z = new boolean[1];
        this.G = "";
        this.f20178t = "";
        this.f20179u = "";
        this.f20180v = "";
        this.Y = new b0(String.class, "internal", "");
        this.V = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.Z = new b0(String.class, "internal", "");
        this.H = "";
        this.O = "";
        this.I = "";
        this.f20173o = h2.k.f28513a;
        this.J = "";
        this.P = "";
        this.K = "";
        this.L = "";
        this.Q = "";
        this.M = "";
        this.N = "";
        this.f20181w = "";
        this.f20182x = "SD_Mone_Saldo";
        this.f20181w = d0.time();
        this.f20182x = "SD_Mone_Saldo";
        this.f20181w = d0.time();
    }

    protected void m() {
        String str;
        String str2;
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuilder sb4;
        String str3;
        String sb5;
        StringBuilder sb6;
        StringBuilder sb7;
        String str4;
        String str5 = "gxid_" + d0.str(this.f20167i, 8, 0);
        this.f20175q = str5;
        String str6 = "gxvar_Sdt_mone_saldo_header";
        if (d0.strcmp(this.X.b(str5), "") == 0) {
            this.X.setObject(this.f20175q + "gxvar_Arr_sdt_mone_saldo_linea", this.f20162a0);
            this.X.setObject(this.f20175q + "gxvar_Sdt_mone_saldo_header", this.f20164c0);
            this.X.c(this.f20175q, "true");
        } else {
            this.f20162a0 = (h2.p) this.X.getObject(this.f20175q + "gxvar_Arr_sdt_mone_saldo_linea");
            this.f20164c0 = (SdtSDT_Mone_Saldo_Header) this.X.getObject(this.f20175q + "gxvar_Sdt_mone_saldo_header");
        }
        String str7 = this.E;
        this.f20176r = str7;
        this.f20177s[0] = str7;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f20177s);
        String str8 = this.f20177s[0];
        this.f20176r = str8;
        this.E = str8;
        b2.h m10 = b2.a.f5233a.m();
        this.R = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.C));
        this.R.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.E));
        this.R.b("2", d0.trim(d0.str(this.f20172n, 10, 0)));
        this.R.b("3", d0.trim(this.A));
        this.R.b("4", d0.trim(this.B));
        this.f20165d0[0] = this.f20164c0;
        this.f20163b0[0] = this.f20162a0;
        this.f20177s[0] = this.F;
        this.f20184z[0] = this.f20183y;
        b2.h c10 = b2.a.f5233a.c("get_mone_saldo", this.R);
        this.S = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.T = dVar;
            if (dVar != null) {
                if (this.f20164c0 == null) {
                    this.f20164c0 = new SdtSDT_Mone_Saldo_Header(this.f28598a, this.f28599b);
                }
                this.f20164c0.entitytosdt(this.T);
            }
            this.f20162a0 = new h2.p();
            List<b2.d> list = (List) this.S.a("2");
            this.U = list;
            if (list != null) {
                for (b2.d dVar2 : list) {
                    SdtSDT_Mone_Saldo_Linea sdtSDT_Mone_Saldo_Linea = new SdtSDT_Mone_Saldo_Linea();
                    sdtSDT_Mone_Saldo_Linea.entitytosdt(dVar2);
                    this.f20162a0.add(sdtSDT_Mone_Saldo_Linea);
                }
            }
            this.F = this.S.k("3");
            this.f20183y = d0.boolval(this.S.k("4"));
        }
        this.f20168j = 1;
        while (true) {
            str = "[\"Tablevigpromo\",\"Visible\",\"False\"]";
            str2 = str6;
            if (this.f20168j > this.f20162a0.size()) {
                break;
            }
            h2.p pVar = this.f20162a0;
            pVar.D((SdtSDT_Mone_Saldo_Linea) pVar.elementAt(this.f20168j - 1));
            if (d0.strcmp("", ((SdtSDT_Mone_Saldo_Linea) this.f20162a0.E()).getgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciapromocion()) == 0) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.G);
                sb8.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb8.append("[\"Tablevigpromo\",\"Visible\",\"False\"]");
                sb5 = sb8.toString();
            } else {
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.G);
                sb9.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb9.append("[\"Tablevigpromo\",\"Visible\",\"True\"]");
                sb5 = sb9.toString();
            }
            this.G = sb5;
            if (d0.strcmp("", ((SdtSDT_Mone_Saldo_Linea) this.f20162a0.E()).getgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciacanje()) == 0) {
                sb6 = new StringBuilder();
                sb6.append(this.G);
                sb6.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb6.append("[\"Tablevigcanje\",\"Visible\",\"False\"]");
            } else {
                sb6 = new StringBuilder();
                sb6.append(this.G);
                sb6.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb6.append("[\"Tablevigcanje\",\"Visible\",\"True\"]");
            }
            this.G = sb6.toString();
            if (d0.strcmp(this.D, "LC") == 0) {
                this.f20178t = "Txt_Bold_14_LC";
                sb7 = new StringBuilder();
                sb7.append(this.G);
                sb7.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb7.append("[\"Ctlsaldo\",\"Class\",\"");
                str4 = this.f20178t;
            } else if (d0.strcmp(this.D, "CM") == 0) {
                this.f20179u = "Txt_Bold_14_CM";
                sb7 = new StringBuilder();
                sb7.append(this.G);
                sb7.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb7.append("[\"Ctlsaldo\",\"Class\",\"");
                str4 = this.f20179u;
            } else if (d0.strcmp(this.D, "F") == 0) {
                this.f20180v = "Txt_Bold_14_F";
                sb7 = new StringBuilder();
                sb7.append(this.G);
                sb7.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb7.append("[\"Ctlsaldo\",\"Class\",\"");
                str4 = this.f20180v;
            } else {
                String str9 = "[" + this.G + "]";
                this.G = str9;
                this.Y.l(str9, 0);
                this.G = "";
                this.f20168j++;
                str6 = str2;
            }
            sb7.append(d0.encodeJSON(str4));
            sb7.append("\"]");
            this.G = sb7.toString();
            String str92 = "[" + this.G + "]";
            this.G = str92;
            this.Y.l(str92, 0);
            this.G = "";
            this.f20168j++;
            str6 = str2;
        }
        this.f20169k = 1;
        while (this.f20169k <= this.V.size()) {
            h2.p pVar2 = this.V;
            pVar2.D((SdtSDTSugerenciaBusqueda) pVar2.elementAt(this.f20169k - 1));
            if (d0.strcmp("", ((SdtSDT_Mone_Saldo_Linea) this.f20162a0.E()).getgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciapromocion()) == 0) {
                sb2 = new StringBuilder();
                sb2.append(this.G);
                sb2.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb2.append(str);
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.G);
                sb2.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb2.append("[\"Tablevigpromo\",\"Visible\",\"True\"]");
            }
            this.G = sb2.toString();
            if (d0.strcmp("", ((SdtSDT_Mone_Saldo_Linea) this.f20162a0.E()).getgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciacanje()) == 0) {
                sb3 = new StringBuilder();
                sb3.append(this.G);
                sb3.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb3.append("[\"Tablevigcanje\",\"Visible\",\"False\"]");
            } else {
                sb3 = new StringBuilder();
                sb3.append(this.G);
                sb3.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb3.append("[\"Tablevigcanje\",\"Visible\",\"True\"]");
            }
            this.G = sb3.toString();
            if (d0.strcmp(this.D, "LC") == 0) {
                this.f20178t = "Txt_Bold_14_LC";
                sb4 = new StringBuilder();
                sb4.append(this.G);
                sb4.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb4.append("[\"Ctlsaldo\",\"Class\",\"");
                str3 = this.f20178t;
            } else if (d0.strcmp(this.D, "CM") == 0) {
                this.f20179u = "Txt_Bold_14_CM";
                sb4 = new StringBuilder();
                sb4.append(this.G);
                sb4.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb4.append("[\"Ctlsaldo\",\"Class\",\"");
                str3 = this.f20179u;
            } else if (d0.strcmp(this.D, "F") == 0) {
                this.f20180v = "Txt_Bold_14_F";
                sb4 = new StringBuilder();
                sb4.append(this.G);
                sb4.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                sb4.append("[\"Ctlsaldo\",\"Class\",\"");
                str3 = this.f20180v;
            } else {
                String str10 = "[" + this.G + "]";
                this.G = str10;
                this.Z.l(str10, 0);
                this.G = "";
                this.f20169k++;
                str = str;
            }
            sb4.append(d0.encodeJSON(str3));
            sb4.append("\"]");
            this.G = sb4.toString();
            String str102 = "[" + this.G + "]";
            this.G = str102;
            this.Z.l(str102, 0);
            this.G = "";
            this.f20169k++;
            str = str;
        }
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Gxprops_arr_sdt_mone_saldo_linea(this.Y.Z(false));
        this.Y.clear();
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Gxprops_sdtsugerenciabusqueda(this.Z.Z(false));
        this.Z.clear();
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Arr_sdt_mone_saldo_linea(this.f20162a0);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdtsugerenciabusqueda(this.V);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Totalarticulos(this.f20170l);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sucursalnombre(this.H);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Flechaseleccion(this.O);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Flechaseleccion_gxi(this.I);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Importetotal(this.f20173o);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Titulo(this.J);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Img_saldomon(this.P);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Img_saldomon_gxi(this.K);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdt_mone_saldo_header(this.f20164c0);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Campobusqueda(this.L);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Alwayson(this.Q);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Alwayson_gxi(this.M);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Timercarrito(this.f20171m);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Menuseccion(this.N);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Formatoseleccionado(this.D);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Time(this.f20181w);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Porigen(this.f20174p);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Cuentamonedero(this.A);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Clienteid(this.f20172n);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Pgmname(this.f20182x);
        this.f20166e0.setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Autbinw(this.C);
        this.X.setObject(this.f20175q + "gxvar_Arr_sdt_mone_saldo_linea", this.f20162a0);
        this.X.setObject(this.f20175q + str2, this.f20164c0);
        i();
    }
}
