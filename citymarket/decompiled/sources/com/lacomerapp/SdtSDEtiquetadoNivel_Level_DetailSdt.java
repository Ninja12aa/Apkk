package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDEtiquetadoNivel_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f11455k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11456a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11457b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11458c;

    /* renamed from: d, reason: collision with root package name */
    protected String f11459d;

    /* renamed from: e, reason: collision with root package name */
    protected String f11460e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11461f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f11462g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f11463h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11464i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f11465j;

    public SdtSDEtiquetadoNivel_Level_DetailSdt() {
        this(new u0(SdtSDEtiquetadoNivel_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11455k.get(str);
    }

    public String getgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Gxdynprop() {
        return this.f11460e;
    }

    public String getgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Gxprops_sdtetiquetas() {
        return this.f11459d;
    }

    public String getgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Nivel() {
        return this.f11464i;
    }

    public h2.p getgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Sdtetiquetas() {
        if (this.f11465j == null) {
            this.f11465j = new h2.p(SdtSDTEtiquetas_SDTEtiquetasItem.class, "SDTEtiquetasItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11456a = (byte) 0;
        return this.f11465j;
    }

    public boolean getgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Sdtetiquetas_IsNull() {
        return this.f11465j == null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11459d = "";
        this.f11456a = (byte) 1;
        this.f11464i = "";
        this.f11460e = "";
        this.f11461f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11463h = false;
        this.f11461f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11458c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11461f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11457b = (short) 0;
                this.f11462g = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtetiquetas")) {
                    this.f11459d = jVar.m0();
                    this.f11462g = true;
                    if (t02 > 0) {
                        this.f11457b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtetiquetas")) {
                    if (this.f11465j == null) {
                        this.f11465j = new h2.p(SdtSDTEtiquetas_SDTEtiquetasItem.class, "SDTEtiquetasItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11465j.S(jVar, "Sdtetiquetas");
                    }
                    this.f11462g = true;
                    if (t02 > 0) {
                        this.f11457b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtetiquetas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Nivel")) {
                    this.f11464i = jVar.m0();
                    this.f11462g = true;
                    if (t02 > 0) {
                        this.f11457b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11460e = jVar.m0();
                    this.f11462g = true;
                    if (t02 > 0) {
                        this.f11457b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11462g) {
                    this.f11457b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11458c = (short) (this.f11458c + 1);
                if (this.f11457b == 0 || this.f11463h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11461f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11458c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtetiquetas", d0.trim(this.f11459d));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11465j != null) {
            for (int i10 = 0; i10 < this.f11465j.size(); i10++) {
                SdtSDTEtiquetas_SDTEtiquetasItem sdtSDTEtiquetas_SDTEtiquetasItem = (SdtSDTEtiquetas_SDTEtiquetasItem) this.f11465j.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTEtiquetas.SDTEtiquetasItem", dVar, f10);
                sdtSDTEtiquetas_SDTEtiquetasItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtetiquetas", f10);
        dVar.b("Nivel", d0.trim(this.f11464i));
        dVar.b("Gxdynprop", d0.trim(this.f11460e));
    }

    public void setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Gxdynprop(String str) {
        this.f11456a = (byte) 0;
        this.f11460e = str;
    }

    public void setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Gxprops_sdtetiquetas(String str) {
        this.f11456a = (byte) 0;
        this.f11459d = str;
    }

    public void setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Nivel(String str) {
        this.f11456a = (byte) 0;
        this.f11464i = str;
    }

    public void setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Sdtetiquetas(h2.p pVar) {
        this.f11456a = (byte) 0;
        this.f11465j = pVar;
    }

    public void setgxTv_SdtSDEtiquetadoNivel_Level_DetailSdt_Sdtetiquetas_SetNull() {
        this.f11465j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDEtiquetadoNivel_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtetiquetas", this.f11459d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11465j != null) {
            this.f11465j.e0(kVar, "Sdtetiquetas", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Nivel", this.f11464i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11460e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDEtiquetadoNivel_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDEtiquetadoNivel_Level_DetailSdt");
        this.f11465j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDEtiquetadoNivel_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDEtiquetadoNivel_Level_DetailSdt");
        this.f11465j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtetiquetas", this.f11459d, false, false);
        h2.p pVar = this.f11465j;
        if (pVar != null) {
            AddObjectProperty("Sdtetiquetas", pVar, false, false);
        }
        AddObjectProperty("Nivel", this.f11464i, false, false);
        AddObjectProperty("Gxdynprop", this.f11460e, false, false);
    }
}
