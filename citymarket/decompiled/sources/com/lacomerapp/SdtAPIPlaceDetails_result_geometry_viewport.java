package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIPlaceDetails_result_geometry_viewport extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8936k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8937a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8938b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8939c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8940d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8941e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8942f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8943g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8944h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtAPIPlaceDetails_result_geometry_viewport_northeast f8945i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtAPIPlaceDetails_result_geometry_viewport_southwest f8946j;

    public SdtAPIPlaceDetails_result_geometry_viewport() {
        this(new u0(SdtAPIPlaceDetails_result_geometry_viewport.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8936k.get(str);
    }

    public SdtAPIPlaceDetails_result_geometry_viewport_northeast getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Northeast() {
        if (this.f8945i == null) {
            this.f8945i = new SdtAPIPlaceDetails_result_geometry_viewport_northeast(this.remoteHandle, this.context);
        }
        this.f8937a = (byte) 0;
        this.f8938b = (byte) 0;
        return this.f8945i;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Northeast_IsNull() {
        return this.f8945i == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Northeast_N() {
        return this.f8937a;
    }

    public SdtAPIPlaceDetails_result_geometry_viewport_southwest getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Southwest() {
        if (this.f8946j == null) {
            this.f8946j = new SdtAPIPlaceDetails_result_geometry_viewport_southwest(this.remoteHandle, this.context);
        }
        this.f8939c = (byte) 0;
        this.f8938b = (byte) 0;
        return this.f8946j;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Southwest_IsNull() {
        return this.f8946j == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Southwest_N() {
        return this.f8939c;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8937a = (byte) 1;
        this.f8938b = (byte) 1;
        this.f8939c = (byte) 1;
        this.f8942f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8944h = false;
        this.f8942f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8941e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8942f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8940d = (short) 0;
                this.f8943g = false;
                if (d0.strcmp2(jVar.h0(), "northeast")) {
                    if (this.f8945i == null) {
                        this.f8945i = new SdtAPIPlaceDetails_result_geometry_viewport_northeast(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8945i.readxml(jVar, "northeast");
                    this.f8943g = true;
                    if (readxml > 0) {
                        this.f8940d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "southwest")) {
                    if (this.f8946j == null) {
                        this.f8946j = new SdtAPIPlaceDetails_result_geometry_viewport_southwest(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f8946j.readxml(jVar, "southwest");
                    this.f8943g = true;
                    if (readxml2 > 0) {
                        this.f8940d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8943g) {
                    this.f8940d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8941e = (short) (this.f8941e + 1);
                if (this.f8940d == 0 || this.f8944h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8942f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8941e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Northeast(SdtAPIPlaceDetails_result_geometry_viewport_northeast sdtAPIPlaceDetails_result_geometry_viewport_northeast) {
        this.f8937a = (byte) 0;
        this.f8938b = (byte) 0;
        this.f8945i = sdtAPIPlaceDetails_result_geometry_viewport_northeast;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Northeast_SetNull() {
        this.f8937a = (byte) 1;
        this.f8945i = null;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Southwest(SdtAPIPlaceDetails_result_geometry_viewport_southwest sdtAPIPlaceDetails_result_geometry_viewport_southwest) {
        this.f8939c = (byte) 0;
        this.f8938b = (byte) 0;
        this.f8946j = sdtAPIPlaceDetails_result_geometry_viewport_southwest;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_viewport_Southwest_SetNull() {
        this.f8939c = (byte) 1;
        this.f8946j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtAPIPlaceDetails_result_geometry_viewport(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIPlaceDetails_result_geometry_viewport");
        this.f8945i = null;
        this.f8946j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIPlaceDetails.result.geometry.viewport";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f8945i != null) {
            this.f8945i.writexml(kVar, "northeast", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f8946j != null) {
            this.f8946j.writexml(kVar, "southwest", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIPlaceDetails_result_geometry_viewport(u0 u0Var) {
        super(u0Var, "SdtAPIPlaceDetails_result_geometry_viewport");
        this.f8945i = null;
        this.f8946j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtAPIPlaceDetails_result_geometry_viewport_northeast sdtAPIPlaceDetails_result_geometry_viewport_northeast = this.f8945i;
        if (sdtAPIPlaceDetails_result_geometry_viewport_northeast != null) {
            AddObjectProperty("northeast", sdtAPIPlaceDetails_result_geometry_viewport_northeast, false, false);
        }
        SdtAPIPlaceDetails_result_geometry_viewport_southwest sdtAPIPlaceDetails_result_geometry_viewport_southwest = this.f8946j;
        if (sdtAPIPlaceDetails_result_geometry_viewport_southwest != null) {
            AddObjectProperty("southwest", sdtAPIPlaceDetails_result_geometry_viewport_southwest, false, false);
        }
    }
}
