package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtUrlTienda extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f16461h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16462a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16463b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16464c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16465d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16466e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16467f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16468g;

    public SdtsdtUrlTienda() {
        this(new u0(SdtsdtUrlTienda.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16461h.get(str);
    }

    public String getgxTv_SdtsdtUrlTienda_Url() {
        return this.f16468g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16468g = "";
        this.f16462a = (byte) 1;
        this.f16465d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16467f = false;
        this.f16465d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16464c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16465d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16463b = (short) 0;
                this.f16466e = false;
                if (d0.strcmp2(jVar.h0(), "Url")) {
                    this.f16468g = jVar.m0();
                    this.f16466e = true;
                    if (t02 > 0) {
                        this.f16463b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16466e) {
                    this.f16463b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16464c = (short) (this.f16464c + 1);
                if (this.f16463b == 0 || this.f16467f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16465d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16464c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Url", d0.trim(this.f16468g));
    }

    public void setgxTv_SdtsdtUrlTienda_Url(String str) {
        this.f16462a = (byte) 0;
        this.f16468g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtUrlTienda";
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
        kVar.s("Url", this.f16468g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtUrlTienda(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtUrlTienda");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtUrlTienda(u0 u0Var) {
        super(u0Var, "SdtsdtUrlTienda");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Url", this.f16468g, false, false);
    }
}
