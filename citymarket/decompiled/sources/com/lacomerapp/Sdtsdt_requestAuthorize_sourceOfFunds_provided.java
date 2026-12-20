package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_requestAuthorize_sourceOfFunds_provided extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16904i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16905a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16906b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16907c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16908d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16909e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16910f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16911g;

    /* renamed from: h, reason: collision with root package name */
    protected Sdtsdt_requestAuthorize_sourceOfFunds_provided_card f16912h;

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided() {
        this(new u0(Sdtsdt_requestAuthorize_sourceOfFunds_provided.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16904i.get(str);
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided_card getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_Card() {
        if (this.f16912h == null) {
            this.f16912h = new Sdtsdt_requestAuthorize_sourceOfFunds_provided_card(this.remoteHandle, this.context);
        }
        this.f16905a = (byte) 0;
        this.f16906b = (byte) 0;
        return this.f16912h;
    }

    public boolean getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_Card_IsNull() {
        return this.f16912h == null;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_Card_N() {
        return this.f16905a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16905a = (byte) 1;
        this.f16906b = (byte) 1;
        this.f16909e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16911g = false;
        this.f16909e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16908d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16909e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16907c = (short) 0;
                this.f16910f = false;
                if (d0.strcmp2(jVar.h0(), "card")) {
                    if (this.f16912h == null) {
                        this.f16912h = new Sdtsdt_requestAuthorize_sourceOfFunds_provided_card(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16912h.readxml(jVar, "card");
                    this.f16910f = true;
                    if (readxml > 0) {
                        this.f16907c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16910f) {
                    this.f16907c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16908d = (short) (this.f16908d + 1);
                if (this.f16907c == 0 || this.f16911g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16909e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16908d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_Card(Sdtsdt_requestAuthorize_sourceOfFunds_provided_card sdtsdt_requestAuthorize_sourceOfFunds_provided_card) {
        this.f16905a = (byte) 0;
        this.f16906b = (byte) 0;
        this.f16912h = sdtsdt_requestAuthorize_sourceOfFunds_provided_card;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_sourceOfFunds_provided_Card_SetNull() {
        this.f16905a = (byte) 1;
        this.f16912h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_requestAuthorize_sourceOfFunds_provided");
        this.f16912h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_requestAuthorize.sourceOfFunds.provided";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f16912h != null) {
            this.f16912h.writexml(kVar, "card", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds_provided(u0 u0Var) {
        super(u0Var, "Sdtsdt_requestAuthorize_sourceOfFunds_provided");
        this.f16912h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_requestAuthorize_sourceOfFunds_provided_card sdtsdt_requestAuthorize_sourceOfFunds_provided_card = this.f16912h;
        if (sdtsdt_requestAuthorize_sourceOfFunds_provided_card != null) {
            AddObjectProperty("card", sdtsdt_requestAuthorize_sourceOfFunds_provided_card, false, false);
        }
    }
}
