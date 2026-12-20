package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseEnrollment3dError_gatewayResponse_error extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10196i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10197a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10198b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10199c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10200d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10201e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10202f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10203g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10204h;

    public SdtResponseEnrollment3dError_gatewayResponse_error() {
        this(new u0(SdtResponseEnrollment3dError_gatewayResponse_error.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10196i.get(str);
    }

    public String getgxTv_SdtResponseEnrollment3dError_gatewayResponse_error_Cause() {
        return this.f10203g;
    }

    public String getgxTv_SdtResponseEnrollment3dError_gatewayResponse_error_Explanation() {
        return this.f10204h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10203g = "";
        this.f10197a = (byte) 1;
        this.f10204h = "";
        this.f10200d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10202f = false;
        this.f10200d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10199c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10200d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10198b = (short) 0;
                this.f10201e = false;
                if (d0.strcmp2(jVar.h0(), "cause")) {
                    this.f10203g = jVar.m0();
                    this.f10201e = true;
                    if (t02 > 0) {
                        this.f10198b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "explanation")) {
                    this.f10204h = jVar.m0();
                    this.f10201e = true;
                    if (t02 > 0) {
                        this.f10198b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10201e) {
                    this.f10198b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10199c = (short) (this.f10199c + 1);
                if (this.f10198b == 0 || this.f10202f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10200d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10199c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseEnrollment3dError_gatewayResponse_error_Cause(String str) {
        this.f10197a = (byte) 0;
        this.f10203g = str;
    }

    public void setgxTv_SdtResponseEnrollment3dError_gatewayResponse_error_Explanation(String str) {
        this.f10197a = (byte) 0;
        this.f10204h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseEnrollment3dError_gatewayResponse_error(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseEnrollment3dError_gatewayResponse_error");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseEnrollment3dError.gatewayResponse.error";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("cause", this.f10203g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("explanation", this.f10204h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseEnrollment3dError_gatewayResponse_error(u0 u0Var) {
        super(u0Var, "SdtResponseEnrollment3dError_gatewayResponse_error");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("cause", this.f10203g, false, false);
        AddObjectProperty("explanation", this.f10204h, false, false);
    }
}
