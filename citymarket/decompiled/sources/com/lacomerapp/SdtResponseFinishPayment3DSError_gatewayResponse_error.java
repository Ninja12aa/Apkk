package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DSError_gatewayResponse_error extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10284k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10285a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10286b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10287c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10288d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10289e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10290f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10291g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10292h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10293i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10294j;

    public SdtResponseFinishPayment3DSError_gatewayResponse_error() {
        this(new u0(SdtResponseFinishPayment3DSError_gatewayResponse_error.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10284k.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Cause() {
        return this.f10291g;
    }

    public String getgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Explanation() {
        return this.f10292h;
    }

    public String getgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Field() {
        return this.f10293i;
    }

    public String getgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Validationtype() {
        return this.f10294j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10291g = "";
        this.f10285a = (byte) 1;
        this.f10292h = "";
        this.f10293i = "";
        this.f10294j = "";
        this.f10288d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10290f = false;
        this.f10288d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10287c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10288d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10286b = (short) 0;
                this.f10289e = false;
                if (d0.strcmp2(jVar.h0(), "cause")) {
                    this.f10291g = jVar.m0();
                    this.f10289e = true;
                    if (t02 > 0) {
                        this.f10286b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "explanation")) {
                    this.f10292h = jVar.m0();
                    this.f10289e = true;
                    if (t02 > 0) {
                        this.f10286b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "field")) {
                    this.f10293i = jVar.m0();
                    this.f10289e = true;
                    if (t02 > 0) {
                        this.f10286b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "validationType")) {
                    this.f10294j = jVar.m0();
                    this.f10289e = true;
                    if (t02 > 0) {
                        this.f10286b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10289e) {
                    this.f10286b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10287c = (short) (this.f10287c + 1);
                if (this.f10286b == 0 || this.f10290f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10288d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10287c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Cause(String str) {
        this.f10285a = (byte) 0;
        this.f10291g = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Explanation(String str) {
        this.f10285a = (byte) 0;
        this.f10292h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Field(String str) {
        this.f10285a = (byte) 0;
        this.f10293i = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DSError_gatewayResponse_error_Validationtype(String str) {
        this.f10285a = (byte) 0;
        this.f10294j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DSError_gatewayResponse_error(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DSError_gatewayResponse_error");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DSError.gatewayResponse.error";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("cause", this.f10291g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("explanation", this.f10292h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("field", this.f10293i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("validationType", this.f10294j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DSError_gatewayResponse_error(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DSError_gatewayResponse_error");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("cause", this.f10291g, false, false);
        AddObjectProperty("explanation", this.f10292h, false, false);
        AddObjectProperty("field", this.f10293i, false, false);
        AddObjectProperty("validationType", this.f10294j, false, false);
    }
}
