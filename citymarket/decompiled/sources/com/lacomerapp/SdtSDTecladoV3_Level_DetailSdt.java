package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTecladoV3_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f14564k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14565a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14566b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14567c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14568d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14569e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14570f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14571g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14572h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14573i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14574j;

    public SdtSDTecladoV3_Level_DetailSdt() {
        this(new u0(SdtSDTecladoV3_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14564k.get(str);
    }

    public String getgxTv_SdtSDTecladoV3_Level_DetailSdt_Pgmname() {
        return this.f14568d;
    }

    public String getgxTv_SdtSDTecladoV3_Level_DetailSdt_Productocantidad() {
        return this.f14573i;
    }

    @k0
    public String getgxTv_SdtSDTecladoV3_Level_DetailSdt_Unidadimage() {
        return this.f14574j;
    }

    public String getgxTv_SdtSDTecladoV3_Level_DetailSdt_Unidadimage_gxi() {
        return this.f14572h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14574j = "";
        this.f14565a = (byte) 1;
        this.f14572h = "";
        this.f14573i = "";
        this.f14568d = "";
        this.f14569e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14571g = false;
        this.f14569e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14567c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14569e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14566b = (short) 0;
                this.f14570f = false;
                if (d0.strcmp2(jVar.h0(), "Unidadimage")) {
                    this.f14574j = jVar.m0();
                    this.f14570f = true;
                    if (t02 > 0) {
                        this.f14566b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Unidadimage_GXI")) {
                    this.f14572h = jVar.m0();
                    this.f14570f = true;
                    if (t02 > 0) {
                        this.f14566b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Productocantidad")) {
                    this.f14573i = jVar.m0();
                    this.f14570f = true;
                    if (t02 > 0) {
                        this.f14566b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14568d = jVar.m0();
                    this.f14570f = true;
                    if (t02 > 0) {
                        this.f14566b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14570f) {
                    this.f14566b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14567c = (short) (this.f14567c + 1);
                if (this.f14566b == 0 || this.f14571g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14569e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14567c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f14574j;
        dVar.b("Unidadimage", (str == null || str.length() != 0) ? d0.trim(this.f14574j) : h2.r.b(this.f14572h));
        dVar.b("Productocantidad", d0.trim(this.f14573i));
        dVar.b("Pgmname", d0.trim(this.f14568d));
    }

    public void setgxTv_SdtSDTecladoV3_Level_DetailSdt_Pgmname(String str) {
        this.f14565a = (byte) 0;
        this.f14568d = str;
    }

    public void setgxTv_SdtSDTecladoV3_Level_DetailSdt_Productocantidad(String str) {
        this.f14565a = (byte) 0;
        this.f14573i = str;
    }

    public void setgxTv_SdtSDTecladoV3_Level_DetailSdt_Unidadimage(String str) {
        this.f14565a = (byte) 0;
        this.f14574j = str;
    }

    public void setgxTv_SdtSDTecladoV3_Level_DetailSdt_Unidadimage_gxi(String str) {
        this.f14565a = (byte) 0;
        this.f14572h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTecladoV3_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Unidadimage", this.f14574j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Unidadimage_GXI", this.f14572h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Productocantidad", this.f14573i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14568d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDTecladoV3_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTecladoV3_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTecladoV3_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDTecladoV3_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Unidadimage", this.f14574j, false, false);
        AddObjectProperty("Unidadimage_GXI", this.f14572h, false, false);
        AddObjectProperty("Productocantidad", this.f14573i, false, false);
        AddObjectProperty("Pgmname", this.f14568d, false, false);
    }
}
