package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_requestAuthorize_sourceOfFunds extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f16893k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16894a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16895b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16896c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16897d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16898e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16899f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16900g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16901h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16902i;

    /* renamed from: j, reason: collision with root package name */
    protected Sdtsdt_requestAuthorize_sourceOfFunds_provided f16903j;

    public Sdtsdt_requestAuthorize_sourceOfFunds() {
        this(new u0(Sdtsdt_requestAuthorize_sourceOfFunds.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16893k.get(str);
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Provided() {
        if (this.f16903j == null) {
            this.f16903j = new Sdtsdt_requestAuthorize_sourceOfFunds_provided(this.remoteHandle, this.context);
        }
        this.f16895b = (byte) 0;
        this.f16894a = (byte) 0;
        return this.f16903j;
    }

    public boolean getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Provided_IsNull() {
        return this.f16903j == null;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Provided_N() {
        return this.f16895b;
    }

    public String getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Token() {
        return this.f16902i;
    }

    public String getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Type() {
        return this.f16901h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16901h = "";
        this.f16894a = (byte) 1;
        this.f16902i = "";
        this.f16895b = (byte) 1;
        this.f16898e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16900g = false;
        this.f16898e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16897d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16898e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16896c = (short) 0;
                this.f16899f = false;
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f16901h = jVar.m0();
                    this.f16899f = true;
                    if (t02 > 0) {
                        this.f16896c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f16902i = jVar.m0();
                    this.f16899f = true;
                    if (t02 > 0) {
                        this.f16896c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "provided")) {
                    if (this.f16903j == null) {
                        this.f16903j = new Sdtsdt_requestAuthorize_sourceOfFunds_provided(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16903j.readxml(jVar, "provided");
                    this.f16899f = true;
                    if (readxml > 0) {
                        this.f16896c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16899f) {
                    this.f16896c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16897d = (short) (this.f16897d + 1);
                if (this.f16896c == 0 || this.f16900g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16898e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16897d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Provided(Sdtsdt_requestAuthorize_sourceOfFunds_provided sdtsdt_requestAuthorize_sourceOfFunds_provided) {
        this.f16895b = (byte) 0;
        this.f16894a = (byte) 0;
        this.f16903j = sdtsdt_requestAuthorize_sourceOfFunds_provided;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Provided_SetNull() {
        this.f16895b = (byte) 1;
        this.f16903j = null;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Token(String str) {
        this.f16894a = (byte) 0;
        this.f16902i = str;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_Type(String str) {
        this.f16894a = (byte) 0;
        this.f16901h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_requestAuthorize_sourceOfFunds");
        this.f16903j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_requestAuthorize.sourceOfFunds";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("type", this.f16901h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f16902i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16903j != null) {
            this.f16903j.writexml(kVar, "provided", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds(u0 u0Var) {
        super(u0Var, "Sdtsdt_requestAuthorize_sourceOfFunds");
        this.f16903j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("type", this.f16901h, false, false);
        AddObjectProperty("token", this.f16902i, false, false);
        Sdtsdt_requestAuthorize_sourceOfFunds_provided sdtsdt_requestAuthorize_sourceOfFunds_provided = this.f16903j;
        if (sdtsdt_requestAuthorize_sourceOfFunds_provided != null) {
            AddObjectProperty("provided", sdtsdt_requestAuthorize_sourceOfFunds_provided, false, false);
        }
    }
}
