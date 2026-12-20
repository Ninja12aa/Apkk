package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTColonias_SDTColoniasItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f12387i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12388a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12389b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12390c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12391d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12392e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12393f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12394g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12395h;

    public SdtSDTColonias_SDTColoniasItem() {
        this(new u0(SdtSDTColonias_SDTColoniasItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12387i.get(str);
    }

    public String getgxTv_SdtSDTColonias_SDTColoniasItem_Descripcion() {
        return this.f12395h;
    }

    public String getgxTv_SdtSDTColonias_SDTColoniasItem_Dircid() {
        return this.f12394g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12394g = "";
        this.f12388a = (byte) 1;
        this.f12395h = "";
        this.f12391d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12393f = false;
        this.f12391d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12390c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12391d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12389b = (short) 0;
                this.f12392e = false;
                if (d0.strcmp2(jVar.h0(), "dircId")) {
                    this.f12394g = jVar.m0();
                    this.f12392e = true;
                    if (t02 > 0) {
                        this.f12389b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f12395h = jVar.m0();
                    this.f12392e = true;
                    if (t02 > 0) {
                        this.f12389b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12392e) {
                    this.f12389b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12390c = (short) (this.f12390c + 1);
                if (this.f12389b == 0 || this.f12393f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12391d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12390c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("dircId", d0.trim(this.f12394g));
        dVar.b("descripcion", d0.trim(this.f12395h));
    }

    public void setgxTv_SdtSDTColonias_SDTColoniasItem_Descripcion(String str) {
        this.f12388a = (byte) 0;
        this.f12395h = str;
    }

    public void setgxTv_SdtSDTColonias_SDTColoniasItem_Dircid(String str) {
        this.f12388a = (byte) 0;
        this.f12394g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTColonias.SDTColoniasItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("dircId", this.f12394g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f12395h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTColonias_SDTColoniasItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTColonias_SDTColoniasItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTColonias_SDTColoniasItem(u0 u0Var) {
        super(u0Var, "SdtSDTColonias_SDTColoniasItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("dircId", this.f12394g, false, false);
        AddObjectProperty("descripcion", this.f12395h, false, false);
    }
}
