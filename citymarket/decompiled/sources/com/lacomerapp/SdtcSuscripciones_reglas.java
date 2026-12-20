package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcSuscripciones_reglas extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f15330l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15331a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15332b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15333c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15334d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15335e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15336f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15337g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15338h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15339i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15340j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtcSuscripciones_reglas_acumuladoMensual f15341k;

    public SdtcSuscripciones_reglas() {
        this(new u0(SdtcSuscripciones_reglas.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15330l.get(str);
    }

    public SdtcSuscripciones_reglas_acumuladoMensual getgxTv_SdtcSuscripciones_reglas_Acumuladomensual() {
        if (this.f15341k == null) {
            this.f15341k = new SdtcSuscripciones_reglas_acumuladoMensual(this.remoteHandle, this.context);
        }
        this.f15332b = (byte) 0;
        this.f15331a = (byte) 0;
        return this.f15341k;
    }

    public boolean getgxTv_SdtcSuscripciones_reglas_Acumuladomensual_IsNull() {
        return this.f15341k == null;
    }

    public byte getgxTv_SdtcSuscripciones_reglas_Acumuladomensual_N() {
        return this.f15332b;
    }

    public short getgxTv_SdtcSuscripciones_reglas_Maxpedidosmes() {
        return this.f15333c;
    }

    public BigDecimal getgxTv_SdtcSuscripciones_reglas_Montominimopedido() {
        return this.f15336f;
    }

    public boolean getgxTv_SdtcSuscripciones_reglas_Requieremonedero() {
        return this.f15338h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15340j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15331a = (byte) 1;
        this.f15332b = (byte) 1;
        this.f15336f = h2.k.f28513a;
        this.f15337g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15340j = false;
        this.f15337g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15335e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15337g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15334d = (short) 0;
                this.f15339i = false;
                if (d0.strcmp2(jVar.h0(), "requiereMonedero")) {
                    this.f15338h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15339i = true;
                    if (t02 > 0) {
                        this.f15334d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acumuladoMensual")) {
                    if (this.f15341k == null) {
                        this.f15341k = new SdtcSuscripciones_reglas_acumuladoMensual(this.remoteHandle, this.context);
                    }
                    short readxml = this.f15341k.readxml(jVar, "acumuladoMensual");
                    this.f15339i = true;
                    if (readxml > 0) {
                        this.f15334d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "maxPedidosMes")) {
                    this.f15333c = (short) getnumericvalue(jVar.m0());
                    this.f15339i = true;
                    if (t02 > 0) {
                        this.f15334d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "montoMinimoPedido")) {
                    this.f15336f = h2.k.f(jVar.m0());
                    this.f15339i = true;
                    if (t02 > 0) {
                        this.f15334d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15339i) {
                    this.f15334d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15335e = (short) (this.f15335e + 1);
                if (this.f15334d == 0 || this.f15340j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15337g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15335e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("requiereMonedero", d0.trim(d0.booltostr(this.f15338h)));
        b2.d j10 = b2.a.f5233a.j("", "cSuscripciones.reglas.acumuladoMensual", dVar);
        SdtcSuscripciones_reglas_acumuladoMensual sdtcSuscripciones_reglas_acumuladoMensual = this.f15341k;
        if (sdtcSuscripciones_reglas_acumuladoMensual != null) {
            sdtcSuscripciones_reglas_acumuladoMensual.sdttoentity(j10);
        }
        dVar.b("acumuladoMensual", j10);
        dVar.b("maxPedidosMes", d0.trim(d0.str(this.f15333c, 4, 0)));
        dVar.b("montoMinimoPedido", d0.trim(d0.str(this.f15336f, 10, 2)));
    }

    public void setgxTv_SdtcSuscripciones_reglas_Acumuladomensual(SdtcSuscripciones_reglas_acumuladoMensual sdtcSuscripciones_reglas_acumuladoMensual) {
        this.f15332b = (byte) 0;
        this.f15331a = (byte) 0;
        this.f15341k = sdtcSuscripciones_reglas_acumuladoMensual;
    }

    public void setgxTv_SdtcSuscripciones_reglas_Acumuladomensual_SetNull() {
        this.f15332b = (byte) 1;
        this.f15341k = null;
    }

    public void setgxTv_SdtcSuscripciones_reglas_Maxpedidosmes(short s10) {
        this.f15331a = (byte) 0;
        this.f15333c = s10;
    }

    public void setgxTv_SdtcSuscripciones_reglas_Montominimopedido(BigDecimal bigDecimal) {
        this.f15331a = (byte) 0;
        this.f15336f = bigDecimal;
    }

    public void setgxTv_SdtcSuscripciones_reglas_Requieremonedero(boolean z10) {
        this.f15331a = (byte) 0;
        this.f15338h = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtcSuscripciones_reglas(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcSuscripciones_reglas");
        this.f15341k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cSuscripciones.reglas";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("requiereMonedero", d0.booltostr(this.f15338h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f15341k != null) {
            this.f15341k.writexml(kVar, "acumuladoMensual", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("maxPedidosMes", d0.trim(d0.str(this.f15333c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("montoMinimoPedido", d0.trim(d0.strNoRound(this.f15336f, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtcSuscripciones_reglas(u0 u0Var) {
        super(u0Var, "SdtcSuscripciones_reglas");
        this.f15341k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("requiereMonedero", Boolean.valueOf(this.f15338h), false, false);
        SdtcSuscripciones_reglas_acumuladoMensual sdtcSuscripciones_reglas_acumuladoMensual = this.f15341k;
        if (sdtcSuscripciones_reglas_acumuladoMensual != null) {
            AddObjectProperty("acumuladoMensual", sdtcSuscripciones_reglas_acumuladoMensual, false, false);
        }
        AddObjectProperty("maxPedidosMes", Short.valueOf(this.f15333c), false, false);
        AddObjectProperty("montoMinimoPedido", this.f15336f, false, false);
    }
}
