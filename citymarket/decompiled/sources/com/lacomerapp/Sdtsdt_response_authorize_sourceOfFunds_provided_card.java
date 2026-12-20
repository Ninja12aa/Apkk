package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_sourceOfFunds_provided_card extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f16995o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16996a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16997b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16998c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16999d;

    /* renamed from: e, reason: collision with root package name */
    protected String f17000e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f17001f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f17002g;

    /* renamed from: h, reason: collision with root package name */
    protected String f17003h;

    /* renamed from: i, reason: collision with root package name */
    protected String f17004i;

    /* renamed from: j, reason: collision with root package name */
    protected String f17005j;

    /* renamed from: k, reason: collision with root package name */
    protected String f17006k;

    /* renamed from: l, reason: collision with root package name */
    protected String f17007l;

    /* renamed from: m, reason: collision with root package name */
    protected String f17008m;

    /* renamed from: n, reason: collision with root package name */
    protected Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry f17009n;

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card() {
        this(new u0(Sdtsdt_response_authorize_sourceOfFunds_provided_card.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16995o.get(str);
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Brand() {
        return this.f17003h;
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Expiry() {
        if (this.f17009n == null) {
            this.f17009n = new Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry(this.remoteHandle, this.context);
        }
        this.f16997b = (byte) 0;
        this.f16996a = (byte) 0;
        return this.f17009n;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Expiry_IsNull() {
        return this.f17009n == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Expiry_N() {
        return this.f16997b;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Fundingmethod() {
        return this.f17004i;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Issuer() {
        return this.f17005j;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Nameoncard() {
        return this.f17006k;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Number() {
        return this.f17007l;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Scheme() {
        return this.f17008m;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f17003h = "";
        this.f16996a = (byte) 1;
        this.f16997b = (byte) 1;
        this.f17004i = "";
        this.f17005j = "";
        this.f17006k = "";
        this.f17007l = "";
        this.f17008m = "";
        this.f17000e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f17002g = false;
        this.f17000e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16999d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f17000e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16998c = (short) 0;
                this.f17001f = false;
                if (d0.strcmp2(jVar.h0(), "brand")) {
                    this.f17003h = jVar.m0();
                    this.f17001f = true;
                    if (t02 > 0) {
                        this.f16998c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expiry")) {
                    if (this.f17009n == null) {
                        this.f17009n = new Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry(this.remoteHandle, this.context);
                    }
                    short readxml = this.f17009n.readxml(jVar, "expiry");
                    this.f17001f = true;
                    if (readxml > 0) {
                        this.f16998c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fundingMethod")) {
                    this.f17004i = jVar.m0();
                    this.f17001f = true;
                    if (t02 > 0) {
                        this.f16998c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "issuer")) {
                    this.f17005j = jVar.m0();
                    this.f17001f = true;
                    if (t02 > 0) {
                        this.f16998c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nameOnCard")) {
                    this.f17006k = jVar.m0();
                    this.f17001f = true;
                    if (t02 > 0) {
                        this.f16998c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "number")) {
                    this.f17007l = jVar.m0();
                    this.f17001f = true;
                    if (t02 > 0) {
                        this.f16998c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "scheme")) {
                    this.f17008m = jVar.m0();
                    this.f17001f = true;
                    if (t02 > 0) {
                        this.f16998c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f17001f) {
                    this.f16998c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16999d = (short) (this.f16999d + 1);
                if (this.f16998c == 0 || this.f17002g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f17000e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16999d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("brand", d0.trim(this.f17003h));
        b2.d j10 = b2.a.f5233a.j("", "sdt_response_authorize.sourceOfFunds.provided.card.expiry", dVar);
        Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry = this.f17009n;
        if (sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry != null) {
            sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry.sdttoentity(j10);
        }
        dVar.b("expiry", j10);
        dVar.b("fundingMethod", d0.trim(this.f17004i));
        dVar.b("issuer", d0.trim(this.f17005j));
        dVar.b("nameOnCard", d0.trim(this.f17006k));
        dVar.b("number", d0.trim(this.f17007l));
        dVar.b("scheme", d0.trim(this.f17008m));
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Brand(String str) {
        this.f16996a = (byte) 0;
        this.f17003h = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Expiry(Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry) {
        this.f16997b = (byte) 0;
        this.f16996a = (byte) 0;
        this.f17009n = sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Expiry_SetNull() {
        this.f16997b = (byte) 1;
        this.f17009n = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Fundingmethod(String str) {
        this.f16996a = (byte) 0;
        this.f17004i = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Issuer(String str) {
        this.f16996a = (byte) 0;
        this.f17005j = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Nameoncard(String str) {
        this.f16996a = (byte) 0;
        this.f17006k = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Number(String str) {
        this.f16996a = (byte) 0;
        this.f17007l = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_Scheme(String str) {
        this.f16996a = (byte) 0;
        this.f17008m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_sourceOfFunds_provided_card");
        this.f17009n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.sourceOfFunds.provided.card";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("brand", this.f17003h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f17009n != null) {
            this.f17009n.writexml(kVar, "expiry", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("fundingMethod", this.f17004i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("issuer", this.f17005j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nameOnCard", this.f17006k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("number", this.f17007l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("scheme", this.f17008m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_sourceOfFunds_provided_card");
        this.f17009n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("brand", this.f17003h, false, false);
        Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry = this.f17009n;
        if (sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry != null) {
            AddObjectProperty("expiry", sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry, false, false);
        }
        AddObjectProperty("fundingMethod", this.f17004i, false, false);
        AddObjectProperty("issuer", this.f17005j, false, false);
        AddObjectProperty("nameOnCard", this.f17006k, false, false);
        AddObjectProperty("number", this.f17007l, false, false);
        AddObjectProperty("scheme", this.f17008m, false, false);
    }
}
