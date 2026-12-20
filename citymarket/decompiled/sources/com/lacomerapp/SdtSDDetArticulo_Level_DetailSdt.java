package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDDetArticulo_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap E0 = new HashMap();
    protected String A;
    protected h2.p A0;
    protected String B;
    protected h2.p B0;
    protected boolean C;
    protected h2.p C0;
    protected boolean D;
    protected SdtSDTProducto D0;
    protected boolean E;
    protected boolean F;
    protected boolean G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected String N;
    protected String O;
    protected String P;
    protected String Q;
    protected String R;
    protected String S;
    protected String T;
    protected String U;
    protected String V;
    protected String W;
    protected String X;
    protected String Y;
    protected String Z;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11209a;

    /* renamed from: a0, reason: collision with root package name */
    protected String f11210a0;

    /* renamed from: b, reason: collision with root package name */
    protected short f11211b;

    /* renamed from: b0, reason: collision with root package name */
    protected String f11212b0;

    /* renamed from: c, reason: collision with root package name */
    protected short f11213c;

    /* renamed from: c0, reason: collision with root package name */
    protected String f11214c0;

    /* renamed from: d, reason: collision with root package name */
    protected short f11215d;

    /* renamed from: d0, reason: collision with root package name */
    protected String f11216d0;

    /* renamed from: e, reason: collision with root package name */
    protected short f11217e;

    /* renamed from: e0, reason: collision with root package name */
    protected String f11218e0;

    /* renamed from: f, reason: collision with root package name */
    protected short f11219f;

    /* renamed from: f0, reason: collision with root package name */
    protected String f11220f0;

    /* renamed from: g, reason: collision with root package name */
    protected short f11221g;

    /* renamed from: g0, reason: collision with root package name */
    protected String f11222g0;

    /* renamed from: h, reason: collision with root package name */
    protected short f11223h;

    /* renamed from: h0, reason: collision with root package name */
    protected String f11224h0;

    /* renamed from: i, reason: collision with root package name */
    protected int f11225i;

    /* renamed from: i0, reason: collision with root package name */
    protected String f11226i0;

    /* renamed from: j, reason: collision with root package name */
    protected int f11227j;

    /* renamed from: j0, reason: collision with root package name */
    protected String f11228j0;

    /* renamed from: k, reason: collision with root package name */
    protected int f11229k;

    /* renamed from: k0, reason: collision with root package name */
    protected String f11230k0;

    /* renamed from: l, reason: collision with root package name */
    protected int f11231l;

    /* renamed from: l0, reason: collision with root package name */
    protected String f11232l0;

    /* renamed from: m, reason: collision with root package name */
    protected long f11233m;

    /* renamed from: m0, reason: collision with root package name */
    protected String f11234m0;

    /* renamed from: n, reason: collision with root package name */
    protected long f11235n;

    /* renamed from: n0, reason: collision with root package name */
    protected String f11236n0;

    /* renamed from: o, reason: collision with root package name */
    protected long f11237o;

    /* renamed from: o0, reason: collision with root package name */
    protected String f11238o0;

    /* renamed from: p, reason: collision with root package name */
    protected BigDecimal f11239p;

    /* renamed from: p0, reason: collision with root package name */
    protected String f11240p0;

    /* renamed from: q, reason: collision with root package name */
    protected BigDecimal f11241q;

    /* renamed from: q0, reason: collision with root package name */
    protected String f11242q0;

    /* renamed from: r, reason: collision with root package name */
    protected BigDecimal f11243r;

    /* renamed from: r0, reason: collision with root package name */
    protected String f11244r0;

    /* renamed from: s, reason: collision with root package name */
    protected String f11245s;

    /* renamed from: s0, reason: collision with root package name */
    protected String f11246s0;

    /* renamed from: t, reason: collision with root package name */
    protected String f11247t;

    /* renamed from: t0, reason: collision with root package name */
    protected String f11248t0;

    /* renamed from: u, reason: collision with root package name */
    protected String f11249u;

    /* renamed from: u0, reason: collision with root package name */
    protected String f11250u0;

    /* renamed from: v, reason: collision with root package name */
    protected String f11251v;

    /* renamed from: v0, reason: collision with root package name */
    protected String f11252v0;

    /* renamed from: w, reason: collision with root package name */
    protected String f11253w;

    /* renamed from: w0, reason: collision with root package name */
    protected h2.p f11254w0;

    /* renamed from: x, reason: collision with root package name */
    protected String f11255x;

    /* renamed from: x0, reason: collision with root package name */
    protected h2.p f11256x0;

    /* renamed from: y, reason: collision with root package name */
    protected String f11257y;

    /* renamed from: y0, reason: collision with root package name */
    protected h2.p f11258y0;

    /* renamed from: z, reason: collision with root package name */
    protected String f11259z;

    /* renamed from: z0, reason: collision with root package name */
    protected h2.p f11260z0;

    public SdtSDDetArticulo_Level_DetailSdt() {
        this(new u0(SdtSDDetArticulo_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) E0.get(str);
    }

    public h2.p getgxTv_SdtSDDetArticulo_Level_DetailSdt_Arr_sdt_producto_imagen() {
        if (this.f11254w0 == null) {
            this.f11254w0 = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11209a = (byte) 0;
        return this.f11254w0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Arr_sdt_producto_imagen_IsNull() {
        return this.f11254w0 == null;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Articulodescripcion() {
        return this.W;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Articulomarca() {
        return this.X;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Articulostimbresjson() {
        return this.f11224h0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Artresurtidoautomatico() {
        return this.D;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Autbinw() {
        return this.f11222g0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Campobusqueda() {
        return this.M;
    }

    public long getgxTv_SdtSDDetArticulo_Level_DetailSdt_Carritoid() {
        return this.f11235n;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Clase() {
        return this.f11234m0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Clasepromociontimbres() {
        return this.f11226i0;
    }

    public long getgxTv_SdtSDDetArticulo_Level_DetailSdt_Clieid() {
        return this.f11233m;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Departamentoid() {
        return this.f11218e0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Departamentonombre() {
        return this.f11220f0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Descripcionmensaje() {
        return this.N;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Flechaseleccion() {
        return this.f11236n0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.I;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Formatosel() {
        return this.f11228j0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Formatoseleccionado() {
        return this.f11212b0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxdyncall() {
        return this.A;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxdynprop() {
        return this.f11259z;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_arr_sdt_producto_imagen() {
        return this.f11245s;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_sdtfichatecnica() {
        return this.f11251v;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_sdtlistas() {
        return this.f11249u;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_sdtsugeridos() {
        return this.f11247t;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Icolista() {
        return this.f11240p0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Icolista_gxi() {
        return this.L;
    }

    public short getgxTv_SdtSDDetArticulo_Level_DetailSdt_Icono() {
        return this.f11219f;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocancelacion() {
        return this.f11252v0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocancelacion_gxi() {
        return this.Z;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocierraaviso() {
        return this.f11250u0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocierraaviso_gxi() {
        return this.Y;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen1() {
        return this.f11242q0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen1_gxi() {
        return this.R;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen2() {
        return this.f11244r0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen2_gxi() {
        return this.S;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen3() {
        return this.f11246s0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen3_gxi() {
        return this.T;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen4() {
        return this.f11248t0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen4_gxi() {
        return this.U;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imgoferta() {
        return this.f11238o0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Imgoferta_gxi() {
        return this.K;
    }

    public BigDecimal getgxTv_SdtSDDetArticulo_Level_DetailSdt_Importetotal() {
        return this.f11239p;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Ismsi() {
        return this.E;
    }

    public short getgxTv_SdtSDDetArticulo_Level_DetailSdt_Listaid() {
        return this.f11217e;
    }

    public BigDecimal getgxTv_SdtSDDetArticulo_Level_DetailSdt_Max() {
        return this.f11243r;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Mensajedescripcion() {
        return this.P;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Mensajetitulo() {
        return this.O;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Menuseccion() {
        return this.f11210a0;
    }

    public BigDecimal getgxTv_SdtSDDetArticulo_Level_DetailSdt_Min() {
        return this.f11241q;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Monedero() {
        return this.V;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Nombrelista() {
        return this.Q;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Ordenenviar() {
        return this.f11216d0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Origen() {
        return this.f11253w;
    }

    public short getgxTv_SdtSDDetArticulo_Level_DetailSdt_Paginabusqueda() {
        return this.f11215d;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Palabrabuscar() {
        return this.f11214c0;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Pgmname() {
        return this.f11255x;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Rangoprecio() {
        return this.C;
    }

    public h2.p getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtatributovalor() {
        if (this.f11258y0 == null) {
            this.f11258y0 = new h2.p(SdtSDTAtributoValor_SDTAtributoValorItem.class, "SDTAtributoValorItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11209a = (byte) 0;
        return this.f11258y0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtatributovalor_IsNull() {
        return this.f11258y0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtfichatecnica() {
        if (this.B0 == null) {
            this.B0 = new h2.p(SdtSDTFichaTecnica_SDTFichaTecnicaItem.class, "SDTFichaTecnicaItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11209a = (byte) 0;
        return this.B0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtfichatecnica_IsNull() {
        return this.B0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistaarticulotimbres() {
        if (this.C0 == null) {
            this.C0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11209a = (byte) 0;
        return this.C0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistaarticulotimbres_IsNull() {
        return this.C0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistas() {
        if (this.A0 == null) {
            this.A0 = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11209a = (byte) 0;
        return this.A0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistas_IsNull() {
        return this.A0 == null;
    }

    public SdtSDTProducto getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtproducto() {
        if (this.D0 == null) {
            this.D0 = new SdtSDTProducto(this.remoteHandle, this.context);
        }
        this.f11209a = (byte) 0;
        return this.D0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtproducto_IsNull() {
        return this.D0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11260z0 == null) {
            this.f11260z0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11209a = (byte) 0;
        return this.f11260z0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11260z0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugeridos() {
        if (this.f11256x0 == null) {
            this.f11256x0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11209a = (byte) 0;
        return this.f11256x0;
    }

    public boolean getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugeridos_IsNull() {
        return this.f11256x0 == null;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Stringclieid() {
        return this.f11230k0;
    }

    public int getgxTv_SdtSDDetArticulo_Level_DetailSdt_Succid() {
        return this.f11231l;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Sucursalnombre() {
        return this.H;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Texto() {
        return this.f11232l0;
    }

    public long getgxTv_SdtSDDetArticulo_Level_DetailSdt_Tiempoejecucion() {
        return this.f11237o;
    }

    public short getgxTv_SdtSDDetArticulo_Level_DetailSdt_Timbrescanjeados() {
        return this.f11213c;
    }

    public short getgxTv_SdtSDDetArticulo_Level_DetailSdt_Timbresrestantes() {
        return this.f11211b;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Time() {
        return this.f11257y;
    }

    public int getgxTv_SdtSDDetArticulo_Level_DetailSdt_Timer() {
        return this.f11227j;
    }

    public int getgxTv_SdtSDDetArticulo_Level_DetailSdt_Timercarrito() {
        return this.f11229k;
    }

    public String getgxTv_SdtSDDetArticulo_Level_DetailSdt_Titulo() {
        return this.J;
    }

    public int getgxTv_SdtSDDetArticulo_Level_DetailSdt_Totalarticulos() {
        return this.f11225i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.G = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11245s = "";
        this.f11209a = (byte) 1;
        this.f11247t = "";
        this.f11249u = "";
        this.f11251v = "";
        this.H = "";
        this.f11236n0 = "";
        this.I = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f11239p = bigDecimal;
        this.J = "";
        this.f11238o0 = "";
        this.K = "";
        this.f11240p0 = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.f11242q0 = "";
        this.R = "";
        this.f11244r0 = "";
        this.S = "";
        this.f11246s0 = "";
        this.T = "";
        this.f11248t0 = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.X = "";
        this.f11250u0 = "";
        this.Y = "";
        this.f11252v0 = "";
        this.Z = "";
        this.f11210a0 = "";
        this.f11212b0 = "";
        this.f11253w = "";
        this.f11214c0 = "";
        this.f11216d0 = "";
        this.f11241q = bigDecimal;
        this.f11243r = bigDecimal;
        this.f11218e0 = "";
        this.f11220f0 = "";
        this.f11255x = "";
        this.f11222g0 = "";
        this.f11224h0 = "";
        this.f11226i0 = "";
        this.f11228j0 = "";
        this.f11230k0 = "";
        this.f11232l0 = "";
        this.f11234m0 = "";
        this.f11257y = "";
        this.f11259z = "";
        this.A = "";
        this.B = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.G = false;
        this.B = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11223h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.B) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11221g = (short) 0;
                this.F = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_arr_sdt_producto_imagen")) {
                    this.f11245s = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtsugeridos")) {
                    this.f11247t = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtlistas")) {
                    this.f11249u = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtfichatecnica")) {
                    this.f11251v = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Arr_sdt_producto_imagen")) {
                    if (this.f11254w0 == null) {
                        this.f11254w0 = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11254w0.S(jVar, "Arr_sdt_producto_imagen");
                    }
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Arr_sdt_producto_imagen")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtproducto")) {
                    if (this.D0 == null) {
                        this.D0 = new SdtSDTProducto(this.remoteHandle, this.context);
                    }
                    short readxml = this.D0.readxml(jVar, "Sdtproducto");
                    this.F = true;
                    if (readxml > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtatributovalor")) {
                    if (this.f11258y0 == null) {
                        this.f11258y0 = new h2.p(SdtSDTAtributoValor_SDTAtributoValorItem.class, "SDTAtributoValorItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11258y0.S(jVar, "Sdtatributovalor");
                    }
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtatributovalor")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugeridos")) {
                    if (this.f11256x0 == null) {
                        this.f11256x0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11256x0.S(jVar, "Sdtsugeridos");
                    }
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugeridos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11260z0 == null) {
                        this.f11260z0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11260z0.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                    if (this.A0 == null) {
                        this.A0 = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.A0.S(jVar, "Sdtlistas");
                    }
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtfichatecnica")) {
                    if (this.B0 == null) {
                        this.B0 = new h2.p(SdtSDTFichaTecnica_SDTFichaTecnicaItem.class, "SDTFichaTecnicaItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.B0.S(jVar, "Sdtfichatecnica");
                    }
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtfichatecnica")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistaarticulotimbres")) {
                    if (this.C0 == null) {
                        this.C0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.C0.S(jVar, "Sdtlistaarticulotimbres");
                    }
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistaarticulotimbres")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11225i = (int) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.H = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11236n0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.I = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11239p = h2.k.f(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.J = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgoferta")) {
                    this.f11238o0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgoferta_GXI")) {
                    this.K = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icolista")) {
                    this.f11240p0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icolista_GXI")) {
                    this.L = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.M = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.N = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mensajetitulo")) {
                    this.O = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mensajedescripcion")) {
                    this.P = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombrelista")) {
                    this.Q = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1")) {
                    this.f11242q0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1_GXI")) {
                    this.R = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2")) {
                    this.f11244r0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2_GXI")) {
                    this.S = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3")) {
                    this.f11246s0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3_GXI")) {
                    this.T = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4")) {
                    this.f11248t0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4_GXI")) {
                    this.U = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer")) {
                    this.f11227j = (int) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.V = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbresrestantes")) {
                    this.f11211b = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbrescanjeados")) {
                    this.f11213c = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulodescripcion")) {
                    this.W = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulomarca")) {
                    this.X = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocierraaviso")) {
                    this.f11250u0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocierraaviso_GXI")) {
                    this.Y = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocancelacion")) {
                    this.f11252v0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocancelacion_GXI")) {
                    this.Z = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11229k = (int) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11210a0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11212b0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origen")) {
                    this.f11253w = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Paginabusqueda")) {
                    this.f11215d = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Palabrabuscar")) {
                    this.f11214c0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ordenenviar")) {
                    this.f11216d0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Rangoprecio")) {
                    this.C = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Min")) {
                    this.f11241q = h2.k.f(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Max")) {
                    this.f11243r = h2.k.f(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Departamentoid")) {
                    this.f11218e0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Departamentonombre")) {
                    this.f11220f0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11255x = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f11222g0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Succid")) {
                    this.f11231l = (int) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clieid")) {
                    this.f11233m = getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f11235n = getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulostimbresjson")) {
                    this.f11224h0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tiempoejecucion")) {
                    this.f11237o = getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Artresurtidoautomatico")) {
                    this.D = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clasepromociontimbres")) {
                    this.f11226i0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatosel")) {
                    this.f11228j0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Stringclieid")) {
                    this.f11230k0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Listaid")) {
                    this.f11217e = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Texto")) {
                    this.f11232l0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.f11219f = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clase")) {
                    this.f11234m0 = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11257y = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ismsi")) {
                    this.E = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11259z = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdyncall")) {
                    this.A = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f11221g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.F) {
                    this.f11221g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11223h = (short) (this.f11223h + 1);
                if (this.f11221g == 0 || this.G) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.B);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11223h * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_arr_sdt_producto_imagen", d0.trim(this.f11245s));
        dVar.b("Gxprops_sdtsugeridos", d0.trim(this.f11247t));
        dVar.b("Gxprops_sdtlistas", d0.trim(this.f11249u));
        dVar.b("Gxprops_sdtfichatecnica", d0.trim(this.f11251v));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11254w0 != null) {
            for (int i10 = 0; i10 < this.f11254w0.size(); i10++) {
                SdtSDT_Producto_Imagen sdtSDT_Producto_Imagen = (SdtSDT_Producto_Imagen) this.f11254w0.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Producto_Imagen", dVar, f10);
                sdtSDT_Producto_Imagen.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Arr_sdt_producto_imagen", f10);
        b2.d j10 = b2.a.f5233a.j("", "SDTProducto", dVar);
        SdtSDTProducto sdtSDTProducto = this.D0;
        if (sdtSDTProducto != null) {
            sdtSDTProducto.sdttoentity(j10);
        }
        dVar.b("Sdtproducto", j10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f11258y0 != null) {
            for (int i11 = 0; i11 < this.f11258y0.size(); i11++) {
                SdtSDTAtributoValor_SDTAtributoValorItem sdtSDTAtributoValor_SDTAtributoValorItem = (SdtSDTAtributoValor_SDTAtributoValorItem) this.f11258y0.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTAtributoValor.SDTAtributoValorItem", dVar, f11);
                sdtSDTAtributoValor_SDTAtributoValorItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtatributovalor", f11);
        b2.e f12 = b2.a.f5233a.f();
        if (this.f11256x0 != null) {
            for (int i12 = 0; i12 < this.f11256x0.size(); i12++) {
                SdtSDTProducto sdtSDTProducto2 = (SdtSDTProducto) this.f11256x0.elementAt(i12);
                b2.d b12 = b2.a.f5233a.b("", "SDTProducto", dVar, f12);
                sdtSDTProducto2.sdttoentity(b12);
                f12.l(b12);
            }
        }
        dVar.b("Sdtsugeridos", f12);
        b2.e f13 = b2.a.f5233a.f();
        if (this.f11260z0 != null) {
            for (int i13 = 0; i13 < this.f11260z0.size(); i13++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11260z0.elementAt(i13);
                b2.d b13 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f13);
                sdtSDTSugerenciaBusqueda.sdttoentity(b13);
                f13.l(b13);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f13);
        b2.e f14 = b2.a.f5233a.f();
        if (this.A0 != null) {
            for (int i14 = 0; i14 < this.A0.size(); i14++) {
                SdtSDTLista sdtSDTLista = (SdtSDTLista) this.A0.elementAt(i14);
                b2.d b14 = b2.a.f5233a.b("", "SDTLista", dVar, f14);
                sdtSDTLista.sdttoentity(b14);
                f14.l(b14);
            }
        }
        dVar.b("Sdtlistas", f14);
        b2.e f15 = b2.a.f5233a.f();
        if (this.B0 != null) {
            for (int i15 = 0; i15 < this.B0.size(); i15++) {
                SdtSDTFichaTecnica_SDTFichaTecnicaItem sdtSDTFichaTecnica_SDTFichaTecnicaItem = (SdtSDTFichaTecnica_SDTFichaTecnicaItem) this.B0.elementAt(i15);
                b2.d b15 = b2.a.f5233a.b("", "SDTFichaTecnica.SDTFichaTecnicaItem", dVar, f15);
                sdtSDTFichaTecnica_SDTFichaTecnicaItem.sdttoentity(b15);
                f15.l(b15);
            }
        }
        dVar.b("Sdtfichatecnica", f15);
        b2.e f16 = b2.a.f5233a.f();
        if (this.C0 != null) {
            for (int i16 = 0; i16 < this.C0.size(); i16++) {
                SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item = (SdtSDTListaArticuloTimbres_Item) this.C0.elementAt(i16);
                b2.d b16 = b2.a.f5233a.b("", "SDTListaArticuloTimbres.Item", dVar, f16);
                sdtSDTListaArticuloTimbres_Item.sdttoentity(b16);
                f16.l(b16);
            }
        }
        dVar.b("Sdtlistaarticulotimbres", f16);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11225i, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.H));
        String str = this.f11236n0;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11236n0) : h2.r.b(this.I));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11239p, 12, 2)));
        dVar.b("Titulo", d0.trim(this.J));
        String str2 = this.f11238o0;
        dVar.b("Imgoferta", (str2 == null || str2.length() != 0) ? d0.trim(this.f11238o0) : h2.r.b(this.K));
        String str3 = this.f11240p0;
        dVar.b("Icolista", (str3 == null || str3.length() != 0) ? d0.trim(this.f11240p0) : h2.r.b(this.L));
        dVar.b("Campobusqueda", d0.trim(this.M));
        dVar.b("Descripcionmensaje", d0.trim(this.N));
        dVar.b("Mensajetitulo", d0.trim(this.O));
        dVar.b("Mensajedescripcion", d0.trim(this.P));
        dVar.b("Nombrelista", d0.trim(this.Q));
        String str4 = this.f11242q0;
        dVar.b("Imagen1", (str4 == null || str4.length() != 0) ? d0.trim(this.f11242q0) : h2.r.b(this.R));
        String str5 = this.f11244r0;
        dVar.b("Imagen2", (str5 == null || str5.length() != 0) ? d0.trim(this.f11244r0) : h2.r.b(this.S));
        String str6 = this.f11246s0;
        dVar.b("Imagen3", (str6 == null || str6.length() != 0) ? d0.trim(this.f11246s0) : h2.r.b(this.T));
        String str7 = this.f11248t0;
        dVar.b("Imagen4", (str7 == null || str7.length() != 0) ? d0.trim(this.f11248t0) : h2.r.b(this.U));
        dVar.b("Timer", d0.trim(d0.str(this.f11227j, 6, 0)));
        dVar.b("Monedero", d0.trim(this.V));
        dVar.b("Timbresrestantes", d0.trim(d0.str(this.f11211b, 4, 0)));
        dVar.b("Timbrescanjeados", d0.trim(d0.str(this.f11213c, 4, 0)));
        dVar.b("Articulodescripcion", d0.trim(this.W));
        dVar.b("Articulomarca", d0.trim(this.X));
        String str8 = this.f11250u0;
        dVar.b("Iconocierraaviso", (str8 == null || str8.length() != 0) ? d0.trim(this.f11250u0) : h2.r.b(this.Y));
        String str9 = this.f11252v0;
        dVar.b("Iconocancelacion", (str9 == null || str9.length() != 0) ? d0.trim(this.f11252v0) : h2.r.b(this.Z));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11229k, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11210a0));
        dVar.b("Formatoseleccionado", d0.trim(this.f11212b0));
        dVar.b("Origen", d0.trim(this.f11253w));
        dVar.b("Paginabusqueda", d0.trim(d0.str(this.f11215d, 4, 0)));
        dVar.b("Palabrabuscar", d0.trim(this.f11214c0));
        dVar.b("Ordenenviar", d0.trim(this.f11216d0));
        dVar.b("Rangoprecio", d0.trim(d0.booltostr(this.C)));
        dVar.b("Min", d0.trim(d0.str(this.f11241q, 18, 2)));
        dVar.b("Max", d0.trim(d0.str(this.f11243r, 18, 2)));
        dVar.b("Departamentoid", d0.trim(this.f11218e0));
        dVar.b("Departamentonombre", d0.trim(this.f11220f0));
        dVar.b("Pgmname", d0.trim(this.f11255x));
        dVar.b("Autbinw", d0.trim(this.f11222g0));
        dVar.b("Succid", d0.trim(d0.str(this.f11231l, 8, 0)));
        dVar.b("Clieid", d0.trim(d0.str(this.f11233m, 10, 0)));
        dVar.b("Carritoid", d0.trim(d0.str(this.f11235n, 14, 0)));
        dVar.b("Articulostimbresjson", d0.trim(this.f11224h0));
        dVar.b("Tiempoejecucion", d0.trim(d0.str(this.f11237o, 10, 0)));
        dVar.b("Artresurtidoautomatico", d0.trim(d0.booltostr(this.D)));
        dVar.b("Clasepromociontimbres", d0.trim(this.f11226i0));
        dVar.b("Formatosel", d0.trim(this.f11228j0));
        dVar.b("Stringclieid", d0.trim(this.f11230k0));
        dVar.b("Listaid", d0.trim(d0.str(this.f11217e, 4, 0)));
        dVar.b("Texto", d0.trim(this.f11232l0));
        dVar.b("Icono", d0.trim(d0.str(this.f11219f, 4, 0)));
        dVar.b("Clase", d0.trim(this.f11234m0));
        dVar.b("Time", d0.trim(this.f11257y));
        dVar.b("Ismsi", d0.trim(d0.booltostr(this.E)));
        dVar.b("Gxdynprop", d0.trim(this.f11259z));
        dVar.b("Gxdyncall", d0.trim(this.A));
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Arr_sdt_producto_imagen(h2.p pVar) {
        this.f11209a = (byte) 0;
        this.f11254w0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Arr_sdt_producto_imagen_SetNull() {
        this.f11254w0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Articulodescripcion(String str) {
        this.f11209a = (byte) 0;
        this.W = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Articulomarca(String str) {
        this.f11209a = (byte) 0;
        this.X = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Articulostimbresjson(String str) {
        this.f11209a = (byte) 0;
        this.f11224h0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Artresurtidoautomatico(boolean z10) {
        this.f11209a = (byte) 0;
        this.D = z10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Autbinw(String str) {
        this.f11209a = (byte) 0;
        this.f11222g0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Campobusqueda(String str) {
        this.f11209a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Carritoid(long j10) {
        this.f11209a = (byte) 0;
        this.f11235n = j10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Clase(String str) {
        this.f11209a = (byte) 0;
        this.f11234m0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Clasepromociontimbres(String str) {
        this.f11209a = (byte) 0;
        this.f11226i0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Clieid(long j10) {
        this.f11209a = (byte) 0;
        this.f11233m = j10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Departamentoid(String str) {
        this.f11209a = (byte) 0;
        this.f11218e0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Departamentonombre(String str) {
        this.f11209a = (byte) 0;
        this.f11220f0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11209a = (byte) 0;
        this.N = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11209a = (byte) 0;
        this.f11236n0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11209a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Formatosel(String str) {
        this.f11209a = (byte) 0;
        this.f11228j0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11209a = (byte) 0;
        this.f11212b0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxdyncall(String str) {
        this.f11209a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxdynprop(String str) {
        this.f11209a = (byte) 0;
        this.f11259z = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_arr_sdt_producto_imagen(String str) {
        this.f11209a = (byte) 0;
        this.f11245s = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_sdtfichatecnica(String str) {
        this.f11209a = (byte) 0;
        this.f11251v = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_sdtlistas(String str) {
        this.f11209a = (byte) 0;
        this.f11249u = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Gxprops_sdtsugeridos(String str) {
        this.f11209a = (byte) 0;
        this.f11247t = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Icolista(String str) {
        this.f11209a = (byte) 0;
        this.f11240p0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Icolista_gxi(String str) {
        this.f11209a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Icono(short s10) {
        this.f11209a = (byte) 0;
        this.f11219f = s10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocancelacion(String str) {
        this.f11209a = (byte) 0;
        this.f11252v0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocancelacion_gxi(String str) {
        this.f11209a = (byte) 0;
        this.Z = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocierraaviso(String str) {
        this.f11209a = (byte) 0;
        this.f11250u0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Iconocierraaviso_gxi(String str) {
        this.f11209a = (byte) 0;
        this.Y = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen1(String str) {
        this.f11209a = (byte) 0;
        this.f11242q0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen1_gxi(String str) {
        this.f11209a = (byte) 0;
        this.R = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen2(String str) {
        this.f11209a = (byte) 0;
        this.f11244r0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen2_gxi(String str) {
        this.f11209a = (byte) 0;
        this.S = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen3(String str) {
        this.f11209a = (byte) 0;
        this.f11246s0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen3_gxi(String str) {
        this.f11209a = (byte) 0;
        this.T = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen4(String str) {
        this.f11209a = (byte) 0;
        this.f11248t0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imagen4_gxi(String str) {
        this.f11209a = (byte) 0;
        this.U = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imgoferta(String str) {
        this.f11209a = (byte) 0;
        this.f11238o0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Imgoferta_gxi(String str) {
        this.f11209a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11209a = (byte) 0;
        this.f11239p = bigDecimal;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Ismsi(boolean z10) {
        this.f11209a = (byte) 0;
        this.E = z10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Listaid(short s10) {
        this.f11209a = (byte) 0;
        this.f11217e = s10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Max(BigDecimal bigDecimal) {
        this.f11209a = (byte) 0;
        this.f11243r = bigDecimal;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Mensajedescripcion(String str) {
        this.f11209a = (byte) 0;
        this.P = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Mensajetitulo(String str) {
        this.f11209a = (byte) 0;
        this.O = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Menuseccion(String str) {
        this.f11209a = (byte) 0;
        this.f11210a0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Min(BigDecimal bigDecimal) {
        this.f11209a = (byte) 0;
        this.f11241q = bigDecimal;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Monedero(String str) {
        this.f11209a = (byte) 0;
        this.V = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Nombrelista(String str) {
        this.f11209a = (byte) 0;
        this.Q = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Ordenenviar(String str) {
        this.f11209a = (byte) 0;
        this.f11216d0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Origen(String str) {
        this.f11209a = (byte) 0;
        this.f11253w = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Paginabusqueda(short s10) {
        this.f11209a = (byte) 0;
        this.f11215d = s10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Palabrabuscar(String str) {
        this.f11209a = (byte) 0;
        this.f11214c0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Pgmname(String str) {
        this.f11209a = (byte) 0;
        this.f11255x = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Rangoprecio(boolean z10) {
        this.f11209a = (byte) 0;
        this.C = z10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtatributovalor(h2.p pVar) {
        this.f11209a = (byte) 0;
        this.f11258y0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtatributovalor_SetNull() {
        this.f11258y0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtfichatecnica(h2.p pVar) {
        this.f11209a = (byte) 0;
        this.B0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtfichatecnica_SetNull() {
        this.B0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistaarticulotimbres(h2.p pVar) {
        this.f11209a = (byte) 0;
        this.C0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistaarticulotimbres_SetNull() {
        this.C0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistas(h2.p pVar) {
        this.f11209a = (byte) 0;
        this.A0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtlistas_SetNull() {
        this.A0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtproducto(SdtSDTProducto sdtSDTProducto) {
        this.f11209a = (byte) 0;
        this.D0 = sdtSDTProducto;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtproducto_SetNull() {
        this.D0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11209a = (byte) 0;
        this.f11260z0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11260z0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugeridos(h2.p pVar) {
        this.f11209a = (byte) 0;
        this.f11256x0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sdtsugeridos_SetNull() {
        this.f11256x0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Stringclieid(String str) {
        this.f11209a = (byte) 0;
        this.f11230k0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Succid(int i10) {
        this.f11209a = (byte) 0;
        this.f11231l = i10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11209a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Texto(String str) {
        this.f11209a = (byte) 0;
        this.f11232l0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Tiempoejecucion(long j10) {
        this.f11209a = (byte) 0;
        this.f11237o = j10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Timbrescanjeados(short s10) {
        this.f11209a = (byte) 0;
        this.f11213c = s10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Timbresrestantes(short s10) {
        this.f11209a = (byte) 0;
        this.f11211b = s10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Time(String str) {
        this.f11209a = (byte) 0;
        this.f11257y = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Timer(int i10) {
        this.f11209a = (byte) 0;
        this.f11227j = i10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Timercarrito(int i10) {
        this.f11209a = (byte) 0;
        this.f11229k = i10;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Titulo(String str) {
        this.f11209a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtSDDetArticulo_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11209a = (byte) 0;
        this.f11225i = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDDetArticulo_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_arr_sdt_producto_imagen", this.f11245s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtsugeridos", this.f11247t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtlistas", this.f11249u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtfichatecnica", this.f11251v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11254w0 != null) {
            this.f11254w0.e0(kVar, "Arr_sdt_producto_imagen", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.D0 != null) {
            this.D0.writexml(kVar, "Sdtproducto", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/");
        }
        if (this.f11258y0 != null) {
            this.f11258y0.e0(kVar, "Sdtatributovalor", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11256x0 != null) {
            this.f11256x0.e0(kVar, "Sdtsugeridos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11260z0 != null) {
            this.f11260z0.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.A0 != null) {
            this.A0.e0(kVar, "Sdtlistas", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.B0 != null) {
            this.B0.e0(kVar, "Sdtfichatecnica", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.C0 != null) {
            this.C0.e0(kVar, "Sdtlistaarticulotimbres", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11225i, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.H);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11236n0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.I);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11239p, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.J);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgoferta", this.f11238o0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgoferta_GXI", this.K);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icolista", this.f11240p0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icolista_GXI", this.L);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.M);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.N);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Mensajetitulo", this.O);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Mensajedescripcion", this.P);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nombrelista", this.Q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1", this.f11242q0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1_GXI", this.R);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2", this.f11244r0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2_GXI", this.S);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3", this.f11246s0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3_GXI", this.T);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4", this.f11248t0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4_GXI", this.U);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer", d0.trim(d0.str(this.f11227j, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monedero", this.V);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timbresrestantes", d0.trim(d0.str(this.f11211b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timbrescanjeados", d0.trim(d0.str(this.f11213c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Articulodescripcion", this.W);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Articulomarca", this.X);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocierraaviso", this.f11250u0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocierraaviso_GXI", this.Y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocancelacion", this.f11252v0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocancelacion_GXI", this.Z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11229k, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11210a0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11212b0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origen", this.f11253w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Paginabusqueda", d0.trim(d0.str(this.f11215d, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Palabrabuscar", this.f11214c0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ordenenviar", this.f11216d0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Rangoprecio", d0.booltostr(this.C));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Min", d0.trim(d0.strNoRound(this.f11241q, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Max", d0.trim(d0.strNoRound(this.f11243r, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Departamentoid", this.f11218e0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Departamentonombre", this.f11220f0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11255x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f11222g0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Succid", d0.trim(d0.str(this.f11231l, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clieid", d0.trim(d0.str(this.f11233m, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f11235n, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Articulostimbresjson", this.f11224h0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tiempoejecucion", d0.trim(d0.str(this.f11237o, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Artresurtidoautomatico", d0.booltostr(this.D));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clasepromociontimbres", this.f11226i0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatosel", this.f11228j0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Stringclieid", this.f11230k0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Listaid", d0.trim(d0.str(this.f11217e, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Texto", this.f11232l0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icono", d0.trim(d0.str(this.f11219f, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clase", this.f11234m0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11257y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ismsi", d0.booltostr(this.E));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11259z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdyncall", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDDetArticulo_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDDetArticulo_Level_DetailSdt");
        this.f11254w0 = null;
        this.f11256x0 = null;
        this.f11258y0 = null;
        this.f11260z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDDetArticulo_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDDetArticulo_Level_DetailSdt");
        this.f11254w0 = null;
        this.f11256x0 = null;
        this.f11258y0 = null;
        this.f11260z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_arr_sdt_producto_imagen", this.f11245s, false, false);
        AddObjectProperty("Gxprops_sdtsugeridos", this.f11247t, false, false);
        AddObjectProperty("Gxprops_sdtlistas", this.f11249u, false, false);
        AddObjectProperty("Gxprops_sdtfichatecnica", this.f11251v, false, false);
        h2.p pVar = this.f11254w0;
        if (pVar != null) {
            AddObjectProperty("Arr_sdt_producto_imagen", pVar, false, false);
        }
        SdtSDTProducto sdtSDTProducto = this.D0;
        if (sdtSDTProducto != null) {
            AddObjectProperty("Sdtproducto", sdtSDTProducto, false, false);
        }
        h2.p pVar2 = this.f11258y0;
        if (pVar2 != null) {
            AddObjectProperty("Sdtatributovalor", pVar2, false, false);
        }
        h2.p pVar3 = this.f11256x0;
        if (pVar3 != null) {
            AddObjectProperty("Sdtsugeridos", pVar3, false, false);
        }
        h2.p pVar4 = this.f11260z0;
        if (pVar4 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar4, false, false);
        }
        h2.p pVar5 = this.A0;
        if (pVar5 != null) {
            AddObjectProperty("Sdtlistas", pVar5, false, false);
        }
        h2.p pVar6 = this.B0;
        if (pVar6 != null) {
            AddObjectProperty("Sdtfichatecnica", pVar6, false, false);
        }
        h2.p pVar7 = this.C0;
        if (pVar7 != null) {
            AddObjectProperty("Sdtlistaarticulotimbres", pVar7, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11225i), false, false);
        AddObjectProperty("Sucursalnombre", this.H, false, false);
        AddObjectProperty("Flechaseleccion", this.f11236n0, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.I, false, false);
        AddObjectProperty("Importetotal", this.f11239p, false, false);
        AddObjectProperty("Titulo", this.J, false, false);
        AddObjectProperty("Imgoferta", this.f11238o0, false, false);
        AddObjectProperty("Imgoferta_GXI", this.K, false, false);
        AddObjectProperty("Icolista", this.f11240p0, false, false);
        AddObjectProperty("Icolista_GXI", this.L, false, false);
        AddObjectProperty("Campobusqueda", this.M, false, false);
        AddObjectProperty("Descripcionmensaje", this.N, false, false);
        AddObjectProperty("Mensajetitulo", this.O, false, false);
        AddObjectProperty("Mensajedescripcion", this.P, false, false);
        AddObjectProperty("Nombrelista", this.Q, false, false);
        AddObjectProperty("Imagen1", this.f11242q0, false, false);
        AddObjectProperty("Imagen1_GXI", this.R, false, false);
        AddObjectProperty("Imagen2", this.f11244r0, false, false);
        AddObjectProperty("Imagen2_GXI", this.S, false, false);
        AddObjectProperty("Imagen3", this.f11246s0, false, false);
        AddObjectProperty("Imagen3_GXI", this.T, false, false);
        AddObjectProperty("Imagen4", this.f11248t0, false, false);
        AddObjectProperty("Imagen4_GXI", this.U, false, false);
        AddObjectProperty("Timer", Integer.valueOf(this.f11227j), false, false);
        AddObjectProperty("Monedero", this.V, false, false);
        AddObjectProperty("Timbresrestantes", Short.valueOf(this.f11211b), false, false);
        AddObjectProperty("Timbrescanjeados", Short.valueOf(this.f11213c), false, false);
        AddObjectProperty("Articulodescripcion", this.W, false, false);
        AddObjectProperty("Articulomarca", this.X, false, false);
        AddObjectProperty("Iconocierraaviso", this.f11250u0, false, false);
        AddObjectProperty("Iconocierraaviso_GXI", this.Y, false, false);
        AddObjectProperty("Iconocancelacion", this.f11252v0, false, false);
        AddObjectProperty("Iconocancelacion_GXI", this.Z, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11229k), false, false);
        AddObjectProperty("Menuseccion", this.f11210a0, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11212b0, false, false);
        AddObjectProperty("Origen", this.f11253w, false, false);
        AddObjectProperty("Paginabusqueda", Short.valueOf(this.f11215d), false, false);
        AddObjectProperty("Palabrabuscar", this.f11214c0, false, false);
        AddObjectProperty("Ordenenviar", this.f11216d0, false, false);
        AddObjectProperty("Rangoprecio", Boolean.valueOf(this.C), false, false);
        AddObjectProperty("Min", d0.ltrim(d0.strNoRound(this.f11241q, 18, 2)), false, false);
        AddObjectProperty("Max", d0.ltrim(d0.strNoRound(this.f11243r, 18, 2)), false, false);
        AddObjectProperty("Departamentoid", this.f11218e0, false, false);
        AddObjectProperty("Departamentonombre", this.f11220f0, false, false);
        AddObjectProperty("Pgmname", this.f11255x, false, false);
        AddObjectProperty("Autbinw", this.f11222g0, false, false);
        AddObjectProperty("Succid", Integer.valueOf(this.f11231l), false, false);
        AddObjectProperty("Clieid", Long.valueOf(this.f11233m), false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f11235n), false, false);
        AddObjectProperty("Articulostimbresjson", this.f11224h0, false, false);
        AddObjectProperty("Tiempoejecucion", Long.valueOf(this.f11237o), false, false);
        AddObjectProperty("Artresurtidoautomatico", Boolean.valueOf(this.D), false, false);
        AddObjectProperty("Clasepromociontimbres", this.f11226i0, false, false);
        AddObjectProperty("Formatosel", this.f11228j0, false, false);
        AddObjectProperty("Stringclieid", this.f11230k0, false, false);
        AddObjectProperty("Listaid", Short.valueOf(this.f11217e), false, false);
        AddObjectProperty("Texto", this.f11232l0, false, false);
        AddObjectProperty("Icono", Short.valueOf(this.f11219f), false, false);
        AddObjectProperty("Clase", this.f11234m0, false, false);
        AddObjectProperty("Time", this.f11257y, false, false);
        AddObjectProperty("Ismsi", Boolean.valueOf(this.E), false, false);
        AddObjectProperty("Gxdynprop", this.f11259z, false, false);
        AddObjectProperty("Gxdyncall", this.A, false, false);
    }
}
