package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIPlaceDetails_result_address_componentsItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8905k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8906a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8907b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8908c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8909d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8910e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8911f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8912g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8913h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8914i;

    /* renamed from: j, reason: collision with root package name */
    protected b0 f8915j;

    public SdtAPIPlaceDetails_result_address_componentsItem() {
        this(new u0(SdtAPIPlaceDetails_result_address_componentsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8905k.get(str);
    }

    public String getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name() {
        return this.f8913h;
    }

    public String getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Short_name() {
        return this.f8914i;
    }

    public b0 getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Types() {
        if (this.f8915j == null) {
            this.f8915j = new b0(String.class, "internal", "");
        }
        this.f8907b = (byte) 0;
        this.f8906a = (byte) 0;
        return this.f8915j;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Types_IsNull() {
        return this.f8915j == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Types_N() {
        return this.f8907b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8913h = "";
        this.f8906a = (byte) 1;
        this.f8914i = "";
        this.f8907b = (byte) 1;
        this.f8910e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8912g = false;
        this.f8910e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8909d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8910e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8908c = (short) 0;
                this.f8911f = false;
                if (d0.strcmp2(jVar.h0(), "long_name")) {
                    this.f8913h = jVar.m0();
                    this.f8911f = true;
                    if (t02 > 0) {
                        this.f8908c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "short_name")) {
                    this.f8914i = jVar.m0();
                    this.f8911f = true;
                    if (t02 > 0) {
                        this.f8908c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "types")) {
                    if (this.f8915j == null) {
                        this.f8915j = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8915j.T(jVar, "types", "Item");
                    }
                    this.f8911f = true;
                    if (t02 > 0) {
                        this.f8908c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "types")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8911f) {
                    this.f8908c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8909d = (short) (this.f8909d + 1);
                if (this.f8908c == 0 || this.f8912g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8910e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8909d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Long_name(String str) {
        this.f8906a = (byte) 0;
        this.f8913h = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Short_name(String str) {
        this.f8906a = (byte) 0;
        this.f8914i = str;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Types(b0 b0Var) {
        this.f8907b = (byte) 0;
        this.f8906a = (byte) 0;
        this.f8915j = b0Var;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_address_componentsItem_Types_SetNull() {
        this.f8907b = (byte) 1;
        this.f8915j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIPlaceDetails.result.address_componentsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("long_name", this.f8913h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("short_name", this.f8914i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f8915j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8915j.f0(kVar, "types", str3, "Item", str3);
        }
        kVar.t();
    }

    public SdtAPIPlaceDetails_result_address_componentsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIPlaceDetails_result_address_componentsItem");
        this.f8915j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIPlaceDetails_result_address_componentsItem(u0 u0Var) {
        super(u0Var, "SdtAPIPlaceDetails_result_address_componentsItem");
        this.f8915j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("long_name", this.f8913h, false, false);
        AddObjectProperty("short_name", this.f8914i, false, false);
        b0 b0Var = this.f8915j;
        if (b0Var != null) {
            AddObjectProperty("types", b0Var, false, false);
        }
    }
}
