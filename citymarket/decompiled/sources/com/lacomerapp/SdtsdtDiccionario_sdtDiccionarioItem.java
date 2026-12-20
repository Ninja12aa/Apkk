package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtDiccionario_sdtDiccionarioItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15948i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15949a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15950b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15951c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15952d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f15953e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15954f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15955g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15956h;

    public SdtsdtDiccionario_sdtDiccionarioItem() {
        this(new u0(SdtsdtDiccionario_sdtDiccionarioItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15948i.get(str);
    }

    public String getgxTv_SdtsdtDiccionario_sdtDiccionarioItem_K() {
        return this.f15956h;
    }

    public String getgxTv_SdtsdtDiccionario_sdtDiccionarioItem_V() {
        return this.f15955g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15956h = "";
        this.f15949a = (byte) 1;
        this.f15955g = "";
        this.f15952d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15954f = false;
        this.f15952d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15951c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15952d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15950b = (short) 0;
                this.f15953e = false;
                if (d0.strcmp2(jVar.h0(), "k")) {
                    this.f15956h = jVar.m0();
                    this.f15953e = true;
                    if (t02 > 0) {
                        this.f15950b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "v")) {
                    this.f15955g = jVar.m0();
                    this.f15953e = true;
                    if (t02 > 0) {
                        this.f15950b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15953e) {
                    this.f15950b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15951c = (short) (this.f15951c + 1);
                if (this.f15950b == 0 || this.f15954f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15952d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15951c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtDiccionario_sdtDiccionarioItem_K(String str) {
        this.f15949a = (byte) 0;
        this.f15956h = str;
    }

    public void setgxTv_SdtsdtDiccionario_sdtDiccionarioItem_V(String str) {
        this.f15949a = (byte) 0;
        this.f15955g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtDiccionario.sdtDiccionarioItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("k", this.f15956h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("v", this.f15955g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtDiccionario_sdtDiccionarioItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtDiccionario_sdtDiccionarioItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtDiccionario_sdtDiccionarioItem(u0 u0Var) {
        super(u0Var, "SdtsdtDiccionario_sdtDiccionarioItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("k", this.f15956h, false, false);
        AddObjectProperty("v", this.f15955g, false, false);
    }
}
