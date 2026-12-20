package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeyAuthorize_sourceOfFunds extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13603k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13604a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13605b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13606c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13607d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13608e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13609f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13610g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13611h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13612i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided f13613j;

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds() {
        this(new u0(SdtSDTRequestSafeKeyAuthorize_sourceOfFunds.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13603k.get(str);
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Provided() {
        if (this.f13613j == null) {
            this.f13613j = new SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided(this.remoteHandle, this.context);
        }
        this.f13605b = (byte) 0;
        this.f13604a = (byte) 0;
        return this.f13613j;
    }

    public boolean getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Provided_IsNull() {
        return this.f13613j == null;
    }

    public byte getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Provided_N() {
        return this.f13605b;
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Token() {
        return this.f13612i;
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Type() {
        return this.f13611h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13611h = "";
        this.f13604a = (byte) 1;
        this.f13612i = "";
        this.f13605b = (byte) 1;
        this.f13608e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13610g = false;
        this.f13608e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13607d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13608e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13606c = (short) 0;
                this.f13609f = false;
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f13611h = jVar.m0();
                    this.f13609f = true;
                    if (t02 > 0) {
                        this.f13606c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f13612i = jVar.m0();
                    this.f13609f = true;
                    if (t02 > 0) {
                        this.f13606c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "provided")) {
                    if (this.f13613j == null) {
                        this.f13613j = new SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided(this.remoteHandle, this.context);
                    }
                    short readxml = this.f13613j.readxml(jVar, "provided");
                    this.f13609f = true;
                    if (readxml > 0) {
                        this.f13606c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13609f) {
                    this.f13606c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13607d = (short) (this.f13607d + 1);
                if (this.f13606c == 0 || this.f13610g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13608e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13607d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Provided(SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided) {
        this.f13605b = (byte) 0;
        this.f13604a = (byte) 0;
        this.f13613j = sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Provided_SetNull() {
        this.f13605b = (byte) 1;
        this.f13613j = null;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Token(String str) {
        this.f13604a = (byte) 0;
        this.f13612i = str;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_Type(String str) {
        this.f13604a = (byte) 0;
        this.f13611h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeyAuthorize_sourceOfFunds");
        this.f13613j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeyAuthorize.sourceOfFunds";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("type", this.f13611h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f13612i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13613j != null) {
            this.f13613j.writexml(kVar, "provided", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeyAuthorize_sourceOfFunds");
        this.f13613j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("type", this.f13611h, false, false);
        AddObjectProperty("token", this.f13612i, false, false);
        SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided = this.f13613j;
        if (sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided != null) {
            AddObjectProperty("provided", sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided, false, false);
        }
    }
}
