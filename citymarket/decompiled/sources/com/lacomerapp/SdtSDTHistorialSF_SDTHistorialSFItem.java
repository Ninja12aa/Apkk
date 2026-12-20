package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTHistorialSF_SDTHistorialSFItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12819j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12820a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12821b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12822c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12823d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12824e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12825f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12826g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12827h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12828i;

    public SdtSDTHistorialSF_SDTHistorialSFItem() {
        this(new u0(SdtSDTHistorialSF_SDTHistorialSFItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12819j.get(str);
    }

    public String getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion() {
        return this.f12828i;
    }

    public String getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel() {
        return this.f12826g;
    }

    public String getgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Tipoanterior() {
        return this.f12827h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12826g = "";
        this.f12820a = (byte) 1;
        this.f12827h = "";
        this.f12828i = "";
        this.f12823d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12825f = false;
        this.f12823d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12822c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12823d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12821b = (short) 0;
                this.f12824e = false;
                if (d0.strcmp2(jVar.h0(), "Nivel")) {
                    this.f12826g = jVar.m0();
                    this.f12824e = true;
                    if (t02 > 0) {
                        this.f12821b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoAnterior")) {
                    this.f12827h = jVar.m0();
                    this.f12824e = true;
                    if (t02 > 0) {
                        this.f12821b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcion")) {
                    this.f12828i = jVar.m0();
                    this.f12824e = true;
                    if (t02 > 0) {
                        this.f12821b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12824e) {
                    this.f12821b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12822c = (short) (this.f12822c + 1);
                if (this.f12821b == 0 || this.f12825f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12823d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12822c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Nivel", d0.trim(this.f12826g));
        dVar.b("TipoAnterior", d0.trim(this.f12827h));
        dVar.b("Descripcion", d0.trim(this.f12828i));
    }

    public void setgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Descripcion(String str) {
        this.f12820a = (byte) 0;
        this.f12828i = str;
    }

    public void setgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Nivel(String str) {
        this.f12820a = (byte) 0;
        this.f12826g = str;
    }

    public void setgxTv_SdtSDTHistorialSF_SDTHistorialSFItem_Tipoanterior(String str) {
        this.f12820a = (byte) 0;
        this.f12827h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTHistorialSF.SDTHistorialSFItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Nivel", this.f12826g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoAnterior", this.f12827h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Descripcion", this.f12828i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTHistorialSF_SDTHistorialSFItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTHistorialSF_SDTHistorialSFItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTHistorialSF_SDTHistorialSFItem(u0 u0Var) {
        super(u0Var, "SdtSDTHistorialSF_SDTHistorialSFItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Nivel", this.f12826g, false, false);
        AddObjectProperty("TipoAnterior", this.f12827h, false, false);
        AddObjectProperty("Descripcion", this.f12828i, false, false);
    }
}
