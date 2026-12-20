package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13614i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13615a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13616b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13617c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13618d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13619e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13620f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13621g;

    /* renamed from: h, reason: collision with root package name */
    protected SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card f13622h;

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided() {
        this(new u0(SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13614i.get(str);
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_Card() {
        if (this.f13622h == null) {
            this.f13622h = new SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card(this.remoteHandle, this.context);
        }
        this.f13615a = (byte) 0;
        this.f13616b = (byte) 0;
        return this.f13622h;
    }

    public boolean getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_Card_IsNull() {
        return this.f13622h == null;
    }

    public byte getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_Card_N() {
        return this.f13615a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13615a = (byte) 1;
        this.f13616b = (byte) 1;
        this.f13619e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13621g = false;
        this.f13619e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13618d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13619e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13617c = (short) 0;
                this.f13620f = false;
                if (d0.strcmp2(jVar.h0(), "card")) {
                    if (this.f13622h == null) {
                        this.f13622h = new SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card(this.remoteHandle, this.context);
                    }
                    short readxml = this.f13622h.readxml(jVar, "card");
                    this.f13620f = true;
                    if (readxml > 0) {
                        this.f13617c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13620f) {
                    this.f13617c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13618d = (short) (this.f13618d + 1);
                if (this.f13617c == 0 || this.f13621g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13619e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13618d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_Card(SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card) {
        this.f13615a = (byte) 0;
        this.f13616b = (byte) 0;
        this.f13622h = sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_Card_SetNull() {
        this.f13615a = (byte) 1;
        this.f13622h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided");
        this.f13622h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeyAuthorize.sourceOfFunds.provided";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f13622h != null) {
            this.f13622h.writexml(kVar, "card", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided");
        this.f13622h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card = this.f13622h;
        if (sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card != null) {
            AddObjectProperty("card", sdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card, false, false);
        }
    }
}
