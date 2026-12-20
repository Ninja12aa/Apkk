package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f10254j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10255a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10256b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10257c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10258d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10259e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10260f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10261g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10262h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse f10263i;

    public SdtResponseFinishPayment3DS() {
        this(new u0(SdtResponseFinishPayment3DS.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10254j.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_Apiversionapiversion() {
        return this.f10262h;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse getgxTv_SdtResponseFinishPayment3DS_Gatewayresponse() {
        if (this.f10263i == null) {
            this.f10263i = new SdtResponseFinishPayment3DS_gatewayResponse(this.remoteHandle, this.context);
        }
        this.f10256b = (byte) 0;
        this.f10255a = (byte) 0;
        return this.f10263i;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_Gatewayresponse_IsNull() {
        return this.f10263i == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_Gatewayresponse_N() {
        return this.f10256b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10262h = "";
        this.f10255a = (byte) 1;
        this.f10256b = (byte) 1;
        this.f10259e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10261g = false;
        this.f10259e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10258d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10259e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10257c = (short) 0;
                this.f10260f = false;
                if (d0.strcmp2(jVar.h0(), "apiVersionapiVersion")) {
                    this.f10262h = jVar.m0();
                    this.f10260f = true;
                    if (t02 > 0) {
                        this.f10257c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayResponse")) {
                    if (this.f10263i == null) {
                        this.f10263i = new SdtResponseFinishPayment3DS_gatewayResponse(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10263i.readxml(jVar, "gatewayResponse");
                    this.f10260f = true;
                    if (readxml > 0) {
                        this.f10257c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10260f) {
                    this.f10257c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10258d = (short) (this.f10258d + 1);
                if (this.f10257c == 0 || this.f10261g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10259e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10258d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_Apiversionapiversion(String str) {
        this.f10255a = (byte) 0;
        this.f10262h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_Gatewayresponse(SdtResponseFinishPayment3DS_gatewayResponse sdtResponseFinishPayment3DS_gatewayResponse) {
        this.f10256b = (byte) 0;
        this.f10255a = (byte) 0;
        this.f10263i = sdtResponseFinishPayment3DS_gatewayResponse;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_Gatewayresponse_SetNull() {
        this.f10256b = (byte) 1;
        this.f10263i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS";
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
        kVar.s("apiVersionapiVersion", this.f10262h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10263i != null) {
            this.f10263i.writexml(kVar, "gatewayResponse", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS");
        this.f10263i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtResponseFinishPayment3DS(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS");
        this.f10263i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("apiVersionapiVersion", this.f10262h, false, false);
        SdtResponseFinishPayment3DS_gatewayResponse sdtResponseFinishPayment3DS_gatewayResponse = this.f10263i;
        if (sdtResponseFinishPayment3DS_gatewayResponse != null) {
            AddObjectProperty("gatewayResponse", sdtResponseFinishPayment3DS_gatewayResponse, false, false);
        }
    }
}
