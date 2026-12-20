package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTeclado_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f14575k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14576a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14577b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14578c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14579d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14580e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14581f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14582g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14583h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14584i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14585j;

    public SdtSDTeclado_Level_DetailSdt() {
        this(new u0(SdtSDTeclado_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14575k.get(str);
    }

    public String getgxTv_SdtSDTeclado_Level_DetailSdt_Pgmname() {
        return this.f14579d;
    }

    public String getgxTv_SdtSDTeclado_Level_DetailSdt_Productocantidad() {
        return this.f14584i;
    }

    @k0
    public String getgxTv_SdtSDTeclado_Level_DetailSdt_Unidadimage() {
        return this.f14585j;
    }

    public String getgxTv_SdtSDTeclado_Level_DetailSdt_Unidadimage_gxi() {
        return this.f14583h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14585j = "";
        this.f14576a = (byte) 1;
        this.f14583h = "";
        this.f14584i = "";
        this.f14579d = "";
        this.f14580e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14582g = false;
        this.f14580e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14578c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14580e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14577b = (short) 0;
                this.f14581f = false;
                if (d0.strcmp2(jVar.h0(), "Unidadimage")) {
                    this.f14585j = jVar.m0();
                    this.f14581f = true;
                    if (t02 > 0) {
                        this.f14577b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Unidadimage_GXI")) {
                    this.f14583h = jVar.m0();
                    this.f14581f = true;
                    if (t02 > 0) {
                        this.f14577b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Productocantidad")) {
                    this.f14584i = jVar.m0();
                    this.f14581f = true;
                    if (t02 > 0) {
                        this.f14577b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14579d = jVar.m0();
                    this.f14581f = true;
                    if (t02 > 0) {
                        this.f14577b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14581f) {
                    this.f14577b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14578c = (short) (this.f14578c + 1);
                if (this.f14577b == 0 || this.f14582g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14580e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14578c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f14585j;
        dVar.b("Unidadimage", (str == null || str.length() != 0) ? d0.trim(this.f14585j) : h2.r.b(this.f14583h));
        dVar.b("Productocantidad", d0.trim(this.f14584i));
        dVar.b("Pgmname", d0.trim(this.f14579d));
    }

    public void setgxTv_SdtSDTeclado_Level_DetailSdt_Pgmname(String str) {
        this.f14576a = (byte) 0;
        this.f14579d = str;
    }

    public void setgxTv_SdtSDTeclado_Level_DetailSdt_Productocantidad(String str) {
        this.f14576a = (byte) 0;
        this.f14584i = str;
    }

    public void setgxTv_SdtSDTeclado_Level_DetailSdt_Unidadimage(String str) {
        this.f14576a = (byte) 0;
        this.f14585j = str;
    }

    public void setgxTv_SdtSDTeclado_Level_DetailSdt_Unidadimage_gxi(String str) {
        this.f14576a = (byte) 0;
        this.f14583h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTeclado_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Unidadimage", this.f14585j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Unidadimage_GXI", this.f14583h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Productocantidad", this.f14584i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14579d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDTeclado_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTeclado_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTeclado_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDTeclado_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Unidadimage", this.f14585j, false, false);
        AddObjectProperty("Unidadimage_GXI", this.f14583h, false, false);
        AddObjectProperty("Productocantidad", this.f14584i, false, false);
        AddObjectProperty("Pgmname", this.f14579d, false, false);
    }
}
