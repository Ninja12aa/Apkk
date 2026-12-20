package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f10415h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10416a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10417b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10418c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10419d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10420e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10421f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10422g;

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10415h.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review_Decision() {
        return this.f10422g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10422g = "";
        this.f10416a = (byte) 1;
        this.f10419d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10421f = false;
        this.f10419d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10418c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10419d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10417b = (short) 0;
                this.f10420e = false;
                if (d0.strcmp2(jVar.h0(), "decision")) {
                    this.f10422g = jVar.m0();
                    this.f10420e = true;
                    if (t02 > 0) {
                        this.f10417b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10420e) {
                    this.f10417b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10418c = (short) (this.f10418c + 1);
                if (this.f10417b == 0 || this.f10421f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10419d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10418c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review_Decision(String str) {
        this.f10416a = (byte) 0;
        this.f10422g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.risk.response.review";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("decision", this.f10422g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk_response_review");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("decision", this.f10422g, false, false);
    }
}
