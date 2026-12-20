package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdlistas_level_detail extends y implements b2.g {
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
    private b2.h U;
    private b2.h V;
    private List W;
    private SdtSDListas_Level_DetailSdt[] X;
    private b2.b Y;
    private b0 Z;

    /* renamed from: a0, reason: collision with root package name */
    private h2.p f21196a0;

    /* renamed from: b0, reason: collision with root package name */
    private h2.p[] f21197b0;

    /* renamed from: c0, reason: collision with root package name */
    private h2.p f21198c0;

    /* renamed from: d0, reason: collision with root package name */
    private SdtSDListas_Level_DetailSdt f21199d0;

    /* renamed from: i, reason: collision with root package name */
    private short f21200i;

    /* renamed from: j, reason: collision with root package name */
    private short[] f21201j;

    /* renamed from: k, reason: collision with root package name */
    private short f21202k;

    /* renamed from: l, reason: collision with root package name */
    private int f21203l;

    /* renamed from: m, reason: collision with root package name */
    private int f21204m;

    /* renamed from: n, reason: collision with root package name */
    private int f21205n;

    /* renamed from: o, reason: collision with root package name */
    private int f21206o;

    /* renamed from: p, reason: collision with root package name */
    private int f21207p;

    /* renamed from: q, reason: collision with root package name */
    private int f21208q;

    /* renamed from: r, reason: collision with root package name */
    private BigDecimal f21209r;

    /* renamed from: s, reason: collision with root package name */
    private String f21210s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f21211t;

    /* renamed from: u, reason: collision with root package name */
    private String f21212u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f21213v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f21214w;

    /* renamed from: x, reason: collision with root package name */
    private String f21215x;

    /* renamed from: y, reason: collision with root package name */
    private String f21216y;

    /* renamed from: z, reason: collision with root package name */
    private String f21217z;

    public sdlistas_level_detail(int i10) {
        super(i10, new u0(sdlistas_level_detail.class), "");
    }

    private void l(String str, String str2, String str3, int i10, String str4, boolean z10, int i11, SdtSDListas_Level_DetailSdt[] sdtSDListas_Level_DetailSdtArr) {
        this.f21215x = str;
        this.f21216y = str2;
        this.f21217z = str3;
        this.f21203l = i10;
        this.A = str4;
        this.f21213v = z10;
        this.f21204m = i11;
        this.X = sdtSDListas_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDListas_Level_DetailSdt[] sdtSDListas_Level_DetailSdtArr = {new SdtSDListas_Level_DetailSdt()};
        k(hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), hVar.k("StringclieId"), (int) d0.lval(hVar.k("SucursalId")), hVar.k("FormatoSeleccionado"), d0.boolval(hVar.k("offEditList")), (int) d0.lval(hVar.k("gxid")), sdtSDListas_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDListas_Level_Detail", null);
        SdtSDListas_Level_DetailSdt sdtSDListas_Level_DetailSdt = sdtSDListas_Level_DetailSdtArr[0];
        if (sdtSDListas_Level_DetailSdt != null) {
            sdtSDListas_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        this.f21214w = false;
        if (d0.strcmp(this.A, "LC") == 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.O);
            sb3.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb3.append("[\"Tabletitlista\",\"Class\",\"");
            sb3.append(d0.encodeJSON("TableFondoNaranja"));
            sb3.append("\"]");
            this.O = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.O);
            sb4.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb4.append("[\"Crear\",\"Class\",\"");
            sb4.append(d0.encodeJSON("BtnFondoVerde"));
            sb4.append("\"]");
            this.O = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.O);
            sb5.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb5.append("[\"Tablecrearlista\",\"Class\",\"");
            sb5.append(d0.encodeJSON("TablebotonVerde"));
            sb5.append("\"]");
            this.O = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.O);
            sb6.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb6.append("[\"Tablecerrar\",\"Class\",\"");
            sb6.append(d0.encodeJSON("TableFondoNaranja"));
            sb6.append("\"]");
            this.O = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.O);
            sb7.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb7.append("[\"Eliminar\",\"Class\",\"");
            sb7.append(d0.encodeJSON("BtnFondoVerde"));
            sb7.append("\"]");
            this.O = sb7.toString();
            sb2 = new StringBuilder();
            sb2.append(this.O);
            sb2.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb2.append("[\"Tbllista\",\"Class\",\"");
            str = "TableIconoNaranja";
        } else if (d0.strcmp(this.A, "CM") == 0) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.O);
            sb8.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb8.append("[\"Tabletitlista\",\"Class\",\"");
            sb8.append(d0.encodeJSON("TableFondoNegro"));
            sb8.append("\"]");
            this.O = sb8.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.O);
            sb9.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb9.append("[\"Crear\",\"Class\",\"");
            sb9.append(d0.encodeJSON("BtnFondoRojo"));
            sb9.append("\"]");
            this.O = sb9.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(this.O);
            sb10.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb10.append("[\"Tablecrearlista\",\"Class\",\"");
            sb10.append(d0.encodeJSON("TablebotonVino"));
            sb10.append("\"]");
            this.O = sb10.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(this.O);
            sb11.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb11.append("[\"Tablecerrar\",\"Class\",\"");
            sb11.append(d0.encodeJSON("TableFondoNegro"));
            sb11.append("\"]");
            this.O = sb11.toString();
            StringBuilder sb12 = new StringBuilder();
            sb12.append(this.O);
            sb12.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb12.append("[\"Eliminar\",\"Class\",\"");
            sb12.append(d0.encodeJSON("BtnFondoRojo"));
            sb12.append("\"]");
            this.O = sb12.toString();
            sb2 = new StringBuilder();
            sb2.append(this.O);
            sb2.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb2.append("[\"Tbllista\",\"Class\",\"");
            str = "TableIconoVino";
        } else {
            if (d0.strcmp(this.A, "F") != 0) {
                return;
            }
            StringBuilder sb13 = new StringBuilder();
            sb13.append(this.O);
            sb13.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb13.append("[\"Tabletitlista\",\"Class\",\"");
            sb13.append(d0.encodeJSON("TableFondoVerde"));
            sb13.append("\"]");
            this.O = sb13.toString();
            StringBuilder sb14 = new StringBuilder();
            sb14.append(this.O);
            sb14.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb14.append("[\"Crear\",\"Class\",\"");
            sb14.append(d0.encodeJSON("BtnFondoNaranja"));
            sb14.append("\"]");
            this.O = sb14.toString();
            StringBuilder sb15 = new StringBuilder();
            sb15.append(this.O);
            sb15.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb15.append("[\"Tablecrearlista\",\"Class\",\"");
            sb15.append(d0.encodeJSON("TablebotonNaranja"));
            sb15.append("\"]");
            this.O = sb15.toString();
            StringBuilder sb16 = new StringBuilder();
            sb16.append(this.O);
            sb16.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb16.append("[\"Tablecerrar\",\"Class\",\"");
            sb16.append(d0.encodeJSON("TableFondoVerde"));
            sb16.append("\"]");
            this.O = sb16.toString();
            StringBuilder sb17 = new StringBuilder();
            sb17.append(this.O);
            sb17.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb17.append("[\"Eliminar\",\"Class\",\"");
            sb17.append(d0.encodeJSON("BtnFondoNaranja"));
            sb17.append("\"]");
            this.O = sb17.toString();
            sb2 = new StringBuilder();
            sb2.append(this.O);
            sb2.append(d0.strcmp(this.O, "") == 0 ? "" : ", ");
            sb2.append("[\"Tbllista\",\"Class\",\"");
            str = "TableIconoVerde";
        }
        sb2.append(d0.encodeJSON(str));
        sb2.append("\"]");
        this.O = sb2.toString();
    }

    protected void j() {
        this.X[0] = this.f21199d0;
        h();
        g();
    }

    public void k(String str, String str2, String str3, int i10, String str4, boolean z10, int i11, SdtSDListas_Level_DetailSdt[] sdtSDListas_Level_DetailSdtArr) {
        l(str, str2, str3, i10, str4, z10, i11, sdtSDListas_Level_DetailSdtArr);
    }

    public void m() {
        this.f21199d0 = new SdtSDListas_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21210s = "";
        this.Y = b2.a.f5233a.k();
        this.B = "";
        this.C = "";
        this.f21196a0 = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.f28598a);
        this.f21201j = new short[1];
        this.f21211t = new String[1];
        this.f21197b0 = new h2.p[1];
        this.D = "";
        this.Z = new b0(String.class, "internal", "");
        this.f21198c0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.E = "";
        this.P = "";
        this.F = "";
        this.f21209r = h2.k.f28513a;
        this.G = "";
        this.H = "";
        this.Q = "";
        this.I = "";
        this.R = "";
        this.J = "";
        this.S = "";
        this.K = "";
        this.T = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.f21212u = "SDListas";
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03c3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        String str;
        StringBuilder sb2;
        String str2;
        StringBuilder sb3;
        String str3;
        String str4 = "gxid_" + d0.str(this.f21204m, 8, 0);
        this.f21210s = str4;
        if (d0.strcmp(this.Y.b(str4), "") == 0) {
            this.A = this.f21215x;
            this.B = this.f21216y;
            b2.h m10 = b2.a.f5233a.m();
            this.U = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f21217z));
            this.U.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f21203l, 8, 0)));
            this.U.b("2", d0.trim(""));
            b2.h hVar = this.U;
            str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
            hVar.b("3", d0.trim(d0.str(1L, 4, 0)));
            this.U.b("4", d0.trim(this.A));
            this.f21201j[0] = this.f21200i;
            this.f21211t[0] = this.C;
            this.f21197b0[0] = this.f21196a0;
            b2.h c10 = b2.a.f5233a.c("prconsultalistas", this.U);
            this.V = c10;
            if (c10 != null) {
                this.f21200i = (short) d0.lval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                this.C = this.V.k("2");
                this.f21196a0 = new h2.p();
                List<b2.d> list = (List) this.V.a("3");
                this.W = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTLista sdtSDTLista = new SdtSDTLista();
                        sdtSDTLista.entitytosdt(dVar);
                        this.f21196a0.add(sdtSDTLista);
                    }
                }
            }
            this.Y.setObject(this.f21210s + "gxvar_Sdtlistas", this.f21196a0);
            this.Y.c(this.f21210s + "gxvar_Formatoseleccionado", this.A);
            this.Y.c(this.f21210s + "gxvar_Menuseccion", this.B);
            this.Y.c(this.f21210s, "true");
        } else {
            str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
            this.A = this.Y.b(this.f21210s + "gxvar_Formatoseleccionado");
            this.f21196a0 = (h2.p) this.Y.getObject(this.f21210s + "gxvar_Sdtlistas");
            this.B = this.Y.b(this.f21210s + "gxvar_Menuseccion");
        }
        b2.h m11 = b2.a.f5233a.m();
        this.U = m11;
        m11.b(str, d0.trim(this.f21217z));
        this.U.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f21203l, 8, 0)));
        this.U.b("2", d0.trim(""));
        this.U.b("3", d0.trim(d0.str(1L, 4, 0)));
        this.U.b("4", d0.trim(this.A));
        this.f21201j[0] = this.f21200i;
        this.f21211t[0] = this.C;
        this.f21197b0[0] = this.f21196a0;
        b2.h c11 = b2.a.f5233a.c("prconsultalistas", this.U);
        this.V = c11;
        if (c11 != null) {
            this.f21200i = (short) d0.lval(c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
            this.C = this.V.k("2");
            this.f21196a0 = new h2.p();
            List<b2.d> list2 = (List) this.V.a("3");
            this.W = list2;
            if (list2 != null) {
                for (b2.d dVar2 : list2) {
                    SdtSDTLista sdtSDTLista2 = new SdtSDTLista();
                    sdtSDTLista2.entitytosdt(dVar2);
                    this.f21196a0.add(sdtSDTLista2);
                }
            }
        }
        i();
        if (this.f21214w) {
            this.f21214w = true;
        } else {
            this.f21205n = 1;
            while (this.f21205n <= this.f21196a0.size()) {
                h2.p pVar = this.f21196a0;
                pVar.D((SdtSDTLista) pVar.elementAt(this.f21205n - 1));
                if (this.f21213v) {
                    if (((SdtSDTLista) this.f21196a0.E()).getgxTv_SdtSDTLista_Issugerida()) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(this.D);
                        sb4.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        sb4.append("[\"Tablemodificar\",\"Visible\",\"False\"]");
                        this.D = sb4.toString();
                        sb3 = new StringBuilder();
                        sb3.append(this.D);
                        sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        str3 = "[\"Tbeliminar\",\"Visible\",\"False\"]";
                    } else {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(this.D);
                        sb5.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        sb5.append("[\"Tablemodificar\",\"Visible\",\"True\"]");
                        this.D = sb5.toString();
                        sb3 = new StringBuilder();
                        sb3.append(this.D);
                        sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        str3 = "[\"Tbeliminar\",\"Visible\",\"True\"]";
                    }
                    sb3.append(str3);
                    this.D = sb3.toString();
                }
                if (d0.strcmp(this.A, "LC") == 0) {
                    sb2 = new StringBuilder();
                    sb2.append(this.D);
                    sb2.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                    sb2.append("[\"Tbllista\",\"Class\",\"");
                    str2 = "TableIconoNaranja";
                } else if (d0.strcmp(this.A, "F") == 0) {
                    sb2 = new StringBuilder();
                    sb2.append(this.D);
                    sb2.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                    sb2.append("[\"Tbllista\",\"Class\",\"");
                    str2 = "TableIconoVerde";
                } else {
                    if (d0.strcmp(this.A, "CM") == 0) {
                        sb2 = new StringBuilder();
                        sb2.append(this.D);
                        sb2.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        sb2.append("[\"Tbllista\",\"Class\",\"");
                        str2 = "TableIconoVino";
                    }
                    if (((SdtSDTLista) this.f21196a0.E()).getgxTv_SdtSDTLista_Icono() != 0) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(this.D);
                        sb6.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        sb6.append("[\"Tbllista\",\"Class\",\"");
                        sb6.append(d0.encodeJSON("TableIconoBlanco"));
                        sb6.append("\"]");
                        this.D = sb6.toString();
                    }
                    String str5 = "[" + this.D + "]";
                    this.D = str5;
                    this.Z.l(str5, 0);
                    this.D = "";
                    this.f21205n++;
                }
                sb2.append(d0.encodeJSON(str2));
                sb2.append("\"]");
                this.D = sb2.toString();
                if (((SdtSDTLista) this.f21196a0.E()).getgxTv_SdtSDTLista_Icono() != 0) {
                }
                String str52 = "[" + this.D + "]";
                this.D = str52;
                this.Z.l(str52, 0);
                this.D = "";
                this.f21205n++;
            }
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Gxprops_sdtlistas(this.Z.Z(false));
            this.Z.clear();
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Sdtlistas(this.f21196a0);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Sdtsugerenciabusqueda(this.f21198c0);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Totalarticulos(this.f21206o);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Sucursalnombre(this.E);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Flechaseleccion(this.P);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Flechaseleccion_gxi(this.F);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Importetotal(this.f21209r);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Titulo(this.G);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Nombrelista(this.H);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen1(this.Q);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen1_gxi(this.I);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen2(this.R);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen2_gxi(this.J);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen3(this.S);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen3_gxi(this.K);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen4(this.T);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Imagen4_gxi(this.L);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Icono(this.f21202k);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Timer(this.f21207p);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Campobusqueda(this.M);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Descripcionmensaje(this.N);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Timercarrito(this.f21208q);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Formatoseleccionado(this.A);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Menuseccion(this.B);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Stringclieid(this.f21217z);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Pgmname(this.f21212u);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Sucursalid(this.f21203l);
            this.f21199d0.setgxTv_SdtSDListas_Level_DetailSdt_Gxdynprop("[ " + this.O + " ]");
            this.O = "";
            this.Y.setObject(this.f21210s + "gxvar_Sdtlistas", this.f21196a0);
        }
        j();
    }
}
