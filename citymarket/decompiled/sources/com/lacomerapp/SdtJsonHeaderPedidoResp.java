package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtJsonHeaderPedidoResp extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f9664i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9665a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9666b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9667c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f9668d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9669e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9670f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9671g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9672h;

    public SdtJsonHeaderPedidoResp() {
        this(new u0(SdtJsonHeaderPedidoResp.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9664i.get(str);
    }

    public String getgxTv_SdtJsonHeaderPedidoResp_Mensaje() {
        return this.f9672h;
    }

    public BigDecimal getgxTv_SdtJsonHeaderPedidoResp_Status() {
        return this.f9668d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9672h = "";
        this.f9665a = (byte) 1;
        this.f9668d = h2.k.f28513a;
        this.f9669e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9671g = false;
        this.f9669e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9667c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9669e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9666b = (short) 0;
                this.f9670f = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f9672h = jVar.m0();
                    this.f9670f = true;
                    if (t02 > 0) {
                        this.f9666b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f9668d = h2.k.f(jVar.m0());
                    this.f9670f = true;
                    if (t02 > 0) {
                        this.f9666b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9670f) {
                    this.f9666b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9667c = (short) (this.f9667c + 1);
                if (this.f9666b == 0 || this.f9671g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9669e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9667c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtJsonHeaderPedidoResp_Mensaje(String str) {
        this.f9665a = (byte) 0;
        this.f9672h = str;
    }

    public void setgxTv_SdtJsonHeaderPedidoResp_Status(BigDecimal bigDecimal) {
        this.f9665a = (byte) 0;
        this.f9668d = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "JsonHeaderPedidoResp";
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
        kVar.s("mensaje", this.f9672h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.strNoRound(this.f9668d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtJsonHeaderPedidoResp(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtJsonHeaderPedidoResp");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtJsonHeaderPedidoResp(u0 u0Var) {
        super(u0Var, "SdtJsonHeaderPedidoResp");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f9672h, false, false);
        AddObjectProperty("status", this.f9668d, false, false);
    }
}
