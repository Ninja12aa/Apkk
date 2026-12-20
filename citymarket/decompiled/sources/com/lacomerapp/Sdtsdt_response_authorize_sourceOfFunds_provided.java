package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_sourceOfFunds_provided extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f16984k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16985a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16986b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16987c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16988d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16989e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16990f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16991g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16992h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16993i;

    /* renamed from: j, reason: collision with root package name */
    protected Sdtsdt_response_authorize_sourceOfFunds_provided_card f16994j;

    public Sdtsdt_response_authorize_sourceOfFunds_provided() {
        this(new u0(Sdtsdt_response_authorize_sourceOfFunds_provided.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16984k.get(str);
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Card() {
        if (this.f16994j == null) {
            this.f16994j = new Sdtsdt_response_authorize_sourceOfFunds_provided_card(this.remoteHandle, this.context);
        }
        this.f16985a = (byte) 0;
        this.f16986b = (byte) 0;
        return this.f16994j;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Card_IsNull() {
        return this.f16994j == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Card_N() {
        return this.f16985a;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Token() {
        return this.f16992h;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Type() {
        return this.f16993i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16985a = (byte) 1;
        this.f16986b = (byte) 1;
        this.f16992h = "";
        this.f16993i = "";
        this.f16989e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16991g = false;
        this.f16989e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16988d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16989e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16987c = (short) 0;
                this.f16990f = false;
                if (d0.strcmp2(jVar.h0(), "card")) {
                    if (this.f16994j == null) {
                        this.f16994j = new Sdtsdt_response_authorize_sourceOfFunds_provided_card(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16994j.readxml(jVar, "card");
                    this.f16990f = true;
                    if (readxml > 0) {
                        this.f16987c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f16992h = jVar.m0();
                    this.f16990f = true;
                    if (t02 > 0) {
                        this.f16987c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f16993i = jVar.m0();
                    this.f16990f = true;
                    if (t02 > 0) {
                        this.f16987c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16990f) {
                    this.f16987c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16988d = (short) (this.f16988d + 1);
                if (this.f16987c == 0 || this.f16991g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16989e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16988d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "sdt_response_authorize.sourceOfFunds.provided.card", dVar);
        Sdtsdt_response_authorize_sourceOfFunds_provided_card sdtsdt_response_authorize_sourceOfFunds_provided_card = this.f16994j;
        if (sdtsdt_response_authorize_sourceOfFunds_provided_card != null) {
            sdtsdt_response_authorize_sourceOfFunds_provided_card.sdttoentity(j10);
        }
        dVar.b("card", j10);
        dVar.b("token", d0.trim(this.f16992h));
        dVar.b("type", d0.trim(this.f16993i));
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Card(Sdtsdt_response_authorize_sourceOfFunds_provided_card sdtsdt_response_authorize_sourceOfFunds_provided_card) {
        this.f16985a = (byte) 0;
        this.f16986b = (byte) 0;
        this.f16994j = sdtsdt_response_authorize_sourceOfFunds_provided_card;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Card_SetNull() {
        this.f16985a = (byte) 1;
        this.f16994j = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Token(String str) {
        this.f16986b = (byte) 0;
        this.f16992h = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_Type(String str) {
        this.f16986b = (byte) 0;
        this.f16993i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_sourceOfFunds_provided");
        this.f16994j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.sourceOfFunds.provided";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f16994j != null) {
            this.f16994j.writexml(kVar, "card", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f16992h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", this.f16993i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_sourceOfFunds_provided");
        this.f16994j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_response_authorize_sourceOfFunds_provided_card sdtsdt_response_authorize_sourceOfFunds_provided_card = this.f16994j;
        if (sdtsdt_response_authorize_sourceOfFunds_provided_card != null) {
            AddObjectProperty("card", sdtsdt_response_authorize_sourceOfFunds_provided_card, false, false);
        }
        AddObjectProperty("token", this.f16992h, false, false);
        AddObjectProperty("type", this.f16993i, false, false);
    }
}
