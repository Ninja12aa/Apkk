package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdticket_level_detail extends y implements b2.g {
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
    private String f22274a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f22275b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f22276c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f22277d0;

    /* renamed from: e0, reason: collision with root package name */
    private b2.h f22278e0;

    /* renamed from: f0, reason: collision with root package name */
    private b2.h f22279f0;

    /* renamed from: g0, reason: collision with root package name */
    private List f22280g0;

    /* renamed from: h0, reason: collision with root package name */
    private h2.p f22281h0;

    /* renamed from: i, reason: collision with root package name */
    private short f22282i;

    /* renamed from: i0, reason: collision with root package name */
    private SdtSDTicket_Level_DetailSdt[] f22283i0;

    /* renamed from: j, reason: collision with root package name */
    private short[] f22284j;

    /* renamed from: j0, reason: collision with root package name */
    private b2.b f22285j0;

    /* renamed from: k, reason: collision with root package name */
    private short f22286k;

    /* renamed from: k0, reason: collision with root package name */
    private b0 f22287k0;

    /* renamed from: l, reason: collision with root package name */
    private short f22288l;

    /* renamed from: l0, reason: collision with root package name */
    private b0 f22289l0;

    /* renamed from: m, reason: collision with root package name */
    private int f22290m;

    /* renamed from: m0, reason: collision with root package name */
    private h2.p f22291m0;

    /* renamed from: n, reason: collision with root package name */
    private int f22292n;

    /* renamed from: n0, reason: collision with root package name */
    private h2.p[] f22293n0;

    /* renamed from: o, reason: collision with root package name */
    private int f22294o;

    /* renamed from: o0, reason: collision with root package name */
    private SdtSDTicket_Level_DetailSdt f22295o0;

    /* renamed from: p, reason: collision with root package name */
    private int f22296p;

    /* renamed from: q, reason: collision with root package name */
    private int f22297q;

    /* renamed from: r, reason: collision with root package name */
    private int f22298r;

    /* renamed from: s, reason: collision with root package name */
    private BigDecimal f22299s;

    /* renamed from: t, reason: collision with root package name */
    private String f22300t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f22301u;

    /* renamed from: v, reason: collision with root package name */
    private String f22302v;

    /* renamed from: w, reason: collision with root package name */
    private String f22303w;

    /* renamed from: x, reason: collision with root package name */
    private String f22304x;

    /* renamed from: y, reason: collision with root package name */
    private String f22305y;

    /* renamed from: z, reason: collision with root package name */
    private String f22306z;

    public sdticket_level_detail(int i10) {
        super(i10, new u0(sdticket_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, int i10, String str4, int i11, SdtSDTicket_Level_DetailSdt[] sdtSDTicket_Level_DetailSdtArr) {
        this.E = str;
        this.F = str2;
        this.G = str3;
        this.f22290m = i10;
        this.H = str4;
        this.f22292n = i11;
        this.f22283i0 = sdtSDTicket_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTicket_Level_DetailSdt[] sdtSDTicket_Level_DetailSdtArr = {new SdtSDTicket_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), hVar.k("StringclieId"), (int) d0.lval(hVar.k("SucursalId")), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDTicket_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTicket_Level_Detail", null);
        SdtSDTicket_Level_DetailSdt sdtSDTicket_Level_DetailSdt = sdtSDTicket_Level_DetailSdtArr[0];
        if (sdtSDTicket_Level_DetailSdt != null) {
            sdtSDTicket_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22283i0[0] = this.f22295o0;
        h();
        g();
    }

    public void j(String str, String str2, String str3, int i10, String str4, int i11, SdtSDTicket_Level_DetailSdt[] sdtSDTicket_Level_DetailSdtArr) {
        k(str, str2, str3, i10, str4, i11, sdtSDTicket_Level_DetailSdtArr);
    }

    public void l() {
        this.f22295o0 = new SdtSDTicket_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22300t = "";
        this.f22285j0 = b2.a.f5233a.k();
        this.I = "";
        this.J = "";
        this.f22291m0 = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.f28598a);
        this.f22284j = new short[1];
        this.K = "";
        this.f22301u = new String[1];
        this.f22293n0 = new h2.p[1];
        this.f22302v = "";
        this.f22303w = "";
        this.f22304x = "";
        this.f22305y = "";
        this.f22306z = "";
        this.L = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.f22287k0 = new b0(String.class, "internal", "");
        this.f22281h0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f22289l0 = new b0(String.class, "internal", "");
        this.M = "";
        this.Y = "";
        this.N = "";
        this.f22299s = h2.k.f28513a;
        this.O = "";
        this.P = "";
        this.Q = "";
        this.Z = "";
        this.R = "";
        this.f22274a0 = "";
        this.S = "";
        this.f22275b0 = "";
        this.T = "";
        this.f22276c0 = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.f22277d0 = "";
        this.X = "";
        this.D = "SDTicket";
    }

    protected void m() {
        String str;
        String str2;
        String str3;
        String str4;
        StringBuilder sb2;
        String str5;
        StringBuilder sb3;
        String str6;
        StringBuilder sb4;
        String str7;
        StringBuilder sb5;
        String str8;
        String str9 = "gxid_" + d0.str(this.f22292n, 8, 0);
        this.f22300t = str9;
        if (d0.strcmp(this.f22285j0.b(str9), "") == 0) {
            this.H = this.E;
            this.I = this.F;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.J);
            sb6.append(d0.strcmp(this.J, "") == 0 ? "" : ", ");
            sb6.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.J = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.J);
            sb7.append(d0.strcmp(this.J, "") == 0 ? "" : ", ");
            sb7.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.J = sb7.toString();
            this.I = this.F;
            this.f22285j0.c(this.f22300t + "gxvar_Formatoseleccionado", this.H);
            this.f22285j0.setObject(this.f22300t + "gxvar_Sdtlistas", this.f22291m0);
            this.f22285j0.c(this.f22300t + "gxvar_Menuseccion", this.I);
            this.f22285j0.c(this.f22300t, "true");
        } else {
            this.H = this.f22285j0.b(this.f22300t + "gxvar_Formatoseleccionado");
            this.f22291m0 = (h2.p) this.f22285j0.getObject(this.f22300t + "gxvar_Sdtlistas");
            this.I = this.f22285j0.b(this.f22300t + "gxvar_Menuseccion");
        }
        if (d0.strcmp(d0.trim(this.G), "") != 0) {
            b2.h m10 = b2.a.f5233a.m();
            this.f22278e0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.G));
            str3 = ", ";
            this.f22278e0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f22290m, 8, 0)));
            this.f22278e0.b("2", d0.trim(""));
            str2 = "gxvar_Sdtlistas";
            this.f22278e0.b("3", d0.trim(d0.str(1L, 4, 0)));
            this.f22278e0.b("4", d0.trim(this.H));
            this.f22284j[0] = this.f22282i;
            this.f22301u[0] = this.K;
            this.f22293n0[0] = this.f22291m0;
            b2.h c10 = b2.a.f5233a.c("prconsultalistas", this.f22278e0);
            this.f22279f0 = c10;
            if (c10 != null) {
                str4 = "CM";
                this.f22282i = (short) d0.lval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                this.K = this.f22279f0.k("2");
                this.f22291m0 = new h2.p();
                List<b2.d> list = (List) this.f22279f0.a("3");
                this.f22280g0 = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTLista sdtSDTLista = new SdtSDTLista();
                        sdtSDTLista.entitytosdt(dVar);
                        this.f22291m0.add(sdtSDTLista);
                    }
                }
            } else {
                str4 = "CM";
            }
            if (d0.strcmp(this.H, "LC") == 0) {
                this.f22302v = "TableIconoNaranjaChico";
                sb5 = new StringBuilder();
                sb5.append(this.J);
                sb5.append(d0.strcmp(this.J, "") == 0 ? "" : str3);
                sb5.append("[\"Tableiconolistas\",\"Class\",\"");
                str8 = this.f22302v;
            } else if (d0.strcmp(this.H, "F") == 0) {
                this.f22303w = "TableIconoVerdeChico";
                sb5 = new StringBuilder();
                sb5.append(this.J);
                sb5.append(d0.strcmp(this.J, "") == 0 ? "" : str3);
                sb5.append("[\"Tableiconolistas\",\"Class\",\"");
                str8 = this.f22303w;
            } else {
                if (d0.strcmp(this.H, str4) == 0) {
                    str = "TableIconoVinoChico";
                    this.f22304x = str;
                    sb4 = new StringBuilder();
                    sb4.append(this.J);
                    sb4.append(d0.strcmp(this.J, "") == 0 ? "" : str3);
                    sb4.append("[\"Tableiconolistas\",\"Class\",\"");
                    str7 = this.f22304x;
                } else {
                    str = "TableIconoVinoChico";
                    this.f22305y = "TableIconoNaranjaChico";
                    sb4 = new StringBuilder();
                    sb4.append(this.J);
                    sb4.append(d0.strcmp(this.J, "") == 0 ? "" : str3);
                    sb4.append("[\"Tableiconolistas\",\"Class\",\"");
                    str7 = this.f22305y;
                }
                sb4.append(d0.encodeJSON(str7));
                sb4.append("\"]");
                this.J = sb4.toString();
            }
            sb5.append(d0.encodeJSON(str8));
            sb5.append("\"]");
            this.J = sb5.toString();
            str = "TableIconoVinoChico";
        } else {
            str = "TableIconoVinoChico";
            str2 = "gxvar_Sdtlistas";
            str3 = ", ";
            str4 = "CM";
        }
        this.f22294o = 1;
        while (this.f22294o <= this.f22291m0.size()) {
            h2.p pVar = this.f22291m0;
            pVar.D((SdtSDTLista) pVar.elementAt(this.f22294o - 1));
            if (d0.strcmp(this.H, "LC") == 0) {
                this.f22306z = "TableIconoNaranjaChico";
                sb3 = new StringBuilder();
                sb3.append(this.L);
                sb3.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                str6 = this.f22306z;
            } else if (d0.strcmp(this.H, "F") == 0) {
                this.A = "TableIconoVerdeChico";
                sb3 = new StringBuilder();
                sb3.append(this.L);
                sb3.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                str6 = this.A;
            } else if (d0.strcmp(this.H, str4) == 0) {
                this.B = str;
                sb3 = new StringBuilder();
                sb3.append(this.L);
                sb3.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                str6 = this.B;
            } else {
                this.C = "TableIconoNaranjaChico";
                sb3 = new StringBuilder();
                sb3.append(this.L);
                sb3.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb3.append("[\"Tableiconolistas\",\"Class\",\"");
                str6 = this.C;
            }
            sb3.append(d0.encodeJSON(str6));
            sb3.append("\"]");
            this.L = sb3.toString();
            String str10 = "[" + this.L + "]";
            this.L = str10;
            this.f22287k0.l(str10, 0);
            this.L = "";
            this.f22294o++;
        }
        this.f22296p = 1;
        while (this.f22296p <= this.f22281h0.size()) {
            h2.p pVar2 = this.f22281h0;
            pVar2.D((SdtSDTSugerenciaBusqueda) pVar2.elementAt(this.f22296p - 1));
            if (d0.strcmp(this.H, "LC") == 0) {
                this.f22306z = "TableIconoNaranjaChico";
                sb2 = new StringBuilder();
                sb2.append(this.L);
                sb2.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb2.append("[\"Tableiconolistas\",\"Class\",\"");
                str5 = this.f22306z;
            } else if (d0.strcmp(this.H, "F") == 0) {
                this.A = "TableIconoVerdeChico";
                sb2 = new StringBuilder();
                sb2.append(this.L);
                sb2.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb2.append("[\"Tableiconolistas\",\"Class\",\"");
                str5 = this.A;
            } else if (d0.strcmp(this.H, str4) == 0) {
                this.B = str;
                sb2 = new StringBuilder();
                sb2.append(this.L);
                sb2.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb2.append("[\"Tableiconolistas\",\"Class\",\"");
                str5 = this.B;
            } else {
                this.C = "TableIconoNaranjaChico";
                sb2 = new StringBuilder();
                sb2.append(this.L);
                sb2.append(d0.strcmp(this.L, "") == 0 ? "" : str3);
                sb2.append("[\"Tableiconolistas\",\"Class\",\"");
                str5 = this.C;
            }
            sb2.append(d0.encodeJSON(str5));
            sb2.append("\"]");
            this.L = sb2.toString();
            String str11 = "[" + this.L + "]";
            this.L = str11;
            this.f22289l0.l(str11, 0);
            this.L = "";
            this.f22296p++;
        }
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Gxprops_sdtlistas(this.f22287k0.Z(false));
        this.f22287k0.clear();
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Gxprops_sdtsugerenciabusqueda(this.f22289l0.Z(false));
        this.f22289l0.clear();
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Sdtlistas(this.f22291m0);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Sdtsugerenciabusqueda(this.f22281h0);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Totalarticulos(this.f22297q);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Sucursalnombre(this.M);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Flechaseleccion(this.Y);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Flechaseleccion_gxi(this.N);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Importetotal(this.f22299s);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Titulo(this.O);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Ticketnumero(this.P);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Tiempo1(this.f22286k);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Nombrelista(this.Q);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen1(this.Z);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen1_gxi(this.R);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen2(this.f22274a0);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen2_gxi(this.S);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen3(this.f22275b0);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen3_gxi(this.T);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen4(this.f22276c0);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Imagen4_gxi(this.U);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Campobusqueda(this.V);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Descripcionmensaje(this.W);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Alwayson(this.f22277d0);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Alwayson_gxi(this.X);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Timercarrito(this.f22298r);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Icono(this.f22288l);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Menuseccion(this.I);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Formatoseleccionado(this.H);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Pgmname(this.D);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Stringclieid(this.G);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Sucursalid(this.f22290m);
        this.f22295o0.setgxTv_SdtSDTicket_Level_DetailSdt_Gxdynprop("[ " + this.J + " ]");
        this.J = "";
        this.f22285j0.setObject(this.f22300t + str2, this.f22291m0);
        i();
    }
}
