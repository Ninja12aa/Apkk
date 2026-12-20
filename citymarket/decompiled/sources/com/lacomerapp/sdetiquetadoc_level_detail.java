package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.common.ui.SdtProgress;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class sdetiquetadoc_level_detail extends y implements b2.g {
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
    private SdtRequestCasoSF U;
    private SdtSDEtiquetadoC_Level_DetailSdt[] V;
    private b2.b W;
    private h2.p X;
    private SdtSDTHistorialSF_SDTHistorialSFItem Y;
    private SdtSDEtiquetadoC_Level_DetailSdt Z;

    /* renamed from: i, reason: collision with root package name */
    private int f21091i;

    /* renamed from: j, reason: collision with root package name */
    private int f21092j;

    /* renamed from: k, reason: collision with root package name */
    private long f21093k;

    /* renamed from: l, reason: collision with root package name */
    private String f21094l;

    /* renamed from: m, reason: collision with root package name */
    private String f21095m;

    /* renamed from: n, reason: collision with root package name */
    private String f21096n;

    /* renamed from: o, reason: collision with root package name */
    private String f21097o;

    /* renamed from: p, reason: collision with root package name */
    private String f21098p;

    /* renamed from: q, reason: collision with root package name */
    private String f21099q;

    /* renamed from: r, reason: collision with root package name */
    private String f21100r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f21101s;

    /* renamed from: t, reason: collision with root package name */
    private String f21102t;

    /* renamed from: u, reason: collision with root package name */
    private String f21103u;

    /* renamed from: v, reason: collision with root package name */
    private Date f21104v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f21105w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f21106x;

    /* renamed from: y, reason: collision with root package name */
    private boolean[] f21107y;

    /* renamed from: z, reason: collision with root package name */
    private String f21108z;

    public sdetiquetadoc_level_detail(int i10) {
        super(i10, new u0(sdetiquetadoc_level_detail.class), "");
    }

    private void k(String str, long j10, boolean z10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, SdtSDEtiquetadoC_Level_DetailSdt[] sdtSDEtiquetadoC_Level_DetailSdtArr) {
        this.A = str;
        this.f21093k = j10;
        this.f21105w = z10;
        this.B = str2;
        this.C = str3;
        this.D = str4;
        this.E = str5;
        this.F = str6;
        this.G = str7;
        this.H = str8;
        this.I = str9;
        this.J = str10;
        this.f21091i = i10;
        this.V = sdtSDEtiquetadoC_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDEtiquetadoC_Level_DetailSdt[] sdtSDEtiquetadoC_Level_DetailSdtArr = {new SdtSDEtiquetadoC_Level_DetailSdt()};
        j(hVar.k("Nivel"), d0.lval(hVar.k("PedidoId")), d0.boolval(hVar.k("InComentario")), hVar.k("Descripcion"), hVar.k("TipoAnterior"), hVar.k("NivelAnterior"), hVar.k("HistorialJSON"), hVar.k("strClieId"), hVar.k("strSucId"), hVar.k("FormatoSeleccionado"), hVar.k("SeguridadJSON"), hVar.k("AuxServicioJSON"), (int) d0.lval(hVar.k("gxid")), sdtSDEtiquetadoC_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDEtiquetadoC_Level_Detail", null);
        SdtSDEtiquetadoC_Level_DetailSdt sdtSDEtiquetadoC_Level_DetailSdt = sdtSDEtiquetadoC_Level_DetailSdtArr[0];
        if (sdtSDEtiquetadoC_Level_DetailSdt != null) {
            sdtSDEtiquetadoC_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.V[0] = this.Z;
        h();
        g();
    }

    public void j(String str, long j10, boolean z10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, SdtSDEtiquetadoC_Level_DetailSdt[] sdtSDEtiquetadoC_Level_DetailSdtArr) {
        k(str, j10, z10, str2, str3, str4, str5, str6, str7, str8, str9, str10, i10, sdtSDEtiquetadoC_Level_DetailSdtArr);
    }

    public void l() {
        this.Z = new SdtSDEtiquetadoC_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21094l = "";
        this.W = b2.a.f5233a.k();
        this.f21095m = "";
        this.K = "";
        this.f21096n = "";
        this.f21097o = "";
        this.f21098p = "";
        this.f21099q = "";
        this.f21100r = "";
        this.X = new h2.p(SdtSDTHistorialSF_SDTHistorialSFItem.class, "SDTHistorialSFItem", "LaComerApp_PerfHorario", this.f28598a);
        this.Y = new SdtSDTHistorialSF_SDTHistorialSFItem(this.f28598a, this.f28599b);
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.U = new SdtRequestCasoSF(this.f28598a, this.f28599b);
        this.f21104v = d0.nullDate();
        this.P = "";
        this.Q = "";
        this.R = "";
        this.f21101s = new String[1];
        this.f21107y = new boolean[1];
        this.f21102t = "";
        this.f21108z = "";
        this.f21103u = "SDEtiquetadoC";
        this.f21104v = d0.today();
        this.f21103u = "SDEtiquetadoC";
        this.f21104v = d0.today();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        String str;
        StringBuilder sb2;
        String str2;
        String str3 = "gxid_" + d0.str(this.f21091i, 8, 0);
        this.f21094l = str3;
        if (d0.strcmp(this.W.b(str3), "") == 0) {
            if (d0.strcmp(this.H, "LC") == 0) {
                this.f21095m = "Btn_Bold_LC";
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.K);
                sb3.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                sb3.append("[\"Finalizar\",\"Class\",\"");
                sb3.append(d0.encodeJSON(this.f21095m));
                sb3.append("\"]");
                this.K = sb3.toString();
                this.f21096n = "Btn_Bold_LC";
                sb2 = new StringBuilder();
                sb2.append(this.K);
                sb2.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                sb2.append("[\"Seguimiento\",\"Class\",\"");
                str2 = this.f21096n;
            } else if (d0.strcmp(this.H, "CM") == 0) {
                this.f21097o = "Btn_Bold_CM";
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.K);
                sb4.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                sb4.append("[\"Finalizar\",\"Class\",\"");
                sb4.append(d0.encodeJSON(this.f21097o));
                sb4.append("\"]");
                this.K = sb4.toString();
                this.f21098p = "Btn_Bold_CM";
                sb2 = new StringBuilder();
                sb2.append(this.K);
                sb2.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                sb2.append("[\"Seguimiento\",\"Class\",\"");
                str2 = this.f21098p;
            } else {
                if (d0.strcmp(this.H, "F") == 0) {
                    this.f21099q = "Btn_Bold_F";
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.K);
                    sb5.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                    sb5.append("[\"Finalizar\",\"Class\",\"");
                    sb5.append(d0.encodeJSON(this.f21099q));
                    sb5.append("\"]");
                    this.K = sb5.toString();
                    this.f21100r = "Btn_Bold_F";
                    sb2 = new StringBuilder();
                    sb2.append(this.K);
                    sb2.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                    sb2.append("[\"Seguimiento\",\"Class\",\"");
                    str2 = this.f21100r;
                }
                if (this.f21105w) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(this.K);
                    sb6.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                    sb6.append("[\"Tablearticulos\",\"Visible\",\"False\"]");
                    this.K = sb6.toString();
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(this.K);
                    sb7.append(d0.strcmp(this.K, "") == 0 ? "" : ", ");
                    sb7.append("[\"Tablefinalizado\",\"Visible\",\"True\"]");
                    this.K = sb7.toString();
                    new SdtProgress(this.f28598a, this.f28599b).setgxTv_SdtProgress_Title("Validando información");
                    new SdtProgress(this.f28598a, this.f28599b).l();
                    this.X.H(this.E, null);
                    this.f21092j = 1;
                    while (this.f21092j <= this.X.size()) {
                        SdtSDTHistorialSF_SDTHistorialSFItem sdtSDTHistorialSF_SDTHistorialSFItem = (SdtSDTHistorialSF_SDTHistorialSFItem) this.X.elementAt(this.f21092j - 1);
                        this.Y = sdtSDTHistorialSF_SDTHistorialSFItem;
                        if (d0.strcmp(sdtSDTHistorialSF_SDTHistorialSFItem.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "2") == 0) {
                            String trim = d0.trim(this.Y.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                            this.L = trim;
                            this.L = d0.strReplace(trim, ">", "");
                        } else if (d0.strcmp(this.Y.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "3") == 0) {
                            String trim2 = d0.trim(this.Y.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                            this.M = trim2;
                            this.M = d0.strReplace(trim2, ">", "");
                        } else if (d0.strcmp(this.Y.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "4") == 0) {
                            String trim3 = d0.trim(this.Y.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                            this.N = trim3;
                            this.N = d0.strReplace(trim3, ">", "");
                        } else if (d0.strcmp(this.Y.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "5") == 0) {
                            String trim4 = d0.trim(this.Y.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                            this.O = trim4;
                            this.O = d0.strReplace(trim4, ">", "");
                        }
                        this.f21092j++;
                    }
                    SdtRequestCasoSF sdtRequestCasoSF = this.U;
                    str = "";
                    long j10 = this.f21093k;
                    sdtRequestCasoSF.setgxTv_SdtRequestCasoSF_Foliopedido(j10 > 0 ? d0.trim(d0.str(j10, 10, 0)) : str);
                    this.U.setgxTv_SdtRequestCasoSF_Clienteid(d0.trim(this.F));
                    this.U.setgxTv_SdtRequestCasoSF_Etapacaso("Nuevo");
                    this.U.setgxTv_SdtRequestCasoSF_Estatuscaso("Nuevo");
                    this.U.setgxTv_SdtRequestCasoSF_Descripcioncaso("Caso Nuevo");
                    this.U.setgxTv_SdtRequestCasoSF_Comentariocliente("Caso Nuevo");
                    this.U.setgxTv_SdtRequestCasoSF_Motivocaso("Prueba de un Caso Nuevo");
                    this.U.setgxTv_SdtRequestCasoSF_Tipificacion_1(d0.trim(this.L));
                    this.U.setgxTv_SdtRequestCasoSF_Tipificacion_2(d0.trim(this.M));
                    this.U.setgxTv_SdtRequestCasoSF_Tipificacion_3(d0.trim(this.N));
                    this.U.setgxTv_SdtRequestCasoSF_Tipificacion_4(d0.trim(this.O));
                    this.U.setgxTv_SdtRequestCasoSF_Regalo(false);
                    this.U.setgxTv_SdtRequestCasoSF_Origecaso("app");
                    this.U.setgxTv_SdtRequestCasoSF_Fechaaperturacaso(this.f28600c.format(this.f21104v, "99/99/99"));
                    this.U.setgxTv_SdtRequestCasoSF_Tiendasucursal(d0.trim(this.G));
                    this.f21101s[0] = this.P;
                    new prc_servicioslocal(this.f28598a, this.f28599b).j("CasoSFV2", this.f21101s);
                    this.P = this.f21101s[0];
                    this.Q = this.U.toJSonString(false, true);
                    b2.h m10 = b2.a.f5233a.m();
                    this.S = m10;
                    m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.P));
                    this.S.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.I));
                    this.S.b("2", d0.trim(this.J));
                    this.S.b("3", d0.trim(this.Q));
                    this.f21101s[0] = this.R;
                    this.f21107y[0] = this.f21106x;
                    b2.h c10 = b2.a.f5233a.c("crearcasosf", this.S);
                    this.T = c10;
                    if (c10 != null) {
                        this.R = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        this.f21106x = d0.boolval(this.T.k("2"));
                    }
                    new SdtProgress(this.f28598a, this.f28599b).k();
                    if (this.f21106x) {
                        b2.h m11 = b2.a.f5233a.m();
                        this.S = m11;
                        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f21103u));
                        this.S.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.booltostr(this.f21106x)));
                        this.T = b2.a.f5233a.c("log_guarda", this.S);
                    } else {
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(this.K);
                        sb8.append(d0.strcmp(this.K, str) == 0 ? str : ", ");
                        sb8.append("[\"Tablearticulos\",\"Visible\",\"False\"]");
                        this.K = sb8.toString();
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(this.K);
                        sb9.append(d0.strcmp(this.K, str) == 0 ? str : ", ");
                        sb9.append("[\"Tablefinalizado\",\"Visible\",\"True\"]");
                        this.K = sb9.toString();
                        this.f21102t = d0.trim(this.R);
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(this.K);
                        sb10.append(d0.strcmp(this.K, str) == 0 ? str : ", ");
                        sb10.append("[\"Textticket\",\"Caption\",\"");
                        sb10.append(d0.encodeJSON(this.f21102t));
                        sb10.append("\"]");
                        this.K = sb10.toString();
                    }
                } else {
                    str = "";
                }
                this.W.c(this.f21094l + "gxvar_Tipificacion_1", this.L);
                this.W.c(this.f21094l + "gxvar_Tipificacion_2", this.M);
                this.W.c(this.f21094l + "gxvar_Tipificacion_3", this.N);
                this.W.c(this.f21094l + "gxvar_Tipificacion_4", this.O);
                this.W.setObject(this.f21094l + "gxvar_Requestcasosf", this.U);
                this.W.c(this.f21094l, "true");
            }
            sb2.append(d0.encodeJSON(str2));
            sb2.append("\"]");
            this.K = sb2.toString();
            if (this.f21105w) {
            }
            this.W.c(this.f21094l + "gxvar_Tipificacion_1", this.L);
            this.W.c(this.f21094l + "gxvar_Tipificacion_2", this.M);
            this.W.c(this.f21094l + "gxvar_Tipificacion_3", this.N);
            this.W.c(this.f21094l + "gxvar_Tipificacion_4", this.O);
            this.W.setObject(this.f21094l + "gxvar_Requestcasosf", this.U);
            this.W.c(this.f21094l, "true");
        } else {
            str = "";
            this.L = this.W.b(this.f21094l + "gxvar_Tipificacion_1");
            this.M = this.W.b(this.f21094l + "gxvar_Tipificacion_2");
            this.N = this.W.b(this.f21094l + "gxvar_Tipificacion_3");
            this.O = this.W.b(this.f21094l + "gxvar_Tipificacion_4");
            this.U = (SdtRequestCasoSF) this.W.getObject(this.f21094l + "gxvar_Requestcasosf");
        }
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Comentario(this.f21108z);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Pedidoid(this.f21093k);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Requestcasosf(this.U);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Strclieid(this.F);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Today(this.f21104v);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Strsucid(this.G);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Incomentario(this.f21105w);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Historialjson(this.E);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_1(this.L);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_2(this.M);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_3(this.N);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipificacion_4(this.O);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Seguridadjson(this.I);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Auxserviciojson(this.J);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Pgmname(this.f21103u);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Nivel(this.A);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Nivelanterior(this.D);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Descripcion(this.B);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Tipoanterior(this.C);
        this.Z.setgxTv_SdtSDEtiquetadoC_Level_DetailSdt_Gxdynprop("[ " + this.K + " ]");
        this.K = str;
        i();
    }
}
