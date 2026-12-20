package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdplantillamisdir_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private boolean G;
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
    private String f21668a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f21669b0;

    /* renamed from: c0, reason: collision with root package name */
    private b2.h f21670c0;

    /* renamed from: d0, reason: collision with root package name */
    private b2.h f21671d0;

    /* renamed from: e0, reason: collision with root package name */
    private List f21672e0;

    /* renamed from: f0, reason: collision with root package name */
    private SdtSDPlantillaMisDir_Level_DetailSdt[] f21673f0;

    /* renamed from: g0, reason: collision with root package name */
    private b2.b f21674g0;

    /* renamed from: h0, reason: collision with root package name */
    private b0 f21675h0;

    /* renamed from: i, reason: collision with root package name */
    private short f21676i;

    /* renamed from: i0, reason: collision with root package name */
    private h2.p f21677i0;

    /* renamed from: j, reason: collision with root package name */
    private short[] f21678j;

    /* renamed from: j0, reason: collision with root package name */
    private h2.p[] f21679j0;

    /* renamed from: k, reason: collision with root package name */
    private int f21680k;

    /* renamed from: k0, reason: collision with root package name */
    private h2.p f21681k0;

    /* renamed from: l, reason: collision with root package name */
    private int f21682l;

    /* renamed from: l0, reason: collision with root package name */
    private SdtSDPlantillaMisDir_Level_DetailSdt f21683l0;

    /* renamed from: m, reason: collision with root package name */
    private int f21684m;

    /* renamed from: n, reason: collision with root package name */
    private int f21685n;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal f21686o;

    /* renamed from: p, reason: collision with root package name */
    private String f21687p;

    /* renamed from: q, reason: collision with root package name */
    private String f21688q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f21689r;

    /* renamed from: s, reason: collision with root package name */
    private String f21690s;

    /* renamed from: t, reason: collision with root package name */
    private String f21691t;

    /* renamed from: u, reason: collision with root package name */
    private String f21692u;

    /* renamed from: v, reason: collision with root package name */
    private String f21693v;

    /* renamed from: w, reason: collision with root package name */
    private String f21694w;

    /* renamed from: x, reason: collision with root package name */
    private String f21695x;

    /* renamed from: y, reason: collision with root package name */
    private String f21696y;

    /* renamed from: z, reason: collision with root package name */
    private String f21697z;

    public sdplantillamisdir_level_detail(int i10) {
        super(i10, new u0(sdplantillamisdir_level_detail.class), "");
    }

    private void l(String str, String str2, String str3, int i10, SdtSDPlantillaMisDir_Level_DetailSdt[] sdtSDPlantillaMisDir_Level_DetailSdtArr) {
        this.H = str;
        this.I = str2;
        this.J = str3;
        this.f21680k = i10;
        this.f21673f0 = sdtSDPlantillaMisDir_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaMisDir_Level_DetailSdt[] sdtSDPlantillaMisDir_Level_DetailSdtArr = {new SdtSDPlantillaMisDir_Level_DetailSdt()};
        k(hVar.k("AutBinW"), hVar.k("StringclieId"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaMisDir_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaMisDir_Level_Detail", null);
        SdtSDPlantillaMisDir_Level_DetailSdt sdtSDPlantillaMisDir_Level_DetailSdt = sdtSDPlantillaMisDir_Level_DetailSdtArr[0];
        if (sdtSDPlantillaMisDir_Level_DetailSdt != null) {
            sdtSDPlantillaMisDir_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        this.G = false;
        if (d0.strcmp(this.J, "LC") == 0) {
            this.B = "AttNaranjaD";
            sb2 = new StringBuilder();
            sb2.append(this.Y);
            sb2.append(d0.strcmp(this.Y, "") == 0 ? "" : ", ");
            sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
            str = this.B;
        } else if (d0.strcmp(this.J, "F") == 0) {
            this.C = "AttVerde";
            sb2 = new StringBuilder();
            sb2.append(this.Y);
            sb2.append(d0.strcmp(this.Y, "") == 0 ? "" : ", ");
            sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
            str = this.C;
        } else if (d0.strcmp(this.J, "CM") == 0) {
            this.D = "TableIconoVino";
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.Y);
            sb3.append(d0.strcmp(this.Y, "") == 0 ? "" : ", ");
            sb3.append("[\"Tbllista\",\"Class\",\"");
            sb3.append(d0.encodeJSON(this.D));
            sb3.append("\"]");
            this.Y = sb3.toString();
            this.E = "AttVino";
            sb2 = new StringBuilder();
            sb2.append(this.Y);
            sb2.append(d0.strcmp(this.Y, "") == 0 ? "" : ", ");
            sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
            str = this.E;
        } else {
            this.F = "AttNaranjaD";
            sb2 = new StringBuilder();
            sb2.append(this.Y);
            sb2.append(d0.strcmp(this.Y, "") == 0 ? "" : ", ");
            sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
            str = this.F;
        }
        sb2.append(d0.encodeJSON(str));
        sb2.append("\"]");
        this.Y = sb2.toString();
    }

    protected void j() {
        this.f21673f0[0] = this.f21683l0;
        h();
        g();
    }

    public void k(String str, String str2, String str3, int i10, SdtSDPlantillaMisDir_Level_DetailSdt[] sdtSDPlantillaMisDir_Level_DetailSdtArr) {
        l(str, str2, str3, i10, sdtSDPlantillaMisDir_Level_DetailSdtArr);
    }

    public void m() {
        this.f21683l0 = new SdtSDPlantillaMisDir_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21687p = "";
        this.f21674g0 = b2.a.f5233a.k();
        this.f21677i0 = new h2.p(SdtSDTDirecciones_SDTDireccionesItem.class, "SDTDireccionesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.K = "";
        this.f21688q = "";
        this.f21678j = new short[1];
        this.L = "";
        this.f21689r = new String[1];
        this.f21679j0 = new h2.p[1];
        this.f21690s = "";
        this.M = "";
        this.f21691t = "";
        this.f21692u = "";
        this.f21693v = "";
        this.f21694w = "";
        this.f21695x = "";
        this.f21696y = "";
        this.f21697z = "";
        this.f21675h0 = new b0(String.class, "internal", "");
        this.f21681k0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.N = "";
        this.Z = "";
        this.O = "";
        this.f21686o = h2.k.f28513a;
        this.P = "";
        this.Q = "";
        this.R = "";
        this.f21668a0 = "";
        this.S = "";
        this.T = "";
        this.f21669b0 = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.X = "";
        this.Y = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.A = "SDPlantillaMisDir";
    }

    protected void n() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f21680k, 8, 0);
        this.f21687p = str2;
        if (d0.strcmp(this.f21674g0.b(str2), "") == 0) {
            this.f21674g0.setObject(this.f21687p + "gxvar_Sdtdirecciones", this.f21677i0);
            this.f21674g0.c(this.f21687p, "true");
        } else {
            this.f21677i0 = (h2.p) this.f21674g0.getObject(this.f21687p + "gxvar_Sdtdirecciones");
        }
        String str3 = this.K;
        this.f21688q = str3;
        this.f21689r[0] = str3;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f21689r);
        String str4 = this.f21689r[0];
        this.f21688q = str4;
        this.K = str4;
        b2.h m10 = b2.a.f5233a.m();
        this.f21670c0 = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.H));
        this.f21670c0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.K));
        this.f21670c0.b("2", d0.trim(this.I));
        this.f21670c0.b("3", d0.trim(this.J));
        this.f21678j[0] = this.f21676i;
        this.f21689r[0] = this.L;
        this.f21679j0[0] = this.f21677i0;
        b2.h c10 = b2.a.f5233a.c("prconsultadirecciones", this.f21670c0);
        this.f21671d0 = c10;
        if (c10 != null) {
            this.f21676i = (short) d0.lval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
            this.L = this.f21671d0.k("2");
            this.f21677i0 = new h2.p();
            List<b2.d> list = (List) this.f21671d0.a("3");
            this.f21672e0 = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtSDTDirecciones_SDTDireccionesItem sdtSDTDirecciones_SDTDireccionesItem = new SdtSDTDirecciones_SDTDireccionesItem();
                    sdtSDTDirecciones_SDTDireccionesItem.entitytosdt(dVar);
                    this.f21677i0.add(sdtSDTDirecciones_SDTDireccionesItem);
                }
            }
        }
        i();
        if (this.G) {
            this.G = true;
        } else {
            this.f21682l = 1;
            while (this.f21682l <= this.f21677i0.size()) {
                h2.p pVar = this.f21677i0;
                pVar.D((SdtSDTDirecciones_SDTDireccionesItem) pVar.elementAt(this.f21682l - 1));
                if (d0.strcmp(this.J, "LC") == 0) {
                    this.f21690s = "TableIconoNaranja";
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.M);
                    sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb3.append("[\"Tbllista\",\"Class\",\"");
                    sb3.append(d0.encodeJSON(this.f21690s));
                    sb3.append("\"]");
                    this.M = sb3.toString();
                    this.f21691t = "AttNaranjaD";
                    sb2 = new StringBuilder();
                    sb2.append(this.M);
                    sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
                    str = this.f21691t;
                } else if (d0.strcmp(this.J, "F") == 0) {
                    this.f21692u = "TableIconoVerde";
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(this.M);
                    sb4.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb4.append("[\"Tbllista\",\"Class\",\"");
                    sb4.append(d0.encodeJSON(this.f21692u));
                    sb4.append("\"]");
                    this.M = sb4.toString();
                    this.f21693v = "AttVerde";
                    sb2 = new StringBuilder();
                    sb2.append(this.M);
                    sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
                    str = this.f21693v;
                } else if (d0.strcmp(this.J, "CM") == 0) {
                    this.f21694w = "TableIconoVino";
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.M);
                    sb5.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb5.append("[\"Tbllista\",\"Class\",\"");
                    sb5.append(d0.encodeJSON(this.f21694w));
                    sb5.append("\"]");
                    this.M = sb5.toString();
                    this.f21695x = "AttVino";
                    sb2 = new StringBuilder();
                    sb2.append(this.M);
                    sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
                    str = this.f21695x;
                } else {
                    this.f21696y = "TableIconoNaranja";
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(this.M);
                    sb6.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb6.append("[\"Tbllista\",\"Class\",\"");
                    sb6.append(d0.encodeJSON(this.f21696y));
                    sb6.append("\"]");
                    this.M = sb6.toString();
                    this.f21697z = "AttNaranjaD";
                    sb2 = new StringBuilder();
                    sb2.append(this.M);
                    sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb2.append("[\"Ctltxtprincipal\",\"Class\",\"");
                    str = this.f21697z;
                }
                sb2.append(d0.encodeJSON(str));
                sb2.append("\"]");
                this.M = sb2.toString();
                String str5 = "[" + this.M + "]";
                this.M = str5;
                this.f21675h0.l(str5, 0);
                this.M = "";
                this.f21682l++;
            }
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Gxprops_sdtdirecciones(this.f21675h0.Z(false));
            this.f21675h0.clear();
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtdirecciones(this.f21677i0);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtsugerenciabusqueda(this.f21681k0);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Totalarticulos(this.f21684m);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sucursalnombre(this.N);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Flechaseleccion(this.Z);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Flechaseleccion_gxi(this.O);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Importetotal(this.f21686o);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Titulo(this.P);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Campobusqueda(this.Q);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Descripcionmensaje(this.R);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Logo(this.f21668a0);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Logo_gxi(this.S);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Monederocodigo(this.T);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Alwayson(this.f21669b0);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Alwayson_gxi(this.U);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Timercarrito(this.f21685n);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Menuseccion(this.V);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Formatoseleccionado(this.J);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Origenotp(this.W);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Tokenorigen(this.X);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Pgmname(this.A);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Autbinw(this.H);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Stringclieid(this.I);
            this.f21683l0.setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Gxdynprop("[ " + this.Y + " ]");
            this.Y = "";
            this.f21674g0.setObject(this.f21687p + "gxvar_Sdtdirecciones", this.f21677i0);
        }
        j();
    }
}
