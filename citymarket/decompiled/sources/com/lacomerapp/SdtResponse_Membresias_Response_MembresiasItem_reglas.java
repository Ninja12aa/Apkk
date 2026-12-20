package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponse_Membresias_Response_MembresiasItem_reglas extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f10537l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10538a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10539b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10540c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10541d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10542e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f10543f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10544g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10545h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f10546i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f10547j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual f10548k;

    public SdtResponse_Membresias_Response_MembresiasItem_reglas() {
        this(new u0(SdtResponse_Membresias_Response_MembresiasItem_reglas.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10537l.get(str);
    }

    public SdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual getgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Acumuladomensual() {
        if (this.f10548k == null) {
            this.f10548k = new SdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual(this.remoteHandle, this.context);
        }
        this.f10539b = (byte) 0;
        this.f10538a = (byte) 0;
        return this.f10548k;
    }

    public boolean getgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Acumuladomensual_IsNull() {
        return this.f10548k == null;
    }

    public byte getgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Acumuladomensual_N() {
        return this.f10539b;
    }

    public short getgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Maxpedidosmes() {
        return this.f10540c;
    }

    public BigDecimal getgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Montominimopedido() {
        return this.f10543f;
    }

    public boolean getgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Requieremonedero() {
        return this.f10545h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10547j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10538a = (byte) 1;
        this.f10539b = (byte) 1;
        this.f10543f = h2.k.f28513a;
        this.f10544g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10547j = false;
        this.f10544g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10542e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10544g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10541d = (short) 0;
                this.f10546i = false;
                if (d0.strcmp2(jVar.h0(), "requiereMonedero")) {
                    this.f10545h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f10546i = true;
                    if (t02 > 0) {
                        this.f10541d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acumuladoMensual")) {
                    if (this.f10548k == null) {
                        this.f10548k = new SdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10548k.readxml(jVar, "acumuladoMensual");
                    this.f10546i = true;
                    if (readxml > 0) {
                        this.f10541d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "maxPedidosMes")) {
                    this.f10540c = (short) getnumericvalue(jVar.m0());
                    this.f10546i = true;
                    if (t02 > 0) {
                        this.f10541d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "montoMinimoPedido")) {
                    this.f10543f = h2.k.f(jVar.m0());
                    this.f10546i = true;
                    if (t02 > 0) {
                        this.f10541d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10546i) {
                    this.f10541d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10542e = (short) (this.f10542e + 1);
                if (this.f10541d == 0 || this.f10547j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10544g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10542e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Acumuladomensual(SdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual sdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual) {
        this.f10539b = (byte) 0;
        this.f10538a = (byte) 0;
        this.f10548k = sdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Acumuladomensual_SetNull() {
        this.f10539b = (byte) 1;
        this.f10548k = null;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Maxpedidosmes(short s10) {
        this.f10538a = (byte) 0;
        this.f10540c = s10;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Montominimopedido(BigDecimal bigDecimal) {
        this.f10538a = (byte) 0;
        this.f10543f = bigDecimal;
    }

    public void setgxTv_SdtResponse_Membresias_Response_MembresiasItem_reglas_Requieremonedero(boolean z10) {
        this.f10538a = (byte) 0;
        this.f10545h = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponse_Membresias_Response_MembresiasItem_reglas(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponse_Membresias_Response_MembresiasItem_reglas");
        this.f10548k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Response_Membresias.Response_MembresiasItem.reglas";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("requiereMonedero", d0.booltostr(this.f10545h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10548k != null) {
            this.f10548k.writexml(kVar, "acumuladoMensual", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("maxPedidosMes", d0.trim(d0.str(this.f10540c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("montoMinimoPedido", d0.trim(d0.strNoRound(this.f10543f, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponse_Membresias_Response_MembresiasItem_reglas(u0 u0Var) {
        super(u0Var, "SdtResponse_Membresias_Response_MembresiasItem_reglas");
        this.f10548k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("requiereMonedero", Boolean.valueOf(this.f10545h), false, false);
        SdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual sdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual = this.f10548k;
        if (sdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual != null) {
            AddObjectProperty("acumuladoMensual", sdtResponse_Membresias_Response_MembresiasItem_reglas_acumuladoMensual, false, false);
        }
        AddObjectProperty("maxPedidosMes", Short.valueOf(this.f10540c), false, false);
        AddObjectProperty("montoMinimoPedido", this.f10543f, false, false);
    }
}
