package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPedidoCombinado extends com.genexus.xml.c {
    private static HashMap I = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected h2.p G;
    protected SdtSDTTarjetaRespuesta H;

    /* renamed from: a, reason: collision with root package name */
    protected byte f16148a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16149b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16150c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16151d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16152e;

    /* renamed from: f, reason: collision with root package name */
    protected short f16153f;

    /* renamed from: g, reason: collision with root package name */
    protected short f16154g;

    /* renamed from: h, reason: collision with root package name */
    protected short f16155h;

    /* renamed from: i, reason: collision with root package name */
    protected int f16156i;

    /* renamed from: j, reason: collision with root package name */
    protected int f16157j;

    /* renamed from: k, reason: collision with root package name */
    protected BigDecimal f16158k;

    /* renamed from: l, reason: collision with root package name */
    protected BigDecimal f16159l;

    /* renamed from: m, reason: collision with root package name */
    protected BigDecimal f16160m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16161n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f16162o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f16163p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f16164q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f16165r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f16166s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f16167t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f16168u;

    /* renamed from: v, reason: collision with root package name */
    protected String f16169v;

    /* renamed from: w, reason: collision with root package name */
    protected String f16170w;

    /* renamed from: x, reason: collision with root package name */
    protected String f16171x;

    /* renamed from: y, reason: collision with root package name */
    protected String f16172y;

    /* renamed from: z, reason: collision with root package name */
    protected String f16173z;

    public SdtsdtPedidoCombinado() {
        this(new u0(SdtsdtPedidoCombinado.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) I.get(str);
    }

    public boolean getgxTv_SdtsdtPedidoCombinado_Enviarsimilar() {
        return this.f16163p;
    }

    public boolean getgxTv_SdtsdtPedidoCombinado_Envioexpres() {
        return this.f16166s;
    }

    public h2.p getgxTv_SdtsdtPedidoCombinado_Formaspago() {
        if (this.G == null) {
            this.G = new h2.p(SdtsdtPedidoCombinado_formasPagoItem.class, "sdtPedidoCombinado.formasPagoItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16150c = (byte) 0;
        this.f16148a = (byte) 0;
        return this.G;
    }

    public boolean getgxTv_SdtsdtPedidoCombinado_Formaspago_IsNull() {
        return this.G == null;
    }

    public byte getgxTv_SdtsdtPedidoCombinado_Formaspago_N() {
        return this.f16150c;
    }

    public boolean getgxTv_SdtsdtPedidoCombinado_Isllamada() {
        return this.f16162o;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Numerotarjeta() {
        return this.B;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Observacionespedido() {
        return this.f16173z;
    }

    public short getgxTv_SdtsdtPedidoCombinado_Planid() {
        return this.f16153f;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Promocionesjson() {
        return this.D;
    }

    public BigDecimal getgxTv_SdtsdtPedidoCombinado_Reserva() {
        return this.f16159l;
    }

    public SdtSDTTarjetaRespuesta getgxTv_SdtsdtPedidoCombinado_Sdttarjetarespuesta() {
        if (this.H == null) {
            this.H = new SdtSDTTarjetaRespuesta(this.remoteHandle, this.context);
        }
        this.f16149b = (byte) 0;
        this.f16148a = (byte) 0;
        return this.H;
    }

    public boolean getgxTv_SdtsdtPedidoCombinado_Sdttarjetarespuesta_IsNull() {
        return this.H == null;
    }

    public byte getgxTv_SdtsdtPedidoCombinado_Sdttarjetarespuesta_N() {
        return this.f16149b;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Seguridadjson() {
        return this.F;
    }

    public boolean getgxTv_SdtsdtPedidoCombinado_Sinsustituto() {
        return this.f16164q;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Strclieid() {
        return this.f16171x;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Strdireccionid() {
        return this.A;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Strhorario() {
        return this.f16169v;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Stringcarritoid() {
        return this.f16172y;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Strpedido() {
        return this.f16170w;
    }

    public int getgxTv_SdtsdtPedidoCombinado_Sucursalid() {
        return this.f16156i;
    }

    public int getgxTv_SdtsdtPedidoCombinado_Sucursalidvirtual() {
        return this.f16157j;
    }

    public short getgxTv_SdtsdtPedidoCombinado_Tipoentrega() {
        return this.f16151d;
    }

    public short getgxTv_SdtsdtPedidoCombinado_Tipotarjeta() {
        return this.f16152e;
    }

    public BigDecimal getgxTv_SdtsdtPedidoCombinado_Total() {
        return this.f16158k;
    }

    public BigDecimal getgxTv_SdtsdtPedidoCombinado_Totalpreviocupon() {
        return this.f16160m;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Usuariojson() {
        return this.E;
    }

    public String getgxTv_SdtsdtPedidoCombinado_Valpickup() {
        return this.C;
    }

    public boolean getgxTv_SdtsdtPedidoCombinado_Ventaespecial() {
        return this.f16165r;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16168u = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16169v = "";
        this.f16148a = (byte) 1;
        this.f16170w = "";
        this.f16171x = "";
        this.f16172y = "";
        this.f16149b = (byte) 1;
        this.f16173z = "";
        this.A = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16158k = bigDecimal;
        this.B = "";
        this.f16159l = bigDecimal;
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.f16160m = bigDecimal;
        this.f16150c = (byte) 1;
        this.f16161n = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16168u = false;
        this.f16161n = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16155h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16161n) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16154g = (short) 0;
                this.f16167t = false;
                if (d0.strcmp2(jVar.h0(), "strHorario")) {
                    this.f16169v = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "strPedido")) {
                    this.f16170w = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "strClieId")) {
                    this.f16171x = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f16156i = (int) getnumericvalue(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalIdVirtual")) {
                    this.f16157j = (int) getnumericvalue(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoEntrega")) {
                    this.f16151d = (short) getnumericvalue(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StringCarritoId")) {
                    this.f16172y = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoTarjeta")) {
                    this.f16152e = (short) getnumericvalue(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SDTTarjetaRespuesta")) {
                    if (this.H == null) {
                        this.H = new SdtSDTTarjetaRespuesta(this.remoteHandle, this.context);
                    }
                    short readxml = this.H.readxml(jVar, "SDTTarjetaRespuesta");
                    this.f16167t = true;
                    if (readxml > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ObservacionesPedido")) {
                    this.f16173z = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StrDireccionId")) {
                    this.A = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f16158k = h2.k.f(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NumeroTarjeta")) {
                    this.B = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isLlamada")) {
                    this.f16162o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnviarSimilar")) {
                    this.f16163p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SinSustituto")) {
                    this.f16164q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ventaEspecial")) {
                    this.f16165r = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planId")) {
                    this.f16153f = (short) getnumericvalue(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Reserva")) {
                    this.f16159l = h2.k.f(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "valPickup")) {
                    this.C = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnvioExpres")) {
                    this.f16166s = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PromocionesJson")) {
                    this.D = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UsuarioJson")) {
                    this.E = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SeguridadJson")) {
                    this.F = jVar.m0();
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalPrevioCupon")) {
                    this.f16160m = h2.k.f(jVar.m0());
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "formasPago")) {
                    if (this.G == null) {
                        this.G = new h2.p(SdtsdtPedidoCombinado_formasPagoItem.class, "sdtPedidoCombinado.formasPagoItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.G.T(jVar, "formasPago", "formasPagoItem");
                    }
                    this.f16167t = true;
                    if (t02 > 0) {
                        this.f16154g = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "formasPago")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f16167t) {
                    this.f16154g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16155h = (short) (this.f16155h + 1);
                if (this.f16154g == 0 || this.f16168u) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16161n);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16155h * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Enviarsimilar(boolean z10) {
        this.f16148a = (byte) 0;
        this.f16163p = z10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Envioexpres(boolean z10) {
        this.f16148a = (byte) 0;
        this.f16166s = z10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Formaspago(h2.p pVar) {
        this.f16150c = (byte) 0;
        this.f16148a = (byte) 0;
        this.G = pVar;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Formaspago_SetNull() {
        this.f16150c = (byte) 1;
        this.G = null;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Isllamada(boolean z10) {
        this.f16148a = (byte) 0;
        this.f16162o = z10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Numerotarjeta(String str) {
        this.f16148a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Observacionespedido(String str) {
        this.f16148a = (byte) 0;
        this.f16173z = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Planid(short s10) {
        this.f16148a = (byte) 0;
        this.f16153f = s10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Promocionesjson(String str) {
        this.f16148a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Reserva(BigDecimal bigDecimal) {
        this.f16148a = (byte) 0;
        this.f16159l = bigDecimal;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Sdttarjetarespuesta(SdtSDTTarjetaRespuesta sdtSDTTarjetaRespuesta) {
        this.f16149b = (byte) 0;
        this.f16148a = (byte) 0;
        this.H = sdtSDTTarjetaRespuesta;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Sdttarjetarespuesta_SetNull() {
        this.f16149b = (byte) 1;
        this.H = null;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Seguridadjson(String str) {
        this.f16148a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Sinsustituto(boolean z10) {
        this.f16148a = (byte) 0;
        this.f16164q = z10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Strclieid(String str) {
        this.f16148a = (byte) 0;
        this.f16171x = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Strdireccionid(String str) {
        this.f16148a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Strhorario(String str) {
        this.f16148a = (byte) 0;
        this.f16169v = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Stringcarritoid(String str) {
        this.f16148a = (byte) 0;
        this.f16172y = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Strpedido(String str) {
        this.f16148a = (byte) 0;
        this.f16170w = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Sucursalid(int i10) {
        this.f16148a = (byte) 0;
        this.f16156i = i10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Sucursalidvirtual(int i10) {
        this.f16148a = (byte) 0;
        this.f16157j = i10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Tipoentrega(short s10) {
        this.f16148a = (byte) 0;
        this.f16151d = s10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Tipotarjeta(short s10) {
        this.f16148a = (byte) 0;
        this.f16152e = s10;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Total(BigDecimal bigDecimal) {
        this.f16148a = (byte) 0;
        this.f16158k = bigDecimal;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Totalpreviocupon(BigDecimal bigDecimal) {
        this.f16148a = (byte) 0;
        this.f16160m = bigDecimal;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Usuariojson(String str) {
        this.f16148a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Valpickup(String str) {
        this.f16148a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtsdtPedidoCombinado_Ventaespecial(boolean z10) {
        this.f16148a = (byte) 0;
        this.f16165r = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPedidoCombinado";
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
        kVar.s("strHorario", this.f16169v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("strPedido", this.f16170w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("strClieId", this.f16171x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f16156i, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalIdVirtual", d0.trim(d0.str(this.f16157j, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoEntrega", d0.trim(d0.str(this.f16151d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StringCarritoId", this.f16172y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoTarjeta", d0.trim(d0.str(this.f16152e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.H != null) {
            this.H.writexml(kVar, "SDTTarjetaRespuesta", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("ObservacionesPedido", this.f16173z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StrDireccionId", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", d0.trim(d0.strNoRound(this.f16158k, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NumeroTarjeta", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isLlamada", d0.booltostr(this.f16162o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnviarSimilar", d0.booltostr(this.f16163p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SinSustituto", d0.booltostr(this.f16164q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ventaEspecial", d0.booltostr(this.f16165r));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planId", d0.trim(d0.str(this.f16153f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Reserva", d0.trim(d0.strNoRound(this.f16159l, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("valPickup", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnvioExpres", d0.booltostr(this.f16166s));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PromocionesJson", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("UsuarioJson", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SeguridadJson", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalPrevioCupon", d0.trim(d0.strNoRound(this.f16160m, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.G != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.G.f0(kVar, "formasPago", str3, "formasPagoItem", str3);
        }
        kVar.t();
    }

    public SdtsdtPedidoCombinado(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPedidoCombinado");
        this.G = null;
        this.H = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPedidoCombinado(u0 u0Var) {
        super(u0Var, "SdtsdtPedidoCombinado");
        this.G = null;
        this.H = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("strHorario", this.f16169v, false, false);
        AddObjectProperty("strPedido", this.f16170w, false, false);
        AddObjectProperty("strClieId", this.f16171x, false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f16156i), false, false);
        AddObjectProperty("SucursalIdVirtual", Integer.valueOf(this.f16157j), false, false);
        AddObjectProperty("tipoEntrega", Short.valueOf(this.f16151d), false, false);
        AddObjectProperty("StringCarritoId", this.f16172y, false, false);
        AddObjectProperty("TipoTarjeta", Short.valueOf(this.f16152e), false, false);
        SdtSDTTarjetaRespuesta sdtSDTTarjetaRespuesta = this.H;
        if (sdtSDTTarjetaRespuesta != null) {
            AddObjectProperty("SDTTarjetaRespuesta", sdtSDTTarjetaRespuesta, false, false);
        }
        AddObjectProperty("ObservacionesPedido", this.f16173z, false, false);
        AddObjectProperty("StrDireccionId", this.A, false, false);
        AddObjectProperty("Total", d0.ltrim(d0.strNoRound(this.f16158k, 18, 2)), false, false);
        AddObjectProperty("NumeroTarjeta", this.B, false, false);
        AddObjectProperty("isLlamada", Boolean.valueOf(this.f16162o), false, false);
        AddObjectProperty("EnviarSimilar", Boolean.valueOf(this.f16163p), false, false);
        AddObjectProperty("SinSustituto", Boolean.valueOf(this.f16164q), false, false);
        AddObjectProperty("ventaEspecial", Boolean.valueOf(this.f16165r), false, false);
        AddObjectProperty("planId", Short.valueOf(this.f16153f), false, false);
        AddObjectProperty("Reserva", d0.ltrim(d0.strNoRound(this.f16159l, 18, 2)), false, false);
        AddObjectProperty("valPickup", this.C, false, false);
        AddObjectProperty("EnvioExpres", Boolean.valueOf(this.f16166s), false, false);
        AddObjectProperty("PromocionesJson", this.D, false, false);
        AddObjectProperty("UsuarioJson", this.E, false, false);
        AddObjectProperty("SeguridadJson", this.F, false, false);
        AddObjectProperty("totalPrevioCupon", d0.ltrim(d0.strNoRound(this.f16160m, 18, 2)), false, false);
        h2.p pVar = this.G;
        if (pVar != null) {
            AddObjectProperty("formasPago", pVar, false, false);
        }
    }
}
