package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTCarritoTotal extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12374m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12375a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12376b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12377c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12378d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12379e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12380f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f12381g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12382h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12383i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f12384j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f12385k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12386l;

    public SdtSDTCarritoTotal() {
        this(new u0(SdtSDTCarritoTotal.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12374m.get(str);
    }

    public short getgxTv_SdtSDTCarritoTotal_Estatus() {
        return this.f12376b;
    }

    public boolean getgxTv_SdtSDTCarritoTotal_Isshow() {
        return this.f12383i;
    }

    public String getgxTv_SdtSDTCarritoTotal_Mensaje() {
        return this.f12386l;
    }

    public long getgxTv_SdtSDTCarritoTotal_Pedidoid() {
        return this.f12380f;
    }

    public short getgxTv_SdtSDTCarritoTotal_Totalarticulos() {
        return this.f12377c;
    }

    public BigDecimal getgxTv_SdtSDTCarritoTotal_Totalcarrito() {
        return this.f12381g;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12385k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12381g = h2.k.f28513a;
        this.f12375a = (byte) 1;
        this.f12386l = "";
        this.f12382h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12385k = false;
        this.f12382h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12379e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12382h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12378d = (short) 0;
                this.f12384j = false;
                if (d0.strcmp2(jVar.h0(), "totalCarrito")) {
                    this.f12381g = h2.k.f(jVar.m0());
                    this.f12384j = true;
                    if (t02 > 0) {
                        this.f12378d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsShow")) {
                    this.f12383i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12384j = true;
                    if (t02 > 0) {
                        this.f12378d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f12376b = (short) getnumericvalue(jVar.m0());
                    this.f12384j = true;
                    if (t02 > 0) {
                        this.f12378d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalArticulos")) {
                    this.f12377c = (short) getnumericvalue(jVar.m0());
                    this.f12384j = true;
                    if (t02 > 0) {
                        this.f12378d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f12386l = jVar.m0();
                    this.f12384j = true;
                    if (t02 > 0) {
                        this.f12378d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f12380f = getnumericvalue(jVar.m0());
                    this.f12384j = true;
                    if (t02 > 0) {
                        this.f12378d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12384j) {
                    this.f12378d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12379e = (short) (this.f12379e + 1);
                if (this.f12378d == 0 || this.f12385k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12382h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12379e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTCarritoTotal_Estatus(short s10) {
        this.f12375a = (byte) 0;
        this.f12376b = s10;
    }

    public void setgxTv_SdtSDTCarritoTotal_Isshow(boolean z10) {
        this.f12375a = (byte) 0;
        this.f12383i = z10;
    }

    public void setgxTv_SdtSDTCarritoTotal_Mensaje(String str) {
        this.f12375a = (byte) 0;
        this.f12386l = str;
    }

    public void setgxTv_SdtSDTCarritoTotal_Pedidoid(long j10) {
        this.f12375a = (byte) 0;
        this.f12380f = j10;
    }

    public void setgxTv_SdtSDTCarritoTotal_Totalarticulos(short s10) {
        this.f12375a = (byte) 0;
        this.f12377c = s10;
    }

    public void setgxTv_SdtSDTCarritoTotal_Totalcarrito(BigDecimal bigDecimal) {
        this.f12375a = (byte) 0;
        this.f12381g = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTCarritoTotal";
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
        kVar.s("totalCarrito", d0.trim(d0.strNoRound(this.f12381g, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsShow", d0.booltostr(this.f12383i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f12376b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalArticulos", d0.trim(d0.str(this.f12377c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f12386l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f12380f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTCarritoTotal(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTCarritoTotal");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTCarritoTotal(u0 u0Var) {
        super(u0Var, "SdtSDTCarritoTotal");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("totalCarrito", d0.ltrim(d0.strNoRound(this.f12381g, 18, 2)), false, false);
        AddObjectProperty("IsShow", Boolean.valueOf(this.f12383i), false, false);
        AddObjectProperty("estatus", Short.valueOf(this.f12376b), false, false);
        AddObjectProperty("totalArticulos", Short.valueOf(this.f12377c), false, false);
        AddObjectProperty("mensaje", this.f12386l, false, false);
        AddObjectProperty("PedidoId", Long.valueOf(this.f12380f), false, false);
    }
}
