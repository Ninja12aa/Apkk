package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_response_cardSecurityCode extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16966i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16967a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16968b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16969c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16970d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16971e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16972f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16973g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16974h;

    public Sdtsdt_response_authorize_response_cardSecurityCode() {
        this(new u0(Sdtsdt_response_authorize_response_cardSecurityCode.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16966i.get(str);
    }

    public String getgxTv_Sdtsdt_response_authorize_response_cardSecurityCode_Acquirercode() {
        return this.f16973g;
    }

    public String getgxTv_Sdtsdt_response_authorize_response_cardSecurityCode_Gatewaycode() {
        return this.f16974h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16973g = "";
        this.f16967a = (byte) 1;
        this.f16974h = "";
        this.f16970d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16972f = false;
        this.f16970d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16969c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16970d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16968b = (short) 0;
                this.f16971e = false;
                if (d0.strcmp2(jVar.h0(), "acquirerCode")) {
                    this.f16973g = jVar.m0();
                    this.f16971e = true;
                    if (t02 > 0) {
                        this.f16968b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayCode")) {
                    this.f16974h = jVar.m0();
                    this.f16971e = true;
                    if (t02 > 0) {
                        this.f16968b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16971e) {
                    this.f16968b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16969c = (short) (this.f16969c + 1);
                if (this.f16968b == 0 || this.f16972f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16970d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16969c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("acquirerCode", d0.trim(this.f16973g));
        dVar.b("gatewayCode", d0.trim(this.f16974h));
    }

    public void setgxTv_Sdtsdt_response_authorize_response_cardSecurityCode_Acquirercode(String str) {
        this.f16967a = (byte) 0;
        this.f16973g = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_response_cardSecurityCode_Gatewaycode(String str) {
        this.f16967a = (byte) 0;
        this.f16974h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_response_cardSecurityCode(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_response_cardSecurityCode");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.response.cardSecurityCode";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("acquirerCode", this.f16973g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("gatewayCode", this.f16974h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_response_cardSecurityCode(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_response_cardSecurityCode");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("acquirerCode", this.f16973g, false, false);
        AddObjectProperty("gatewayCode", this.f16974h, false, false);
    }
}
