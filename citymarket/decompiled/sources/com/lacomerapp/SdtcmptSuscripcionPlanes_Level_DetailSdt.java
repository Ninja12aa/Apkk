package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcmptSuscripcionPlanes_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15361i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15362a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15363b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15364c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15365d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15366e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15367f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15368g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f15369h;

    public SdtcmptSuscripcionPlanes_Level_DetailSdt() {
        this(new u0(SdtcmptSuscripcionPlanes_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15361i.get(str);
    }

    public h2.p getgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Csuscripciones() {
        if (this.f15369h == null) {
            this.f15369h = new h2.p(SdtcSuscripciones.class, "cSuscripciones", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15362a = (byte) 0;
        return this.f15369h;
    }

    public boolean getgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Csuscripciones_IsNull() {
        return this.f15369h == null;
    }

    public String getgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Gxprops_csuscripciones() {
        return this.f15365d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15365d = "";
        this.f15362a = (byte) 1;
        this.f15366e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15368g = false;
        this.f15366e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15364c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15366e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15363b = (short) 0;
                this.f15367f = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_csuscripciones")) {
                    this.f15365d = jVar.m0();
                    this.f15367f = true;
                    if (t02 > 0) {
                        this.f15363b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Csuscripciones")) {
                    if (this.f15369h == null) {
                        this.f15369h = new h2.p(SdtcSuscripciones.class, "cSuscripciones", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15369h.S(jVar, "Csuscripciones");
                    }
                    this.f15367f = true;
                    if (t02 > 0) {
                        this.f15363b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Csuscripciones")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15367f) {
                    this.f15363b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15364c = (short) (this.f15364c + 1);
                if (this.f15363b == 0 || this.f15368g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15366e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15364c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_csuscripciones", d0.trim(this.f15365d));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15369h != null) {
            for (int i10 = 0; i10 < this.f15369h.size(); i10++) {
                SdtcSuscripciones sdtcSuscripciones = (SdtcSuscripciones) this.f15369h.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "cSuscripciones", dVar, f10);
                sdtcSuscripciones.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Csuscripciones", f10);
    }

    public void setgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Csuscripciones(h2.p pVar) {
        this.f15362a = (byte) 0;
        this.f15369h = pVar;
    }

    public void setgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Csuscripciones_SetNull() {
        this.f15369h = null;
    }

    public void setgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Gxprops_csuscripciones(String str) {
        this.f15362a = (byte) 0;
        this.f15365d = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cmptSuscripcionPlanes_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_csuscripciones", this.f15365d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15369h != null) {
            this.f15369h.e0(kVar, "Csuscripciones", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.t();
    }

    public SdtcmptSuscripcionPlanes_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcmptSuscripcionPlanes_Level_DetailSdt");
        this.f15369h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcmptSuscripcionPlanes_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcmptSuscripcionPlanes_Level_DetailSdt");
        this.f15369h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_csuscripciones", this.f15365d, false, false);
        h2.p pVar = this.f15369h;
        if (pVar != null) {
            AddObjectProperty("Csuscripciones", pVar, false, false);
        }
    }
}
