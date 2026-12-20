package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_response extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f10373l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10374a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10375b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10376c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10377d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10378e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10379f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10380g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10381h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10382i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10383j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode f10384k;

    public SdtResponseFinishPayment3DS_gatewayResponse_response() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_response.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10373l.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Acquirercode() {
        return this.f10381h;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Acquirermessage() {
        return this.f10382i;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Cardsecuritycode() {
        if (this.f10384k == null) {
            this.f10384k = new SdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode(this.remoteHandle, this.context);
        }
        this.f10375b = (byte) 0;
        this.f10374a = (byte) 0;
        return this.f10384k;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Cardsecuritycode_IsNull() {
        return this.f10384k == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Cardsecuritycode_N() {
        return this.f10375b;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Gatewaycode() {
        return this.f10383j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10381h = "";
        this.f10374a = (byte) 1;
        this.f10382i = "";
        this.f10375b = (byte) 1;
        this.f10383j = "";
        this.f10378e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10380g = false;
        this.f10378e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10377d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10378e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10376c = (short) 0;
                this.f10379f = false;
                if (d0.strcmp2(jVar.h0(), "acquirerCode")) {
                    this.f10381h = jVar.m0();
                    this.f10379f = true;
                    if (t02 > 0) {
                        this.f10376c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acquirerMessage")) {
                    this.f10382i = jVar.m0();
                    this.f10379f = true;
                    if (t02 > 0) {
                        this.f10376c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cardSecurityCode")) {
                    if (this.f10384k == null) {
                        this.f10384k = new SdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10384k.readxml(jVar, "cardSecurityCode");
                    this.f10379f = true;
                    if (readxml > 0) {
                        this.f10376c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayCode")) {
                    this.f10383j = jVar.m0();
                    this.f10379f = true;
                    if (t02 > 0) {
                        this.f10376c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10379f) {
                    this.f10376c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10377d = (short) (this.f10377d + 1);
                if (this.f10376c == 0 || this.f10380g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10378e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10377d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Acquirercode(String str) {
        this.f10374a = (byte) 0;
        this.f10381h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Acquirermessage(String str) {
        this.f10374a = (byte) 0;
        this.f10382i = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Cardsecuritycode(SdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode sdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode) {
        this.f10375b = (byte) 0;
        this.f10374a = (byte) 0;
        this.f10384k = sdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Cardsecuritycode_SetNull() {
        this.f10375b = (byte) 1;
        this.f10384k = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_response_Gatewaycode(String str) {
        this.f10374a = (byte) 0;
        this.f10383j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_response(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_response");
        this.f10384k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.response";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("acquirerCode", this.f10381h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("acquirerMessage", this.f10382i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10384k != null) {
            this.f10384k.writexml(kVar, "cardSecurityCode", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("gatewayCode", this.f10383j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_response(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_response");
        this.f10384k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("acquirerCode", this.f10381h, false, false);
        AddObjectProperty("acquirerMessage", this.f10382i, false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode sdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode = this.f10384k;
        if (sdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode != null) {
            AddObjectProperty("cardSecurityCode", sdtResponseFinishPayment3DS_gatewayResponse_response_cardSecurityCode, false, false);
        }
        AddObjectProperty("gatewayCode", this.f10383j, false, false);
    }
}
