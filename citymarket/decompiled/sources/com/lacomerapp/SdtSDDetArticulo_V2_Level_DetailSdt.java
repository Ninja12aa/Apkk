package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDDetArticulo_V2_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap D0 = new HashMap();
    protected String A;
    protected h2.p A0;
    protected String B;
    protected SdtSDTProducto B0;
    protected String C;
    protected Sdtsdt_CtrlArticulo C0;
    protected String D;
    protected String E;
    protected boolean F;
    protected boolean G;
    protected boolean H;
    protected boolean I;
    protected boolean J;
    protected boolean K;
    protected boolean L;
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
    protected byte f11261a;

    /* renamed from: a0, reason: collision with root package name */
    protected String f11262a0;

    /* renamed from: b, reason: collision with root package name */
    protected byte f11263b;

    /* renamed from: b0, reason: collision with root package name */
    protected String f11264b0;

    /* renamed from: c, reason: collision with root package name */
    protected short f11265c;

    /* renamed from: c0, reason: collision with root package name */
    protected String f11266c0;

    /* renamed from: d, reason: collision with root package name */
    protected short f11267d;

    /* renamed from: d0, reason: collision with root package name */
    protected String f11268d0;

    /* renamed from: e, reason: collision with root package name */
    protected short f11269e;

    /* renamed from: e0, reason: collision with root package name */
    protected String f11270e0;

    /* renamed from: f, reason: collision with root package name */
    protected short f11271f;

    /* renamed from: f0, reason: collision with root package name */
    protected String f11272f0;

    /* renamed from: g, reason: collision with root package name */
    protected short f11273g;

    /* renamed from: g0, reason: collision with root package name */
    protected String f11274g0;

    /* renamed from: h, reason: collision with root package name */
    protected short f11275h;

    /* renamed from: h0, reason: collision with root package name */
    protected String f11276h0;

    /* renamed from: i, reason: collision with root package name */
    protected short f11277i;

    /* renamed from: i0, reason: collision with root package name */
    protected String f11278i0;

    /* renamed from: j, reason: collision with root package name */
    protected short f11279j;

    /* renamed from: j0, reason: collision with root package name */
    protected String f11280j0;

    /* renamed from: k, reason: collision with root package name */
    protected int f11281k;

    /* renamed from: k0, reason: collision with root package name */
    protected String f11282k0;

    /* renamed from: l, reason: collision with root package name */
    protected int f11283l;

    /* renamed from: l0, reason: collision with root package name */
    protected String f11284l0;

    /* renamed from: m, reason: collision with root package name */
    protected int f11285m;

    /* renamed from: m0, reason: collision with root package name */
    protected String f11286m0;

    /* renamed from: n, reason: collision with root package name */
    protected int f11287n;

    /* renamed from: n0, reason: collision with root package name */
    protected String f11288n0;

    /* renamed from: o, reason: collision with root package name */
    protected long f11289o;

    /* renamed from: o0, reason: collision with root package name */
    protected String f11290o0;

    /* renamed from: p, reason: collision with root package name */
    protected long f11291p;

    /* renamed from: p0, reason: collision with root package name */
    protected String f11292p0;

    /* renamed from: q, reason: collision with root package name */
    protected long f11293q;

    /* renamed from: q0, reason: collision with root package name */
    protected String f11294q0;

    /* renamed from: r, reason: collision with root package name */
    protected long f11295r;

    /* renamed from: r0, reason: collision with root package name */
    protected String f11296r0;

    /* renamed from: s, reason: collision with root package name */
    protected long f11297s;

    /* renamed from: s0, reason: collision with root package name */
    protected String f11298s0;

    /* renamed from: t, reason: collision with root package name */
    protected BigDecimal f11299t;

    /* renamed from: t0, reason: collision with root package name */
    protected String f11300t0;

    /* renamed from: u, reason: collision with root package name */
    protected BigDecimal f11301u;

    /* renamed from: u0, reason: collision with root package name */
    protected String f11302u0;

    /* renamed from: v, reason: collision with root package name */
    protected BigDecimal f11303v;

    /* renamed from: v0, reason: collision with root package name */
    protected h2.p f11304v0;

    /* renamed from: w, reason: collision with root package name */
    protected String f11305w;

    /* renamed from: w0, reason: collision with root package name */
    protected h2.p f11306w0;

    /* renamed from: x, reason: collision with root package name */
    protected String f11307x;

    /* renamed from: x0, reason: collision with root package name */
    protected h2.p f11308x0;

    /* renamed from: y, reason: collision with root package name */
    protected String f11309y;

    /* renamed from: y0, reason: collision with root package name */
    protected h2.p f11310y0;

    /* renamed from: z, reason: collision with root package name */
    protected String f11311z;

    /* renamed from: z0, reason: collision with root package name */
    protected h2.p f11312z0;

    public SdtSDDetArticulo_V2_Level_DetailSdt() {
        this(new u0(SdtSDDetArticulo_V2_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) D0.get(str);
    }

    public h2.p getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Arr_sdt_producto_imagen() {
        if (this.f11304v0 == null) {
            this.f11304v0 = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11261a = (byte) 0;
        return this.f11304v0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Arr_sdt_producto_imagen_IsNull() {
        return this.f11304v0 == null;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulodescripcion() {
        return this.Z;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulomarca() {
        return this.f11262a0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulostimbresjson() {
        return this.f11282k0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Artresurtidoautomatico() {
        return this.H;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Autbinw() {
        return this.f11280j0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Campobusqueda() {
        return this.P;
    }

    public long getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Carritoid() {
        return this.f11293q;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Carticuloean() {
        return this.f11288n0;
    }

    public long getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Cdepartamentoid() {
        return this.f11297s;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Clasepromociontimbres() {
        return this.f11284l0;
    }

    public long getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Clienteid() {
        return this.f11289o;
    }

    public short getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Contadoexpress() {
        return this.f11275h;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Departamentoid() {
        return this.f11274g0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Departamentonombre() {
        return this.f11276h0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Descripcionmensaje() {
        return this.Q;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Envioexpres() {
        return this.I;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Escarritovacio() {
        return this.G;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Flechaseleccion() {
        return this.f11290o0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.N;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Formatoseleccionado() {
        return this.f11278i0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxdyncall() {
        return this.D;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxdynprop() {
        return this.C;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_arr_sdt_producto_imagen() {
        return this.f11305w;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_sdtfichatecnica() {
        return this.f11309y;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_sdtlistas() {
        return this.f11307x;
    }

    public short getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Icono() {
        return this.f11273g;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocancelacion() {
        return this.f11302u0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocancelacion_gxi() {
        return this.f11266c0;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocierraaviso() {
        return this.f11300t0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocierraaviso_gxi() {
        return this.f11264b0;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen1() {
        return this.f11292p0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen1_gxi() {
        return this.U;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen2() {
        return this.f11294q0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen2_gxi() {
        return this.V;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen3() {
        return this.f11296r0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen3_gxi() {
        return this.W;
    }

    @k0
    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen4() {
        return this.f11298s0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen4_gxi() {
        return this.X;
    }

    public BigDecimal getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Importetotal() {
        return this.f11299t;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Ismsi() {
        return this.J;
    }

    public short getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Listaid() {
        return this.f11271f;
    }

    public BigDecimal getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Max() {
        return this.f11303v;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Mensajedescripcion() {
        return this.S;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Mensajetitulo() {
        return this.R;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Menuseccion() {
        return this.f11268d0;
    }

    public BigDecimal getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Min() {
        return this.f11301u;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Monedero() {
        return this.Y;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Nombrelista() {
        return this.T;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Ordenenviar() {
        return this.f11272f0;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Origen() {
        return this.f11311z;
    }

    public short getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Paginabusqueda() {
        return this.f11269e;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Palabrabuscar() {
        return this.f11270e0;
    }

    public long getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Pedidoid() {
        return this.f11291p;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Pgmname() {
        return this.A;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Rangoprecio() {
        return this.F;
    }

    public Sdtsdt_CtrlArticulo getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdt_ctrlarticulo() {
        if (this.C0 == null) {
            this.C0 = new Sdtsdt_CtrlArticulo(this.remoteHandle, this.context);
        }
        this.f11261a = (byte) 0;
        return this.C0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdt_ctrlarticulo_IsNull() {
        return this.C0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtatributovalor() {
        if (this.f11306w0 == null) {
            this.f11306w0 = new h2.p(SdtSDTAtributoValor_SDTAtributoValorItem.class, "SDTAtributoValorItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11261a = (byte) 0;
        return this.f11306w0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtatributovalor_IsNull() {
        return this.f11306w0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtfichatecnica() {
        if (this.f11312z0 == null) {
            this.f11312z0 = new h2.p(SdtSDTFichaTecnica_SDTFichaTecnicaItem.class, "SDTFichaTecnicaItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11261a = (byte) 0;
        return this.f11312z0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtfichatecnica_IsNull() {
        return this.f11312z0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistaarticulotimbres() {
        if (this.A0 == null) {
            this.A0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11261a = (byte) 0;
        return this.A0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistaarticulotimbres_IsNull() {
        return this.A0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistas() {
        if (this.f11310y0 == null) {
            this.f11310y0 = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11261a = (byte) 0;
        return this.f11310y0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistas_IsNull() {
        return this.f11310y0 == null;
    }

    public SdtSDTProducto getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtproducto() {
        if (this.B0 == null) {
            this.B0 = new SdtSDTProducto(this.remoteHandle, this.context);
        }
        this.f11261a = (byte) 0;
        return this.B0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtproducto_IsNull() {
        return this.B0 == null;
    }

    public h2.p getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f11308x0 == null) {
            this.f11308x0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11261a = (byte) 0;
        return this.f11308x0;
    }

    public boolean getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f11308x0 == null;
    }

    public byte getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Smartdevicetype() {
        return this.f11263b;
    }

    public int getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Succid() {
        return this.f11287n;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sucursalnombre() {
        return this.M;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Texto() {
        return this.f11286m0;
    }

    public long getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Tiempoejecucion() {
        return this.f11295r;
    }

    public short getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timbrescanjeados() {
        return this.f11267d;
    }

    public short getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timbresrestantes() {
        return this.f11265c;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Time() {
        return this.B;
    }

    public int getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timer() {
        return this.f11283l;
    }

    public int getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timercarrito() {
        return this.f11285m;
    }

    public String getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Titulo() {
        return this.O;
    }

    public int getgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Totalarticulos() {
        return this.f11281k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.L = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11305w = "";
        this.f11261a = (byte) 1;
        this.f11307x = "";
        this.f11309y = "";
        this.M = "";
        this.f11290o0 = "";
        this.N = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f11299t = bigDecimal;
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.f11292p0 = "";
        this.U = "";
        this.f11294q0 = "";
        this.V = "";
        this.f11296r0 = "";
        this.W = "";
        this.f11298s0 = "";
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.f11262a0 = "";
        this.f11300t0 = "";
        this.f11264b0 = "";
        this.f11302u0 = "";
        this.f11266c0 = "";
        this.f11268d0 = "";
        this.f11311z = "";
        this.f11270e0 = "";
        this.f11272f0 = "";
        this.f11301u = bigDecimal;
        this.f11303v = bigDecimal;
        this.f11274g0 = "";
        this.f11276h0 = "";
        this.A = "";
        this.f11278i0 = "";
        this.f11280j0 = "";
        this.f11282k0 = "";
        this.f11284l0 = "";
        this.f11286m0 = "";
        this.B = "";
        this.f11288n0 = "";
        this.C = "";
        this.D = "";
        this.E = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.L = false;
        this.E = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11279j = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.E) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11277i = (short) 0;
                this.K = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_arr_sdt_producto_imagen")) {
                    this.f11305w = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtlistas")) {
                    this.f11307x = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtfichatecnica")) {
                    this.f11309y = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Arr_sdt_producto_imagen")) {
                    if (this.f11304v0 == null) {
                        this.f11304v0 = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11304v0.S(jVar, "Arr_sdt_producto_imagen");
                    }
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Arr_sdt_producto_imagen")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtproducto")) {
                    if (this.B0 == null) {
                        this.B0 = new SdtSDTProducto(this.remoteHandle, this.context);
                    }
                    short readxml = this.B0.readxml(jVar, "Sdtproducto");
                    this.K = true;
                    if (readxml > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtatributovalor")) {
                    if (this.f11306w0 == null) {
                        this.f11306w0 = new h2.p(SdtSDTAtributoValor_SDTAtributoValorItem.class, "SDTAtributoValorItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11306w0.S(jVar, "Sdtatributovalor");
                    }
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtatributovalor")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f11308x0 == null) {
                        this.f11308x0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11308x0.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                    if (this.f11310y0 == null) {
                        this.f11310y0 = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11310y0.S(jVar, "Sdtlistas");
                    }
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtfichatecnica")) {
                    if (this.f11312z0 == null) {
                        this.f11312z0 = new h2.p(SdtSDTFichaTecnica_SDTFichaTecnicaItem.class, "SDTFichaTecnicaItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11312z0.S(jVar, "Sdtfichatecnica");
                    }
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtfichatecnica")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistaarticulotimbres")) {
                    if (this.A0 == null) {
                        this.A0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.A0.S(jVar, "Sdtlistaarticulotimbres");
                    }
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistaarticulotimbres")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11281k = (int) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.M = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11290o0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.N = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11299t = h2.k.f(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.O = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdt_ctrlarticulo")) {
                    if (this.C0 == null) {
                        this.C0 = new Sdtsdt_CtrlArticulo(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.C0.readxml(jVar, "Sdt_ctrlarticulo");
                    this.K = true;
                    if (readxml2 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.P = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.Q = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mensajetitulo")) {
                    this.R = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mensajedescripcion")) {
                    this.S = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombrelista")) {
                    this.T = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1")) {
                    this.f11292p0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1_GXI")) {
                    this.U = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2")) {
                    this.f11294q0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2_GXI")) {
                    this.V = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3")) {
                    this.f11296r0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3_GXI")) {
                    this.W = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4")) {
                    this.f11298s0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4_GXI")) {
                    this.X = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer")) {
                    this.f11283l = (int) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.Y = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbresrestantes")) {
                    this.f11265c = (short) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbrescanjeados")) {
                    this.f11267d = (short) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulodescripcion")) {
                    this.Z = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulomarca")) {
                    this.f11262a0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11285m = (int) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocierraaviso")) {
                    this.f11300t0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocierraaviso_GXI")) {
                    this.f11264b0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocancelacion")) {
                    this.f11302u0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocancelacion_GXI")) {
                    this.f11266c0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11268d0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origen")) {
                    this.f11311z = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Paginabusqueda")) {
                    this.f11269e = (short) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Palabrabuscar")) {
                    this.f11270e0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ordenenviar")) {
                    this.f11272f0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Rangoprecio")) {
                    this.F = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Min")) {
                    this.f11301u = h2.k.f(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Max")) {
                    this.f11303v = h2.k.f(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Departamentoid")) {
                    this.f11274g0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Departamentonombre")) {
                    this.f11276h0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f11289o = getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.A = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11278i0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f11280j0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Succid")) {
                    this.f11287n = (int) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Smartdevicetype")) {
                    this.f11263b = (byte) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f11291p = getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f11293q = getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Escarritovacio")) {
                    this.G = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulostimbresjson")) {
                    this.f11282k0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tiempoejecucion")) {
                    this.f11295r = getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Artresurtidoautomatico")) {
                    this.H = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clasepromociontimbres")) {
                    this.f11284l0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Listaid")) {
                    this.f11271f = (short) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Texto")) {
                    this.f11286m0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.f11273g = (short) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.B = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Envioexpres")) {
                    this.I = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Contadoexpress")) {
                    this.f11275h = (short) getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ismsi")) {
                    this.J = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carticuloean")) {
                    this.f11288n0 = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cdepartamentoid")) {
                    this.f11297s = getnumericvalue(jVar.m0());
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.C = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdyncall")) {
                    this.D = jVar.m0();
                    this.K = true;
                    if (t02 > 0) {
                        this.f11277i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.K) {
                    this.f11277i = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11279j = (short) (this.f11279j + 1);
                if (this.f11277i == 0 || this.L) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.E);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11279j * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_arr_sdt_producto_imagen", d0.trim(this.f11305w));
        dVar.b("Gxprops_sdtlistas", d0.trim(this.f11307x));
        dVar.b("Gxprops_sdtfichatecnica", d0.trim(this.f11309y));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11304v0 != null) {
            for (int i10 = 0; i10 < this.f11304v0.size(); i10++) {
                SdtSDT_Producto_Imagen sdtSDT_Producto_Imagen = (SdtSDT_Producto_Imagen) this.f11304v0.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Producto_Imagen", dVar, f10);
                sdtSDT_Producto_Imagen.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Arr_sdt_producto_imagen", f10);
        b2.d j10 = b2.a.f5233a.j("", "SDTProducto", dVar);
        SdtSDTProducto sdtSDTProducto = this.B0;
        if (sdtSDTProducto != null) {
            sdtSDTProducto.sdttoentity(j10);
        }
        dVar.b("Sdtproducto", j10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f11306w0 != null) {
            for (int i11 = 0; i11 < this.f11306w0.size(); i11++) {
                SdtSDTAtributoValor_SDTAtributoValorItem sdtSDTAtributoValor_SDTAtributoValorItem = (SdtSDTAtributoValor_SDTAtributoValorItem) this.f11306w0.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTAtributoValor.SDTAtributoValorItem", dVar, f11);
                sdtSDTAtributoValor_SDTAtributoValorItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtatributovalor", f11);
        b2.e f12 = b2.a.f5233a.f();
        if (this.f11308x0 != null) {
            for (int i12 = 0; i12 < this.f11308x0.size(); i12++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f11308x0.elementAt(i12);
                b2.d b12 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f12);
                sdtSDTSugerenciaBusqueda.sdttoentity(b12);
                f12.l(b12);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f12);
        b2.e f13 = b2.a.f5233a.f();
        if (this.f11310y0 != null) {
            for (int i13 = 0; i13 < this.f11310y0.size(); i13++) {
                SdtSDTLista sdtSDTLista = (SdtSDTLista) this.f11310y0.elementAt(i13);
                b2.d b13 = b2.a.f5233a.b("", "SDTLista", dVar, f13);
                sdtSDTLista.sdttoentity(b13);
                f13.l(b13);
            }
        }
        dVar.b("Sdtlistas", f13);
        b2.e f14 = b2.a.f5233a.f();
        if (this.f11312z0 != null) {
            for (int i14 = 0; i14 < this.f11312z0.size(); i14++) {
                SdtSDTFichaTecnica_SDTFichaTecnicaItem sdtSDTFichaTecnica_SDTFichaTecnicaItem = (SdtSDTFichaTecnica_SDTFichaTecnicaItem) this.f11312z0.elementAt(i14);
                b2.d b14 = b2.a.f5233a.b("", "SDTFichaTecnica.SDTFichaTecnicaItem", dVar, f14);
                sdtSDTFichaTecnica_SDTFichaTecnicaItem.sdttoentity(b14);
                f14.l(b14);
            }
        }
        dVar.b("Sdtfichatecnica", f14);
        b2.e f15 = b2.a.f5233a.f();
        if (this.A0 != null) {
            for (int i15 = 0; i15 < this.A0.size(); i15++) {
                SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item = (SdtSDTListaArticuloTimbres_Item) this.A0.elementAt(i15);
                b2.d b15 = b2.a.f5233a.b("", "SDTListaArticuloTimbres.Item", dVar, f15);
                sdtSDTListaArticuloTimbres_Item.sdttoentity(b15);
                f15.l(b15);
            }
        }
        dVar.b("Sdtlistaarticulotimbres", f15);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11281k, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.M));
        String str = this.f11290o0;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11290o0) : h2.r.b(this.N));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11299t, 12, 2)));
        dVar.b("Titulo", d0.trim(this.O));
        b2.d j11 = b2.a.f5233a.j("", "sdt_CtrlArticulo", dVar);
        Sdtsdt_CtrlArticulo sdtsdt_CtrlArticulo = this.C0;
        if (sdtsdt_CtrlArticulo != null) {
            sdtsdt_CtrlArticulo.sdttoentity(j11);
        }
        dVar.b("Sdt_ctrlarticulo", j11);
        dVar.b("Campobusqueda", d0.trim(this.P));
        dVar.b("Descripcionmensaje", d0.trim(this.Q));
        dVar.b("Mensajetitulo", d0.trim(this.R));
        dVar.b("Mensajedescripcion", d0.trim(this.S));
        dVar.b("Nombrelista", d0.trim(this.T));
        String str2 = this.f11292p0;
        dVar.b("Imagen1", (str2 == null || str2.length() != 0) ? d0.trim(this.f11292p0) : h2.r.b(this.U));
        String str3 = this.f11294q0;
        dVar.b("Imagen2", (str3 == null || str3.length() != 0) ? d0.trim(this.f11294q0) : h2.r.b(this.V));
        String str4 = this.f11296r0;
        dVar.b("Imagen3", (str4 == null || str4.length() != 0) ? d0.trim(this.f11296r0) : h2.r.b(this.W));
        String str5 = this.f11298s0;
        dVar.b("Imagen4", (str5 == null || str5.length() != 0) ? d0.trim(this.f11298s0) : h2.r.b(this.X));
        dVar.b("Timer", d0.trim(d0.str(this.f11283l, 6, 0)));
        dVar.b("Monedero", d0.trim(this.Y));
        dVar.b("Timbresrestantes", d0.trim(d0.str(this.f11265c, 4, 0)));
        dVar.b("Timbrescanjeados", d0.trim(d0.str(this.f11267d, 4, 0)));
        dVar.b("Articulodescripcion", d0.trim(this.Z));
        dVar.b("Articulomarca", d0.trim(this.f11262a0));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11285m, 6, 0)));
        String str6 = this.f11300t0;
        dVar.b("Iconocierraaviso", (str6 == null || str6.length() != 0) ? d0.trim(this.f11300t0) : h2.r.b(this.f11264b0));
        String str7 = this.f11302u0;
        dVar.b("Iconocancelacion", (str7 == null || str7.length() != 0) ? d0.trim(this.f11302u0) : h2.r.b(this.f11266c0));
        dVar.b("Menuseccion", d0.trim(this.f11268d0));
        dVar.b("Origen", d0.trim(this.f11311z));
        dVar.b("Paginabusqueda", d0.trim(d0.str(this.f11269e, 4, 0)));
        dVar.b("Palabrabuscar", d0.trim(this.f11270e0));
        dVar.b("Ordenenviar", d0.trim(this.f11272f0));
        dVar.b("Rangoprecio", d0.trim(d0.booltostr(this.F)));
        dVar.b("Min", d0.trim(d0.str(this.f11301u, 18, 2)));
        dVar.b("Max", d0.trim(d0.str(this.f11303v, 18, 2)));
        dVar.b("Departamentoid", d0.trim(this.f11274g0));
        dVar.b("Departamentonombre", d0.trim(this.f11276h0));
        dVar.b("Clienteid", d0.trim(d0.str(this.f11289o, 10, 0)));
        dVar.b("Pgmname", d0.trim(this.A));
        dVar.b("Formatoseleccionado", d0.trim(this.f11278i0));
        dVar.b("Autbinw", d0.trim(this.f11280j0));
        dVar.b("Succid", d0.trim(d0.str(this.f11287n, 8, 0)));
        dVar.b("Smartdevicetype", d0.trim(d0.str(this.f11263b, 1, 0)));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f11291p, 10, 0)));
        dVar.b("Carritoid", d0.trim(d0.str(this.f11293q, 14, 0)));
        dVar.b("Escarritovacio", d0.trim(d0.booltostr(this.G)));
        dVar.b("Articulostimbresjson", d0.trim(this.f11282k0));
        dVar.b("Tiempoejecucion", d0.trim(d0.str(this.f11295r, 10, 0)));
        dVar.b("Artresurtidoautomatico", d0.trim(d0.booltostr(this.H)));
        dVar.b("Clasepromociontimbres", d0.trim(this.f11284l0));
        dVar.b("Listaid", d0.trim(d0.str(this.f11271f, 4, 0)));
        dVar.b("Texto", d0.trim(this.f11286m0));
        dVar.b("Icono", d0.trim(d0.str(this.f11273g, 4, 0)));
        dVar.b("Time", d0.trim(this.B));
        dVar.b("Envioexpres", d0.trim(d0.booltostr(this.I)));
        dVar.b("Contadoexpress", d0.trim(d0.str(this.f11275h, 4, 0)));
        dVar.b("Ismsi", d0.trim(d0.booltostr(this.J)));
        dVar.b("Carticuloean", d0.trim(this.f11288n0));
        dVar.b("Cdepartamentoid", d0.trim(d0.str(this.f11297s, 10, 0)));
        dVar.b("Gxdynprop", d0.trim(this.C));
        dVar.b("Gxdyncall", d0.trim(this.D));
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Arr_sdt_producto_imagen(h2.p pVar) {
        this.f11261a = (byte) 0;
        this.f11304v0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Arr_sdt_producto_imagen_SetNull() {
        this.f11304v0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulodescripcion(String str) {
        this.f11261a = (byte) 0;
        this.Z = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulomarca(String str) {
        this.f11261a = (byte) 0;
        this.f11262a0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Articulostimbresjson(String str) {
        this.f11261a = (byte) 0;
        this.f11282k0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Artresurtidoautomatico(boolean z10) {
        this.f11261a = (byte) 0;
        this.H = z10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Autbinw(String str) {
        this.f11261a = (byte) 0;
        this.f11280j0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Campobusqueda(String str) {
        this.f11261a = (byte) 0;
        this.P = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Carritoid(long j10) {
        this.f11261a = (byte) 0;
        this.f11293q = j10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Carticuloean(String str) {
        this.f11261a = (byte) 0;
        this.f11288n0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Cdepartamentoid(long j10) {
        this.f11261a = (byte) 0;
        this.f11297s = j10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Clasepromociontimbres(String str) {
        this.f11261a = (byte) 0;
        this.f11284l0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Clienteid(long j10) {
        this.f11261a = (byte) 0;
        this.f11289o = j10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Contadoexpress(short s10) {
        this.f11261a = (byte) 0;
        this.f11275h = s10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Departamentoid(String str) {
        this.f11261a = (byte) 0;
        this.f11274g0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Departamentonombre(String str) {
        this.f11261a = (byte) 0;
        this.f11276h0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11261a = (byte) 0;
        this.Q = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Envioexpres(boolean z10) {
        this.f11261a = (byte) 0;
        this.I = z10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Escarritovacio(boolean z10) {
        this.f11261a = (byte) 0;
        this.G = z10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11261a = (byte) 0;
        this.f11290o0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11261a = (byte) 0;
        this.N = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11261a = (byte) 0;
        this.f11278i0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxdyncall(String str) {
        this.f11261a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxdynprop(String str) {
        this.f11261a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_arr_sdt_producto_imagen(String str) {
        this.f11261a = (byte) 0;
        this.f11305w = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_sdtfichatecnica(String str) {
        this.f11261a = (byte) 0;
        this.f11309y = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Gxprops_sdtlistas(String str) {
        this.f11261a = (byte) 0;
        this.f11307x = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Icono(short s10) {
        this.f11261a = (byte) 0;
        this.f11273g = s10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocancelacion(String str) {
        this.f11261a = (byte) 0;
        this.f11302u0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocancelacion_gxi(String str) {
        this.f11261a = (byte) 0;
        this.f11266c0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocierraaviso(String str) {
        this.f11261a = (byte) 0;
        this.f11300t0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Iconocierraaviso_gxi(String str) {
        this.f11261a = (byte) 0;
        this.f11264b0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen1(String str) {
        this.f11261a = (byte) 0;
        this.f11292p0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen1_gxi(String str) {
        this.f11261a = (byte) 0;
        this.U = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen2(String str) {
        this.f11261a = (byte) 0;
        this.f11294q0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen2_gxi(String str) {
        this.f11261a = (byte) 0;
        this.V = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen3(String str) {
        this.f11261a = (byte) 0;
        this.f11296r0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen3_gxi(String str) {
        this.f11261a = (byte) 0;
        this.W = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen4(String str) {
        this.f11261a = (byte) 0;
        this.f11298s0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Imagen4_gxi(String str) {
        this.f11261a = (byte) 0;
        this.X = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11261a = (byte) 0;
        this.f11299t = bigDecimal;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Ismsi(boolean z10) {
        this.f11261a = (byte) 0;
        this.J = z10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Listaid(short s10) {
        this.f11261a = (byte) 0;
        this.f11271f = s10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Max(BigDecimal bigDecimal) {
        this.f11261a = (byte) 0;
        this.f11303v = bigDecimal;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Mensajedescripcion(String str) {
        this.f11261a = (byte) 0;
        this.S = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Mensajetitulo(String str) {
        this.f11261a = (byte) 0;
        this.R = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Menuseccion(String str) {
        this.f11261a = (byte) 0;
        this.f11268d0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Min(BigDecimal bigDecimal) {
        this.f11261a = (byte) 0;
        this.f11301u = bigDecimal;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Monedero(String str) {
        this.f11261a = (byte) 0;
        this.Y = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Nombrelista(String str) {
        this.f11261a = (byte) 0;
        this.T = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Ordenenviar(String str) {
        this.f11261a = (byte) 0;
        this.f11272f0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Origen(String str) {
        this.f11261a = (byte) 0;
        this.f11311z = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Paginabusqueda(short s10) {
        this.f11261a = (byte) 0;
        this.f11269e = s10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Palabrabuscar(String str) {
        this.f11261a = (byte) 0;
        this.f11270e0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Pedidoid(long j10) {
        this.f11261a = (byte) 0;
        this.f11291p = j10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Pgmname(String str) {
        this.f11261a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Rangoprecio(boolean z10) {
        this.f11261a = (byte) 0;
        this.F = z10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdt_ctrlarticulo(Sdtsdt_CtrlArticulo sdtsdt_CtrlArticulo) {
        this.f11261a = (byte) 0;
        this.C0 = sdtsdt_CtrlArticulo;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdt_ctrlarticulo_SetNull() {
        this.C0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtatributovalor(h2.p pVar) {
        this.f11261a = (byte) 0;
        this.f11306w0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtatributovalor_SetNull() {
        this.f11306w0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtfichatecnica(h2.p pVar) {
        this.f11261a = (byte) 0;
        this.f11312z0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtfichatecnica_SetNull() {
        this.f11312z0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistaarticulotimbres(h2.p pVar) {
        this.f11261a = (byte) 0;
        this.A0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistaarticulotimbres_SetNull() {
        this.A0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistas(h2.p pVar) {
        this.f11261a = (byte) 0;
        this.f11310y0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtlistas_SetNull() {
        this.f11310y0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtproducto(SdtSDTProducto sdtSDTProducto) {
        this.f11261a = (byte) 0;
        this.B0 = sdtSDTProducto;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtproducto_SetNull() {
        this.B0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11261a = (byte) 0;
        this.f11308x0 = pVar;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f11308x0 = null;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Smartdevicetype(byte b10) {
        this.f11261a = (byte) 0;
        this.f11263b = b10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Succid(int i10) {
        this.f11261a = (byte) 0;
        this.f11287n = i10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11261a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Texto(String str) {
        this.f11261a = (byte) 0;
        this.f11286m0 = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Tiempoejecucion(long j10) {
        this.f11261a = (byte) 0;
        this.f11295r = j10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timbrescanjeados(short s10) {
        this.f11261a = (byte) 0;
        this.f11267d = s10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timbresrestantes(short s10) {
        this.f11261a = (byte) 0;
        this.f11265c = s10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Time(String str) {
        this.f11261a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timer(int i10) {
        this.f11261a = (byte) 0;
        this.f11283l = i10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Timercarrito(int i10) {
        this.f11261a = (byte) 0;
        this.f11285m = i10;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Titulo(String str) {
        this.f11261a = (byte) 0;
        this.O = str;
    }

    public void setgxTv_SdtSDDetArticulo_V2_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11261a = (byte) 0;
        this.f11281k = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDDetArticulo_V2_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_arr_sdt_producto_imagen", this.f11305w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtlistas", this.f11307x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtfichatecnica", this.f11309y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11304v0 != null) {
            this.f11304v0.e0(kVar, "Arr_sdt_producto_imagen", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.B0 != null) {
            this.B0.writexml(kVar, "Sdtproducto", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/");
        }
        if (this.f11306w0 != null) {
            this.f11306w0.e0(kVar, "Sdtatributovalor", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11308x0 != null) {
            this.f11308x0.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11310y0 != null) {
            this.f11310y0.e0(kVar, "Sdtlistas", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11312z0 != null) {
            this.f11312z0.e0(kVar, "Sdtfichatecnica", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.A0 != null) {
            this.A0.e0(kVar, "Sdtlistaarticulotimbres", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11281k, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.M);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11290o0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.N);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11299t, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.O);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.C0 != null) {
            this.C0.writexml(kVar, "Sdt_ctrlarticulo", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.P);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.Q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Mensajetitulo", this.R);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Mensajedescripcion", this.S);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nombrelista", this.T);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1", this.f11292p0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1_GXI", this.U);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2", this.f11294q0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2_GXI", this.V);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3", this.f11296r0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3_GXI", this.W);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4", this.f11298s0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4_GXI", this.X);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer", d0.trim(d0.str(this.f11283l, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monedero", this.Y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timbresrestantes", d0.trim(d0.str(this.f11265c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timbrescanjeados", d0.trim(d0.str(this.f11267d, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Articulodescripcion", this.Z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Articulomarca", this.f11262a0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11285m, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocierraaviso", this.f11300t0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocierraaviso_GXI", this.f11264b0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocancelacion", this.f11302u0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocancelacion_GXI", this.f11266c0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11268d0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origen", this.f11311z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Paginabusqueda", d0.trim(d0.str(this.f11269e, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Palabrabuscar", this.f11270e0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ordenenviar", this.f11272f0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Rangoprecio", d0.booltostr(this.F));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Min", d0.trim(d0.strNoRound(this.f11301u, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Max", d0.trim(d0.strNoRound(this.f11303v, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Departamentoid", this.f11274g0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Departamentonombre", this.f11276h0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f11289o, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11278i0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f11280j0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Succid", d0.trim(d0.str(this.f11287n, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Smartdevicetype", d0.trim(d0.str(this.f11263b, 1, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f11291p, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f11293q, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Escarritovacio", d0.booltostr(this.G));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Articulostimbresjson", this.f11282k0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tiempoejecucion", d0.trim(d0.str(this.f11295r, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Artresurtidoautomatico", d0.booltostr(this.H));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clasepromociontimbres", this.f11284l0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Listaid", d0.trim(d0.str(this.f11271f, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Texto", this.f11286m0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icono", d0.trim(d0.str(this.f11273g, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Envioexpres", d0.booltostr(this.I));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Contadoexpress", d0.trim(d0.str(this.f11275h, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ismsi", d0.booltostr(this.J));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carticuloean", this.f11288n0);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cdepartamentoid", d0.trim(d0.str(this.f11297s, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdyncall", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDDetArticulo_V2_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDDetArticulo_V2_Level_DetailSdt");
        this.f11304v0 = null;
        this.f11306w0 = null;
        this.f11308x0 = null;
        this.f11310y0 = null;
        this.f11312z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDDetArticulo_V2_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDDetArticulo_V2_Level_DetailSdt");
        this.f11304v0 = null;
        this.f11306w0 = null;
        this.f11308x0 = null;
        this.f11310y0 = null;
        this.f11312z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_arr_sdt_producto_imagen", this.f11305w, false, false);
        AddObjectProperty("Gxprops_sdtlistas", this.f11307x, false, false);
        AddObjectProperty("Gxprops_sdtfichatecnica", this.f11309y, false, false);
        h2.p pVar = this.f11304v0;
        if (pVar != null) {
            AddObjectProperty("Arr_sdt_producto_imagen", pVar, false, false);
        }
        SdtSDTProducto sdtSDTProducto = this.B0;
        if (sdtSDTProducto != null) {
            AddObjectProperty("Sdtproducto", sdtSDTProducto, false, false);
        }
        h2.p pVar2 = this.f11306w0;
        if (pVar2 != null) {
            AddObjectProperty("Sdtatributovalor", pVar2, false, false);
        }
        h2.p pVar3 = this.f11308x0;
        if (pVar3 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar3, false, false);
        }
        h2.p pVar4 = this.f11310y0;
        if (pVar4 != null) {
            AddObjectProperty("Sdtlistas", pVar4, false, false);
        }
        h2.p pVar5 = this.f11312z0;
        if (pVar5 != null) {
            AddObjectProperty("Sdtfichatecnica", pVar5, false, false);
        }
        h2.p pVar6 = this.A0;
        if (pVar6 != null) {
            AddObjectProperty("Sdtlistaarticulotimbres", pVar6, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11281k), false, false);
        AddObjectProperty("Sucursalnombre", this.M, false, false);
        AddObjectProperty("Flechaseleccion", this.f11290o0, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.N, false, false);
        AddObjectProperty("Importetotal", this.f11299t, false, false);
        AddObjectProperty("Titulo", this.O, false, false);
        Sdtsdt_CtrlArticulo sdtsdt_CtrlArticulo = this.C0;
        if (sdtsdt_CtrlArticulo != null) {
            AddObjectProperty("Sdt_ctrlarticulo", sdtsdt_CtrlArticulo, false, false);
        }
        AddObjectProperty("Campobusqueda", this.P, false, false);
        AddObjectProperty("Descripcionmensaje", this.Q, false, false);
        AddObjectProperty("Mensajetitulo", this.R, false, false);
        AddObjectProperty("Mensajedescripcion", this.S, false, false);
        AddObjectProperty("Nombrelista", this.T, false, false);
        AddObjectProperty("Imagen1", this.f11292p0, false, false);
        AddObjectProperty("Imagen1_GXI", this.U, false, false);
        AddObjectProperty("Imagen2", this.f11294q0, false, false);
        AddObjectProperty("Imagen2_GXI", this.V, false, false);
        AddObjectProperty("Imagen3", this.f11296r0, false, false);
        AddObjectProperty("Imagen3_GXI", this.W, false, false);
        AddObjectProperty("Imagen4", this.f11298s0, false, false);
        AddObjectProperty("Imagen4_GXI", this.X, false, false);
        AddObjectProperty("Timer", Integer.valueOf(this.f11283l), false, false);
        AddObjectProperty("Monedero", this.Y, false, false);
        AddObjectProperty("Timbresrestantes", Short.valueOf(this.f11265c), false, false);
        AddObjectProperty("Timbrescanjeados", Short.valueOf(this.f11267d), false, false);
        AddObjectProperty("Articulodescripcion", this.Z, false, false);
        AddObjectProperty("Articulomarca", this.f11262a0, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11285m), false, false);
        AddObjectProperty("Iconocierraaviso", this.f11300t0, false, false);
        AddObjectProperty("Iconocierraaviso_GXI", this.f11264b0, false, false);
        AddObjectProperty("Iconocancelacion", this.f11302u0, false, false);
        AddObjectProperty("Iconocancelacion_GXI", this.f11266c0, false, false);
        AddObjectProperty("Menuseccion", this.f11268d0, false, false);
        AddObjectProperty("Origen", this.f11311z, false, false);
        AddObjectProperty("Paginabusqueda", Short.valueOf(this.f11269e), false, false);
        AddObjectProperty("Palabrabuscar", this.f11270e0, false, false);
        AddObjectProperty("Ordenenviar", this.f11272f0, false, false);
        AddObjectProperty("Rangoprecio", Boolean.valueOf(this.F), false, false);
        AddObjectProperty("Min", d0.ltrim(d0.strNoRound(this.f11301u, 18, 2)), false, false);
        AddObjectProperty("Max", d0.ltrim(d0.strNoRound(this.f11303v, 18, 2)), false, false);
        AddObjectProperty("Departamentoid", this.f11274g0, false, false);
        AddObjectProperty("Departamentonombre", this.f11276h0, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f11289o), false, false);
        AddObjectProperty("Pgmname", this.A, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11278i0, false, false);
        AddObjectProperty("Autbinw", this.f11280j0, false, false);
        AddObjectProperty("Succid", Integer.valueOf(this.f11287n), false, false);
        AddObjectProperty("Smartdevicetype", Byte.valueOf(this.f11263b), false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f11291p), false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f11293q), false, false);
        AddObjectProperty("Escarritovacio", Boolean.valueOf(this.G), false, false);
        AddObjectProperty("Articulostimbresjson", this.f11282k0, false, false);
        AddObjectProperty("Tiempoejecucion", Long.valueOf(this.f11295r), false, false);
        AddObjectProperty("Artresurtidoautomatico", Boolean.valueOf(this.H), false, false);
        AddObjectProperty("Clasepromociontimbres", this.f11284l0, false, false);
        AddObjectProperty("Listaid", Short.valueOf(this.f11271f), false, false);
        AddObjectProperty("Texto", this.f11286m0, false, false);
        AddObjectProperty("Icono", Short.valueOf(this.f11273g), false, false);
        AddObjectProperty("Time", this.B, false, false);
        AddObjectProperty("Envioexpres", Boolean.valueOf(this.I), false, false);
        AddObjectProperty("Contadoexpress", Short.valueOf(this.f11275h), false, false);
        AddObjectProperty("Ismsi", Boolean.valueOf(this.J), false, false);
        AddObjectProperty("Carticuloean", this.f11288n0, false, false);
        AddObjectProperty("Cdepartamentoid", Long.valueOf(this.f11297s), false, false);
        AddObjectProperty("Gxdynprop", this.C, false, false);
        AddObjectProperty("Gxdyncall", this.D, false, false);
    }
}
