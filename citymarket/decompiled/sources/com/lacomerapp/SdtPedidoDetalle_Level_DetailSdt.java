package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPedidoDetalle_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap P = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected h2.p N;
    protected h2.p O;

    /* renamed from: a, reason: collision with root package name */
    protected byte f9918a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9919b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9920c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9921d;

    /* renamed from: e, reason: collision with root package name */
    protected int f9922e;

    /* renamed from: f, reason: collision with root package name */
    protected int f9923f;

    /* renamed from: g, reason: collision with root package name */
    protected int f9924g;

    /* renamed from: h, reason: collision with root package name */
    protected int f9925h;

    /* renamed from: i, reason: collision with root package name */
    protected long f9926i;

    /* renamed from: j, reason: collision with root package name */
    protected long f9927j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f9928k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f9929l;

    /* renamed from: m, reason: collision with root package name */
    protected String f9930m;

    /* renamed from: n, reason: collision with root package name */
    protected String f9931n;

    /* renamed from: o, reason: collision with root package name */
    protected String f9932o;

    /* renamed from: p, reason: collision with root package name */
    protected String f9933p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f9934q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f9935r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f9936s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f9937t;

    /* renamed from: u, reason: collision with root package name */
    protected String f9938u;

    /* renamed from: v, reason: collision with root package name */
    protected String f9939v;

    /* renamed from: w, reason: collision with root package name */
    protected String f9940w;

    /* renamed from: x, reason: collision with root package name */
    protected String f9941x;

    /* renamed from: y, reason: collision with root package name */
    protected String f9942y;

    /* renamed from: z, reason: collision with root package name */
    protected String f9943z;

    public SdtPedidoDetalle_Level_DetailSdt() {
        this(new u0(SdtPedidoDetalle_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) P.get(str);
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Campobusqueda() {
        return this.F;
    }

    public long getgxTv_SdtPedidoDetalle_Level_DetailSdt_Clienteid() {
        return this.f9927j;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Codigopostal() {
        return this.f9931n;
    }

    public boolean getgxTv_SdtPedidoDetalle_Level_DetailSdt_Consultaerror() {
        return this.f9934q;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Descripcionmensaje() {
        return this.E;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Direccion() {
        return this.D;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Errormensaje() {
        return this.G;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Fecha() {
        return this.B;
    }

    @k0
    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion() {
        return this.K;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f9939v;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Formato() {
        return this.H;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Gxprops_productos() {
        return this.f9930m;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Hora() {
        return this.C;
    }

    @k0
    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus() {
        return this.M;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus_gxi() {
        return this.f9942y;
    }

    @k0
    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus() {
        return this.L;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus_gxi() {
        return this.f9941x;
    }

    public BigDecimal getgxTv_SdtPedidoDetalle_Level_DetailSdt_Importetotal() {
        return this.f9928k;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Observaciones() {
        return this.I;
    }

    public long getgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoid() {
        return this.f9926i;
    }

    public byte getgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoorigen() {
        return this.f9919b;
    }

    public int getgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalid() {
        return this.f9924g;
    }

    public int getgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalvirtualid() {
        return this.f9925h;
    }

    public boolean getgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidovirtual() {
        return this.f9935r;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Pgmname() {
        return this.f9932o;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Procedencia() {
        return this.J;
    }

    public h2.p getgxTv_SdtPedidoDetalle_Level_DetailSdt_Productos() {
        if (this.N == null) {
            this.N = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f9918a = (byte) 0;
        return this.N;
    }

    public boolean getgxTv_SdtPedidoDetalle_Level_DetailSdt_Productos_IsNull() {
        return this.N == null;
    }

    public h2.p getgxTv_SdtPedidoDetalle_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.O == null) {
            this.O = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f9918a = (byte) 0;
        return this.O;
    }

    public boolean getgxTv_SdtPedidoDetalle_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.O == null;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursaldescripcion() {
        return this.f9943z;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursalnombre() {
        return this.f9938u;
    }

    public int getgxTv_SdtPedidoDetalle_Level_DetailSdt_Timercarrito() {
        return this.f9923f;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Tipoentregatexto() {
        return this.A;
    }

    public String getgxTv_SdtPedidoDetalle_Level_DetailSdt_Titulo() {
        return this.f9940w;
    }

    public int getgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalarticulos() {
        return this.f9922e;
    }

    public BigDecimal getgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalpedido() {
        return this.f9929l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9937t = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9930m = "";
        this.f9918a = (byte) 1;
        this.f9938u = "";
        this.K = "";
        this.f9939v = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f9928k = bigDecimal;
        this.f9940w = "";
        this.L = "";
        this.f9941x = "";
        this.M = "";
        this.f9942y = "";
        this.f9929l = bigDecimal;
        this.f9943z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.f9931n = "";
        this.f9932o = "";
        this.J = "";
        this.f9933p = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9937t = false;
        this.f9933p = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9921d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9933p) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9920c = (short) 0;
                this.f9936s = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_productos")) {
                    this.f9930m = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Productos")) {
                    if (this.N == null) {
                        this.N = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.N.S(jVar, "Productos");
                    }
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Productos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.O == null) {
                        this.O = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.O.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f9922e = (int) getnumericvalue(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f9938u = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.K = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f9939v = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f9928k = h2.k.f(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f9940w = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f9926i = getnumericvalue(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgestatus")) {
                    this.L = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgestatus_GXI")) {
                    this.f9941x = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icoestatus")) {
                    this.M = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icoestatus_GXI")) {
                    this.f9942y = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Totalpedido")) {
                    this.f9929l = h2.k.f(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursaldescripcion")) {
                    this.f9943z = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipoentregatexto")) {
                    this.A = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Fecha")) {
                    this.B = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Hora")) {
                    this.C = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Direccion")) {
                    this.D = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.E = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.F = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f9923f = (int) getnumericvalue(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Consultaerror")) {
                    this.f9934q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidosucursalid")) {
                    this.f9924g = (int) getnumericvalue(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidosucursalvirtualid")) {
                    this.f9925h = (int) getnumericvalue(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Errormensaje")) {
                    this.G = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f9927j = getnumericvalue(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoorigen")) {
                    this.f9919b = (byte) getnumericvalue(jVar.m0());
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.H = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Observaciones")) {
                    this.I = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Codigopostal")) {
                    this.f9931n = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidovirtual")) {
                    this.f9935r = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f9932o = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Procedencia")) {
                    this.J = jVar.m0();
                    this.f9936s = true;
                    if (t02 > 0) {
                        this.f9920c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9936s) {
                    this.f9920c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9921d = (short) (this.f9921d + 1);
                if (this.f9920c == 0 || this.f9937t) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9933p);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9921d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_productos", d0.trim(this.f9930m));
        b2.e f10 = b2.a.f5233a.f();
        if (this.N != null) {
            for (int i10 = 0; i10 < this.N.size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.N.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", dVar, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Productos", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.O != null) {
            for (int i11 = 0; i11 < this.O.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.O.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f9922e, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f9938u));
        String str = this.K;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.K) : h2.r.b(this.f9939v));
        dVar.b("Importetotal", d0.trim(d0.str(this.f9928k, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f9940w));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f9926i, 10, 0)));
        String str2 = this.L;
        dVar.b("Imgestatus", (str2 == null || str2.length() != 0) ? d0.trim(this.L) : h2.r.b(this.f9941x));
        String str3 = this.M;
        dVar.b("Icoestatus", (str3 == null || str3.length() != 0) ? d0.trim(this.M) : h2.r.b(this.f9942y));
        dVar.b("Totalpedido", d0.trim(d0.str(this.f9929l, 10, 2)));
        dVar.b("Sucursaldescripcion", d0.trim(this.f9943z));
        dVar.b("Tipoentregatexto", d0.trim(this.A));
        dVar.b("Fecha", d0.trim(this.B));
        dVar.b("Hora", d0.trim(this.C));
        dVar.b("Direccion", d0.trim(this.D));
        dVar.b("Descripcionmensaje", d0.trim(this.E));
        dVar.b("Campobusqueda", d0.trim(this.F));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f9923f, 6, 0)));
        dVar.b("Consultaerror", d0.trim(d0.booltostr(this.f9934q)));
        dVar.b("Pedidosucursalid", d0.trim(d0.str(this.f9924g, 8, 0)));
        dVar.b("Pedidosucursalvirtualid", d0.trim(d0.str(this.f9925h, 8, 0)));
        dVar.b("Errormensaje", d0.trim(this.G));
        dVar.b("Clienteid", d0.trim(d0.str(this.f9927j, 10, 0)));
        dVar.b("Pedidoorigen", d0.trim(d0.str(this.f9919b, 2, 0)));
        dVar.b("Formato", d0.trim(this.H));
        dVar.b("Observaciones", d0.trim(this.I));
        dVar.b("Codigopostal", d0.trim(this.f9931n));
        dVar.b("Pedidovirtual", d0.trim(d0.booltostr(this.f9935r)));
        dVar.b("Pgmname", d0.trim(this.f9932o));
        dVar.b("Procedencia", d0.trim(this.J));
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Campobusqueda(String str) {
        this.f9918a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Clienteid(long j10) {
        this.f9918a = (byte) 0;
        this.f9927j = j10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Codigopostal(String str) {
        this.f9918a = (byte) 0;
        this.f9931n = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Consultaerror(boolean z10) {
        this.f9918a = (byte) 0;
        this.f9934q = z10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f9918a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Direccion(String str) {
        this.f9918a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Errormensaje(String str) {
        this.f9918a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Fecha(String str) {
        this.f9918a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion(String str) {
        this.f9918a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f9918a = (byte) 0;
        this.f9939v = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Formato(String str) {
        this.f9918a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Gxprops_productos(String str) {
        this.f9918a = (byte) 0;
        this.f9930m = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Hora(String str) {
        this.f9918a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus(String str) {
        this.f9918a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus_gxi(String str) {
        this.f9918a = (byte) 0;
        this.f9942y = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus(String str) {
        this.f9918a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus_gxi(String str) {
        this.f9918a = (byte) 0;
        this.f9941x = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f9918a = (byte) 0;
        this.f9928k = bigDecimal;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Observaciones(String str) {
        this.f9918a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoid(long j10) {
        this.f9918a = (byte) 0;
        this.f9926i = j10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoorigen(byte b10) {
        this.f9918a = (byte) 0;
        this.f9919b = b10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalid(int i10) {
        this.f9918a = (byte) 0;
        this.f9924g = i10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalvirtualid(int i10) {
        this.f9918a = (byte) 0;
        this.f9925h = i10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidovirtual(boolean z10) {
        this.f9918a = (byte) 0;
        this.f9935r = z10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pgmname(String str) {
        this.f9918a = (byte) 0;
        this.f9932o = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Procedencia(String str) {
        this.f9918a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Productos(h2.p pVar) {
        this.f9918a = (byte) 0;
        this.N = pVar;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Productos_SetNull() {
        this.N = null;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f9918a = (byte) 0;
        this.O = pVar;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.O = null;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursaldescripcion(String str) {
        this.f9918a = (byte) 0;
        this.f9943z = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursalnombre(String str) {
        this.f9918a = (byte) 0;
        this.f9938u = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Timercarrito(int i10) {
        this.f9918a = (byte) 0;
        this.f9923f = i10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Tipoentregatexto(String str) {
        this.f9918a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Titulo(String str) {
        this.f9918a = (byte) 0;
        this.f9940w = str;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalarticulos(int i10) {
        this.f9918a = (byte) 0;
        this.f9922e = i10;
    }

    public void setgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalpedido(BigDecimal bigDecimal) {
        this.f9918a = (byte) 0;
        this.f9929l = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PedidoDetalle_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_productos", this.f9930m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.N != null) {
            this.N.e0(kVar, "Productos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.O != null) {
            this.O.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f9922e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f9938u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.K);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f9939v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f9928k, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f9940w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f9926i, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgestatus", this.L);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgestatus_GXI", this.f9941x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icoestatus", this.M);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icoestatus_GXI", this.f9942y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Totalpedido", d0.trim(d0.strNoRound(this.f9929l, 10, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursaldescripcion", this.f9943z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipoentregatexto", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Fecha", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Hora", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Direccion", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.E);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.F);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f9923f, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Consultaerror", d0.booltostr(this.f9934q));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidosucursalid", d0.trim(d0.str(this.f9924g, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidosucursalvirtualid", d0.trim(d0.str(this.f9925h, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Errormensaje", this.G);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f9927j, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoorigen", d0.trim(d0.str(this.f9919b, 2, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formato", this.H);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Observaciones", this.I);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Codigopostal", this.f9931n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidovirtual", d0.booltostr(this.f9935r));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f9932o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Procedencia", this.J);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtPedidoDetalle_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPedidoDetalle_Level_DetailSdt");
        this.N = null;
        this.O = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPedidoDetalle_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtPedidoDetalle_Level_DetailSdt");
        this.N = null;
        this.O = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_productos", this.f9930m, false, false);
        h2.p pVar = this.N;
        if (pVar != null) {
            AddObjectProperty("Productos", pVar, false, false);
        }
        h2.p pVar2 = this.O;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f9922e), false, false);
        AddObjectProperty("Sucursalnombre", this.f9938u, false, false);
        AddObjectProperty("Flechaseleccion", this.K, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f9939v, false, false);
        AddObjectProperty("Importetotal", this.f9928k, false, false);
        AddObjectProperty("Titulo", this.f9940w, false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f9926i), false, false);
        AddObjectProperty("Imgestatus", this.L, false, false);
        AddObjectProperty("Imgestatus_GXI", this.f9941x, false, false);
        AddObjectProperty("Icoestatus", this.M, false, false);
        AddObjectProperty("Icoestatus_GXI", this.f9942y, false, false);
        AddObjectProperty("Totalpedido", this.f9929l, false, false);
        AddObjectProperty("Sucursaldescripcion", this.f9943z, false, false);
        AddObjectProperty("Tipoentregatexto", this.A, false, false);
        AddObjectProperty("Fecha", this.B, false, false);
        AddObjectProperty("Hora", this.C, false, false);
        AddObjectProperty("Direccion", this.D, false, false);
        AddObjectProperty("Descripcionmensaje", this.E, false, false);
        AddObjectProperty("Campobusqueda", this.F, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f9923f), false, false);
        AddObjectProperty("Consultaerror", Boolean.valueOf(this.f9934q), false, false);
        AddObjectProperty("Pedidosucursalid", Integer.valueOf(this.f9924g), false, false);
        AddObjectProperty("Pedidosucursalvirtualid", Integer.valueOf(this.f9925h), false, false);
        AddObjectProperty("Errormensaje", this.G, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f9927j), false, false);
        AddObjectProperty("Pedidoorigen", Byte.valueOf(this.f9919b), false, false);
        AddObjectProperty("Formato", this.H, false, false);
        AddObjectProperty("Observaciones", this.I, false, false);
        AddObjectProperty("Codigopostal", this.f9931n, false, false);
        AddObjectProperty("Pedidovirtual", Boolean.valueOf(this.f9935r), false, false);
        AddObjectProperty("Pgmname", this.f9932o, false, false);
        AddObjectProperty("Procedencia", this.J, false, false);
    }
}
