package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdpasillos_level_detail extends y implements b2.g {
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
    private List U;
    private List V;
    private SdtSDPasillos_Level_DetailSdt[] W;
    private b2.b X;
    private b0 Y;
    private h2.p Z;

    /* renamed from: a0, reason: collision with root package name */
    private h2.p f21273a0;

    /* renamed from: b0, reason: collision with root package name */
    private h2.p[] f21274b0;

    /* renamed from: c0, reason: collision with root package name */
    private h2.p[] f21275c0;

    /* renamed from: d0, reason: collision with root package name */
    private h2.p f21276d0;

    /* renamed from: e0, reason: collision with root package name */
    private SdtSDPasillos_Level_DetailSdt f21277e0;

    /* renamed from: i, reason: collision with root package name */
    private int f21278i;

    /* renamed from: j, reason: collision with root package name */
    private int f21279j;

    /* renamed from: k, reason: collision with root package name */
    private int f21280k;

    /* renamed from: l, reason: collision with root package name */
    private int f21281l;

    /* renamed from: m, reason: collision with root package name */
    private int f21282m;

    /* renamed from: n, reason: collision with root package name */
    private long f21283n;

    /* renamed from: o, reason: collision with root package name */
    private long f21284o;

    /* renamed from: p, reason: collision with root package name */
    private long f21285p;

    /* renamed from: q, reason: collision with root package name */
    private BigDecimal f21286q;

    /* renamed from: r, reason: collision with root package name */
    private String f21287r;

    /* renamed from: s, reason: collision with root package name */
    private String f21288s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f21289t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f21290u;

    /* renamed from: v, reason: collision with root package name */
    private String f21291v;

    /* renamed from: w, reason: collision with root package name */
    private String f21292w;

    /* renamed from: x, reason: collision with root package name */
    private String f21293x;

    /* renamed from: y, reason: collision with root package name */
    private String f21294y;

    /* renamed from: z, reason: collision with root package name */
    private String f21295z;

    public sdpasillos_level_detail(int i10) {
        super(i10, new u0(sdpasillos_level_detail.class), "");
    }

    private void k(String str, int i10, String str2, long j10, long j11, long j12, boolean z10, String str3, String str4, String str5, boolean z11, int i11, SdtSDPasillos_Level_DetailSdt[] sdtSDPasillos_Level_DetailSdtArr) {
        this.f21291v = str;
        this.f21278i = i10;
        this.N = str2;
        this.f21283n = j10;
        this.f21284o = j11;
        this.f21285p = j12;
        this.f21289t = z10;
        this.f21292w = str3;
        this.f21293x = str4;
        this.f21294y = str5;
        this.f21290u = z11;
        this.f21279j = i11;
        this.W = sdtSDPasillos_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPasillos_Level_DetailSdt[] sdtSDPasillos_Level_DetailSdtArr = {new SdtSDPasillos_Level_DetailSdt()};
        j(hVar.k("AutBinW"), (int) d0.lval(hVar.k("idSucursal")), hVar.k("ImgDepartamento"), d0.lval(hVar.k("DepartamentoId")), d0.lval(hVar.k("PasilloId")), d0.lval(hVar.k("DepartamentoPadreId")), d0.boolval(hVar.k("EsVirtual")), hVar.k("ImagenClase"), hVar.k("ClaseDetallePasillo"), hVar.k("TokenRestric"), d0.boolval(hVar.k("PedidoEditado")), (int) d0.lval(hVar.k("gxid")), sdtSDPasillos_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPasillos_Level_Detail", null);
        SdtSDPasillos_Level_DetailSdt sdtSDPasillos_Level_DetailSdt = sdtSDPasillos_Level_DetailSdtArr[0];
        if (sdtSDPasillos_Level_DetailSdt != null) {
            sdtSDPasillos_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.W[0] = this.f21277e0;
        h();
        g();
    }

    public void j(String str, int i10, String str2, long j10, long j11, long j12, boolean z10, String str3, String str4, String str5, boolean z11, int i11, SdtSDPasillos_Level_DetailSdt[] sdtSDPasillos_Level_DetailSdtArr) {
        k(str, i10, str2, j10, j11, j12, z10, str3, str4, str5, z11, i11, sdtSDPasillos_Level_DetailSdtArr);
    }

    public void l() {
        this.f21277e0 = new SdtSDPasillos_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21287r = "";
        this.X = b2.a.f5233a.k();
        this.f21295z = "";
        this.Z = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.f21273a0 = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.f21274b0 = new h2.p[1];
        this.f21275c0 = new h2.p[1];
        this.A = "";
        this.Y = new b0(String.class, "internal", "");
        this.f21276d0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.B = "";
        this.O = "";
        this.C = "";
        this.f21286q = h2.k.f28513a;
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.P = "";
        this.H = "";
        this.Q = "";
        this.I = "";
        this.R = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.f21288s = "SDPasillos";
    }

    protected void m() {
        String str;
        String str2;
        StringBuilder sb2;
        StringBuilder sb3;
        String str3;
        String str4 = "gxid_" + d0.str(this.f21279j, 8, 0);
        this.f21287r = str4;
        if (d0.strcmp(this.X.b(str4), "") == 0) {
            if (this.f21290u) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f21295z);
                sb4.append(d0.strcmp(this.f21295z, "") == 0 ? "" : ", ");
                sb4.append("[\"Componentecronometro\",\"Object\",\"sd:compcronometro\"]");
                this.f21295z = sb4.toString();
            }
            this.X.setObject(this.f21287r + "gxvar_Imagenes", this.Z);
            this.X.setObject(this.f21287r + "gxvar_Sdtpasillos", this.f21273a0);
            this.X.c(this.f21287r, "true");
        } else {
            this.f21273a0 = (h2.p) this.X.getObject(this.f21287r + "gxvar_Sdtpasillos");
            this.Z = (h2.p) this.X.getObject(this.f21287r + "gxvar_Imagenes");
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f21295z);
        sb5.append(d0.strcmp(this.f21295z, "") == 0 ? "" : ", ");
        sb5.append("[\"Ctldepartamentoimagen\",\"Class\",\"");
        sb5.append(d0.encodeJSON(this.f21292w));
        sb5.append("\"]");
        this.f21295z = sb5.toString();
        if (this.f21289t) {
            b2.h m10 = b2.a.f5233a.m();
            this.S = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f21291v));
            this.S.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f21294y));
            str = "gxvar_Imagenes";
            str2 = ", ";
            this.S.b("2", d0.trim(d0.str(this.f21278i, 8, 0)));
            this.S.b("3", d0.trim(d0.str(this.f21283n, 10, 0)));
            this.S.b("4", d0.trim(d0.str(this.f21285p, 10, 0)));
            this.S.b("5", d0.trim(d0.str(this.f21284o, 10, 0)));
            this.S.b("6", d0.trim(this.N));
            this.f21275c0[0] = this.Z;
            this.f21274b0[0] = this.f21273a0;
            b2.h c10 = b2.a.f5233a.c("controladorpasillos", this.S);
            this.T = c10;
            if (c10 != null) {
                this.Z = new h2.p();
                List<b2.d> list = (List) this.T.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.U = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                        sdtSDTDepartamento.entitytosdt(dVar);
                        this.Z.add(sdtSDTDepartamento);
                    }
                }
                this.f21273a0 = new h2.p();
                List<b2.d> list2 = (List) this.T.a("2");
                this.V = list2;
                if (list2 != null) {
                    for (b2.d dVar2 : list2) {
                        SdtSDTDepartamento sdtSDTDepartamento2 = new SdtSDTDepartamento();
                        sdtSDTDepartamento2.entitytosdt(dVar2);
                        this.f21273a0.add(sdtSDTDepartamento2);
                    }
                }
            }
        } else {
            str = "gxvar_Imagenes";
            str2 = ", ";
            b2.h m11 = b2.a.f5233a.m();
            this.S = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f21291v));
            this.S.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f21294y));
            this.S.b("2", d0.trim(d0.str(this.f21278i, 8, 0)));
            this.S.b("3", d0.trim(d0.str(0L, 10, 0)));
            this.S.b("4", d0.trim(d0.str(this.f21283n, 10, 0)));
            this.S.b("5", d0.trim(d0.str(this.f21284o, 10, 0)));
            this.S.b("6", d0.trim(this.N));
            this.f21274b0[0] = this.Z;
            this.f21275c0[0] = this.f21273a0;
            b2.h c11 = b2.a.f5233a.c("controladorpasillos", this.S);
            this.T = c11;
            if (c11 != null) {
                this.Z = new h2.p();
                List<b2.d> list3 = (List) this.T.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.U = list3;
                if (list3 != null) {
                    for (b2.d dVar3 : list3) {
                        SdtSDTDepartamento sdtSDTDepartamento3 = new SdtSDTDepartamento();
                        sdtSDTDepartamento3.entitytosdt(dVar3);
                        this.Z.add(sdtSDTDepartamento3);
                    }
                }
                this.f21273a0 = new h2.p();
                List<b2.d> list4 = (List) this.T.a("2");
                this.V = list4;
                if (list4 != null) {
                    for (b2.d dVar4 : list4) {
                        SdtSDTDepartamento sdtSDTDepartamento4 = new SdtSDTDepartamento();
                        sdtSDTDepartamento4.entitytosdt(dVar4);
                        this.f21273a0.add(sdtSDTDepartamento4);
                    }
                }
            }
        }
        this.f21280k = 1;
        while (this.f21280k <= this.f21273a0.size()) {
            h2.p pVar = this.f21273a0;
            pVar.D((SdtSDTDepartamento) pVar.elementAt(this.f21280k - 1));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.A);
            sb6.append(d0.strcmp(this.A, "") == 0 ? "" : str2);
            sb6.append("[\"Tablapasilloimagen\",\"Class\",\"");
            sb6.append(d0.encodeJSON(this.f21293x));
            sb6.append("\"]");
            this.A = sb6.toString();
            if (((SdtSDTDepartamento) this.f21273a0.E()).getgxTv_SdtSDTDepartamento_Departamentoarticulostotal() > 0) {
                sb2 = new StringBuilder();
                sb2.append(this.A);
                sb2.append(d0.strcmp(this.A, "") == 0 ? "" : str2);
                sb2.append("[\"Tablapasilloimagen\",\"Visible\",\"False\"]");
                this.A = sb2.toString();
                sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(d0.strcmp(this.A, "") == 0 ? "" : str2);
                str3 = "[\"Ctldepartamentoarticulostotal\",\"Visible\",\"True\"]";
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.A);
                sb2.append(d0.strcmp(this.A, "") == 0 ? "" : str2);
                sb2.append("[\"Tablapasilloimagen\",\"Visible\",\"True\"]");
                this.A = sb2.toString();
                sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(d0.strcmp(this.A, "") == 0 ? "" : str2);
                str3 = "[\"Ctldepartamentoarticulostotal\",\"Visible\",\"False\"]";
            }
            sb3.append(str3);
            this.A = sb3.toString();
            String str5 = "[" + this.A + "]";
            this.A = str5;
            this.Y.l(str5, 0);
            this.A = "";
            this.f21280k++;
        }
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Gxprops_sdtpasillos(this.Y.Z(false));
        this.Y.clear();
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Imagenes(this.Z);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Sdtpasillos(this.f21273a0);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Sdtsugerenciabusqueda(this.f21276d0);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Totalarticulos(this.f21281l);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Sucursalnombre(this.B);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Flechaseleccion(this.O);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Flechaseleccion_gxi(this.C);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Importetotal(this.f21286q);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Titulo(this.D);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Departamentodescripcion(this.E);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Departamentoid(this.f21283n);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Campobusqueda(this.F);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Descripcionmensaje(this.G);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Alwayson(this.P);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Alwayson_gxi(this.H);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Iconocierraaviso(this.Q);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Iconocierraaviso_gxi(this.I);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Iconocancelacion(this.R);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Iconocancelacion_gxi(this.J);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Timercarrito(this.f21282m);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Menuseccion(this.K);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Formatoseleccionado(this.L);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Autbinw(this.f21291v);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Idsucursal(this.f21278i);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Pgmname(this.f21288s);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Imgdepartamento(this.N);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Imgdepartamento_gxi(this.M);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Pasilloid(this.f21284o);
        this.f21277e0.setgxTv_SdtSDPasillos_Level_DetailSdt_Gxdynprop("[ " + this.f21295z + " ]");
        this.f21295z = "";
        this.X.setObject(this.f21287r + "gxvar_Sdtpasillos", this.f21273a0);
        this.X.setObject(this.f21287r + str, this.Z);
        i();
    }
}
