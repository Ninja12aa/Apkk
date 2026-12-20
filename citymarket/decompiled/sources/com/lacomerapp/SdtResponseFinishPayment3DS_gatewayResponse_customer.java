package com.lacomerapp;

import com.google.android.gms.common.Scopes;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_customer extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10333i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10334a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10335b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10336c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10337d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10338e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10339f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10340g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10341h;

    public SdtResponseFinishPayment3DS_gatewayResponse_customer() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_customer.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10333i.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_customer_Email() {
        return this.f10340g;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_customer_Phone() {
        return this.f10341h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10340g = "";
        this.f10334a = (byte) 1;
        this.f10341h = "";
        this.f10337d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10339f = false;
        this.f10337d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10336c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10337d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10335b = (short) 0;
                this.f10338e = false;
                if (d0.strcmp2(jVar.h0(), Scopes.EMAIL)) {
                    this.f10340g = jVar.m0();
                    this.f10338e = true;
                    if (t02 > 0) {
                        this.f10335b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "phone")) {
                    this.f10341h = jVar.m0();
                    this.f10338e = true;
                    if (t02 > 0) {
                        this.f10335b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10338e) {
                    this.f10335b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10336c = (short) (this.f10336c + 1);
                if (this.f10335b == 0 || this.f10339f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10337d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10336c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_customer_Email(String str) {
        this.f10334a = (byte) 0;
        this.f10340g = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_customer_Phone(String str) {
        this.f10334a = (byte) 0;
        this.f10341h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_customer(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_customer");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.customer";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s(Scopes.EMAIL, this.f10340g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("phone", this.f10341h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_customer(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_customer");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(Scopes.EMAIL, this.f10340g, false, false);
        AddObjectProperty("phone", this.f10341h, false, false);
    }
}
