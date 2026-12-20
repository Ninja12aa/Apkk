package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f10454o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10455a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10456b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10457c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10458d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10459e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10460f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10461g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10462h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10463i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10464j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10465k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10466l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10467m;

    /* renamed from: n, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry f10468n;

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10454o.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Brand() {
        return this.f10462h;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Expiry() {
        if (this.f10468n == null) {
            this.f10468n = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry(this.remoteHandle, this.context);
        }
        this.f10456b = (byte) 0;
        this.f10455a = (byte) 0;
        return this.f10468n;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Expiry_IsNull() {
        return this.f10468n == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Expiry_N() {
        return this.f10456b;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Fundingmethod() {
        return this.f10463i;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Issuer() {
        return this.f10464j;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Nameoncard() {
        return this.f10465k;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Number() {
        return this.f10466l;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Scheme() {
        return this.f10467m;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10462h = "";
        this.f10455a = (byte) 1;
        this.f10456b = (byte) 1;
        this.f10463i = "";
        this.f10464j = "";
        this.f10465k = "";
        this.f10466l = "";
        this.f10467m = "";
        this.f10459e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10461g = false;
        this.f10459e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10458d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10459e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10457c = (short) 0;
                this.f10460f = false;
                if (d0.strcmp2(jVar.h0(), "brand")) {
                    this.f10462h = jVar.m0();
                    this.f10460f = true;
                    if (t02 > 0) {
                        this.f10457c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expiry")) {
                    if (this.f10468n == null) {
                        this.f10468n = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10468n.readxml(jVar, "expiry");
                    this.f10460f = true;
                    if (readxml > 0) {
                        this.f10457c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fundingMethod")) {
                    this.f10463i = jVar.m0();
                    this.f10460f = true;
                    if (t02 > 0) {
                        this.f10457c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "issuer")) {
                    this.f10464j = jVar.m0();
                    this.f10460f = true;
                    if (t02 > 0) {
                        this.f10457c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nameOnCard")) {
                    this.f10465k = jVar.m0();
                    this.f10460f = true;
                    if (t02 > 0) {
                        this.f10457c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "number")) {
                    this.f10466l = jVar.m0();
                    this.f10460f = true;
                    if (t02 > 0) {
                        this.f10457c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "scheme")) {
                    this.f10467m = jVar.m0();
                    this.f10460f = true;
                    if (t02 > 0) {
                        this.f10457c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10460f) {
                    this.f10457c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10458d = (short) (this.f10458d + 1);
                if (this.f10457c == 0 || this.f10461g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10459e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10458d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Brand(String str) {
        this.f10455a = (byte) 0;
        this.f10462h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Expiry(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry) {
        this.f10456b = (byte) 0;
        this.f10455a = (byte) 0;
        this.f10468n = sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Expiry_SetNull() {
        this.f10456b = (byte) 1;
        this.f10468n = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Fundingmethod(String str) {
        this.f10455a = (byte) 0;
        this.f10463i = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Issuer(String str) {
        this.f10455a = (byte) 0;
        this.f10464j = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Nameoncard(String str) {
        this.f10455a = (byte) 0;
        this.f10465k = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Number(String str) {
        this.f10455a = (byte) 0;
        this.f10466l = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_Scheme(String str) {
        this.f10455a = (byte) 0;
        this.f10467m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card");
        this.f10468n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.sourceOfFunds.provided.card";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("brand", this.f10462h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10468n != null) {
            this.f10468n.writexml(kVar, "expiry", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("fundingMethod", this.f10463i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("issuer", this.f10464j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nameOnCard", this.f10465k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("number", this.f10466l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("scheme", this.f10467m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card");
        this.f10468n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("brand", this.f10462h, false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry = this.f10468n;
        if (sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry != null) {
            AddObjectProperty("expiry", sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry, false, false);
        }
        AddObjectProperty("fundingMethod", this.f10463i, false, false);
        AddObjectProperty("issuer", this.f10464j, false, false);
        AddObjectProperty("nameOnCard", this.f10465k, false, false);
        AddObjectProperty("number", this.f10466l, false, false);
        AddObjectProperty("scheme", this.f10467m, false, false);
    }
}
