package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f17010i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f17011a;

    /* renamed from: b, reason: collision with root package name */
    protected short f17012b;

    /* renamed from: c, reason: collision with root package name */
    protected short f17013c;

    /* renamed from: d, reason: collision with root package name */
    protected String f17014d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f17015e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f17016f;

    /* renamed from: g, reason: collision with root package name */
    protected String f17017g;

    /* renamed from: h, reason: collision with root package name */
    protected String f17018h;

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry() {
        this(new u0(Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f17010i.get(str);
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry_Month() {
        return this.f17017g;
    }

    public String getgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry_Year() {
        return this.f17018h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f17017g = "";
        this.f17011a = (byte) 1;
        this.f17018h = "";
        this.f17014d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f17016f = false;
        this.f17014d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f17013c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f17014d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f17012b = (short) 0;
                this.f17015e = false;
                if (d0.strcmp2(jVar.h0(), "month")) {
                    this.f17017g = jVar.m0();
                    this.f17015e = true;
                    if (t02 > 0) {
                        this.f17012b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "year")) {
                    this.f17018h = jVar.m0();
                    this.f17015e = true;
                    if (t02 > 0) {
                        this.f17012b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f17015e) {
                    this.f17012b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f17013c = (short) (this.f17013c + 1);
                if (this.f17012b == 0 || this.f17016f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f17014d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f17013c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("month", d0.trim(this.f17017g));
        dVar.b("year", d0.trim(this.f17018h));
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry_Month(String str) {
        this.f17011a = (byte) 0;
        this.f17017g = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry_Year(String str) {
        this.f17011a = (byte) 0;
        this.f17018h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.sourceOfFunds.provided.card.expiry";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("month", this.f17017g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("year", this.f17018h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_sourceOfFunds_provided_card_expiry");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("month", this.f17017g, false, false);
        AddObjectProperty("year", this.f17018h, false, false);
    }
}
