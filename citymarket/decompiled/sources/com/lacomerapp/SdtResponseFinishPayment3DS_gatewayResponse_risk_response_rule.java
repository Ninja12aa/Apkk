package com.lacomerapp;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10423k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10424a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10425b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10426c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10427d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10428e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10429f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10430g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10431h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10432i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10433j;

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10423k.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Data() {
        return this.f10430g;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Name() {
        return this.f10431h;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Recommendation() {
        return this.f10432i;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Type() {
        return this.f10433j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10430g = "";
        this.f10424a = (byte) 1;
        this.f10431h = "";
        this.f10432i = "";
        this.f10433j = "";
        this.f10427d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10429f = false;
        this.f10427d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10426c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10427d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10425b = (short) 0;
                this.f10428e = false;
                if (d0.strcmp2(jVar.h0(), "data")) {
                    this.f10430g = jVar.m0();
                    this.f10428e = true;
                    if (t02 > 0) {
                        this.f10425b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    this.f10431h = jVar.m0();
                    this.f10428e = true;
                    if (t02 > 0) {
                        this.f10425b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "recommendation")) {
                    this.f10432i = jVar.m0();
                    this.f10428e = true;
                    if (t02 > 0) {
                        this.f10425b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f10433j = jVar.m0();
                    this.f10428e = true;
                    if (t02 > 0) {
                        this.f10425b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10428e) {
                    this.f10425b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10426c = (short) (this.f10426c + 1);
                if (this.f10425b == 0 || this.f10429f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10427d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10426c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Data(String str) {
        this.f10424a = (byte) 0;
        this.f10430g = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Name(String str) {
        this.f10424a = (byte) 0;
        this.f10431h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Recommendation(String str) {
        this.f10424a = (byte) 0;
        this.f10432i = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule_Type(String str) {
        this.f10424a = (byte) 0;
        this.f10433j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.risk.response.rule";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("data", this.f10430g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f10431h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("recommendation", this.f10432i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", this.f10433j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_risk_response_rule");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("data", this.f10430g, false, false);
        AddObjectProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f10431h, false, false);
        AddObjectProperty("recommendation", this.f10432i, false, false);
        AddObjectProperty("type", this.f10433j, false, false);
    }
}
