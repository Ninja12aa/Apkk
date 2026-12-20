package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdPlanesMSI_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15432i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15433a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15434b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15435c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15436d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15437e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15438f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15439g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15440h;

    public SdtsdPlanesMSI_Level_DetailSdt() {
        this(new u0(SdtsdPlanesMSI_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15432i.get(str);
    }

    public String getgxTv_SdtsdPlanesMSI_Level_DetailSdt_Autbinw() {
        return this.f15440h;
    }

    public String getgxTv_SdtsdPlanesMSI_Level_DetailSdt_Gxdynprop() {
        return this.f15436d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15440h = "";
        this.f15433a = (byte) 1;
        this.f15436d = "";
        this.f15437e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15439g = false;
        this.f15437e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15435c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15437e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15434b = (short) 0;
                this.f15438f = false;
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f15440h = jVar.m0();
                    this.f15438f = true;
                    if (t02 > 0) {
                        this.f15434b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15436d = jVar.m0();
                    this.f15438f = true;
                    if (t02 > 0) {
                        this.f15434b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15438f) {
                    this.f15434b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15435c = (short) (this.f15435c + 1);
                if (this.f15434b == 0 || this.f15439g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15437e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15435c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Autbinw", d0.trim(this.f15440h));
        dVar.b("Gxdynprop", d0.trim(this.f15436d));
    }

    public void setgxTv_SdtsdPlanesMSI_Level_DetailSdt_Autbinw(String str) {
        this.f15433a = (byte) 0;
        this.f15440h = str;
    }

    public void setgxTv_SdtsdPlanesMSI_Level_DetailSdt_Gxdynprop(String str) {
        this.f15433a = (byte) 0;
        this.f15436d = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdPlanesMSI_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Autbinw", this.f15440h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f15436d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtsdPlanesMSI_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdPlanesMSI_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdPlanesMSI_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtsdPlanesMSI_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Autbinw", this.f15440h, false, false);
        AddObjectProperty("Gxdynprop", this.f15436d, false, false);
    }
}
