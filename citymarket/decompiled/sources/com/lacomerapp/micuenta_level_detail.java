package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class micuenta_level_detail extends y implements b2.g {
    private String A;
    private String A0;
    private String B;
    private String B0;
    private String C;
    private String C0;
    private String D;
    private String D0;
    private String E;
    private String E0;
    private String F;
    private String F0;
    private String G;
    private String G0;
    private String H;
    private b2.h H0;
    private String I;
    private b2.h I0;
    private String J;
    private SdtSdtConsultaCliDos J0;
    private String K;
    private SdtMiCuenta_Level_DetailSdt[] K0;
    private String L;
    private b2.b L0;
    private String M;
    private h2.p M0;
    private String N;
    private SdtSDTInfoDispositivo N0;
    private String O;
    private SdtMiCuenta_Level_DetailSdt O0;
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
    private String f18864a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f18865b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f18866c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f18867d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f18868e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f18869f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f18870g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f18871h0;

    /* renamed from: i, reason: collision with root package name */
    private short[] f18872i;

    /* renamed from: i0, reason: collision with root package name */
    private String f18873i0;

    /* renamed from: j, reason: collision with root package name */
    private short f18874j;

    /* renamed from: j0, reason: collision with root package name */
    private String f18875j0;

    /* renamed from: k, reason: collision with root package name */
    private int f18876k;

    /* renamed from: k0, reason: collision with root package name */
    private String f18877k0;

    /* renamed from: l, reason: collision with root package name */
    private int f18878l;

    /* renamed from: l0, reason: collision with root package name */
    private String f18879l0;

    /* renamed from: m, reason: collision with root package name */
    private int f18880m;

    /* renamed from: m0, reason: collision with root package name */
    private String f18881m0;

    /* renamed from: n, reason: collision with root package name */
    private long f18882n;

    /* renamed from: n0, reason: collision with root package name */
    private String f18883n0;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal f18884o;

    /* renamed from: o0, reason: collision with root package name */
    private String f18885o0;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal[] f18886p;

    /* renamed from: p0, reason: collision with root package name */
    private String f18887p0;

    /* renamed from: q, reason: collision with root package name */
    private String f18888q;

    /* renamed from: q0, reason: collision with root package name */
    private String f18889q0;

    /* renamed from: r, reason: collision with root package name */
    private String[] f18890r;

    /* renamed from: r0, reason: collision with root package name */
    private String f18891r0;

    /* renamed from: s, reason: collision with root package name */
    private String f18892s;

    /* renamed from: s0, reason: collision with root package name */
    private String f18893s0;

    /* renamed from: t, reason: collision with root package name */
    private String f18894t;

    /* renamed from: t0, reason: collision with root package name */
    private String f18895t0;

    /* renamed from: u, reason: collision with root package name */
    private boolean f18896u;

    /* renamed from: u0, reason: collision with root package name */
    private String f18897u0;

    /* renamed from: v, reason: collision with root package name */
    private boolean f18898v;

    /* renamed from: v0, reason: collision with root package name */
    private String f18899v0;

    /* renamed from: w, reason: collision with root package name */
    private boolean[] f18900w;

    /* renamed from: w0, reason: collision with root package name */
    private String f18901w0;

    /* renamed from: x, reason: collision with root package name */
    private String f18902x;

    /* renamed from: x0, reason: collision with root package name */
    private String f18903x0;

    /* renamed from: y, reason: collision with root package name */
    private String f18904y;

    /* renamed from: y0, reason: collision with root package name */
    private String f18905y0;

    /* renamed from: z, reason: collision with root package name */
    private String f18906z;

    /* renamed from: z0, reason: collision with root package name */
    private String f18907z0;

    public micuenta_level_detail(int i10) {
        super(i10, new u0(micuenta_level_detail.class), "");
    }

    private void k(String str, boolean z10, String str2, String str3, String str4, String str5, int i10, SdtMiCuenta_Level_DetailSdt[] sdtMiCuenta_Level_DetailSdtArr) {
        this.f18902x = str;
        this.f18896u = z10;
        this.f18904y = str2;
        this.f18906z = str3;
        this.A = str4;
        this.B = str5;
        this.f18876k = i10;
        this.K0 = sdtMiCuenta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtMiCuenta_Level_DetailSdt[] sdtMiCuenta_Level_DetailSdtArr = {new SdtMiCuenta_Level_DetailSdt()};
        j(hVar.k("AutBinW"), d0.boolval(hVar.k("IsPanel")), hVar.k("ServJson"), hVar.k("FormatoSel"), hVar.k("ServInfoDispositivoJson"), hVar.k("Correo"), (int) d0.lval(hVar.k("gxid")), sdtMiCuenta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "MiCuenta_Level_Detail", null);
        SdtMiCuenta_Level_DetailSdt sdtMiCuenta_Level_DetailSdt = sdtMiCuenta_Level_DetailSdtArr[0];
        if (sdtMiCuenta_Level_DetailSdt != null) {
            sdtMiCuenta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.K0[0] = this.O0;
        h();
        g();
    }

    public void j(String str, boolean z10, String str2, String str3, String str4, String str5, int i10, SdtMiCuenta_Level_DetailSdt[] sdtMiCuenta_Level_DetailSdtArr) {
        k(str, z10, str2, str3, str4, str5, i10, sdtMiCuenta_Level_DetailSdtArr);
    }

    public void l() {
        this.O0 = new SdtMiCuenta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f18888q = "";
        this.L0 = b2.a.f5233a.k();
        this.N0 = new SdtSDTInfoDispositivo(this.f28598a, this.f28599b);
        this.J0 = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
        this.C = "";
        this.D = "";
        this.f18890r = new String[1];
        this.f18889q0 = "";
        this.E = "";
        this.f18884o = h2.k.f28513a;
        this.f18872i = new short[1];
        this.f18886p = new BigDecimal[1];
        this.f18900w = new boolean[1];
        this.F = "";
        this.M0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.G = "";
        this.f18891r0 = "";
        this.H = "";
        this.I = "";
        this.f18893s0 = "";
        this.J = "";
        this.K = "";
        this.f18895t0 = "";
        this.L = "";
        this.f18897u0 = "";
        this.M = "";
        this.f18899v0 = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.f18901w0 = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.f18903x0 = "";
        this.T = "";
        this.U = "";
        this.V = "";
        this.f18905y0 = "";
        this.W = "";
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.f18907z0 = "";
        this.f18864a0 = "";
        this.f18865b0 = "";
        this.A0 = "";
        this.f18866c0 = "";
        this.f18867d0 = "";
        this.B0 = "";
        this.f18868e0 = "";
        this.C0 = "";
        this.f18869f0 = "";
        this.D0 = "";
        this.f18870g0 = "";
        this.E0 = "";
        this.f18871h0 = "";
        this.f18873i0 = "";
        this.F0 = "";
        this.f18875j0 = "";
        this.f18877k0 = "";
        this.f18892s = "";
        this.G0 = "";
        this.f18879l0 = "";
        this.f18881m0 = "";
        this.f18883n0 = "";
        this.f18885o0 = "";
        this.f18887p0 = "";
        this.f18894t = "MiCuenta";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f18876k, 8, 0);
        this.f18888q = str;
        if (d0.strcmp(this.L0.b(str), "") == 0) {
            if (this.f18896u) {
                this.N0.fromJSonString(this.A, null);
                this.N0.setgxTv_SdtSDTInfoDispositivo_Sesionemail(this.B);
                this.N0.setgxTv_SdtSDTInfoDispositivo_Sesioncomen(this.J0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().toJSonString(false, true));
                b2.h m10 = b2.a.f5233a.m();
                this.H0 = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(1L, 4, 0)));
                this.H0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18904y));
                this.H0.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.N0.toJSonString(false, true)));
                this.H0.b("2", d0.trim(new lpem_001e(this.f28598a, this.f28599b).k(this.N0.toJSonString(false, true))));
                this.I0 = b2.a.f5233a.c("serviceasinc", this.H0);
            }
            this.C = this.f18906z;
            b2.h m11 = b2.a.f5233a.m();
            this.H0 = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IMG_AYUDA_MONE"));
            this.H0.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("IMG_AYUDA_MONE")));
            this.f18890r[0] = this.D;
            b2.h c10 = b2.a.f5233a.c("get_propiedad", this.H0);
            this.I0 = c10;
            if (c10 != null) {
                this.D = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            String str2 = this.D;
            this.f18889q0 = str2;
            this.E = h2.r.d(str2, this.f28599b.j());
            this.L0.c(this.f18888q + "gxvar_Totalarticulos", d0.str(this.f18878l, 8, 0));
            this.L0.c(this.f18888q + "gxvar_Importetotal", d0.str(this.f18884o, 12, 2));
            this.L0.c(this.f18888q + "gxvar_Monederoayuimage", this.E);
            this.L0.c(this.f18888q + "gxvar_Formatoseleccionado", this.C);
            this.L0.c(this.f18888q, "true");
        } else {
            this.f18884o = h2.g.a0(this.L0.b(this.f18888q + "gxvar_Importetotal"), ".");
            this.f18878l = (int) d0.lval(this.L0.b(this.f18888q + "gxvar_Totalarticulos"));
            this.C = this.L0.b(this.f18888q + "gxvar_Formatoseleccionado");
            this.E = this.L0.b(this.f18888q + "gxvar_Monederoayuimage");
            this.f18889q0 = "";
        }
        b2.h m12 = b2.a.f5233a.m();
        this.H0 = m12;
        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18902x));
        this.f18872i[0] = (short) this.f18878l;
        this.f18886p[0] = this.f18884o;
        this.f18900w[0] = this.f18898v;
        b2.h c11 = b2.a.f5233a.c("servicecarritototal", this.H0);
        this.I0 = c11;
        if (c11 != null) {
            this.f18878l = (int) d0.lval(c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
            this.f18884o = h2.k.f(this.I0.k("2"));
            this.f18898v = d0.boolval(this.I0.k("3"));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.F);
        sb2.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
        sb2.append("[\"Header_tableimgglobo\",\"Visible\",\"False\"]");
        this.F = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.F);
        sb3.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
        sb3.append("[\"Header_tablaimporte\",\"Visible\",\"False\"]");
        this.F = sb3.toString();
        if (this.f18884o.doubleValue() > 0.0d) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.F);
            sb4.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb4.append("[\"Header_tableimgglobo\",\"Visible\",\"");
            sb4.append(d0.encodeJSON(d0.booltostr(this.f18898v)));
            sb4.append("\"]");
            this.F = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.F);
            sb5.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb5.append("[\"Header_tablaimporte\",\"Visible\",\"True\"]");
            this.F = sb5.toString();
        }
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Sdtsugerenciabusqueda(this.M0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Totalarticulos(this.f18878l);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Sucursalnombre(this.G);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Flechaseleccion(this.f18891r0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Flechaseleccion_gxi(this.H);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Importetotal(this.f18884o);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Titulo(this.I);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icomisdatos(this.f18893s0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icomisdatos_gxi(this.J);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Nombrecompleto(this.K);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogeneroh_resumen(this.f18895t0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogeneroh_resumen_gxi(this.L);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogenerom_resumen(this.f18897u0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogenerom_resumen_gxi(this.M);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icoacceso(this.f18899v0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icoacceso_gxi(this.N);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Telefonocompleto(this.O);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Correoelectronico(this.P);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icomonedero(this.f18901w0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icomonedero_gxi(this.Q);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Monederotexto(this.R);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Inapam(this.S);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Addboni(this.f18903x0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Addboni_gxi(this.T);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Campobusqueda(this.U);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Monederoayuimage(this.f18889q0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Monederoayuimage_gxi(this.E);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Descripcionmensaje(this.V);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Logo(this.f18905y0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Logo_gxi(this.W);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Monederocodigo(this.X);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Nip(this.Y);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Numerotarjeta(this.Z);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Editboni(this.f18907z0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Editboni_gxi(this.f18864a0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Contratarjeta(this.f18865b0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Alwayson(this.A0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Alwayson_gxi(this.f18866c0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Nombre(this.f18867d0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogeneroh(this.B0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogeneroh_gxi(this.f18868e0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogeneroh_seleccion(this.C0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogeneroh_seleccion_gxi(this.f18869f0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogenerom(this.D0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogenerom_gxi(this.f18870g0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogenerom_seleccion(this.E0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icogenerom_seleccion_gxi(this.f18871h0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Apepat(this.f18873i0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Telefono(this.f18882n);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Correo(this.B);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icoactivapromociones(this.F0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icoactivapromociones_gxi(this.f18875j0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Monederonaranja(this.f18877k0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Credencialinapam(this.f18892s);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icomensaje(this.G0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Icomensaje_gxi(this.f18879l0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Cronometro(this.f18874j);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Dummy(this.f18881m0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Timercarrito(this.f18880m);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Menuseccion(this.f18883n0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Formatoseleccionado(this.C);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Origenotp(this.f18885o0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Tokenorigen(this.f18887p0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Pgmname(this.f18894t);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Autbinw(this.f18902x);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Sdtconsultaclidos(this.J0);
        this.O0.setgxTv_SdtMiCuenta_Level_DetailSdt_Gxdynprop("[ " + this.F + " ]");
        this.F = "";
        this.L0.c(this.f18888q + "gxvar_Importetotal", d0.str(this.f18884o, 12, 2));
        this.L0.c(this.f18888q + "gxvar_Totalarticulos", d0.str(this.f18878l, 8, 0));
        i();
    }
}
