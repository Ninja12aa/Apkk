package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_risk_response extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f10403l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10404a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10405b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f10406c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10407d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10408e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10409f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10410g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10411h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10412i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f10413j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review f10414k;

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_risk_response.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10403l.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Gatewaycode() {
        return this.f10412i;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Review() {
        if (this.f10414k == null) {
            this.f10414k = new SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review(this.remoteHandle, this.context);
        }
        this.f10405b = (byte) 0;
        this.f10404a = (byte) 0;
        return this.f10414k;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Review_IsNull() {
        return this.f10414k == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Review_N() {
        return this.f10405b;
    }

    public h2.p getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Rule() {
        if (this.f10413j == null) {
            this.f10413j = new h2.p(SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule.class, "ResponseFinishPayment3DS.gatewayResponse.risk.response.rule", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10406c = (byte) 0;
        this.f10404a = (byte) 0;
        return this.f10413j;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Rule_IsNull() {
        return this.f10413j == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Rule_N() {
        return this.f10406c;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10412i = "";
        this.f10404a = (byte) 1;
        this.f10405b = (byte) 1;
        this.f10406c = (byte) 1;
        this.f10409f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10411h = false;
        this.f10409f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10408e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10409f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10407d = (short) 0;
                this.f10410g = false;
                if (d0.strcmp2(jVar.h0(), "gatewayCode")) {
                    this.f10412i = jVar.m0();
                    this.f10410g = true;
                    if (t02 > 0) {
                        this.f10407d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "review")) {
                    if (this.f10414k == null) {
                        this.f10414k = new SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10414k.readxml(jVar, "review");
                    this.f10410g = true;
                    if (readxml > 0) {
                        this.f10407d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "rule")) {
                    if (this.f10413j == null) {
                        this.f10413j = new h2.p(SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule.class, "ResponseFinishPayment3DS.gatewayResponse.risk.response.rule", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f10413j.T(jVar, "rule", "rule");
                    }
                    this.f10410g = true;
                    if (t02 > 0) {
                        this.f10407d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "rule")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f10410g) {
                    this.f10407d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10408e = (short) (this.f10408e + 1);
                if (this.f10407d == 0 || this.f10411h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10409f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10408e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Gatewaycode(String str) {
        this.f10404a = (byte) 0;
        this.f10412i = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Review(SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review sdtResponseFinishPayment3DS_gatewayResponse_risk_response_review) {
        this.f10405b = (byte) 0;
        this.f10404a = (byte) 0;
        this.f10414k = sdtResponseFinishPayment3DS_gatewayResponse_risk_response_review;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Review_SetNull() {
        this.f10405b = (byte) 1;
        this.f10414k = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Rule(h2.p pVar) {
        this.f10406c = (byte) 0;
        this.f10404a = (byte) 0;
        this.f10413j = pVar;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_Rule_SetNull() {
        this.f10406c = (byte) 1;
        this.f10413j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk_response");
        this.f10413j = null;
        this.f10414k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.risk.response";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("gatewayCode", this.f10412i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10414k != null) {
            this.f10414k.writexml(kVar, "review", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f10413j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f10413j.f0(kVar, "rule", str3, "rule", str3);
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk_response");
        this.f10413j = null;
        this.f10414k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("gatewayCode", this.f10412i, false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review sdtResponseFinishPayment3DS_gatewayResponse_risk_response_review = this.f10414k;
        if (sdtResponseFinishPayment3DS_gatewayResponse_risk_response_review != null) {
            AddObjectProperty("review", sdtResponseFinishPayment3DS_gatewayResponse_risk_response_review, false, false);
        }
        h2.p pVar = this.f10413j;
        if (pVar != null) {
            AddObjectProperty("rule", pVar, false, false);
        }
    }
}
