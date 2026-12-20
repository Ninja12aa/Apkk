package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRequestCasoSF_articulosItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f10099j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10100a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10101b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10102c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10103d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10104e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10105f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10106g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10107h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10108i;

    public SdtRequestCasoSF_articulosItem() {
        this(new u0(SdtRequestCasoSF_articulosItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10099j.get(str);
    }

    public String getgxTv_SdtRequestCasoSF_articulosItem_Descripcion() {
        return this.f10108i;
    }

    public String getgxTv_SdtRequestCasoSF_articulosItem_Nombre() {
        return this.f10107h;
    }

    public String getgxTv_SdtRequestCasoSF_articulosItem_Sku() {
        return this.f10106g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10106g = "";
        this.f10100a = (byte) 1;
        this.f10107h = "";
        this.f10108i = "";
        this.f10103d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10105f = false;
        this.f10103d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10102c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10103d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10101b = (short) 0;
                this.f10104e = false;
                if (d0.strcmp2(jVar.h0(), "sku")) {
                    this.f10106g = jVar.m0();
                    this.f10104e = true;
                    if (t02 > 0) {
                        this.f10101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f10107h = jVar.m0();
                    this.f10104e = true;
                    if (t02 > 0) {
                        this.f10101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f10108i = jVar.m0();
                    this.f10104e = true;
                    if (t02 > 0) {
                        this.f10101b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10104e) {
                    this.f10101b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10102c = (short) (this.f10102c + 1);
                if (this.f10101b == 0 || this.f10105f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10103d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10102c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("sku", d0.trim(this.f10106g));
        dVar.b("nombre", d0.trim(this.f10107h));
        dVar.b("descripcion", d0.trim(this.f10108i));
    }

    public void setgxTv_SdtRequestCasoSF_articulosItem_Descripcion(String str) {
        this.f10100a = (byte) 0;
        this.f10108i = str;
    }

    public void setgxTv_SdtRequestCasoSF_articulosItem_Nombre(String str) {
        this.f10100a = (byte) 0;
        this.f10107h = str;
    }

    public void setgxTv_SdtRequestCasoSF_articulosItem_Sku(String str) {
        this.f10100a = (byte) 0;
        this.f10106g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RequestCasoSF.articulosItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("sku", this.f10106g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f10107h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f10108i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRequestCasoSF_articulosItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRequestCasoSF_articulosItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRequestCasoSF_articulosItem(u0 u0Var) {
        super(u0Var, "SdtRequestCasoSF_articulosItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("sku", this.f10106g, false, false);
        AddObjectProperty("nombre", this.f10107h, false, false);
        AddObjectProperty("descripcion", this.f10108i, false, false);
    }
}
