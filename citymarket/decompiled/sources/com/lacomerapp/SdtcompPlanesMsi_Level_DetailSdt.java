package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcompPlanesMsi_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15404i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15405a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15406b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15407c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15408d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15409e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15410f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15411g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f15412h;

    public SdtcompPlanesMsi_Level_DetailSdt() {
        this(new u0(SdtcompPlanesMsi_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15404i.get(str);
    }

    public String getgxTv_SdtcompPlanesMsi_Level_DetailSdt_Gxprops_sdtplanesmsi() {
        return this.f15408d;
    }

    public h2.p getgxTv_SdtcompPlanesMsi_Level_DetailSdt_Sdtplanesmsi() {
        if (this.f15412h == null) {
            this.f15412h = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15405a = (byte) 0;
        return this.f15412h;
    }

    public boolean getgxTv_SdtcompPlanesMsi_Level_DetailSdt_Sdtplanesmsi_IsNull() {
        return this.f15412h == null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15408d = "";
        this.f15405a = (byte) 1;
        this.f15409e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15411g = false;
        this.f15409e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15407c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15409e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15406b = (short) 0;
                this.f15410f = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtplanesmsi")) {
                    this.f15408d = jVar.m0();
                    this.f15410f = true;
                    if (t02 > 0) {
                        this.f15406b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtplanesmsi")) {
                    if (this.f15412h == null) {
                        this.f15412h = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15412h.S(jVar, "Sdtplanesmsi");
                    }
                    this.f15410f = true;
                    if (t02 > 0) {
                        this.f15406b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtplanesmsi")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15410f) {
                    this.f15406b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15407c = (short) (this.f15407c + 1);
                if (this.f15406b == 0 || this.f15411g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15409e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15407c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtplanesmsi", d0.trim(this.f15408d));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15412h != null) {
            for (int i10 = 0; i10 < this.f15412h.size(); i10++) {
                SdtsdtPlanesMSI_sdtPlanesMSIItem sdtsdtPlanesMSI_sdtPlanesMSIItem = (SdtsdtPlanesMSI_sdtPlanesMSIItem) this.f15412h.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPlanesMSI.sdtPlanesMSIItem", dVar, f10);
                sdtsdtPlanesMSI_sdtPlanesMSIItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtplanesmsi", f10);
    }

    public void setgxTv_SdtcompPlanesMsi_Level_DetailSdt_Gxprops_sdtplanesmsi(String str) {
        this.f15405a = (byte) 0;
        this.f15408d = str;
    }

    public void setgxTv_SdtcompPlanesMsi_Level_DetailSdt_Sdtplanesmsi(h2.p pVar) {
        this.f15405a = (byte) 0;
        this.f15412h = pVar;
    }

    public void setgxTv_SdtcompPlanesMsi_Level_DetailSdt_Sdtplanesmsi_SetNull() {
        this.f15412h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "compPlanesMsi_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtplanesmsi", this.f15408d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15412h != null) {
            this.f15412h.e0(kVar, "Sdtplanesmsi", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.t();
    }

    public SdtcompPlanesMsi_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcompPlanesMsi_Level_DetailSdt");
        this.f15412h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcompPlanesMsi_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcompPlanesMsi_Level_DetailSdt");
        this.f15412h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtplanesmsi", this.f15408d, false, false);
        h2.p pVar = this.f15412h;
        if (pVar != null) {
            AddObjectProperty("Sdtplanesmsi", pVar, false, false);
        }
    }
}
