package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10443k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10444a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10445b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10446c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10447d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10448e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10449f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10450g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10451h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10452i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card f10453j;

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10443k.get(str);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Card() {
        if (this.f10453j == null) {
            this.f10453j = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card(this.remoteHandle, this.context);
        }
        this.f10444a = (byte) 0;
        this.f10445b = (byte) 0;
        return this.f10453j;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Card_IsNull() {
        return this.f10453j == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Card_N() {
        return this.f10444a;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Token() {
        return this.f10451h;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Type() {
        return this.f10452i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10444a = (byte) 1;
        this.f10445b = (byte) 1;
        this.f10451h = "";
        this.f10452i = "";
        this.f10448e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10450g = false;
        this.f10448e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10447d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10448e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10446c = (short) 0;
                this.f10449f = false;
                if (d0.strcmp2(jVar.h0(), "card")) {
                    if (this.f10453j == null) {
                        this.f10453j = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10453j.readxml(jVar, "card");
                    this.f10449f = true;
                    if (readxml > 0) {
                        this.f10446c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f10451h = jVar.m0();
                    this.f10449f = true;
                    if (t02 > 0) {
                        this.f10446c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f10452i = jVar.m0();
                    this.f10449f = true;
                    if (t02 > 0) {
                        this.f10446c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10449f) {
                    this.f10446c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10447d = (short) (this.f10447d + 1);
                if (this.f10446c == 0 || this.f10450g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10448e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10447d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Card(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card) {
        this.f10444a = (byte) 0;
        this.f10445b = (byte) 0;
        this.f10453j = sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Card_SetNull() {
        this.f10444a = (byte) 1;
        this.f10453j = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Token(String str) {
        this.f10445b = (byte) 0;
        this.f10451h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_Type(String str) {
        this.f10445b = (byte) 0;
        this.f10452i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided");
        this.f10453j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.sourceOfFunds.provided";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10453j != null) {
            this.f10453j.writexml(kVar, "card", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f10451h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", this.f10452i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided");
        this.f10453j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card = this.f10453j;
        if (sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card != null) {
            AddObjectProperty("card", sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card, false, false);
        }
        AddObjectProperty("token", this.f10451h, false, false);
        AddObjectProperty("type", this.f10452i, false, false);
    }
}
