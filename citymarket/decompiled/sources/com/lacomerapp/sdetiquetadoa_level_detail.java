package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class sdetiquetadoa_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private b2.h H;
    private b2.h I;
    private SdtSDEtiquetadoA_Level_DetailSdt[] J;
    private b2.b K;
    private h2.p L;
    private h2.p M;
    private SdtSDTArticulosCobrados N;
    private SdtSDEtiquetadoA_Level_DetailSdt O;

    /* renamed from: i, reason: collision with root package name */
    private short f21073i;

    /* renamed from: j, reason: collision with root package name */
    private int f21074j;

    /* renamed from: k, reason: collision with root package name */
    private int f21075k;

    /* renamed from: l, reason: collision with root package name */
    private int f21076l;

    /* renamed from: m, reason: collision with root package name */
    private long f21077m;

    /* renamed from: n, reason: collision with root package name */
    private String f21078n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f21079o;

    /* renamed from: p, reason: collision with root package name */
    private String f21080p;

    /* renamed from: q, reason: collision with root package name */
    private Date f21081q;

    /* renamed from: r, reason: collision with root package name */
    private String f21082r;

    /* renamed from: s, reason: collision with root package name */
    private String f21083s;

    /* renamed from: t, reason: collision with root package name */
    private String f21084t;

    /* renamed from: u, reason: collision with root package name */
    private String f21085u;

    /* renamed from: v, reason: collision with root package name */
    private String f21086v;

    /* renamed from: w, reason: collision with root package name */
    private String f21087w;

    /* renamed from: x, reason: collision with root package name */
    private String f21088x;

    /* renamed from: y, reason: collision with root package name */
    private String f21089y;

    /* renamed from: z, reason: collision with root package name */
    private String f21090z;

    public sdetiquetadoa_level_detail(int i10) {
        super(i10, new u0(sdetiquetadoa_level_detail.class), "");
    }

    private void k(String str, long j10, short s10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, SdtSDEtiquetadoA_Level_DetailSdt[] sdtSDEtiquetadoA_Level_DetailSdtArr) {
        this.f21083s = str;
        this.f21077m = j10;
        this.f21073i = s10;
        this.f21084t = str2;
        this.f21085u = str3;
        this.f21086v = str4;
        this.f21087w = str5;
        this.f21088x = str6;
        this.f21089y = str7;
        this.f21090z = str8;
        this.f21074j = i10;
        this.J = sdtSDEtiquetadoA_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDEtiquetadoA_Level_DetailSdt[] sdtSDEtiquetadoA_Level_DetailSdtArr = {new SdtSDEtiquetadoA_Level_DetailSdt()};
        j(hVar.k("Nivel"), d0.lval(hVar.k("PedidoId")), (short) d0.lval(hVar.k("ReqComent")), hVar.k("Descripcion"), hVar.k("TipoAnterior"), hVar.k("NivelAnterior"), hVar.k("HistorialJSON"), hVar.k("FormatoSeleccionado"), hVar.k("SeguridadJSON"), hVar.k("AuxServicioJSON"), (int) d0.lval(hVar.k("gxid")), sdtSDEtiquetadoA_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDEtiquetadoA_Level_Detail", null);
        SdtSDEtiquetadoA_Level_DetailSdt sdtSDEtiquetadoA_Level_DetailSdt = sdtSDEtiquetadoA_Level_DetailSdtArr[0];
        if (sdtSDEtiquetadoA_Level_DetailSdt != null) {
            sdtSDEtiquetadoA_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.J[0] = this.O;
        h();
        g();
    }

    public void j(String str, long j10, short s10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, SdtSDEtiquetadoA_Level_DetailSdt[] sdtSDEtiquetadoA_Level_DetailSdtArr) {
        k(str, j10, s10, str2, str3, str4, str5, str6, str7, str8, i10, sdtSDEtiquetadoA_Level_DetailSdtArr);
    }

    public void l() {
        this.O = new SdtSDEtiquetadoA_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21078n = "";
        this.K = b2.a.f5233a.k();
        this.F = "";
        this.A = "";
        this.G = "";
        this.B = "";
        this.C = "";
        this.L = new h2.p(SdtSDTArticulosCobrados_cobradosItem.class, "SDTArticulosCobrados.cobradosItem", "LaComerApp_PerfHorario", this.f28598a);
        this.M = new h2.p(SdtSDTArticulosCobrados_noCobradosItem.class, "SDTArticulosCobrados.noCobradosItem", "LaComerApp_PerfHorario", this.f28598a);
        this.D = "";
        this.E = "";
        this.f21079o = new String[1];
        this.N = new SdtSDTArticulosCobrados(this.f28598a, this.f28599b);
        this.f21082r = "";
        this.f21081q = d0.nullDate();
        this.f21080p = "SDEtiquetadoA";
        this.f21081q = d0.today();
        this.f21080p = "SDEtiquetadoA";
        this.f21081q = d0.today();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f21074j, 8, 0);
        this.f21078n = str2;
        if (d0.strcmp(this.K.b(str2), "") == 0) {
            if (d0.strcmp(this.f21088x, "LC") == 0) {
                this.F = this.f28599b.j().c("d05ecbf1-7e4b-4875-95d8-7aab0d4add9b", "", this.f28599b.j().g());
                this.A = h2.r.d(this.f28599b.j().c("d05ecbf1-7e4b-4875-95d8-7aab0d4add9b", "", this.f28599b.j().g()), this.f28599b.j());
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "00c039c2-b93d-469c-8e10-edf77dc55365";
            } else if (d0.strcmp(this.f21088x, "CM") == 0) {
                this.F = this.f28599b.j().c("db2c5caf-2aa0-4fcd-875f-b710612316fb", "", this.f28599b.j().g());
                this.A = h2.r.d(this.f28599b.j().c("db2c5caf-2aa0-4fcd-875f-b710612316fb", "", this.f28599b.j().g()), this.f28599b.j());
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "7ed1f10a-c489-480a-a8fe-78366e0f423b";
            } else {
                if (d0.strcmp(this.f21088x, "F") == 0) {
                    this.F = this.f28599b.j().c("b4e604bc-ff1c-4a5d-a4cf-a25a434707c8", "", this.f28599b.j().g());
                    this.A = h2.r.d(this.f28599b.j().c("b4e604bc-ff1c-4a5d-a4cf-a25a434707c8", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "01920559-400c-44d4-8100-084fb521b5b0";
                }
                if (this.f21073i > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.C);
                    sb2.append(d0.strcmp(this.C, "") == 0 ? "" : ", ");
                    sb2.append("[\"Seguimiento\",\"Caption\",\"");
                    sb2.append(d0.encodeJSON("Continuar"));
                    sb2.append("\"]");
                    this.C = sb2.toString();
                }
                this.K.setObject(this.f21078n + "gxvar_Sdtcobrados", this.L);
                this.K.setObject(this.f21078n + "gxvar_Sdtnocobrados", this.M);
                this.K.c(this.f21078n + "gxvar_Icoradiovacio", this.A);
                this.K.c(this.f21078n + "gxvar_Icoradioseleccionado", this.B);
                this.K.c(this.f21078n, "true");
            }
            this.G = j10.c(str, "", g10);
            this.B = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
            if (this.f21073i > 0) {
            }
            this.K.setObject(this.f21078n + "gxvar_Sdtcobrados", this.L);
            this.K.setObject(this.f21078n + "gxvar_Sdtnocobrados", this.M);
            this.K.c(this.f21078n + "gxvar_Icoradiovacio", this.A);
            this.K.c(this.f21078n + "gxvar_Icoradioseleccionado", this.B);
            this.K.c(this.f21078n, "true");
        } else {
            this.L = (h2.p) this.K.getObject(this.f21078n + "gxvar_Sdtcobrados");
            this.M = (h2.p) this.K.getObject(this.f21078n + "gxvar_Sdtnocobrados");
            this.A = this.K.b(this.f21078n + "gxvar_Icoradiovacio");
            this.F = "";
            this.B = this.K.b(this.f21078n + "gxvar_Icoradioseleccionado");
            this.G = "";
        }
        if (this.f21077m > 0) {
            this.f21079o[0] = this.D;
            new prc_servicioslocal(this.f28598a, this.f28599b).j("ArticulosCobradosSF", this.f21079o);
            this.D = this.f21079o[0];
            b2.h m10 = b2.a.f5233a.m();
            this.H = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.D));
            this.H.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f21089y));
            this.H.b("2", d0.trim(this.f21090z));
            this.H.b("3", d0.trim(d0.str(this.f21077m, 10, 0)));
            this.f21079o[0] = this.E;
            b2.h c10 = b2.a.f5233a.c("obtarticuloscobrados", this.H);
            this.I = c10;
            if (c10 != null) {
                this.E = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            this.N.fromJSonString(this.E, null);
            String Z = this.N.getgxTv_SdtSDTArticulosCobrados_Cobrados().Z(false);
            this.E = Z;
            this.L.H(Z, null);
            String Z2 = this.N.getgxTv_SdtSDTArticulosCobrados_Nocobrados().Z(false);
            this.E = Z2;
            this.M.H(Z2, null);
            this.E = "";
            if (this.L.size() <= 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.C);
                sb3.append(d0.strcmp(this.C, "") == 0 ? "" : ", ");
                sb3.append("[\"Tablearticuloscobrados\",\"Visible\",\"False\"]");
                this.C = sb3.toString();
            }
            if (this.M.size() <= 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.C);
                sb4.append(d0.strcmp(this.C, "") == 0 ? "" : ", ");
                sb4.append("[\"Tablenoarticuloscobrados\",\"Visible\",\"False\"]");
                this.C = sb4.toString();
            }
        }
        this.f21075k = 1;
        while (this.f21075k <= this.L.size()) {
            h2.p pVar = this.L;
            pVar.D((SdtSDTArticulosCobrados_cobradosItem) pVar.elementAt(this.f21075k - 1));
            ((SdtSDTArticulosCobrados_cobradosItem) this.L.E()).setgxTv_SdtSDTArticulosCobrados_cobradosItem_Imgcsf(this.F);
            ((SdtSDTArticulosCobrados_cobradosItem) this.L.E()).setgxTv_SdtSDTArticulosCobrados_cobradosItem_Imgcsf_gxi(this.A);
            this.f21075k++;
        }
        this.f21076l = 1;
        while (this.f21076l <= this.M.size()) {
            h2.p pVar2 = this.M;
            pVar2.D((SdtSDTArticulosCobrados_noCobradosItem) pVar2.elementAt(this.f21076l - 1));
            ((SdtSDTArticulosCobrados_noCobradosItem) this.M.E()).setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Imgncsf(this.F);
            ((SdtSDTArticulosCobrados_noCobradosItem) this.M.E()).setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Imgncsf_gxi(this.A);
            this.f21076l++;
        }
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtcobrados(this.L);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtnocobrados(this.M);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Comentario(this.f21082r);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradiovacio(this.F);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradiovacio_gxi(this.A);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradioseleccionado(this.G);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradioseleccionado_gxi(this.B);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Reqcoment(this.f21073i);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Historialjson(this.f21087w);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Pedidoid(this.f21077m);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Today(this.f21081q);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Seguridadjson(this.f21089y);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Auxserviciojson(this.f21090z);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Pgmname(this.f21080p);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Nivel(this.f21083s);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Nivelanterior(this.f21086v);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Descripcion(this.f21084t);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Tipoanterior(this.f21085u);
        this.O.setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Gxdynprop("[ " + this.C + " ]");
        this.C = "";
        this.K.setObject(this.f21078n + "gxvar_Sdtcobrados", this.L);
        this.K.setObject(this.f21078n + "gxvar_Sdtnocobrados", this.M);
        i();
    }
}
