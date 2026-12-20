package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseEnrollment3dError extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f10176j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10177a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10178b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10179c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10180d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10181e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10182f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10183g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10184h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtResponseEnrollment3dError_gatewayResponse f10185i;

    public SdtResponseEnrollment3dError() {
        this(new u0(SdtResponseEnrollment3dError.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10176j.get(str);
    }

    public String getgxTv_SdtResponseEnrollment3dError_Apiversion() {
        return this.f10184h;
    }

    public SdtResponseEnrollment3dError_gatewayResponse getgxTv_SdtResponseEnrollment3dError_Gatewayresponse() {
        if (this.f10185i == null) {
            this.f10185i = new SdtResponseEnrollment3dError_gatewayResponse(this.remoteHandle, this.context);
        }
        this.f10178b = (byte) 0;
        this.f10177a = (byte) 0;
        return this.f10185i;
    }

    public boolean getgxTv_SdtResponseEnrollment3dError_Gatewayresponse_IsNull() {
        return this.f10185i == null;
    }

    public byte getgxTv_SdtResponseEnrollment3dError_Gatewayresponse_N() {
        return this.f10178b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10184h = "";
        this.f10177a = (byte) 1;
        this.f10178b = (byte) 1;
        this.f10181e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10183g = false;
        this.f10181e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10180d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10181e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10179c = (short) 0;
                this.f10182f = false;
                if (d0.strcmp2(jVar.h0(), "apiVersion")) {
                    this.f10184h = jVar.m0();
                    this.f10182f = true;
                    if (t02 > 0) {
                        this.f10179c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayResponse")) {
                    if (this.f10185i == null) {
                        this.f10185i = new SdtResponseEnrollment3dError_gatewayResponse(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10185i.readxml(jVar, "gatewayResponse");
                    this.f10182f = true;
                    if (readxml > 0) {
                        this.f10179c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10182f) {
                    this.f10179c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10180d = (short) (this.f10180d + 1);
                if (this.f10179c == 0 || this.f10183g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10181e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10180d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseEnrollment3dError_Apiversion(String str) {
        this.f10177a = (byte) 0;
        this.f10184h = str;
    }

    public void setgxTv_SdtResponseEnrollment3dError_Gatewayresponse(SdtResponseEnrollment3dError_gatewayResponse sdtResponseEnrollment3dError_gatewayResponse) {
        this.f10178b = (byte) 0;
        this.f10177a = (byte) 0;
        this.f10185i = sdtResponseEnrollment3dError_gatewayResponse;
    }

    public void setgxTv_SdtResponseEnrollment3dError_Gatewayresponse_SetNull() {
        this.f10178b = (byte) 1;
        this.f10185i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseEnrollment3dError";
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
        kVar.s("apiVersion", this.f10184h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10185i != null) {
            this.f10185i.writexml(kVar, "gatewayResponse", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseEnrollment3dError(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseEnrollment3dError");
        this.f10185i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtResponseEnrollment3dError(u0 u0Var) {
        super(u0Var, "SdtResponseEnrollment3dError");
        this.f10185i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("apiVersion", this.f10184h, false, false);
        SdtResponseEnrollment3dError_gatewayResponse sdtResponseEnrollment3dError_gatewayResponse = this.f10185i;
        if (sdtResponseEnrollment3dError_gatewayResponse != null) {
            AddObjectProperty("gatewayResponse", sdtResponseEnrollment3dError_gatewayResponse, false, false);
        }
    }
}
