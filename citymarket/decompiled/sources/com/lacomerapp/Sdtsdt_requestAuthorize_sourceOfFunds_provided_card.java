package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_requestAuthorize_sourceOfFunds_provided_card extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f16913j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16914a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16915b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16916c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16917d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16918e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16919f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16920g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16921h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16922i;

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided_card() {
        this(new u0(Sdtsdt_requestAuthorize_sourceOfFunds_provided_card.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16913j.get(str);
    }

    public String getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_card_Nameoncard() {
        return this.f16921h;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_card_Nameoncard_N() {
        return this.f16914a;
    }

    public String getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_card_Securitycode() {
        return this.f16922i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16921h = "";
        this.f16914a = (byte) 1;
        this.f16915b = (byte) 1;
        this.f16922i = "";
        this.f16918e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16920g = false;
        this.f16918e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16917d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16918e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16916c = (short) 0;
                this.f16919f = false;
                if (d0.strcmp2(jVar.h0(), "nameOnCard")) {
                    this.f16921h = jVar.m0();
                    this.f16919f = true;
                    if (t02 > 0) {
                        this.f16916c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "securityCode")) {
                    this.f16922i = jVar.m0();
                    this.f16919f = true;
                    if (t02 > 0) {
                        this.f16916c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16919f) {
                    this.f16916c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16917d = (short) (this.f16917d + 1);
                if (this.f16916c == 0 || this.f16920g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16918e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16917d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_card_Nameoncard(String str) {
        this.f16914a = (byte) 0;
        this.f16915b = (byte) 0;
        this.f16921h = str;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_card_Securitycode(String str) {
        this.f16915b = (byte) 0;
        this.f16922i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided_card(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_requestAuthorize_sourceOfFunds_provided_card");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_requestAuthorize.sourceOfFunds.provided.card";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("nameOnCard", this.f16921h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("securityCode", this.f16922i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided_card(u0 u0Var) {
        super(u0Var, "Sdtsdt_requestAuthorize_sourceOfFunds_provided_card");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f16914a != 1) {
            AddObjectProperty("nameOnCard", this.f16921h, false, false);
        }
        AddObjectProperty("securityCode", this.f16922i, false, false);
    }
}
