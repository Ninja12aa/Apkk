package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIPlaceDetails_result_geometry extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8916k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8917a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8918b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8919c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8920d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8921e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8922f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8923g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8924h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtAPIPlaceDetails_result_geometry_location f8925i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtAPIPlaceDetails_result_geometry_viewport f8926j;

    public SdtAPIPlaceDetails_result_geometry() {
        this(new u0(SdtAPIPlaceDetails_result_geometry.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8916k.get(str);
    }

    public SdtAPIPlaceDetails_result_geometry_location getgxTv_SdtAPIPlaceDetails_result_geometry_Location() {
        if (this.f8925i == null) {
            this.f8925i = new SdtAPIPlaceDetails_result_geometry_location(this.remoteHandle, this.context);
        }
        this.f8917a = (byte) 0;
        this.f8918b = (byte) 0;
        return this.f8925i;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_geometry_Location_IsNull() {
        return this.f8925i == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_geometry_Location_N() {
        return this.f8917a;
    }

    public SdtAPIPlaceDetails_result_geometry_viewport getgxTv_SdtAPIPlaceDetails_result_geometry_Viewport() {
        if (this.f8926j == null) {
            this.f8926j = new SdtAPIPlaceDetails_result_geometry_viewport(this.remoteHandle, this.context);
        }
        this.f8919c = (byte) 0;
        this.f8918b = (byte) 0;
        return this.f8926j;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_result_geometry_Viewport_IsNull() {
        return this.f8926j == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_result_geometry_Viewport_N() {
        return this.f8919c;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8917a = (byte) 1;
        this.f8918b = (byte) 1;
        this.f8919c = (byte) 1;
        this.f8922f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8924h = false;
        this.f8922f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8921e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8922f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8920d = (short) 0;
                this.f8923g = false;
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.LOCATION)) {
                    if (this.f8925i == null) {
                        this.f8925i = new SdtAPIPlaceDetails_result_geometry_location(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8925i.readxml(jVar, FirebaseAnalytics.Param.LOCATION);
                    this.f8923g = true;
                    if (readxml > 0) {
                        this.f8920d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "viewport")) {
                    if (this.f8926j == null) {
                        this.f8926j = new SdtAPIPlaceDetails_result_geometry_viewport(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f8926j.readxml(jVar, "viewport");
                    this.f8923g = true;
                    if (readxml2 > 0) {
                        this.f8920d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8923g) {
                    this.f8920d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8921e = (short) (this.f8921e + 1);
                if (this.f8920d == 0 || this.f8924h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8922f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8921e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_Location(SdtAPIPlaceDetails_result_geometry_location sdtAPIPlaceDetails_result_geometry_location) {
        this.f8917a = (byte) 0;
        this.f8918b = (byte) 0;
        this.f8925i = sdtAPIPlaceDetails_result_geometry_location;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_Location_SetNull() {
        this.f8917a = (byte) 1;
        this.f8925i = null;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_Viewport(SdtAPIPlaceDetails_result_geometry_viewport sdtAPIPlaceDetails_result_geometry_viewport) {
        this.f8919c = (byte) 0;
        this.f8918b = (byte) 0;
        this.f8926j = sdtAPIPlaceDetails_result_geometry_viewport;
    }

    public void setgxTv_SdtAPIPlaceDetails_result_geometry_Viewport_SetNull() {
        this.f8919c = (byte) 1;
        this.f8926j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtAPIPlaceDetails_result_geometry(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIPlaceDetails_result_geometry");
        this.f8925i = null;
        this.f8926j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIPlaceDetails.result.geometry";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f8925i != null) {
            this.f8925i.writexml(kVar, FirebaseAnalytics.Param.LOCATION, d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f8926j != null) {
            this.f8926j.writexml(kVar, "viewport", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIPlaceDetails_result_geometry(u0 u0Var) {
        super(u0Var, "SdtAPIPlaceDetails_result_geometry");
        this.f8925i = null;
        this.f8926j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtAPIPlaceDetails_result_geometry_location sdtAPIPlaceDetails_result_geometry_location = this.f8925i;
        if (sdtAPIPlaceDetails_result_geometry_location != null) {
            AddObjectProperty(FirebaseAnalytics.Param.LOCATION, sdtAPIPlaceDetails_result_geometry_location, false, false);
        }
        SdtAPIPlaceDetails_result_geometry_viewport sdtAPIPlaceDetails_result_geometry_viewport = this.f8926j;
        if (sdtAPIPlaceDetails_result_geometry_viewport != null) {
            AddObjectProperty("viewport", sdtAPIPlaceDetails_result_geometry_viewport, false, false);
        }
    }
}
