package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_sourceOfFunds extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16975i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16976a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16977b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16978c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16979d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16980e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16981f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16982g;

    /* renamed from: h, reason: collision with root package name */
    protected Sdtsdt_response_authorize_sourceOfFunds_provided f16983h;

    public Sdtsdt_response_authorize_sourceOfFunds() {
        this(new u0(Sdtsdt_response_authorize_sourceOfFunds.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16975i.get(str);
    }

    public Sdtsdt_response_authorize_sourceOfFunds_provided getgxTv_Sdtsdt_response_authorize_sourceOfFunds_Provided() {
        if (this.f16983h == null) {
            this.f16983h = new Sdtsdt_response_authorize_sourceOfFunds_provided(this.remoteHandle, this.context);
        }
        this.f16976a = (byte) 0;
        this.f16977b = (byte) 0;
        return this.f16983h;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_sourceOfFunds_Provided_IsNull() {
        return this.f16983h == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_sourceOfFunds_Provided_N() {
        return this.f16976a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16976a = (byte) 1;
        this.f16977b = (byte) 1;
        this.f16980e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16982g = false;
        this.f16980e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16979d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16980e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16978c = (short) 0;
                this.f16981f = false;
                if (d0.strcmp2(jVar.h0(), "provided")) {
                    if (this.f16983h == null) {
                        this.f16983h = new Sdtsdt_response_authorize_sourceOfFunds_provided(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16983h.readxml(jVar, "provided");
                    this.f16981f = true;
                    if (readxml > 0) {
                        this.f16978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16981f) {
                    this.f16978c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16979d = (short) (this.f16979d + 1);
                if (this.f16978c == 0 || this.f16982g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16980e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16979d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "sdt_response_authorize.sourceOfFunds.provided", dVar);
        Sdtsdt_response_authorize_sourceOfFunds_provided sdtsdt_response_authorize_sourceOfFunds_provided = this.f16983h;
        if (sdtsdt_response_authorize_sourceOfFunds_provided != null) {
            sdtsdt_response_authorize_sourceOfFunds_provided.sdttoentity(j10);
        }
        dVar.b("provided", j10);
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_Provided(Sdtsdt_response_authorize_sourceOfFunds_provided sdtsdt_response_authorize_sourceOfFunds_provided) {
        this.f16976a = (byte) 0;
        this.f16977b = (byte) 0;
        this.f16983h = sdtsdt_response_authorize_sourceOfFunds_provided;
    }

    public void setgxTv_Sdtsdt_response_authorize_sourceOfFunds_Provided_SetNull() {
        this.f16976a = (byte) 1;
        this.f16983h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_sourceOfFunds(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_sourceOfFunds");
        this.f16983h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.sourceOfFunds";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f16983h != null) {
            this.f16983h.writexml(kVar, "provided", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_sourceOfFunds(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_sourceOfFunds");
        this.f16983h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_response_authorize_sourceOfFunds_provided sdtsdt_response_authorize_sourceOfFunds_provided = this.f16983h;
        if (sdtsdt_response_authorize_sourceOfFunds_provided != null) {
            AddObjectProperty("provided", sdtsdt_response_authorize_sourceOfFunds_provided, false, false);
        }
    }
}
