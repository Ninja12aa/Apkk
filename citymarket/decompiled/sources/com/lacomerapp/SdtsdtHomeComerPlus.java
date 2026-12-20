package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtHomeComerPlus extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16003i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16004a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16005b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16006c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16007d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16008e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16009f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16010g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16011h;

    public SdtsdtHomeComerPlus() {
        this(new u0(SdtsdtHomeComerPlus.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtHomeComerPlus_Imagen(dVar.k("Imagen"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16003i.get(str);
    }

    @k0
    public String getgxTv_SdtsdtHomeComerPlus_Imagen() {
        return this.f16011h;
    }

    public String getgxTv_SdtsdtHomeComerPlus_Imagen_gxi() {
        return this.f16010g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16011h = "";
        this.f16004a = (byte) 1;
        this.f16010g = "";
        this.f16007d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16009f = false;
        this.f16007d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16006c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16007d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16005b = (short) 0;
                this.f16008e = false;
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f16011h = jVar.m0();
                    this.f16008e = true;
                    if (t02 > 0) {
                        this.f16005b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f16010g = jVar.m0();
                    this.f16008e = true;
                    if (t02 > 0) {
                        this.f16005b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16008e) {
                    this.f16005b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16006c = (short) (this.f16006c + 1);
                if (this.f16005b == 0 || this.f16009f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16007d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16006c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtHomeComerPlus_Imagen(String str) {
        this.f16004a = (byte) 0;
        this.f16011h = str;
    }

    public void setgxTv_SdtsdtHomeComerPlus_Imagen_gxi(String str) {
        this.f16004a = (byte) 0;
        this.f16010g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtHomeComerPlus";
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
        kVar.s("Imagen", this.f16011h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f16010g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtHomeComerPlus(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtHomeComerPlus");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtHomeComerPlus(u0 u0Var) {
        super(u0Var, "SdtsdtHomeComerPlus");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Imagen", this.f16011h, false, false);
        AddObjectProperty("Imagen_GXI", this.f16010g, false, false);
    }
}
