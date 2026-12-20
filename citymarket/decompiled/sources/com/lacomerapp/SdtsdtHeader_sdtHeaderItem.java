package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtHeader_sdtHeaderItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15968i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15969a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15970b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15971c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15972d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f15973e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15974f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15975g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15976h;

    public SdtsdtHeader_sdtHeaderItem() {
        this(new u0(SdtsdtHeader_sdtHeaderItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtHeader_sdtHeaderItem_Key(dVar.k("key"));
        setgxTv_SdtsdtHeader_sdtHeaderItem_Value(dVar.k("value"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15968i.get(str);
    }

    public String getgxTv_SdtsdtHeader_sdtHeaderItem_Key() {
        return this.f15975g;
    }

    public String getgxTv_SdtsdtHeader_sdtHeaderItem_Value() {
        return this.f15976h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15975g = "";
        this.f15969a = (byte) 1;
        this.f15976h = "";
        this.f15972d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15974f = false;
        this.f15972d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15971c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15972d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15970b = (short) 0;
                this.f15973e = false;
                if (d0.strcmp2(jVar.h0(), "key")) {
                    this.f15975g = jVar.m0();
                    this.f15973e = true;
                    if (t02 > 0) {
                        this.f15970b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "value")) {
                    this.f15976h = jVar.m0();
                    this.f15973e = true;
                    if (t02 > 0) {
                        this.f15970b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15973e) {
                    this.f15970b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15971c = (short) (this.f15971c + 1);
                if (this.f15970b == 0 || this.f15974f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15972d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15971c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("key", d0.trim(this.f15975g));
        dVar.b("value", d0.trim(this.f15976h));
    }

    public void setgxTv_SdtsdtHeader_sdtHeaderItem_Key(String str) {
        this.f15969a = (byte) 0;
        this.f15975g = str;
    }

    public void setgxTv_SdtsdtHeader_sdtHeaderItem_Value(String str) {
        this.f15969a = (byte) 0;
        this.f15976h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtHeader.sdtHeaderItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("key", this.f15975g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("value", this.f15976h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtHeader_sdtHeaderItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtHeader_sdtHeaderItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtHeader_sdtHeaderItem(u0 u0Var) {
        super(u0Var, "SdtsdtHeader_sdtHeaderItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("key", this.f15975g, false, false);
        AddObjectProperty("value", this.f15976h, false, false);
    }
}
