package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtCierrePedido extends com.genexus.xml.c {
    private static HashMap B = new HashMap();
    protected String A;

    /* renamed from: a, reason: collision with root package name */
    protected byte f15833a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15834b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15835c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15836d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15837e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15838f;

    /* renamed from: g, reason: collision with root package name */
    protected int f15839g;

    /* renamed from: h, reason: collision with root package name */
    protected int f15840h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f15841i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f15842j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15843k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15844l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f15845m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f15846n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f15847o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f15848p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f15849q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f15850r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15851s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15852t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15853u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15854v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15855w;

    /* renamed from: x, reason: collision with root package name */
    protected String f15856x;

    /* renamed from: y, reason: collision with root package name */
    protected String f15857y;

    /* renamed from: z, reason: collision with root package name */
    protected String f15858z;

    public SdtsdtCierrePedido() {
        this(new u0(SdtsdtCierrePedido.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) B.get(str);
    }

    public boolean getgxTv_SdtsdtCierrePedido_Enviarsimilar() {
        return this.f15846n;
    }

    public boolean getgxTv_SdtsdtCierrePedido_Envioexpres() {
        return this.f15848p;
    }

    public boolean getgxTv_SdtsdtCierrePedido_Isllamada() {
        return this.f15845m;
    }

    public String getgxTv_SdtsdtCierrePedido_Observacionespedido() {
        return this.f15854v;
    }

    public String getgxTv_SdtsdtCierrePedido_Promocionesjson() {
        return this.f15857y;
    }

    public String getgxTv_SdtsdtCierrePedido_Seguridadjson() {
        return this.A;
    }

    public boolean getgxTv_SdtsdtCierrePedido_Sinsustituto() {
        return this.f15847o;
    }

    public String getgxTv_SdtsdtCierrePedido_Strclieid() {
        return this.f15852t;
    }

    public String getgxTv_SdtsdtCierrePedido_Strdireccionid() {
        return this.f15855w;
    }

    public String getgxTv_SdtsdtCierrePedido_Strhorario() {
        return this.f15843k;
    }

    public String getgxTv_SdtsdtCierrePedido_Stringcarritoid() {
        return this.f15853u;
    }

    public String getgxTv_SdtsdtCierrePedido_Strpedido() {
        return this.f15851s;
    }

    public int getgxTv_SdtsdtCierrePedido_Sucursalid() {
        return this.f15839g;
    }

    public int getgxTv_SdtsdtCierrePedido_Sucursalidvirtual() {
        return this.f15840h;
    }

    public short getgxTv_SdtsdtCierrePedido_Tipoentrega() {
        return this.f15835c;
    }

    public byte getgxTv_SdtsdtCierrePedido_Tipotarjeta() {
        return this.f15834b;
    }

    public BigDecimal getgxTv_SdtsdtCierrePedido_Total() {
        return this.f15841i;
    }

    public BigDecimal getgxTv_SdtsdtCierrePedido_Totalpreviocupon() {
        return this.f15842j;
    }

    public String getgxTv_SdtsdtCierrePedido_Usuariojson() {
        return this.f15858z;
    }

    public String getgxTv_SdtsdtCierrePedido_Valpickup() {
        return this.f15856x;
    }

    public short getgxTv_SdtsdtCierrePedido_Ventaespecial() {
        return this.f15836d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15850r = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15843k = "";
        this.f15833a = (byte) 1;
        this.f15851s = "";
        this.f15852t = "";
        this.f15853u = "";
        this.f15854v = "";
        this.f15855w = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f15841i = bigDecimal;
        this.f15856x = "";
        this.f15857y = "";
        this.f15858z = "";
        this.A = "";
        this.f15842j = bigDecimal;
        this.f15844l = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15850r = false;
        this.f15844l = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15838f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15844l) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15837e = (short) 0;
                this.f15849q = false;
                if (d0.strcmp2(jVar.h0(), "strHorario")) {
                    this.f15843k = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "strPedido")) {
                    this.f15851s = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "strClieId")) {
                    this.f15852t = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f15839g = (int) getnumericvalue(jVar.m0());
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalIdVirtual")) {
                    this.f15840h = (int) getnumericvalue(jVar.m0());
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoEntrega")) {
                    this.f15835c = (short) getnumericvalue(jVar.m0());
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoTarjeta")) {
                    this.f15834b = (byte) getnumericvalue(jVar.m0());
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StringCarritoId")) {
                    this.f15853u = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ObservacionesPedido")) {
                    this.f15854v = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StrDireccionId")) {
                    this.f15855w = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f15841i = h2.k.f(jVar.m0());
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isLlamada")) {
                    this.f15845m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnviarSimilar")) {
                    this.f15846n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SinSustituto")) {
                    this.f15847o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ventaEspecial")) {
                    this.f15836d = (short) getnumericvalue(jVar.m0());
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "valPickup")) {
                    this.f15856x = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnvioExpres")) {
                    this.f15848p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PromocionesJson")) {
                    this.f15857y = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UsuarioJson")) {
                    this.f15858z = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SeguridadJson")) {
                    this.A = jVar.m0();
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalPrevioCupon")) {
                    this.f15842j = h2.k.f(jVar.m0());
                    this.f15849q = true;
                    if (t02 > 0) {
                        this.f15837e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15849q) {
                    this.f15837e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15838f = (short) (this.f15838f + 1);
                if (this.f15837e == 0 || this.f15850r) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15844l);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15838f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtCierrePedido_Enviarsimilar(boolean z10) {
        this.f15833a = (byte) 0;
        this.f15846n = z10;
    }

    public void setgxTv_SdtsdtCierrePedido_Envioexpres(boolean z10) {
        this.f15833a = (byte) 0;
        this.f15848p = z10;
    }

    public void setgxTv_SdtsdtCierrePedido_Isllamada(boolean z10) {
        this.f15833a = (byte) 0;
        this.f15845m = z10;
    }

    public void setgxTv_SdtsdtCierrePedido_Observacionespedido(String str) {
        this.f15833a = (byte) 0;
        this.f15854v = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Promocionesjson(String str) {
        this.f15833a = (byte) 0;
        this.f15857y = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Seguridadjson(String str) {
        this.f15833a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Sinsustituto(boolean z10) {
        this.f15833a = (byte) 0;
        this.f15847o = z10;
    }

    public void setgxTv_SdtsdtCierrePedido_Strclieid(String str) {
        this.f15833a = (byte) 0;
        this.f15852t = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Strdireccionid(String str) {
        this.f15833a = (byte) 0;
        this.f15855w = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Strhorario(String str) {
        this.f15833a = (byte) 0;
        this.f15843k = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Stringcarritoid(String str) {
        this.f15833a = (byte) 0;
        this.f15853u = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Strpedido(String str) {
        this.f15833a = (byte) 0;
        this.f15851s = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Sucursalid(int i10) {
        this.f15833a = (byte) 0;
        this.f15839g = i10;
    }

    public void setgxTv_SdtsdtCierrePedido_Sucursalidvirtual(int i10) {
        this.f15833a = (byte) 0;
        this.f15840h = i10;
    }

    public void setgxTv_SdtsdtCierrePedido_Tipoentrega(short s10) {
        this.f15833a = (byte) 0;
        this.f15835c = s10;
    }

    public void setgxTv_SdtsdtCierrePedido_Tipotarjeta(byte b10) {
        this.f15833a = (byte) 0;
        this.f15834b = b10;
    }

    public void setgxTv_SdtsdtCierrePedido_Total(BigDecimal bigDecimal) {
        this.f15833a = (byte) 0;
        this.f15841i = bigDecimal;
    }

    public void setgxTv_SdtsdtCierrePedido_Totalpreviocupon(BigDecimal bigDecimal) {
        this.f15833a = (byte) 0;
        this.f15842j = bigDecimal;
    }

    public void setgxTv_SdtsdtCierrePedido_Usuariojson(String str) {
        this.f15833a = (byte) 0;
        this.f15858z = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Valpickup(String str) {
        this.f15833a = (byte) 0;
        this.f15856x = str;
    }

    public void setgxTv_SdtsdtCierrePedido_Ventaespecial(short s10) {
        this.f15833a = (byte) 0;
        this.f15836d = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtCierrePedido";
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
        kVar.s("strHorario", this.f15843k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("strPedido", this.f15851s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("strClieId", this.f15852t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f15839g, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalIdVirtual", d0.trim(d0.str(this.f15840h, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoEntrega", d0.trim(d0.str(this.f15835c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoTarjeta", d0.trim(d0.str(this.f15834b, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StringCarritoId", this.f15853u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ObservacionesPedido", this.f15854v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StrDireccionId", this.f15855w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", d0.trim(d0.strNoRound(this.f15841i, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isLlamada", d0.booltostr(this.f15845m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnviarSimilar", d0.booltostr(this.f15846n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SinSustituto", d0.booltostr(this.f15847o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ventaEspecial", d0.trim(d0.str(this.f15836d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("valPickup", this.f15856x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnvioExpres", d0.booltostr(this.f15848p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PromocionesJson", this.f15857y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("UsuarioJson", this.f15858z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SeguridadJson", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalPrevioCupon", d0.trim(d0.strNoRound(this.f15842j, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtCierrePedido(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtCierrePedido");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtCierrePedido(u0 u0Var) {
        super(u0Var, "SdtsdtCierrePedido");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("strHorario", this.f15843k, false, false);
        AddObjectProperty("strPedido", this.f15851s, false, false);
        AddObjectProperty("strClieId", this.f15852t, false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f15839g), false, false);
        AddObjectProperty("SucursalIdVirtual", Integer.valueOf(this.f15840h), false, false);
        AddObjectProperty("tipoEntrega", Short.valueOf(this.f15835c), false, false);
        AddObjectProperty("TipoTarjeta", Byte.valueOf(this.f15834b), false, false);
        AddObjectProperty("StringCarritoId", this.f15853u, false, false);
        AddObjectProperty("ObservacionesPedido", this.f15854v, false, false);
        AddObjectProperty("StrDireccionId", this.f15855w, false, false);
        AddObjectProperty("Total", d0.ltrim(d0.strNoRound(this.f15841i, 18, 2)), false, false);
        AddObjectProperty("isLlamada", Boolean.valueOf(this.f15845m), false, false);
        AddObjectProperty("EnviarSimilar", Boolean.valueOf(this.f15846n), false, false);
        AddObjectProperty("SinSustituto", Boolean.valueOf(this.f15847o), false, false);
        AddObjectProperty("ventaEspecial", Short.valueOf(this.f15836d), false, false);
        AddObjectProperty("valPickup", this.f15856x, false, false);
        AddObjectProperty("EnvioExpres", Boolean.valueOf(this.f15848p), false, false);
        AddObjectProperty("PromocionesJson", this.f15857y, false, false);
        AddObjectProperty("UsuarioJson", this.f15858z, false, false);
        AddObjectProperty("SeguridadJson", this.A, false, false);
        AddObjectProperty("totalPrevioCupon", d0.ltrim(d0.strNoRound(this.f15842j, 18, 2)), false, false);
    }
}
