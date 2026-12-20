package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRecuperaClave extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13479i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13480a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13481b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13482c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13483d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13484e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13485f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13486g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13487h;

    public SdtSDTRecuperaClave() {
        this(new u0(SdtSDTRecuperaClave.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13479i.get(str);
    }

    public BigDecimal getgxTv_SdtSDTRecuperaClave_Estatus() {
        return this.f13483d;
    }

    public String getgxTv_SdtSDTRecuperaClave_Mensaje() {
        return this.f13487h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13487h = "";
        this.f13480a = (byte) 1;
        this.f13483d = h2.k.f28513a;
        this.f13484e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13486g = false;
        this.f13484e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13482c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13484e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13481b = (short) 0;
                this.f13485f = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f13487h = jVar.m0();
                    this.f13485f = true;
                    if (t02 > 0) {
                        this.f13481b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f13483d = h2.k.f(jVar.m0());
                    this.f13485f = true;
                    if (t02 > 0) {
                        this.f13481b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13485f) {
                    this.f13481b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13482c = (short) (this.f13482c + 1);
                if (this.f13481b == 0 || this.f13486g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13484e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13482c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRecuperaClave_Estatus(BigDecimal bigDecimal) {
        this.f13480a = (byte) 0;
        this.f13483d = bigDecimal;
    }

    public void setgxTv_SdtSDTRecuperaClave_Mensaje(String str) {
        this.f13480a = (byte) 0;
        this.f13487h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRecuperaClave";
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
        kVar.s("mensaje", this.f13487h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.strNoRound(this.f13483d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRecuperaClave(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRecuperaClave");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRecuperaClave(u0 u0Var) {
        super(u0Var, "SdtSDTRecuperaClave");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f13487h, false, false);
        AddObjectProperty("estatus", this.f13483d, false, false);
    }
}
