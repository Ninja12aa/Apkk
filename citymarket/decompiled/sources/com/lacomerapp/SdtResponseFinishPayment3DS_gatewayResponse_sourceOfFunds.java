package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10434i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10435a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10436b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10437c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10438d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10439e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10440f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10441g;

    /* renamed from: h, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided f10442h;

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10434i.get(str);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_Provided() {
        if (this.f10442h == null) {
            this.f10442h = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided(this.remoteHandle, this.context);
        }
        this.f10435a = (byte) 0;
        this.f10436b = (byte) 0;
        return this.f10442h;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_Provided_IsNull() {
        return this.f10442h == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_Provided_N() {
        return this.f10435a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10435a = (byte) 1;
        this.f10436b = (byte) 1;
        this.f10439e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10441g = false;
        this.f10439e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10438d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10439e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10437c = (short) 0;
                this.f10440f = false;
                if (d0.strcmp2(jVar.h0(), "provided")) {
                    if (this.f10442h == null) {
                        this.f10442h = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10442h.readxml(jVar, "provided");
                    this.f10440f = true;
                    if (readxml > 0) {
                        this.f10437c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10440f) {
                    this.f10437c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10438d = (short) (this.f10438d + 1);
                if (this.f10437c == 0 || this.f10441g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10439e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10438d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_Provided(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided) {
        this.f10435a = (byte) 0;
        this.f10436b = (byte) 0;
        this.f10442h = sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_Provided_SetNull() {
        this.f10435a = (byte) 1;
        this.f10442h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds");
        this.f10442h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.sourceOfFunds";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10442h != null) {
            this.f10442h.writexml(kVar, "provided", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds");
        this.f10442h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided = this.f10442h;
        if (sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided != null) {
            AddObjectProperty("provided", sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided, false, false);
        }
    }
}
