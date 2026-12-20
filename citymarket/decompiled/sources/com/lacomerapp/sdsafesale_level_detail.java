package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.maps.android.BuildConfig;
import com.medallia.digital.mobilesdk.o2;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdsafesale_level_detail extends y implements b2.g {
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
    private b2.h S;
    private b2.h T;
    private SdtSDSafeSale_Level_DetailSdt[] U;
    private b2.b V;
    private b0 W;
    private h2.p X;
    private h2.p Y;
    private SdtSDSafeSale_Level_DetailSdt Z;

    /* renamed from: i, reason: collision with root package name */
    private short f22077i;

    /* renamed from: j, reason: collision with root package name */
    private int f22078j;

    /* renamed from: k, reason: collision with root package name */
    private int f22079k;

    /* renamed from: l, reason: collision with root package name */
    private int f22080l;

    /* renamed from: m, reason: collision with root package name */
    private long f22081m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f22082n;

    /* renamed from: o, reason: collision with root package name */
    private String f22083o;

    /* renamed from: p, reason: collision with root package name */
    private String f22084p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f22085q;

    /* renamed from: r, reason: collision with root package name */
    private String f22086r;

    /* renamed from: s, reason: collision with root package name */
    private String f22087s;

    /* renamed from: t, reason: collision with root package name */
    private String f22088t;

    /* renamed from: u, reason: collision with root package name */
    private String f22089u;

    /* renamed from: v, reason: collision with root package name */
    private String f22090v;

    /* renamed from: w, reason: collision with root package name */
    private String f22091w;

    /* renamed from: x, reason: collision with root package name */
    private String f22092x;

    /* renamed from: y, reason: collision with root package name */
    private String f22093y;

    /* renamed from: z, reason: collision with root package name */
    private String f22094z;

    public sdsafesale_level_detail(int i10) {
        super(i10, new u0(sdsafesale_level_detail.class), "");
    }

    private void k(String str, long j10, String str2, String str3, String str4, String str5, String str6, int i10, SdtSDSafeSale_Level_DetailSdt[] sdtSDSafeSale_Level_DetailSdtArr) {
        this.f22092x = str;
        this.f22081m = j10;
        this.f22093y = str2;
        this.P = str3;
        this.Q = str4;
        this.f22094z = str5;
        this.A = str6;
        this.f22078j = i10;
        this.U = sdtSDSafeSale_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDSafeSale_Level_DetailSdt[] sdtSDSafeSale_Level_DetailSdtArr = {new SdtSDSafeSale_Level_DetailSdt()};
        j(hVar.k("Aux_Pgmname"), d0.lval(hVar.k("PedidoId")), hVar.k("strClieId"), hVar.k("IcoRadioVacio"), hVar.k("IcoRadioSeleccionado"), hVar.k("SeguridadJSON"), hVar.k("Aux_SeguridadJSON"), (int) d0.lval(hVar.k("gxid")), sdtSDSafeSale_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDSafeSale_Level_Detail", null);
        SdtSDSafeSale_Level_DetailSdt sdtSDSafeSale_Level_DetailSdt = sdtSDSafeSale_Level_DetailSdtArr[0];
        if (sdtSDSafeSale_Level_DetailSdt != null) {
            sdtSDSafeSale_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.U[0] = this.Z;
        h();
        g();
    }

    public void j(String str, long j10, String str2, String str3, String str4, String str5, String str6, int i10, SdtSDSafeSale_Level_DetailSdt[] sdtSDSafeSale_Level_DetailSdtArr) {
        k(str, j10, str2, str3, str4, str5, str6, i10, sdtSDSafeSale_Level_DetailSdtArr);
    }

    public void l() {
        this.Z = new SdtSDSafeSale_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22083o = "";
        this.V = b2.a.f5233a.k();
        this.f22084p = "";
        this.B = "";
        this.X = new h2.p(SdtSDTSeguimientoSF.class, "SDTSeguimientoSF", "LaComerApp_PerfHorario", this.f28598a);
        this.C = "";
        this.D = "";
        this.f22085q = new String[1];
        this.f22086r = "";
        this.E = "";
        this.f22087s = "";
        this.F = "";
        this.f22088t = "";
        this.f22089u = "";
        this.f22090v = "";
        this.G = "";
        this.H = "";
        this.W = new b0(String.class, "internal", "");
        this.Y = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.I = "";
        this.R = "";
        this.J = "";
        this.f22082n = h2.k.f28513a;
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.f22091w = "SDSafeSale";
    }

    protected void m() {
        String str;
        String str2;
        String str3;
        StringBuilder sb2;
        StringBuilder sb3;
        String encodeJSON;
        StringBuilder sb4;
        String str4;
        String str5 = "gxid_" + d0.str(this.f22078j, 8, 0);
        this.f22083o = str5;
        if (d0.strcmp(this.V.b(str5), "") == 0) {
            if (this.f22081m > 0) {
                this.f22084p = "PEDIDO " + d0.trim(d0.str(this.f22081m, 10, 0));
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.B);
                sb5.append(d0.strcmp(this.B, "") == 0 ? "" : ", ");
                sb5.append("[\"Txttitulo2\",\"Caption\",\"");
                sb5.append(d0.encodeJSON(this.f22084p));
                sb5.append("\"]");
                this.B = sb5.toString();
            }
            this.V.setObject(this.f22083o + "gxvar_Sdtseguimientosf", this.X);
            this.V.c(this.f22083o, "true");
        } else {
            this.X = (h2.p) this.V.getObject(this.f22083o + "gxvar_Sdtseguimientosf");
        }
        this.f22085q[0] = this.C;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("SeguimientoSF", this.f22085q);
        this.C = this.f22085q[0];
        b2.h m10 = b2.a.f5233a.m();
        this.S = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.C));
        this.S.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22094z));
        this.S.b("2", d0.trim(this.A));
        this.S.b("3", d0.trim(d0.str(this.f22081m, 10, 0)));
        this.S.b("4", d0.trim(this.f22093y));
        this.f22085q[0] = this.D;
        b2.h c10 = b2.a.f5233a.c("obtseguimientosf", this.S);
        this.T = c10;
        if (c10 != null) {
            this.D = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.X.H(this.D, null);
        this.f22079k = 1;
        while (this.f22079k <= this.X.size()) {
            h2.p pVar = this.X;
            pVar.D((SdtSDTSeguimientoSF) pVar.elementAt(this.f22079k - 1));
            this.f22086r = "Ticket " + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Foliocaso()) + " <b>" + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Estatuscaso()) + "</b>";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.E);
            sb6.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
            sb6.append("[\"Textblock1\",\"Caption\",\"");
            sb6.append(d0.encodeJSON(this.f22086r));
            sb6.append("\"]");
            this.E = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_1()));
            if (d0.strcmp("", ((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_2()) == 0 || d0.strcmp(d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_2()), BuildConfig.TRAVIS) == 0) {
                str = "";
            } else {
                str = o2.f23978c + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_2());
            }
            sb7.append(str);
            if (d0.strcmp("", ((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_3()) == 0 || d0.strcmp(d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_3()), BuildConfig.TRAVIS) == 0) {
                str2 = "";
            } else {
                str2 = o2.f23978c + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_3());
            }
            sb7.append(str2);
            if (d0.strcmp("", ((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_4()) == 0 || d0.strcmp(d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_4()), BuildConfig.TRAVIS) == 0) {
                str3 = "";
            } else {
                str3 = o2.f23978c + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Tipificacion_4());
            }
            sb7.append(str3);
            this.f22087s = sb7.toString();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.E);
            sb8.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
            sb8.append("[\"Textblock2\",\"Caption\",\"");
            sb8.append(d0.encodeJSON(this.f22087s));
            sb8.append("\"]");
            this.E = sb8.toString();
            this.F = "<b>" + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Comentario()) + "</b>: " + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Mensaje());
            this.f22088t = "<b>" + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Comentario()) + "</b>: " + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Mensaje());
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.E);
            sb9.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
            sb9.append("[\"Textblock3\",\"Caption\",\"");
            sb9.append(d0.encodeJSON(this.f22088t));
            sb9.append("\"]");
            this.E = sb9.toString();
            if (this.f22081m == 0) {
                sb2 = new StringBuilder();
                sb2.append(this.E);
                sb2.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb2.append("[\"Table6\",\"Visible\",\"True\"]");
                this.E = sb2.toString();
                this.f22089u = "Pedido numero: " + d0.trim(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Pediid());
                sb3 = new StringBuilder();
                sb3.append(this.E);
                sb3.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb3.append("[\"Textblock6\",\"Caption\",\"");
                encodeJSON = d0.encodeJSON(this.f22089u);
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.E);
                sb2.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb2.append("[\"Table6\",\"Visible\",\"False\"]");
                this.E = sb2.toString();
                sb3 = new StringBuilder();
                sb3.append(this.E);
                sb3.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb3.append("[\"Textblock6\",\"Caption\",\"");
                encodeJSON = d0.encodeJSON("");
            }
            sb3.append(encodeJSON);
            sb3.append("\"]");
            this.E = sb3.toString();
            this.f22090v = d0.trim(this.f28600c.ttoc(((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Fecha(), 10, 5, 0, 3, o2.f23978c, ":", " "));
            StringBuilder sb10 = new StringBuilder();
            sb10.append(this.E);
            sb10.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
            sb10.append("[\"Textblock5\",\"Caption\",\"");
            sb10.append(d0.encodeJSON(this.f22090v));
            sb10.append("\"]");
            this.E = sb10.toString();
            ((SdtSDTSeguimientoSF) this.X.E()).setgxTv_SdtSDTSeguimientoSF_Img(this.P);
            ((SdtSDTSeguimientoSF) this.X.E()).setgxTv_SdtSDTSeguimientoSF_Img_gxi(this.G);
            ((SdtSDTSeguimientoSF) this.X.E()).setgxTv_SdtSDTSeguimientoSF_Imgtap(this.Q);
            ((SdtSDTSeguimientoSF) this.X.E()).setgxTv_SdtSDTSeguimientoSF_Imgtap_gxi(this.H);
            if (((SdtSDTSeguimientoSF) this.X.E()).getgxTv_SdtSDTSeguimientoSF_Notificaciones().size() > 0) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.E);
                sb11.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb11.append("[\"Table3\",\"Visible\",\"True\"]");
                this.E = sb11.toString();
                sb4 = new StringBuilder();
                sb4.append(this.E);
                sb4.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                str4 = "[\"Table2\",\"Visible\",\"False\"]";
            } else {
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.E);
                sb12.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb12.append("[\"Table3\",\"Visible\",\"False\"]");
                this.E = sb12.toString();
                sb4 = new StringBuilder();
                sb4.append(this.E);
                sb4.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                str4 = "[\"Table2\",\"Visible\",\"True\"]";
            }
            sb4.append(str4);
            this.E = sb4.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(this.E);
            sb13.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
            sb13.append("[\"&Textto\",\"Gxvalue\",\"");
            sb13.append(d0.encodeJSON(this.F));
            sb13.append("\"]");
            this.E = sb13.toString();
            String str6 = "[" + this.E + "]";
            this.E = str6;
            this.W.l(str6, 0);
            this.E = "";
            this.f22079k++;
        }
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Gxprops_sdtseguimientosf(this.W.Z(false));
        this.W.clear();
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtseguimientosf(this.X);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtsugerenciabusqueda(this.Y);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Totalarticulos(this.f22077i);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Sucursalnombre(this.I);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Flechaseleccion(this.R);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Flechaseleccion_gxi(this.J);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Importetotal(this.f22082n);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Titulo(this.K);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Descripcionmensaje(this.L);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Campobusqueda(this.M);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Timercarrito(this.f22080l);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Formatoseleccionado(this.N);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Menuseccion(this.O);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Aux_pgmname(this.f22092x);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Strclieid(this.f22093y);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Pedidoid(this.f22081m);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Pgmname(this.f22091w);
        this.Z.setgxTv_SdtSDSafeSale_Level_DetailSdt_Gxdynprop("[ " + this.B + " ]");
        this.B = "";
        this.V.setObject(this.f22083o + "gxvar_Sdtseguimientosf", this.X);
        i();
    }
}
