package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIPlaceDetails extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8871j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8872a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8873b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8874c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8875d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8876e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8877f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8878g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8879h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtAPIPlaceDetails_result f8880i;

    public SdtAPIPlaceDetails() {
        this(new u0(SdtAPIPlaceDetails.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8871j.get(str);
    }

    public SdtAPIPlaceDetails_result getgxTv_SdtAPIPlaceDetails_Result() {
        if (this.f8880i == null) {
            this.f8880i = new SdtAPIPlaceDetails_result(this.remoteHandle, this.context);
        }
        this.f8872a = (byte) 0;
        this.f8873b = (byte) 0;
        return this.f8880i;
    }

    public boolean getgxTv_SdtAPIPlaceDetails_Result_IsNull() {
        return this.f8880i == null;
    }

    public byte getgxTv_SdtAPIPlaceDetails_Result_N() {
        return this.f8872a;
    }

    public String getgxTv_SdtAPIPlaceDetails_Status() {
        return this.f8879h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8872a = (byte) 1;
        this.f8873b = (byte) 1;
        this.f8879h = "";
        this.f8876e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8878g = false;
        this.f8876e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8875d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8876e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8874c = (short) 0;
                this.f8877f = false;
                if (d0.strcmp2(jVar.h0(), "result")) {
                    if (this.f8880i == null) {
                        this.f8880i = new SdtAPIPlaceDetails_result(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8880i.readxml(jVar, "result");
                    this.f8877f = true;
                    if (readxml > 0) {
                        this.f8874c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f8879h = jVar.m0();
                    this.f8877f = true;
                    if (t02 > 0) {
                        this.f8874c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8877f) {
                    this.f8874c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8875d = (short) (this.f8875d + 1);
                if (this.f8874c == 0 || this.f8878g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8876e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8875d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIPlaceDetails_Result(SdtAPIPlaceDetails_result sdtAPIPlaceDetails_result) {
        this.f8872a = (byte) 0;
        this.f8873b = (byte) 0;
        this.f8880i = sdtAPIPlaceDetails_result;
    }

    public void setgxTv_SdtAPIPlaceDetails_Result_SetNull() {
        this.f8872a = (byte) 1;
        this.f8880i = null;
    }

    public void setgxTv_SdtAPIPlaceDetails_Status(String str) {
        this.f8873b = (byte) 0;
        this.f8879h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIPlaceDetails";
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
        if (this.f8880i != null) {
            this.f8880i.writexml(kVar, "result", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("status", this.f8879h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIPlaceDetails(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIPlaceDetails");
        this.f8880i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIPlaceDetails(u0 u0Var) {
        super(u0Var, "SdtAPIPlaceDetails");
        this.f8880i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtAPIPlaceDetails_result sdtAPIPlaceDetails_result = this.f8880i;
        if (sdtAPIPlaceDetails_result != null) {
            AddObjectProperty("result", sdtAPIPlaceDetails_result, false, false);
        }
        AddObjectProperty("status", this.f8879h, false, false);
    }
}
