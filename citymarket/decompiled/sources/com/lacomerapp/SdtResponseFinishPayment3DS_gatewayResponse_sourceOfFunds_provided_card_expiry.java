package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10469i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10470a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10471b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10472c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10473d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10474e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10475f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10476g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10477h;

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10469i.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry_Month() {
        return this.f10476g;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry_Year() {
        return this.f10477h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10476g = "";
        this.f10470a = (byte) 1;
        this.f10477h = "";
        this.f10473d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10475f = false;
        this.f10473d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10472c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10473d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10471b = (short) 0;
                this.f10474e = false;
                if (d0.strcmp2(jVar.h0(), "month")) {
                    this.f10476g = jVar.m0();
                    this.f10474e = true;
                    if (t02 > 0) {
                        this.f10471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "year")) {
                    this.f10477h = jVar.m0();
                    this.f10474e = true;
                    if (t02 > 0) {
                        this.f10471b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10474e) {
                    this.f10471b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10472c = (short) (this.f10472c + 1);
                if (this.f10471b == 0 || this.f10475f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10473d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10472c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry_Month(String str) {
        this.f10470a = (byte) 0;
        this.f10476g = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry_Year(String str) {
        this.f10470a = (byte) 0;
        this.f10477h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.sourceOfFunds.provided.card.expiry";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("month", this.f10476g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("year", this.f10477h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds_provided_card_expiry");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("month", this.f10476g, false, false);
        AddObjectProperty("year", this.f10477h, false, false);
    }
}
