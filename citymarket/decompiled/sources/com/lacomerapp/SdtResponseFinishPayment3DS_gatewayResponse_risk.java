package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_risk extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10394i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10395a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10396b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10397c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10398d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10399e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10400f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10401g;

    /* renamed from: h, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_risk_response f10402h;

    public SdtResponseFinishPayment3DS_gatewayResponse_risk() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_risk.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10394i.get(str);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_Response() {
        if (this.f10402h == null) {
            this.f10402h = new SdtResponseFinishPayment3DS_gatewayResponse_risk_response(this.remoteHandle, this.context);
        }
        this.f10395a = (byte) 0;
        this.f10396b = (byte) 0;
        return this.f10402h;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_Response_IsNull() {
        return this.f10402h == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_Response_N() {
        return this.f10395a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10395a = (byte) 1;
        this.f10396b = (byte) 1;
        this.f10399e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10401g = false;
        this.f10399e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10398d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10399e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10397c = (short) 0;
                this.f10400f = false;
                if (d0.strcmp2(jVar.h0(), "response")) {
                    if (this.f10402h == null) {
                        this.f10402h = new SdtResponseFinishPayment3DS_gatewayResponse_risk_response(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10402h.readxml(jVar, "response");
                    this.f10400f = true;
                    if (readxml > 0) {
                        this.f10397c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10400f) {
                    this.f10397c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10398d = (short) (this.f10398d + 1);
                if (this.f10397c == 0 || this.f10401g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10399e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10398d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_Response(SdtResponseFinishPayment3DS_gatewayResponse_risk_response sdtResponseFinishPayment3DS_gatewayResponse_risk_response) {
        this.f10395a = (byte) 0;
        this.f10396b = (byte) 0;
        this.f10402h = sdtResponseFinishPayment3DS_gatewayResponse_risk_response;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_Response_SetNull() {
        this.f10395a = (byte) 1;
        this.f10402h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk");
        this.f10402h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.risk";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10402h != null) {
            this.f10402h.writexml(kVar, "response", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk");
        this.f10402h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseFinishPayment3DS_gatewayResponse_risk_response sdtResponseFinishPayment3DS_gatewayResponse_risk_response = this.f10402h;
        if (sdtResponseFinishPayment3DS_gatewayResponse_risk_response != null) {
            AddObjectProperty("response", sdtResponseFinishPayment3DS_gatewayResponse_risk_response, false, false);
        }
    }
}
