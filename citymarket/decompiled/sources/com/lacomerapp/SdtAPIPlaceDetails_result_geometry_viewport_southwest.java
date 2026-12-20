package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIPlaceDetails_result_geometry_viewport_southwest extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8956i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8957a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8958b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8959c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f8960d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f8961e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8962f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8963g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8964h;

    public SdtAPIPlaceDetails_result_geometry_viewport_southwest() {
        this(new u0(SdtAPIPlaceDetails_result_geometry_viewport_southwest.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8956i.get(str);
    }

    public BigDecimal getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_southwest_Lat() {
        return this.f8960d;
    }

    public BigDecimal getgxTv_SdtAPIPlaceDetails_result_geometry_viewport_southwest_Lng() {
        return this.f8961e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f8960d = bigDecimal;
        this.f8957a = (byte) 1;
        this.f8961e = bigDecimal;
        this.f8962f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8964h = false;
        this.f8962f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8959c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8962f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8958b = (short) 0;
                this.f8963g = false;
                if (d0.strcmp2(jVar.h0(), "lat")) {
                    this.f8960d = h2.k.f(jVar.m0());
                    this.f8963g = true;
                    if (t02 > 0) {
                        this.f8958b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "lng")) {
                    this.f8961e = h2.k.f(jVar.m0());
                    this.f8963g = true;
                    if (t02 > 0) {
                        this.f8958b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8963g) {
                    this.f8958b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8959c = (short) (this.f8959c + 1);
                if (this.f8958b == 0 || this.f8964h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8962f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8959c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_viewport_southwest_Lat(BigDecimal bigDecimal) {
        this.f8957a = (byte) 0;
        this.f8960d = bigDecimal;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_viewport_southwest_Lng(BigDecimal bigDecimal) {
        this.f8957a = (byte) 0;
        this.f8961e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtAPIPlaceDetails_result_geometry_viewport_southwest(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIPlaceDetails_result_geometry_viewport_southwest");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIPlaceDetails.result.geometry.viewport.southwest";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("lat", d0.trim(d0.strNoRound(this.f8960d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("lng", d0.trim(d0.strNoRound(this.f8961e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIPlaceDetails_result_geometry_viewport_southwest(u0 u0Var) {
        super(u0Var, "SdtAPIPlaceDetails_result_geometry_viewport_southwest");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("lat", this.f8960d, false, false);
        AddObjectProperty("lng", this.f8961e, false, false);
    }
}
