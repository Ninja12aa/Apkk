package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPagoParametros extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f9874u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9875a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9876b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9877c;

    /* renamed from: d, reason: collision with root package name */
    protected int f9878d;

    /* renamed from: e, reason: collision with root package name */
    protected long f9879e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f9880f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f9881g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9882h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9883i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9884j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9885k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f9886l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f9887m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f9888n;

    /* renamed from: o, reason: collision with root package name */
    protected String f9889o;

    /* renamed from: p, reason: collision with root package name */
    protected String f9890p;

    /* renamed from: q, reason: collision with root package name */
    protected String f9891q;

    /* renamed from: r, reason: collision with root package name */
    protected String f9892r;

    /* renamed from: s, reason: collision with root package name */
    protected String f9893s;

    /* renamed from: t, reason: collision with root package name */
    protected String f9894t;

    public SdtPagoParametros() {
        this(new u0(SdtPagoParametros.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9874u.get(str);
    }

    public String getgxTv_SdtPagoParametros_Autbinw() {
        return this.f9889o;
    }

    public String getgxTv_SdtPagoParametros_Cierrepedido() {
        return this.f9894t;
    }

    public long getgxTv_SdtPagoParametros_Clienteid() {
        return this.f9879e;
    }

    public String getgxTv_SdtPagoParametros_Codigopostal() {
        return this.f9882h;
    }

    public BigDecimal getgxTv_SdtPagoParametros_Costoenvio() {
        return this.f9880f;
    }

    public BigDecimal getgxTv_SdtPagoParametros_Diferencia() {
        return this.f9881g;
    }

    public String getgxTv_SdtPagoParametros_Dispositivo() {
        return this.f9892r;
    }

    public boolean getgxTv_SdtPagoParametros_Isorderonline() {
        return this.f9885k;
    }

    public boolean getgxTv_SdtPagoParametros_Pagocombinado() {
        return this.f9886l;
    }

    public boolean getgxTv_SdtPagoParametros_Pedidoeditado() {
        return this.f9884j;
    }

    public String getgxTv_SdtPagoParametros_Request() {
        return this.f9891q;
    }

    public String getgxTv_SdtPagoParametros_Serviciojson() {
        return this.f9893s;
    }

    public int getgxTv_SdtPagoParametros_Sucursalid() {
        return this.f9878d;
    }

    public String getgxTv_SdtPagoParametros_Tokenrestric() {
        return this.f9890p;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9888n = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9889o = "";
        this.f9875a = (byte) 1;
        this.f9890p = "";
        this.f9891q = "";
        this.f9892r = "";
        this.f9893s = "";
        this.f9894t = "";
        this.f9882h = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f9880f = bigDecimal;
        this.f9881g = bigDecimal;
        this.f9883i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9888n = false;
        this.f9883i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9877c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9883i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9876b = (short) 0;
                this.f9887m = false;
                if (d0.strcmp2(jVar.h0(), "AutBinW")) {
                    this.f9889o = jVar.m0();
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TokenRestric")) {
                    this.f9890p = jVar.m0();
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f9879e = getnumericvalue(jVar.m0());
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f9878d = (int) getnumericvalue(jVar.m0());
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Request")) {
                    this.f9891q = jVar.m0();
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Dispositivo")) {
                    this.f9892r = jVar.m0();
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioJson")) {
                    this.f9893s = jVar.m0();
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoEditado")) {
                    this.f9884j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CierrePedido")) {
                    this.f9894t = jVar.m0();
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderONLINE")) {
                    this.f9885k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CodigoPostal")) {
                    this.f9882h = jVar.m0();
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CostoEnvio")) {
                    this.f9880f = h2.k.f(jVar.m0());
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PagoCombinado")) {
                    this.f9886l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Diferencia")) {
                    this.f9881g = h2.k.f(jVar.m0());
                    this.f9887m = true;
                    if (t02 > 0) {
                        this.f9876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9887m) {
                    this.f9876b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9877c = (short) (this.f9877c + 1);
                if (this.f9876b == 0 || this.f9888n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9883i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9877c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPagoParametros_Autbinw(String str) {
        this.f9875a = (byte) 0;
        this.f9889o = str;
    }

    public void setgxTv_SdtPagoParametros_Cierrepedido(String str) {
        this.f9875a = (byte) 0;
        this.f9894t = str;
    }

    public void setgxTv_SdtPagoParametros_Clienteid(long j10) {
        this.f9875a = (byte) 0;
        this.f9879e = j10;
    }

    public void setgxTv_SdtPagoParametros_Codigopostal(String str) {
        this.f9875a = (byte) 0;
        this.f9882h = str;
    }

    public void setgxTv_SdtPagoParametros_Costoenvio(BigDecimal bigDecimal) {
        this.f9875a = (byte) 0;
        this.f9880f = bigDecimal;
    }

    public void setgxTv_SdtPagoParametros_Diferencia(BigDecimal bigDecimal) {
        this.f9875a = (byte) 0;
        this.f9881g = bigDecimal;
    }

    public void setgxTv_SdtPagoParametros_Dispositivo(String str) {
        this.f9875a = (byte) 0;
        this.f9892r = str;
    }

    public void setgxTv_SdtPagoParametros_Isorderonline(boolean z10) {
        this.f9875a = (byte) 0;
        this.f9885k = z10;
    }

    public void setgxTv_SdtPagoParametros_Pagocombinado(boolean z10) {
        this.f9875a = (byte) 0;
        this.f9886l = z10;
    }

    public void setgxTv_SdtPagoParametros_Pedidoeditado(boolean z10) {
        this.f9875a = (byte) 0;
        this.f9884j = z10;
    }

    public void setgxTv_SdtPagoParametros_Request(String str) {
        this.f9875a = (byte) 0;
        this.f9891q = str;
    }

    public void setgxTv_SdtPagoParametros_Serviciojson(String str) {
        this.f9875a = (byte) 0;
        this.f9893s = str;
    }

    public void setgxTv_SdtPagoParametros_Sucursalid(int i10) {
        this.f9875a = (byte) 0;
        this.f9878d = i10;
    }

    public void setgxTv_SdtPagoParametros_Tokenrestric(String str) {
        this.f9875a = (byte) 0;
        this.f9890p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PagoParametros";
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
        kVar.s("AutBinW", this.f9889o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TokenRestric", this.f9890p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteId", d0.trim(d0.str(this.f9879e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f9878d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Request", this.f9891q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Dispositivo", this.f9892r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioJson", this.f9893s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoEditado", d0.booltostr(this.f9884j));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CierrePedido", this.f9894t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderONLINE", d0.booltostr(this.f9885k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CodigoPostal", this.f9882h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CostoEnvio", d0.trim(d0.strNoRound(this.f9880f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PagoCombinado", d0.booltostr(this.f9886l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Diferencia", d0.trim(d0.strNoRound(this.f9881g, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtPagoParametros(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPagoParametros");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPagoParametros(u0 u0Var) {
        super(u0Var, "SdtPagoParametros");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("AutBinW", this.f9889o, false, false);
        AddObjectProperty("TokenRestric", this.f9890p, false, false);
        AddObjectProperty("ClienteId", Long.valueOf(this.f9879e), false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f9878d), false, false);
        AddObjectProperty("Request", this.f9891q, false, false);
        AddObjectProperty("Dispositivo", this.f9892r, false, false);
        AddObjectProperty("ServicioJson", this.f9893s, false, false);
        AddObjectProperty("PedidoEditado", Boolean.valueOf(this.f9884j), false, false);
        AddObjectProperty("CierrePedido", this.f9894t, false, false);
        AddObjectProperty("IsOrderONLINE", Boolean.valueOf(this.f9885k), false, false);
        AddObjectProperty("CodigoPostal", this.f9882h, false, false);
        AddObjectProperty("CostoEnvio", d0.ltrim(d0.strNoRound(this.f9880f, 18, 2)), false, false);
        AddObjectProperty("PagoCombinado", Boolean.valueOf(this.f9886l), false, false);
        AddObjectProperty("Diferencia", d0.ltrim(d0.strNoRound(this.f9881g, 18, 2)), false, false);
    }
}
