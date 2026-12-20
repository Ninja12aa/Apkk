package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.lacomerapp.mobile.SdtsdtHomeControlador;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdplantillahomefresko_level_detail extends y implements b2.g {
    private String[] A;
    private String[] B;
    private String C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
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
    private String f21589a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f21590b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f21591c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f21592d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f21593e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f21594f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f21595g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f21596h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f21597i;

    /* renamed from: i0, reason: collision with root package name */
    private String f21598i0;

    /* renamed from: j, reason: collision with root package name */
    private byte f21599j;

    /* renamed from: j0, reason: collision with root package name */
    private String f21600j0;

    /* renamed from: k, reason: collision with root package name */
    private short f21601k;

    /* renamed from: k0, reason: collision with root package name */
    private String f21602k0;

    /* renamed from: l, reason: collision with root package name */
    private short f21603l;

    /* renamed from: l0, reason: collision with root package name */
    private String f21604l0;

    /* renamed from: m, reason: collision with root package name */
    private short f21605m;

    /* renamed from: m0, reason: collision with root package name */
    private String f21606m0;

    /* renamed from: n, reason: collision with root package name */
    private short f21607n;

    /* renamed from: n0, reason: collision with root package name */
    private b2.h f21608n0;

    /* renamed from: o, reason: collision with root package name */
    private short f21609o;

    /* renamed from: o0, reason: collision with root package name */
    private b2.h f21610o0;

    /* renamed from: p, reason: collision with root package name */
    private int f21611p;

    /* renamed from: p0, reason: collision with root package name */
    private SdtsdtHomeControlador f21612p0;

    /* renamed from: q, reason: collision with root package name */
    private int f21613q;

    /* renamed from: q0, reason: collision with root package name */
    private SdtSDPlantillaHomeFresko_Level_DetailSdt[] f21614q0;

    /* renamed from: r, reason: collision with root package name */
    private int f21615r;

    /* renamed from: r0, reason: collision with root package name */
    private b2.b f21616r0;

    /* renamed from: s, reason: collision with root package name */
    private int f21617s;

    /* renamed from: s0, reason: collision with root package name */
    private h2.p f21618s0;

    /* renamed from: t, reason: collision with root package name */
    private long f21619t;

    /* renamed from: t0, reason: collision with root package name */
    private h2.p f21620t0;

    /* renamed from: u, reason: collision with root package name */
    private long f21621u;

    /* renamed from: u0, reason: collision with root package name */
    private SdtSDPlantillaHomeFresko_Level_DetailSdt f21622u0;

    /* renamed from: v, reason: collision with root package name */
    private long f21623v;

    /* renamed from: w, reason: collision with root package name */
    private long f21624w;

    /* renamed from: x, reason: collision with root package name */
    private long[] f21625x;

    /* renamed from: y, reason: collision with root package name */
    private BigDecimal f21626y;

    /* renamed from: z, reason: collision with root package name */
    private String f21627z;

    public sdplantillahomefresko_level_detail(int i10) {
        super(i10, new u0(sdplantillahomefresko_level_detail.class), "");
    }

    private void k(String str, String str2, short s10, String str3, byte b10, int i10, String str4, short s11, long j10, long j11, long j12, String str5, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str6, int i11, SdtSDPlantillaHomeFresko_Level_DetailSdt[] sdtSDPlantillaHomeFresko_Level_DetailSdtArr) {
        this.J = str;
        this.K = str2;
        this.f21601k = s10;
        this.L = str3;
        this.f21597i = b10;
        this.f21611p = i10;
        this.M = str4;
        this.f21603l = s11;
        this.f21619t = j10;
        this.f21621u = j11;
        this.f21623v = j12;
        this.N = str5;
        this.D = z10;
        this.E = z11;
        this.F = z12;
        this.G = z13;
        this.H = z14;
        this.O = str6;
        this.f21613q = i11;
        this.f21614q0 = sdtSDPlantillaHomeFresko_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaHomeFresko_Level_DetailSdt[] sdtSDPlantillaHomeFresko_Level_DetailSdtArr = {new SdtSDPlantillaHomeFresko_Level_DetailSdt()};
        j(hVar.k("FormatoSeleccionado"), hVar.k("MenuSeccion"), (short) d0.lval(hVar.k("opcion")), hVar.k("AutBinW"), (byte) d0.lval(hVar.k("SmartDeviceType")), (int) d0.lval(hVar.k("idSucursal")), hVar.k("Formato"), (short) d0.lval(hVar.k("succFmt")), d0.lval(hVar.k("PedidoId")), d0.lval(hVar.k("CarritoId")), d0.lval(hVar.k("ClienteId")), hVar.k("ResSeguridadJSON"), d0.boolval(hVar.k("IsSuscripcion")), d0.boolval(hVar.k("IsSuscripcionActiva")), d0.boolval(hVar.k("IsSmartList")), d0.boolval(hVar.k("IsOrderEdited")), d0.boolval(hVar.k("IsArtTop")), hVar.k("auxFormId"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaHomeFresko_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaHomeFresko_Level_Detail", null);
        SdtSDPlantillaHomeFresko_Level_DetailSdt sdtSDPlantillaHomeFresko_Level_DetailSdt = sdtSDPlantillaHomeFresko_Level_DetailSdtArr[0];
        if (sdtSDPlantillaHomeFresko_Level_DetailSdt != null) {
            sdtSDPlantillaHomeFresko_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21614q0[0] = this.f21622u0;
        h();
        g();
    }

    public void j(String str, String str2, short s10, String str3, byte b10, int i10, String str4, short s11, long j10, long j11, long j12, String str5, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str6, int i11, SdtSDPlantillaHomeFresko_Level_DetailSdt[] sdtSDPlantillaHomeFresko_Level_DetailSdtArr) {
        k(str, str2, s10, str3, b10, i10, str4, s11, j10, j11, j12, str5, z10, z11, z12, z13, z14, str6, i11, sdtSDPlantillaHomeFresko_Level_DetailSdtArr);
    }

    public void l() {
        this.f21622u0 = new SdtSDPlantillaHomeFresko_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21627z = "";
        this.f21616r0 = b2.a.f5233a.k();
        this.P = "";
        this.f21612p0 = new SdtsdtHomeControlador(this.f28598a, this.f28599b);
        this.f21625x = new long[1];
        this.Q = "";
        this.A = new String[1];
        this.R = "";
        this.B = new String[1];
        this.f21620t0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21618s0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.S = "";
        this.f21598i0 = "";
        this.T = "";
        this.f21626y = h2.k.f28513a;
        this.U = "";
        this.V = "";
        this.W = "";
        this.X = "";
        this.f21600j0 = "";
        this.Y = "";
        this.I = "";
        this.Z = "";
        this.f21589a0 = "";
        this.f21590b0 = "";
        this.f21591c0 = "";
        this.f21592d0 = "";
        this.f21602k0 = "";
        this.f21593e0 = "";
        this.f21604l0 = "";
        this.f21594f0 = "";
        this.f21606m0 = "";
        this.f21595g0 = "";
        this.f21596h0 = "";
        this.C = "SDPlantillaHomeFresko";
    }

    protected void m() {
        StringBuilder sb2;
        String str = "gxid_" + d0.str(this.f21613q, 8, 0);
        this.f21627z = str;
        if (d0.strcmp(this.f21616r0.b(str), "") == 0) {
            if (d0.strcmp("", this.O) != 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.P);
                sb3.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb3.append("[\"Componentnotifica\",\"Object\",\"sd:mobile.cmpt_encuestav3?");
                sb3.append(d0.URLEncode(d0.rtrim(this.O)));
                sb3.append("\"]");
                this.P = sb3.toString();
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.P);
            sb4.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
            sb4.append("[\"Componentbanner\",\"Object\",\"sd:mobile.cmphomebanner?");
            sb4.append(d0.URLEncode(d0.ltrim(d0.str(this.f21611p, 8, 0))));
            sb4.append(",");
            sb4.append(d0.URLEncode(d0.ltrim(d0.str(this.f21603l, 4, 0))));
            sb4.append("\"]");
            this.P = sb4.toString();
            if (this.f21597i == 1) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.P);
                sb5.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb5.append("[\"Componentedos\",\"Object\",\"sd:mobile.cmphomeenviogratis?");
                sb5.append(d0.URLEncode(d0.ltrim(d0.str(this.f21611p, 8, 0))));
                sb5.append(",");
                sb5.append(d0.URLEncode(d0.ltrim(d0.str(this.f21597i, 1, 0))));
                sb5.append("\"]");
                this.P = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.P);
                sb6.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb6.append("[\"Componentetres\",\"Object\",\"sd:mobile.cmphomedestacado?");
                sb6.append(d0.URLEncode(d0.ltrim(d0.str(this.f21611p, 8, 0))));
                sb6.append(",");
                sb6.append(d0.URLEncode(d0.ltrim(d0.str(this.f21597i, 1, 0))));
                sb6.append("\"]");
                this.P = sb6.toString();
            }
            if (this.H) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.P);
                sb7.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb7.append("[\"Componentarttop\",\"Object\",\"sd:comparticulostop?");
                sb7.append(d0.URLEncode(d0.ltrim(d0.str(this.f21621u, 14, 0))));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.ltrim(d0.str(this.f21619t, 10, 0))));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.ltrim(d0.str(this.f21623v, 10, 0))));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.ltrim(d0.str(this.f21611p, 8, 0))));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.booltostr(this.f21612p0.getgxTv_SdtsdtHomeControlador_Isexistemonedero())));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.booltostr(this.f21612p0.getgxTv_SdtsdtHomeControlador_Isvtacontrolada())));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.rtrim(this.f21612p0.getgxTv_SdtsdtHomeControlador_Titulotop())));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.booltostr(this.f21612p0.getgxTv_SdtsdtHomeControlador_Isenvioexpress())));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.booltostr(this.f21612p0.getgxTv_SdtsdtHomeControlador_Iscarritovacio())));
                sb7.append(",");
                sb7.append(d0.URLEncode(d0.ltrim(d0.str(this.f21612p0.getgxTv_SdtsdtHomeControlador_Contadorexpress(), 4, 0))));
                sb7.append("\"]");
                this.P = sb7.toString();
            }
            if (!this.D || this.E) {
                sb2 = new StringBuilder();
                sb2.append(this.P);
                sb2.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb2.append("[\"Tabla_comerplus\",\"Visible\",\"False\"]");
            } else {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.P);
                sb8.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb8.append("[\"Tabla_comerplus\",\"Visible\",\"True\"]");
                this.P = sb8.toString();
                sb2 = new StringBuilder();
                sb2.append(this.P);
                sb2.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb2.append("[\"Component_plus\",\"Object\",\"sd:mobile.cmphomecomerplus?");
                sb2.append(d0.URLEncode(d0.rtrim(this.M)));
                sb2.append("\"]");
            }
            this.P = sb2.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.P);
            sb9.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
            sb9.append("[\"Componentecuatro\",\"Object\",\"sd:mobile.cmphomedepartamento?");
            sb9.append(d0.URLEncode(d0.ltrim(d0.str(this.f21611p, 8, 0))));
            sb9.append("\"]");
            this.P = sb9.toString();
            this.f21599j = (byte) 2;
            new SdtClientStorage(this.f28598a, this.f28599b).m("ORIGENTOP", d0.str(this.f21599j, 2, 0));
            StringBuilder sb10 = new StringBuilder();
            sb10.append(this.P);
            sb10.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
            sb10.append("[\"Component2\",\"Object\",\"sd:sdmenulateral?");
            sb10.append(d0.URLEncode(d0.rtrim(this.M)));
            sb10.append("\"]");
            this.P = sb10.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(this.P);
            sb11.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
            sb11.append("[\"Componenteteclado\",\"Object\",\"sd:sdteclado\"]");
            this.P = sb11.toString();
            if (this.F && this.f21623v > 0) {
                b2.h m10 = b2.a.f5233a.m();
                this.f21608n0 = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.L));
                this.f21608n0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f21623v, 10, 0)));
                this.f21608n0.b("2", d0.trim(d0.str(this.f21611p, 8, 0)));
                this.f21608n0.b("3", d0.trim(this.M));
                this.f21625x[0] = this.f21624w;
                this.A[0] = this.Q;
                this.B[0] = this.R;
                b2.h c10 = b2.a.f5233a.c("getsmartlist", this.f21608n0);
                this.f21610o0 = c10;
                if (c10 != null) {
                    this.f21624w = d0.lval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                    this.Q = this.f21610o0.k("2");
                    this.R = this.f21610o0.k("3");
                }
                if (this.f21624w > 0) {
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(this.P);
                    sb12.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                    sb12.append("[\"Cmpsmartlist\",\"Object\",\"sd:sdsmartlist?");
                    sb12.append(d0.URLEncode(d0.rtrim(this.M)));
                    sb12.append(",");
                    sb12.append(d0.URLEncode(d0.ltrim(d0.str(this.f21624w, 10, 0))));
                    sb12.append(",");
                    sb12.append(d0.URLEncode(d0.rtrim(this.Q)));
                    sb12.append(",");
                    sb12.append(d0.URLEncode(d0.rtrim(this.R)));
                    sb12.append("\"]");
                    this.P = sb12.toString();
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append(this.P);
                    sb13.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                    sb13.append("[\"Tbsmartlist\",\"Visible\",\"True\"]");
                    this.P = sb13.toString();
                }
            }
            if (this.G && this.f21623v > 0) {
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.P);
                sb14.append(d0.strcmp(this.P, "") == 0 ? "" : ", ");
                sb14.append("[\"Componente\",\"Object\",\"sd:sdedicionpedido?");
                sb14.append(d0.URLEncode(d0.rtrim(this.M)));
                sb14.append(",");
                sb14.append(d0.URLEncode(d0.ltrim(d0.str(this.f21623v, 10, 0))));
                sb14.append(",");
                sb14.append(d0.URLEncode(d0.ltrim(d0.str(this.f21611p, 8, 0))));
                sb14.append(",");
                sb14.append(d0.URLEncode(d0.rtrim(this.N)));
                sb14.append("\"]");
                this.P = sb14.toString();
            }
            this.f21616r0.c(this.f21627z, "true");
        }
        this.f21605m = (short) 1;
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Sdtsugerenciabusqueda(this.f21620t0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Sdtlistaarticulotimbres(this.f21618s0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Totalarticulos(this.f21615r);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Sucursalnombre(this.S);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Flechaseleccion(this.f21598i0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Flechaseleccion_gxi(this.T);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Importetotal(this.f21626y);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Titulo(this.U);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Bienvenida(this.V);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Timer(this.f21617s);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Campobusqueda(this.W);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Descripcionmensaje(this.X);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Alwayson(this.f21600j0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Alwayson_gxi(this.Y);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Nota(this.I);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Monedero(this.Z);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Timbresrestantes(this.f21607n);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Timbrescanjeados(this.f21609o);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Articulodescripcion(this.f21589a0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Articulomarca(this.f21590b0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Mensajetitulo(this.f21591c0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Mensajedescripcion(this.f21592d0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Iconocierraaviso(this.f21602k0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Iconocierraaviso_gxi(this.f21593e0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Iconocancelacion(this.f21604l0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Iconocancelacion_gxi(this.f21594f0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Iconoedicion(this.f21606m0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Iconoedicion_gxi(this.f21595g0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Mensaje(this.f21596h0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Smartdevicetype(this.f21597i);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Menuseccion(this.K);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Clienteid(this.f21623v);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Pgmname(this.C);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Formato(this.M);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Autbinw(this.L);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Resseguridadjson(this.N);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Sdthomecontrolador(this.f21612p0);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Idsucursal(this.f21611p);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Pedidoid(this.f21619t);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Carritoid(this.f21621u);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Auxformid(this.O);
        this.f21622u0.setgxTv_SdtSDPlantillaHomeFresko_Level_DetailSdt_Gxdynprop("[ " + this.P + " ]");
        this.P = "";
        i();
    }
}
