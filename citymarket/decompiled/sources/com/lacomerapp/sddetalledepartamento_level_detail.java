package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sddetalledepartamento_level_detail extends y implements b2.g {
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
    private String f20861a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f20862b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f20863c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f20864d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f20865e0;

    /* renamed from: f0, reason: collision with root package name */
    private b2.h f20866f0;

    /* renamed from: g0, reason: collision with root package name */
    private b2.h f20867g0;

    /* renamed from: h0, reason: collision with root package name */
    private List f20868h0;

    /* renamed from: i, reason: collision with root package name */
    private short f20869i;

    /* renamed from: i0, reason: collision with root package name */
    private List f20870i0;

    /* renamed from: j, reason: collision with root package name */
    private short f20871j;

    /* renamed from: j0, reason: collision with root package name */
    private SdtSDDetalleDepartamento_Level_DetailSdt[] f20872j0;

    /* renamed from: k, reason: collision with root package name */
    private short f20873k;

    /* renamed from: k0, reason: collision with root package name */
    private b2.b f20874k0;

    /* renamed from: l, reason: collision with root package name */
    private short f20875l;

    /* renamed from: l0, reason: collision with root package name */
    private h2.p f20876l0;

    /* renamed from: m, reason: collision with root package name */
    private int f20877m;

    /* renamed from: m0, reason: collision with root package name */
    private h2.p[] f20878m0;

    /* renamed from: n, reason: collision with root package name */
    private int f20879n;

    /* renamed from: n0, reason: collision with root package name */
    private h2.p f20880n0;

    /* renamed from: o, reason: collision with root package name */
    private int f20881o;

    /* renamed from: o0, reason: collision with root package name */
    private h2.p[] f20882o0;

    /* renamed from: p, reason: collision with root package name */
    private int f20883p;

    /* renamed from: p0, reason: collision with root package name */
    private h2.p f20884p0;

    /* renamed from: q, reason: collision with root package name */
    private int f20885q;

    /* renamed from: q0, reason: collision with root package name */
    private h2.p f20886q0;

    /* renamed from: r, reason: collision with root package name */
    private int f20887r;

    /* renamed from: r0, reason: collision with root package name */
    private SdtSDDetalleDepartamento_Level_DetailSdt f20888r0;

    /* renamed from: s, reason: collision with root package name */
    private long f20889s;

    /* renamed from: t, reason: collision with root package name */
    private long f20890t;

    /* renamed from: u, reason: collision with root package name */
    private long f20891u;

    /* renamed from: v, reason: collision with root package name */
    private BigDecimal f20892v;

    /* renamed from: w, reason: collision with root package name */
    private String f20893w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f20894x;

    /* renamed from: y, reason: collision with root package name */
    private String f20895y;

    /* renamed from: z, reason: collision with root package name */
    private String f20896z;

    public sddetalledepartamento_level_detail(int i10) {
        super(i10, new u0(sddetalledepartamento_level_detail.class), "");
    }

    private void k(long j10, String str, int i10, String str2, String str3, String str4, int i11, SdtSDDetalleDepartamento_Level_DetailSdt[] sdtSDDetalleDepartamento_Level_DetailSdtArr) {
        this.f20889s = j10;
        this.A = str;
        this.f20877m = i10;
        this.B = str2;
        this.C = str3;
        this.D = str4;
        this.f20879n = i11;
        this.f20872j0 = sdtSDDetalleDepartamento_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDDetalleDepartamento_Level_DetailSdt[] sdtSDDetalleDepartamento_Level_DetailSdtArr = {new SdtSDDetalleDepartamento_Level_DetailSdt()};
        j(d0.lval(hVar.k("PasilloId")), hVar.k("AutBinW"), (int) d0.lval(hVar.k("idSucursal")), hVar.k("FormatoSeleccionado"), hVar.k("TokenRestric"), hVar.k("DepartamentoVC"), (int) d0.lval(hVar.k("gxid")), sdtSDDetalleDepartamento_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDDetalleDepartamento_Level_Detail", null);
        SdtSDDetalleDepartamento_Level_DetailSdt sdtSDDetalleDepartamento_Level_DetailSdt = sdtSDDetalleDepartamento_Level_DetailSdtArr[0];
        if (sdtSDDetalleDepartamento_Level_DetailSdt != null) {
            sdtSDDetalleDepartamento_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20872j0[0] = this.f20888r0;
        h();
        g();
    }

    public void j(long j10, String str, int i10, String str2, String str3, String str4, int i11, SdtSDDetalleDepartamento_Level_DetailSdt[] sdtSDDetalleDepartamento_Level_DetailSdtArr) {
        k(j10, str, i10, str2, str3, str4, i11, sdtSDDetalleDepartamento_Level_DetailSdtArr);
    }

    public void l() {
        this.f20888r0 = new SdtSDDetalleDepartamento_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20893w = "";
        this.f20874k0 = b2.a.f5233a.k();
        this.E = "";
        this.f20876l0 = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.f20878m0 = new h2.p[1];
        this.F = "";
        this.f20894x = new String[1];
        this.f20880n0 = new h2.p(SdtSdtFiltroAtributo_SdtFiltroAtributoItem.class, "SdtFiltroAtributoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20882o0 = new h2.p[1];
        this.G = "";
        this.f20886q0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20884p0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.H = "";
        this.f20862b0 = "";
        this.I = "";
        this.f20892v = h2.k.f28513a;
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.f20863c0 = "";
        this.U = "";
        this.f20864d0 = "";
        this.V = "";
        this.f20865e0 = "";
        this.W = "";
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.f20861a0 = "";
        this.f20895y = "";
        this.f20896z = "";
        this.f20896z = d0.time();
        this.f20895y = "SDDetalleDepartamento";
        this.f20896z = d0.time();
        this.f20895y = "SDDetalleDepartamento";
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f20879n, 8, 0);
        this.f20893w = str2;
        if (d0.strcmp(this.f20874k0.b(str2), "") == 0) {
            b2.h m10 = b2.a.f5233a.m();
            this.f20866f0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("N_MN_TIMEXESERV"));
            this.f20894x[0] = this.E;
            b2.h c10 = b2.a.f5233a.c("get_propiedad", this.f20866f0);
            this.f20867g0 = c10;
            if (c10 != null) {
                this.E = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            this.f20890t = d0.lval(this.E);
            b2.h m11 = b2.a.f5233a.m();
            this.f20866f0 = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.A));
            this.f20866f0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.C));
            this.f20866f0.b("2", d0.trim(d0.str(this.f20877m, 8, 0)));
            this.f20866f0.b("3", d0.trim(this.D));
            this.f20866f0.b("4", d0.trim(d0.str(this.f20889s, 10, 0)));
            this.f20866f0.b("5", d0.trim(this.B));
            this.f20866f0.b("6", d0.trim("D"));
            this.f20878m0[0] = this.f20876l0;
            this.f20894x[0] = this.F;
            this.f20882o0[0] = this.f20880n0;
            b2.h c11 = b2.a.f5233a.c("jsondepartamentos_v2", this.f20866f0);
            this.f20867g0 = c11;
            if (c11 != null) {
                this.f20876l0 = new h2.p();
                List<b2.d> list = (List) this.f20867g0.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f20868h0 = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                        sdtSDTDepartamento.entitytosdt(dVar);
                        this.f20876l0.add(sdtSDTDepartamento);
                    }
                }
                this.F = this.f20867g0.k("2");
                this.f20880n0 = new h2.p();
                List<b2.d> list2 = (List) this.f20867g0.a("3");
                this.f20870i0 = list2;
                if (list2 != null) {
                    for (b2.d dVar2 : list2) {
                        SdtSdtFiltroAtributo_SdtFiltroAtributoItem sdtSdtFiltroAtributo_SdtFiltroAtributoItem = new SdtSdtFiltroAtributo_SdtFiltroAtributoItem();
                        sdtSdtFiltroAtributo_SdtFiltroAtributoItem.entitytosdt(dVar2);
                        this.f20880n0.add(sdtSdtFiltroAtributo_SdtFiltroAtributoItem);
                    }
                }
            }
            if (this.f20880n0.size() == 0) {
                sb2 = new StringBuilder();
                sb2.append(this.G);
                sb2.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                str = "[\"Tblmuestrafiltrosatrib\",\"Visible\",\"False\"]";
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.G);
                sb2.append(d0.strcmp(this.G, "") == 0 ? "" : ", ");
                str = "[\"Tblmuestrafiltrosatrib\",\"Visible\",\"True\"]";
            }
            sb2.append(str);
            this.G = sb2.toString();
            this.f20874k0.setObject(this.f20893w + "gxvar_Sdtpasillos", this.f20876l0);
            this.f20874k0.setObject(this.f20893w + "gxvar_Sdtfiltroatributo", this.f20880n0);
            this.f20874k0.c(this.f20893w + "gxvar_Tiempoejecucion", d0.str(this.f20890t, 10, 0));
            this.f20874k0.c(this.f20893w + "gxvar_Nombrepasillo", this.F);
            this.f20874k0.c(this.f20893w, "true");
        } else {
            this.f20890t = d0.lval(this.f20874k0.b(this.f20893w + "gxvar_Tiempoejecucion"));
            this.f20880n0 = (h2.p) this.f20874k0.getObject(this.f20893w + "gxvar_Sdtfiltroatributo");
            this.F = this.f20874k0.b(this.f20893w + "gxvar_Nombrepasillo");
            this.f20876l0 = (h2.p) this.f20874k0.getObject(this.f20893w + "gxvar_Sdtpasillos");
        }
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20886q0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Sdtpasillos(this.f20876l0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Sdtfiltroatributo(this.f20880n0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Sdtlistaarticulotimbres(this.f20884p0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Totalarticulos(this.f20881o);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Sucursalnombre(this.H);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Flechaseleccion(this.f20862b0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Flechaseleccion_gxi(this.I);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Importetotal(this.f20892v);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Titulo(this.J);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Campobusqueda(this.K);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Ordenenviar(this.L);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Minstring(this.M);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Min(this.f20869i);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Slidemaxvalor(this.f20883p);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Maxstring(this.N);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Max(this.f20885q);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Timeragregado(this.f20871j);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Descripcionmensaje(this.O);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Mensajetitulo(this.P);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Mensajedescripcion(this.Q);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Monedero(this.R);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Timbresrestantes(this.f20873k);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Timbrescanjeados(this.f20875l);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Articulodescripcion(this.S);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Articulomarca(this.T);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Alwayson(this.f20863c0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Alwayson_gxi(this.U);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Iconocierraaviso(this.f20864d0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Iconocierraaviso_gxi(this.V);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Iconocancelacion(this.f20865e0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Iconocancelacion_gxi(this.W);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Timercarrito(this.f20887r);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Idsucursal(this.f20877m);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Pasillotempid(this.f20891u);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Pasilloid(this.f20889s);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Autbinw(this.A);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Departamentovc(this.D);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Formatoseleccionado(this.B);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Menuseccion(this.X);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Rprecio(this.Y);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Marca(this.Z);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Oprecio(this.f20861a0);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Tokenrestric(this.C);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Nombrepasillo(this.F);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Pgmname(this.f20895y);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Tiempoejecucion(this.f20890t);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Time(this.f20896z);
        this.f20888r0.setgxTv_SdtSDDetalleDepartamento_Level_DetailSdt_Gxdynprop("[ " + this.G + " ]");
        this.G = "";
        i();
    }
}
