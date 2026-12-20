package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTImagenesArticulo_SDTImagenesArticuloItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12870j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12871a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12872b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12873c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12874d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12875e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12876f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12877g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12878h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12879i;

    public SdtSDTImagenesArticulo_SDTImagenesArticuloItem() {
        this(new u0(SdtSDTImagenesArticulo_SDTImagenesArticuloItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Imagen(dVar.k("Imagen"));
        setgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Url(dVar.k("URL"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12870j.get(str);
    }

    @k0
    public String getgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Imagen() {
        return this.f12879i;
    }

    public String getgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Imagen_gxi() {
        return this.f12877g;
    }

    public String getgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Url() {
        return this.f12878h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12879i = "";
        this.f12871a = (byte) 1;
        this.f12877g = "";
        this.f12878h = "";
        this.f12874d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12876f = false;
        this.f12874d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12873c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12874d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12872b = (short) 0;
                this.f12875e = false;
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f12879i = jVar.m0();
                    this.f12875e = true;
                    if (t02 > 0) {
                        this.f12872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f12877g = jVar.m0();
                    this.f12875e = true;
                    if (t02 > 0) {
                        this.f12872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "URL")) {
                    this.f12878h = jVar.m0();
                    this.f12875e = true;
                    if (t02 > 0) {
                        this.f12872b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12875e) {
                    this.f12872b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12873c = (short) (this.f12873c + 1);
                if (this.f12872b == 0 || this.f12876f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12874d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12873c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f12879i;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f12879i) : h2.r.b(this.f12877g));
        dVar.b("URL", d0.trim(this.f12878h));
    }

    public void setgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Imagen(String str) {
        this.f12871a = (byte) 0;
        this.f12879i = str;
    }

    public void setgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Imagen_gxi(String str) {
        this.f12871a = (byte) 0;
        this.f12877g = str;
    }

    public void setgxTv_SdtSDTImagenesArticulo_SDTImagenesArticuloItem_Url(String str) {
        this.f12871a = (byte) 0;
        this.f12878h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTImagenesArticulo.SDTImagenesArticuloItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Imagen", this.f12879i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f12877g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("URL", this.f12878h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTImagenesArticulo_SDTImagenesArticuloItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTImagenesArticulo_SDTImagenesArticuloItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTImagenesArticulo_SDTImagenesArticuloItem(u0 u0Var) {
        super(u0Var, "SdtSDTImagenesArticulo_SDTImagenesArticuloItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Imagen", this.f12879i, false, false);
        AddObjectProperty("Imagen_GXI", this.f12877g, false, false);
        AddObjectProperty("URL", this.f12878h, false, false);
    }
}
