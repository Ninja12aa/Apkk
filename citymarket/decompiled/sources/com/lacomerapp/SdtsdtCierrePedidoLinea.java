package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtCierrePedidoLinea extends com.genexus.xml.c {
    private static HashMap G = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected SdtSDTTarjetaRespuesta F;

    /* renamed from: a, reason: collision with root package name */
    protected byte f15859a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15860b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15861c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15862d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15863e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15864f;

    /* renamed from: g, reason: collision with root package name */
    protected short f15865g;

    /* renamed from: h, reason: collision with root package name */
    protected int f15866h;

    /* renamed from: i, reason: collision with root package name */
    protected int f15867i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f15868j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f15869k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f15870l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15871m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f15872n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f15873o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f15874p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f15875q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f15876r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f15877s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f15878t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15879u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15880v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15881w;

    /* renamed from: x, reason: collision with root package name */
    protected String f15882x;

    /* renamed from: y, reason: collision with root package name */
    protected String f15883y;

    /* renamed from: z, reason: collision with root package name */
    protected String f15884z;

    public SdtsdtCierrePedidoLinea() {
        this(new u0(SdtsdtCierrePedidoLinea.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) G.get(str);
    }

    public boolean getgxTv_SdtsdtCierrePedidoLinea_Enviarsimilar() {
        return this.f15873o;
    }

    public boolean getgxTv_SdtsdtCierrePedidoLinea_Envioexpres() {
        return this.f15876r;
    }

    public boolean getgxTv_SdtsdtCierrePedidoLinea_Isllamada() {
        return this.f15872n;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Numerotarjeta() {
        return this.A;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Observacionespedido() {
        return this.f15883y;
    }

    public short getgxTv_SdtsdtCierrePedidoLinea_Planid() {
        return this.f15863e;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Promocionesjson() {
        return this.C;
    }

    public BigDecimal getgxTv_SdtsdtCierrePedidoLinea_Reserva() {
        return this.f15869k;
    }

    public SdtSDTTarjetaRespuesta getgxTv_SdtsdtCierrePedidoLinea_Sdttarjetarespuesta() {
        if (this.F == null) {
            this.F = new SdtSDTTarjetaRespuesta(this.remoteHandle, this.context);
        }
        this.f15860b = (byte) 0;
        this.f15859a = (byte) 0;
        return this.F;
    }

    public boolean getgxTv_SdtsdtCierrePedidoLinea_Sdttarjetarespuesta_IsNull() {
        return this.F == null;
    }

    public byte getgxTv_SdtsdtCierrePedidoLinea_Sdttarjetarespuesta_N() {
        return this.f15860b;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Seguridadjson() {
        return this.E;
    }

    public boolean getgxTv_SdtsdtCierrePedidoLinea_Sinsustituto() {
        return this.f15874p;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Strclieid() {
        return this.f15881w;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Strdireccionid() {
        return this.f15884z;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Strhorario() {
        return this.f15879u;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Stringcarritoid() {
        return this.f15882x;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Strpedido() {
        return this.f15880v;
    }

    public int getgxTv_SdtsdtCierrePedidoLinea_Sucursalid() {
        return this.f15866h;
    }

    public int getgxTv_SdtsdtCierrePedidoLinea_Sucursalidvirtual() {
        return this.f15867i;
    }

    public short getgxTv_SdtsdtCierrePedidoLinea_Tipoentrega() {
        return this.f15861c;
    }

    public short getgxTv_SdtsdtCierrePedidoLinea_Tipotarjeta() {
        return this.f15862d;
    }

    public BigDecimal getgxTv_SdtsdtCierrePedidoLinea_Total() {
        return this.f15868j;
    }

    public BigDecimal getgxTv_SdtsdtCierrePedidoLinea_Totalpreviocupon() {
        return this.f15870l;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Usuariojson() {
        return this.D;
    }

    public String getgxTv_SdtsdtCierrePedidoLinea_Valpickup() {
        return this.B;
    }

    public boolean getgxTv_SdtsdtCierrePedidoLinea_Ventaespecial() {
        return this.f15875q;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15878t = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15879u = "";
        this.f15859a = (byte) 1;
        this.f15880v = "";
        this.f15881w = "";
        this.f15882x = "";
        this.f15860b = (byte) 1;
        this.f15883y = "";
        this.f15884z = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f15868j = bigDecimal;
        this.A = "";
        this.f15869k = bigDecimal;
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.f15870l = bigDecimal;
        this.f15871m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15878t = false;
        this.f15871m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15865g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15871m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15864f = (short) 0;
                this.f15877s = false;
                if (d0.strcmp2(jVar.h0(), "strHorario")) {
                    this.f15879u = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "strPedido")) {
                    this.f15880v = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "strClieId")) {
                    this.f15881w = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f15866h = (int) getnumericvalue(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalIdVirtual")) {
                    this.f15867i = (int) getnumericvalue(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoEntrega")) {
                    this.f15861c = (short) getnumericvalue(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StringCarritoId")) {
                    this.f15882x = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoTarjeta")) {
                    this.f15862d = (short) getnumericvalue(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SDTTarjetaRespuesta")) {
                    if (this.F == null) {
                        this.F = new SdtSDTTarjetaRespuesta(this.remoteHandle, this.context);
                    }
                    short readxml = this.F.readxml(jVar, "SDTTarjetaRespuesta");
                    this.f15877s = true;
                    if (readxml > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ObservacionesPedido")) {
                    this.f15883y = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StrDireccionId")) {
                    this.f15884z = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f15868j = h2.k.f(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NumeroTarjeta")) {
                    this.A = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isLlamada")) {
                    this.f15872n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnviarSimilar")) {
                    this.f15873o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SinSustituto")) {
                    this.f15874p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ventaEspecial")) {
                    this.f15875q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planId")) {
                    this.f15863e = (short) getnumericvalue(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Reserva")) {
                    this.f15869k = h2.k.f(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "valPickup")) {
                    this.B = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnvioExpres")) {
                    this.f15876r = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PromocionesJson")) {
                    this.C = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UsuarioJson")) {
                    this.D = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SeguridadJson")) {
                    this.E = jVar.m0();
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalPrevioCupon")) {
                    this.f15870l = h2.k.f(jVar.m0());
                    this.f15877s = true;
                    if (t02 > 0) {
                        this.f15864f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15877s) {
                    this.f15864f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15865g = (short) (this.f15865g + 1);
                if (this.f15864f == 0 || this.f15878t) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15871m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15865g * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Enviarsimilar(boolean z10) {
        this.f15859a = (byte) 0;
        this.f15873o = z10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Envioexpres(boolean z10) {
        this.f15859a = (byte) 0;
        this.f15876r = z10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Isllamada(boolean z10) {
        this.f15859a = (byte) 0;
        this.f15872n = z10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Numerotarjeta(String str) {
        this.f15859a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Observacionespedido(String str) {
        this.f15859a = (byte) 0;
        this.f15883y = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Planid(short s10) {
        this.f15859a = (byte) 0;
        this.f15863e = s10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Promocionesjson(String str) {
        this.f15859a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Reserva(BigDecimal bigDecimal) {
        this.f15859a = (byte) 0;
        this.f15869k = bigDecimal;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Sdttarjetarespuesta(SdtSDTTarjetaRespuesta sdtSDTTarjetaRespuesta) {
        this.f15860b = (byte) 0;
        this.f15859a = (byte) 0;
        this.F = sdtSDTTarjetaRespuesta;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Sdttarjetarespuesta_SetNull() {
        this.f15860b = (byte) 1;
        this.F = null;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Seguridadjson(String str) {
        this.f15859a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Sinsustituto(boolean z10) {
        this.f15859a = (byte) 0;
        this.f15874p = z10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Strclieid(String str) {
        this.f15859a = (byte) 0;
        this.f15881w = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Strdireccionid(String str) {
        this.f15859a = (byte) 0;
        this.f15884z = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Strhorario(String str) {
        this.f15859a = (byte) 0;
        this.f15879u = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Stringcarritoid(String str) {
        this.f15859a = (byte) 0;
        this.f15882x = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Strpedido(String str) {
        this.f15859a = (byte) 0;
        this.f15880v = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Sucursalid(int i10) {
        this.f15859a = (byte) 0;
        this.f15866h = i10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Sucursalidvirtual(int i10) {
        this.f15859a = (byte) 0;
        this.f15867i = i10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Tipoentrega(short s10) {
        this.f15859a = (byte) 0;
        this.f15861c = s10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Tipotarjeta(short s10) {
        this.f15859a = (byte) 0;
        this.f15862d = s10;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Total(BigDecimal bigDecimal) {
        this.f15859a = (byte) 0;
        this.f15868j = bigDecimal;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Totalpreviocupon(BigDecimal bigDecimal) {
        this.f15859a = (byte) 0;
        this.f15870l = bigDecimal;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Usuariojson(String str) {
        this.f15859a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Valpickup(String str) {
        this.f15859a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtsdtCierrePedidoLinea_Ventaespecial(boolean z10) {
        this.f15859a = (byte) 0;
        this.f15875q = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtCierrePedidoLinea";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("strHorario", this.f15879u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("strPedido", this.f15880v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("strClieId", this.f15881w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f15866h, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalIdVirtual", d0.trim(d0.str(this.f15867i, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoEntrega", d0.trim(d0.str(this.f15861c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StringCarritoId", this.f15882x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoTarjeta", d0.trim(d0.str(this.f15862d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.F != null) {
            this.F.writexml(kVar, "SDTTarjetaRespuesta", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("ObservacionesPedido", this.f15883y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StrDireccionId", this.f15884z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", d0.trim(d0.strNoRound(this.f15868j, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NumeroTarjeta", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isLlamada", d0.booltostr(this.f15872n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnviarSimilar", d0.booltostr(this.f15873o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SinSustituto", d0.booltostr(this.f15874p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ventaEspecial", d0.booltostr(this.f15875q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planId", d0.trim(d0.str(this.f15863e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Reserva", d0.trim(d0.strNoRound(this.f15869k, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("valPickup", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnvioExpres", d0.booltostr(this.f15876r));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PromocionesJson", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("UsuarioJson", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SeguridadJson", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalPrevioCupon", d0.trim(d0.strNoRound(this.f15870l, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtCierrePedidoLinea(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtCierrePedidoLinea");
        this.F = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtCierrePedidoLinea(u0 u0Var) {
        super(u0Var, "SdtsdtCierrePedidoLinea");
        this.F = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("strHorario", this.f15879u, false, false);
        AddObjectProperty("strPedido", this.f15880v, false, false);
        AddObjectProperty("strClieId", this.f15881w, false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f15866h), false, false);
        AddObjectProperty("SucursalIdVirtual", Integer.valueOf(this.f15867i), false, false);
        AddObjectProperty("tipoEntrega", Short.valueOf(this.f15861c), false, false);
        AddObjectProperty("StringCarritoId", this.f15882x, false, false);
        AddObjectProperty("TipoTarjeta", Short.valueOf(this.f15862d), false, false);
        SdtSDTTarjetaRespuesta sdtSDTTarjetaRespuesta = this.F;
        if (sdtSDTTarjetaRespuesta != null) {
            AddObjectProperty("SDTTarjetaRespuesta", sdtSDTTarjetaRespuesta, false, false);
        }
        AddObjectProperty("ObservacionesPedido", this.f15883y, false, false);
        AddObjectProperty("StrDireccionId", this.f15884z, false, false);
        AddObjectProperty("Total", d0.ltrim(d0.strNoRound(this.f15868j, 18, 2)), false, false);
        AddObjectProperty("NumeroTarjeta", this.A, false, false);
        AddObjectProperty("isLlamada", Boolean.valueOf(this.f15872n), false, false);
        AddObjectProperty("EnviarSimilar", Boolean.valueOf(this.f15873o), false, false);
        AddObjectProperty("SinSustituto", Boolean.valueOf(this.f15874p), false, false);
        AddObjectProperty("ventaEspecial", Boolean.valueOf(this.f15875q), false, false);
        AddObjectProperty("planId", Short.valueOf(this.f15863e), false, false);
        AddObjectProperty("Reserva", d0.ltrim(d0.strNoRound(this.f15869k, 18, 2)), false, false);
        AddObjectProperty("valPickup", this.B, false, false);
        AddObjectProperty("EnvioExpres", Boolean.valueOf(this.f15876r), false, false);
        AddObjectProperty("PromocionesJson", this.C, false, false);
        AddObjectProperty("UsuarioJson", this.D, false, false);
        AddObjectProperty("SeguridadJson", this.E, false, false);
        AddObjectProperty("totalPrevioCupon", d0.ltrim(d0.strNoRound(this.f15870l, 18, 2)), false, false);
    }
}
