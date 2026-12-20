package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DSError extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f10264j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10265a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10266b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10267c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10268d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10269e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10270f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10271g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10272h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtResponseFinishPayment3DSError_gatewayResponse f10273i;

    public SdtResponseFinishPayment3DSError() {
        this(new u0(SdtResponseFinishPayment3DSError.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10264j.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DSError_Apiversion() {
        return this.f10272h;
    }

    public SdtResponseFinishPayment3DSError_gatewayResponse getgxTv_SdtResponseFinishPayment3DSError_Gatewayresponse() {
        if (this.f10273i == null) {
            this.f10273i = new SdtResponseFinishPayment3DSError_gatewayResponse(this.remoteHandle, this.context);
        }
        this.f10266b = (byte) 0;
        this.f10265a = (byte) 0;
        return this.f10273i;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DSError_Gatewayresponse_IsNull() {
        return this.f10273i == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DSError_Gatewayresponse_N() {
        return this.f10266b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10272h = "";
        this.f10265a = (byte) 1;
        this.f10266b = (byte) 1;
        this.f10269e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10271g = false;
        this.f10269e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10268d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10269e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10267c = (short) 0;
                this.f10270f = false;
                if (d0.strcmp2(jVar.h0(), "apiVersion")) {
                    this.f10272h = jVar.m0();
                    this.f10270f = true;
                    if (t02 > 0) {
                        this.f10267c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayResponse")) {
                    if (this.f10273i == null) {
                        this.f10273i = new SdtResponseFinishPayment3DSError_gatewayResponse(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10273i.readxml(jVar, "gatewayResponse");
                    this.f10270f = true;
                    if (readxml > 0) {
                        this.f10267c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10270f) {
                    this.f10267c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10268d = (short) (this.f10268d + 1);
                if (this.f10267c == 0 || this.f10271g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10269e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10268d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DSError_Apiversion(String str) {
        this.f10265a = (byte) 0;
        this.f10272h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DSError_Gatewayresponse(SdtResponseFinishPayment3DSError_gatewayResponse sdtResponseFinishPayment3DSError_gatewayResponse) {
        this.f10266b = (byte) 0;
        this.f10265a = (byte) 0;
        this.f10273i = sdtResponseFinishPayment3DSError_gatewayResponse;
    }

    public void setgxTv_SdtResponseFinishPayment3DSError_Gatewayresponse_SetNull() {
        this.f10266b = (byte) 1;
        this.f10273i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DSError";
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
        kVar.s("apiVersion", this.f10272h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10273i != null) {
            this.f10273i.writexml(kVar, "gatewayResponse", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DSError(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DSError");
        this.f10273i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtResponseFinishPayment3DSError(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DSError");
        this.f10273i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("apiVersion", this.f10272h, false, false);
        SdtResponseFinishPayment3DSError_gatewayResponse sdtResponseFinishPayment3DSError_gatewayResponse = this.f10273i;
        if (sdtResponseFinishPayment3DSError_gatewayResponse != null) {
            AddObjectProperty("gatewayResponse", sdtResponseFinishPayment3DSError_gatewayResponse, false, false);
        }
    }
}
