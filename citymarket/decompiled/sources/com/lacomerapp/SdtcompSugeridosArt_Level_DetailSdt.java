package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcompSugeridosArt_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f15413j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15414a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15415b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15416c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15417d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15418e;

    /* renamed from: f, reason: collision with root package name */
    protected String f15419f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15420g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15421h;

    /* renamed from: i, reason: collision with root package name */
    protected h2.p f15422i;

    public SdtcompSugeridosArt_Level_DetailSdt() {
        this(new u0(SdtcompSugeridosArt_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15413j.get(str);
    }

    public String getgxTv_SdtcompSugeridosArt_Level_DetailSdt_Gxdynprop() {
        return this.f15418e;
    }

    public String getgxTv_SdtcompSugeridosArt_Level_DetailSdt_Gxprops_sdtsugeridos() {
        return this.f15417d;
    }

    public h2.p getgxTv_SdtcompSugeridosArt_Level_DetailSdt_Sdtsugeridos() {
        if (this.f15422i == null) {
            this.f15422i = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15414a = (byte) 0;
        return this.f15422i;
    }

    public boolean getgxTv_SdtcompSugeridosArt_Level_DetailSdt_Sdtsugeridos_IsNull() {
        return this.f15422i == null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15417d = "";
        this.f15414a = (byte) 1;
        this.f15418e = "";
        this.f15419f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15421h = false;
        this.f15419f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15416c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15419f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15415b = (short) 0;
                this.f15420g = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtsugeridos")) {
                    this.f15417d = jVar.m0();
                    this.f15420g = true;
                    if (t02 > 0) {
                        this.f15415b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugeridos")) {
                    if (this.f15422i == null) {
                        this.f15422i = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15422i.S(jVar, "Sdtsugeridos");
                    }
                    this.f15420g = true;
                    if (t02 > 0) {
                        this.f15415b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugeridos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15418e = jVar.m0();
                    this.f15420g = true;
                    if (t02 > 0) {
                        this.f15415b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15420g) {
                    this.f15415b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15416c = (short) (this.f15416c + 1);
                if (this.f15415b == 0 || this.f15421h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15419f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15416c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtsugeridos", d0.trim(this.f15417d));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15422i != null) {
            for (int i10 = 0; i10 < this.f15422i.size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f15422i.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", dVar, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugeridos", f10);
        dVar.b("Gxdynprop", d0.trim(this.f15418e));
    }

    public void setgxTv_SdtcompSugeridosArt_Level_DetailSdt_Gxdynprop(String str) {
        this.f15414a = (byte) 0;
        this.f15418e = str;
    }

    public void setgxTv_SdtcompSugeridosArt_Level_DetailSdt_Gxprops_sdtsugeridos(String str) {
        this.f15414a = (byte) 0;
        this.f15417d = str;
    }

    public void setgxTv_SdtcompSugeridosArt_Level_DetailSdt_Sdtsugeridos(h2.p pVar) {
        this.f15414a = (byte) 0;
        this.f15422i = pVar;
    }

    public void setgxTv_SdtcompSugeridosArt_Level_DetailSdt_Sdtsugeridos_SetNull() {
        this.f15422i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "compSugeridosArt_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtsugeridos", this.f15417d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15422i != null) {
            this.f15422i.e0(kVar, "Sdtsugeridos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Gxdynprop", this.f15418e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcompSugeridosArt_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcompSugeridosArt_Level_DetailSdt");
        this.f15422i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcompSugeridosArt_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcompSugeridosArt_Level_DetailSdt");
        this.f15422i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtsugeridos", this.f15417d, false, false);
        h2.p pVar = this.f15422i;
        if (pVar != null) {
            AddObjectProperty("Sdtsugeridos", pVar, false, false);
        }
        AddObjectProperty("Gxdynprop", this.f15418e, false, false);
    }
}
