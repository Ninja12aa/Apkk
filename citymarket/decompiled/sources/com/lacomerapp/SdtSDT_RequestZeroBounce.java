package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_RequestZeroBounce extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f14487h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14488a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14489b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14490c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14491d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14492e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14493f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14494g;

    public SdtSDT_RequestZeroBounce() {
        this(new u0(SdtSDT_RequestZeroBounce.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14487h.get(str);
    }

    public String getgxTv_SdtSDT_RequestZeroBounce_Correoelectronico() {
        return this.f14494g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14494g = "";
        this.f14488a = (byte) 1;
        this.f14491d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14493f = false;
        this.f14491d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14490c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14491d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14489b = (short) 0;
                this.f14492e = false;
                if (d0.strcmp2(jVar.h0(), "correoElectronico")) {
                    this.f14494g = jVar.m0();
                    this.f14492e = true;
                    if (t02 > 0) {
                        this.f14489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14492e) {
                    this.f14489b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14490c = (short) (this.f14490c + 1);
                if (this.f14489b == 0 || this.f14493f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14491d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14490c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_RequestZeroBounce_Correoelectronico(String str) {
        this.f14488a = (byte) 0;
        this.f14494g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_RequestZeroBounce";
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
        kVar.s("correoElectronico", this.f14494g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_RequestZeroBounce(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_RequestZeroBounce");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_RequestZeroBounce(u0 u0Var) {
        super(u0Var, "SdtSDT_RequestZeroBounce");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("correoElectronico", this.f14494g, false, false);
    }
}
