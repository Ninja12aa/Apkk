package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class sdetiquetadonivel_level_detail extends y implements b2.g {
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
    private b2.h O;
    private b2.h P;
    private SdtRequestCasoSF Q;
    private SdtSDEtiquetadoNivel_Level_DetailSdt[] R;
    private b2.b S;
    private b0 T;
    private h2.p U;
    private h2.p V;
    private SdtSDTHistorialSF_SDTHistorialSFItem W;
    private SdtSDEtiquetadoNivel_Level_DetailSdt X;

    /* renamed from: i, reason: collision with root package name */
    private byte f21109i;

    /* renamed from: j, reason: collision with root package name */
    private int f21110j;

    /* renamed from: k, reason: collision with root package name */
    private int f21111k;

    /* renamed from: l, reason: collision with root package name */
    private int f21112l;

    /* renamed from: m, reason: collision with root package name */
    private long f21113m;

    /* renamed from: n, reason: collision with root package name */
    private String f21114n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f21115o;

    /* renamed from: p, reason: collision with root package name */
    private String f21116p;

    /* renamed from: q, reason: collision with root package name */
    private String f21117q;

    /* renamed from: r, reason: collision with root package name */
    private String f21118r;

    /* renamed from: s, reason: collision with root package name */
    private String f21119s;

    /* renamed from: t, reason: collision with root package name */
    private Date f21120t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f21121u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f21122v;

    /* renamed from: w, reason: collision with root package name */
    private boolean[] f21123w;

    /* renamed from: x, reason: collision with root package name */
    private String f21124x;

    /* renamed from: y, reason: collision with root package name */
    private String f21125y;

    /* renamed from: z, reason: collision with root package name */
    private String f21126z;

    public sdetiquetadonivel_level_detail(int i10) {
        super(i10, new u0(sdetiquetadonivel_level_detail.class), "");
    }

    private void l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, byte b10, int i10, SdtSDEtiquetadoNivel_Level_DetailSdt[] sdtSDEtiquetadoNivel_Level_DetailSdtArr) {
        this.f21124x = str;
        this.f21125y = str2;
        this.f21126z = str3;
        this.A = str4;
        this.B = str5;
        this.C = str6;
        this.D = str7;
        this.E = str8;
        this.f21109i = b10;
        this.f21110j = i10;
        this.R = sdtSDEtiquetadoNivel_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDEtiquetadoNivel_Level_DetailSdt[] sdtSDEtiquetadoNivel_Level_DetailSdtArr = {new SdtSDEtiquetadoNivel_Level_DetailSdt()};
        k(hVar.k("EtiquetasJSON"), hVar.k("Nivel"), hVar.k("HistorialJSON"), hVar.k("strClieId"), hVar.k("strSucId"), hVar.k("FormatoSeleccionado"), hVar.k("SeguridadJSON"), hVar.k("AuxServicioJSON"), (byte) d0.lval(hVar.k("SmartDeviceType")), (int) d0.lval(hVar.k("gxid")), sdtSDEtiquetadoNivel_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDEtiquetadoNivel_Level_Detail", null);
        SdtSDEtiquetadoNivel_Level_DetailSdt sdtSDEtiquetadoNivel_Level_DetailSdt = sdtSDEtiquetadoNivel_Level_DetailSdtArr[0];
        if (sdtSDEtiquetadoNivel_Level_DetailSdt != null) {
            sdtSDEtiquetadoNivel_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f21121u = false;
        this.f21112l = 1;
        while (this.f21112l <= this.V.size()) {
            SdtSDTHistorialSF_SDTHistorialSFItem sdtSDTHistorialSF_SDTHistorialSFItem = (SdtSDTHistorialSF_SDTHistorialSFItem) this.V.elementAt(this.f21112l - 1);
            this.W = sdtSDTHistorialSF_SDTHistorialSFItem;
            if (d0.strcmp(sdtSDTHistorialSF_SDTHistorialSFItem.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "2") == 0) {
                String trim = d0.trim(this.W.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                this.G = trim;
                this.G = d0.strReplace(trim, ">", "");
            } else if (d0.strcmp(this.W.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "3") == 0) {
                String trim2 = d0.trim(this.W.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                this.H = trim2;
                this.H = d0.strReplace(trim2, ">", "");
            } else if (d0.strcmp(this.W.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "4") == 0) {
                String trim3 = d0.trim(this.W.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                this.I = trim3;
                this.I = d0.strReplace(trim3, ">", "");
            } else if (d0.strcmp(this.W.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(), "5") == 0) {
                String trim4 = d0.trim(this.W.getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion());
                this.J = trim4;
                this.J = d0.strReplace(trim4, ">", "");
            }
            this.f21112l++;
        }
    }

    protected void j() {
        this.R[0] = this.X;
        h();
        g();
    }

    public void k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, byte b10, int i10, SdtSDEtiquetadoNivel_Level_DetailSdt[] sdtSDEtiquetadoNivel_Level_DetailSdtArr) {
        l(str, str2, str3, str4, str5, str6, str7, str8, b10, i10, sdtSDEtiquetadoNivel_Level_DetailSdtArr);
    }

    public void m() {
        this.X = new SdtSDEtiquetadoNivel_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21114n = "";
        this.S = b2.a.f5233a.k();
        this.U = new h2.p(SdtSDTEtiquetas_SDTEtiquetasItem.class, "SDTEtiquetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.F = "";
        this.V = new h2.p(SdtSDTHistorialSF_SDTHistorialSFItem.class, "SDTHistorialSFItem", "LaComerApp_PerfHorario", this.f28598a);
        this.Q = new SdtRequestCasoSF(this.f28598a, this.f28599b);
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.f21120t = d0.nullDate();
        this.K = "";
        this.L = "";
        this.M = "";
        this.f21115o = new String[1];
        this.f21123w = new boolean[1];
        this.f21116p = "";
        this.f21117q = "";
        this.N = "";
        this.f21118r = "";
        this.f21119s = "";
        this.T = new b0(String.class, "internal", "");
        this.W = new SdtSDTHistorialSF_SDTHistorialSFItem(this.f28598a, this.f28599b);
        this.f21120t = d0.today();
        this.f21120t = d0.today();
    }

    protected void n() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f21110j, 8, 0);
        this.f21114n = str2;
        if (d0.strcmp(this.S.b(str2), "") == 0) {
            if (d0.strcmp(d0.trim(this.f21125y), "5") == 0) {
                this.U.clear();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.F);
                sb3.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
                sb3.append("[\"Tabletipificado\",\"Visible\",\"False\"]");
                this.F = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.F);
                sb4.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
                sb4.append("[\"Tablefinalizado\",\"Visible\",\"True\"]");
                this.F = sb4.toString();
                this.V.H(this.f21126z, null);
                i();
                if (this.f21121u) {
                    this.f21121u = true;
                    j();
                }
                SdtRequestCasoSF sdtRequestCasoSF = this.Q;
                long j10 = this.f21113m;
                sdtRequestCasoSF.setgxTv_SdtRequestCasoSF_Foliopedido(j10 > 0 ? d0.trim(d0.str(j10, 10, 0)) : "");
                this.Q.setgxTv_SdtRequestCasoSF_Clienteid(d0.trim(this.A));
                this.Q.setgxTv_SdtRequestCasoSF_Etapacaso("Nuevo");
                this.Q.setgxTv_SdtRequestCasoSF_Estatuscaso("Nuevo");
                this.Q.setgxTv_SdtRequestCasoSF_Descripcioncaso("Caso Nuevo");
                this.Q.setgxTv_SdtRequestCasoSF_Comentariocliente("Caso Nuevo");
                this.Q.setgxTv_SdtRequestCasoSF_Motivocaso("Prueba de un Caso Nuevo");
                this.Q.setgxTv_SdtRequestCasoSF_Regalo(false);
                this.Q.setgxTv_SdtRequestCasoSF_Tipificacion_1(d0.trim(this.G));
                this.Q.setgxTv_SdtRequestCasoSF_Tipificacion_2(d0.trim(this.H));
                this.Q.setgxTv_SdtRequestCasoSF_Tipificacion_3(d0.trim(this.I));
                this.Q.setgxTv_SdtRequestCasoSF_Tipificacion_4(d0.trim(this.J));
                this.Q.setgxTv_SdtRequestCasoSF_Origecaso("app");
                this.Q.setgxTv_SdtRequestCasoSF_Fechaaperturacaso(this.f28600c.format(this.f21120t, "99/99/99"));
                this.Q.setgxTv_SdtRequestCasoSF_Tiendasucursal(d0.trim(this.B));
                this.f21115o[0] = this.K;
                new prc_servicioslocal(this.f28598a, this.f28599b).j("CasoSF", this.f21115o);
                this.K = this.f21115o[0];
                this.L = this.Q.toJSonString(false, true);
                b2.h m10 = b2.a.f5233a.m();
                this.O = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.K));
                this.O.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.D));
                this.O.b("2", d0.trim(this.E));
                this.O.b("3", d0.trim(this.L));
                this.f21115o[0] = this.M;
                this.f21123w[0] = this.f21122v;
                b2.h c10 = b2.a.f5233a.c("crearcasosf", this.O);
                this.P = c10;
                if (c10 != null) {
                    this.M = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.f21122v = d0.boolval(this.P.k("2"));
                }
                if (!this.f21122v) {
                    this.f21116p = d0.trim(this.M);
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.F);
                    sb5.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
                    sb5.append("[\"Textticket\",\"Caption\",\"");
                    sb5.append(d0.encodeJSON(this.f21116p));
                    sb5.append("\"]");
                    this.F = sb5.toString();
                }
            } else if (this.f21109i == 1) {
                this.U.H(this.f21124x, null);
            }
            this.S.setObject(this.f21114n + "gxvar_Sdtetiquetas", this.U);
            this.S.c(this.f21114n, "true");
        } else {
            this.U = (h2.p) this.S.getObject(this.f21114n + "gxvar_Sdtetiquetas");
        }
        if (this.f21109i == 0) {
            this.U.H(this.f21124x, null);
        }
        this.f21111k = 1;
        while (this.f21111k <= this.U.size()) {
            h2.p pVar = this.U;
            pVar.D((SdtSDTEtiquetas_SDTEtiquetasItem) pVar.elementAt(this.f21111k - 1));
            if (d0.strcmp(this.C, "LC") == 0) {
                this.f21117q = "Table_MenuSF_B";
                sb2 = new StringBuilder();
                sb2.append(this.N);
                sb2.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbl_etiqueta\",\"Class\",\"");
                str = this.f21117q;
            } else if (d0.strcmp(this.C, "CM") == 0) {
                this.f21118r = "Table_MenuSF_B_CM";
                sb2 = new StringBuilder();
                sb2.append(this.N);
                sb2.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbl_etiqueta\",\"Class\",\"");
                str = this.f21118r;
            } else if (d0.strcmp(this.C, "F") == 0) {
                this.f21119s = "Table_MenuSF_B_F";
                sb2 = new StringBuilder();
                sb2.append(this.N);
                sb2.append(d0.strcmp(this.N, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbl_etiqueta\",\"Class\",\"");
                str = this.f21119s;
            } else {
                String str3 = "[" + this.N + "]";
                this.N = str3;
                this.T.l(str3, 0);
                this.N = "";
                this.f21111k++;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.N = sb2.toString();
            String str32 = "[" + this.N + "]";
            this.N = str32;
            this.T.l(str32, 0);
            this.N = "";
            this.f21111k++;
        }
        this.X.setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Gxprops_sdtetiquetas(this.T.Z(false));
        this.T.clear();
        this.X.setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Sdtetiquetas(this.U);
        this.X.setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Nivel(this.f21125y);
        this.X.setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Gxdynprop("[ " + this.F + " ]");
        this.F = "";
        this.S.setObject(this.f21114n + "gxvar_Sdtetiquetas", this.U);
        j();
    }
}
