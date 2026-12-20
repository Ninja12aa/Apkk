package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtJsonHeaderPedidoBody extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f9655i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9656a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9657b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9658c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f9659d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f9660e;

    /* renamed from: f, reason: collision with root package name */
    protected String f9661f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9662g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9663h;

    public SdtJsonHeaderPedidoBody() {
        this(new u0(SdtJsonHeaderPedidoBody.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9655i.get(str);
    }

    public BigDecimal getgxTv_SdtJsonHeaderPedidoBody_Pedidoid() {
        return this.f9659d;
    }

    public BigDecimal getgxTv_SdtJsonHeaderPedidoBody_Plataformid() {
        return this.f9660e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f9659d = bigDecimal;
        this.f9656a = (byte) 1;
        this.f9660e = bigDecimal;
        this.f9661f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9663h = false;
        this.f9661f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9658c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9661f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9657b = (short) 0;
                this.f9662g = false;
                if (d0.strcmp2(jVar.h0(), "pedidoId")) {
                    this.f9659d = h2.k.f(jVar.m0());
                    this.f9662g = true;
                    if (t02 > 0) {
                        this.f9657b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "plataformId")) {
                    this.f9660e = h2.k.f(jVar.m0());
                    this.f9662g = true;
                    if (t02 > 0) {
                        this.f9657b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9662g) {
                    this.f9657b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9658c = (short) (this.f9658c + 1);
                if (this.f9657b == 0 || this.f9663h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9661f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9658c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtJsonHeaderPedidoBody_Pedidoid(BigDecimal bigDecimal) {
        this.f9656a = (byte) 0;
        this.f9659d = bigDecimal;
    }

    public void setgxTv_SdtJsonHeaderPedidoBody_Plataformid(BigDecimal bigDecimal) {
        this.f9656a = (byte) 0;
        this.f9660e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "JsonHeaderPedidoBody";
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
        kVar.s("pedidoId", d0.trim(d0.strNoRound(this.f9659d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("plataformId", d0.trim(d0.strNoRound(this.f9660e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtJsonHeaderPedidoBody(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtJsonHeaderPedidoBody");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtJsonHeaderPedidoBody(u0 u0Var) {
        super(u0Var, "SdtJsonHeaderPedidoBody");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pedidoId", this.f9659d, false, false);
        AddObjectProperty("plataformId", this.f9660e, false, false);
    }
}
