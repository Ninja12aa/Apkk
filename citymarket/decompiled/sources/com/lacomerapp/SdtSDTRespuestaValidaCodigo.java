package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaValidaCodigo extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f13792l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13793a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13794b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13795c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13796d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13797e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13798f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13799g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13800h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13801i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13802j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtSDTRespuestaValidaCodigo_cupon f13803k;

    public SdtSDTRespuestaValidaCodigo() {
        this(new u0(SdtSDTRespuestaValidaCodigo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13792l.get(str);
    }

    public BigDecimal getgxTv_SdtSDTRespuestaValidaCodigo_Countpedidosmismocliente() {
        return this.f13797e;
    }

    public BigDecimal getgxTv_SdtSDTRespuestaValidaCodigo_Countpedidosotrosclientes() {
        return this.f13798f;
    }

    public SdtSDTRespuestaValidaCodigo_cupon getgxTv_SdtSDTRespuestaValidaCodigo_Cupon() {
        if (this.f13803k == null) {
            this.f13803k = new SdtSDTRespuestaValidaCodigo_cupon(this.remoteHandle, this.context);
        }
        this.f13794b = (byte) 0;
        this.f13793a = (byte) 0;
        return this.f13803k;
    }

    public boolean getgxTv_SdtSDTRespuestaValidaCodigo_Cupon_IsNull() {
        return this.f13803k == null;
    }

    public byte getgxTv_SdtSDTRespuestaValidaCodigo_Cupon_N() {
        return this.f13794b;
    }

    public boolean getgxTv_SdtSDTRespuestaValidaCodigo_Valid() {
        return this.f13800h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13797e = bigDecimal;
        this.f13793a = (byte) 1;
        this.f13798f = bigDecimal;
        this.f13794b = (byte) 1;
        this.f13799g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13802j = false;
        this.f13799g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13796d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13799g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13795c = (short) 0;
                this.f13801i = false;
                if (d0.strcmp2(jVar.h0(), "countPedidosMismoCliente")) {
                    this.f13797e = h2.k.f(jVar.m0());
                    this.f13801i = true;
                    if (t02 > 0) {
                        this.f13795c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "countPedidosOtrosClientes")) {
                    this.f13798f = h2.k.f(jVar.m0());
                    this.f13801i = true;
                    if (t02 > 0) {
                        this.f13795c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cupon")) {
                    if (this.f13803k == null) {
                        this.f13803k = new SdtSDTRespuestaValidaCodigo_cupon(this.remoteHandle, this.context);
                    }
                    short readxml = this.f13803k.readxml(jVar, "cupon");
                    this.f13801i = true;
                    if (readxml > 0) {
                        this.f13795c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "valid")) {
                    this.f13800h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13801i = true;
                    if (t02 > 0) {
                        this.f13795c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13801i) {
                    this.f13795c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13796d = (short) (this.f13796d + 1);
                if (this.f13795c == 0 || this.f13802j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13799g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13796d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_Countpedidosmismocliente(BigDecimal bigDecimal) {
        this.f13793a = (byte) 0;
        this.f13797e = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_Countpedidosotrosclientes(BigDecimal bigDecimal) {
        this.f13793a = (byte) 0;
        this.f13798f = bigDecimal;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_Cupon(SdtSDTRespuestaValidaCodigo_cupon sdtSDTRespuestaValidaCodigo_cupon) {
        this.f13794b = (byte) 0;
        this.f13793a = (byte) 0;
        this.f13803k = sdtSDTRespuestaValidaCodigo_cupon;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_Cupon_SetNull() {
        this.f13794b = (byte) 1;
        this.f13803k = null;
    }

    public void setgxTv_SdtSDTRespuestaValidaCodigo_Valid(boolean z10) {
        this.f13793a = (byte) 0;
        this.f13800h = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRespuestaValidaCodigo";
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
        kVar.s("countPedidosMismoCliente", d0.trim(d0.strNoRound(this.f13797e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("countPedidosOtrosClientes", d0.trim(d0.strNoRound(this.f13798f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13803k != null) {
            this.f13803k.writexml(kVar, "cupon", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("valid", d0.booltostr(this.f13800h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRespuestaValidaCodigo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaValidaCodigo");
        this.f13803k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRespuestaValidaCodigo(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaValidaCodigo");
        this.f13803k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("countPedidosMismoCliente", this.f13797e, false, false);
        AddObjectProperty("countPedidosOtrosClientes", this.f13798f, false, false);
        SdtSDTRespuestaValidaCodigo_cupon sdtSDTRespuestaValidaCodigo_cupon = this.f13803k;
        if (sdtSDTRespuestaValidaCodigo_cupon != null) {
            AddObjectProperty("cupon", sdtSDTRespuestaValidaCodigo_cupon, false, false);
        }
        AddObjectProperty("valid", Boolean.valueOf(this.f13800h), false, false);
    }
}
