package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtBitacora extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f15736k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15737a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15738b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15739c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15740d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15741e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15742f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15743g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15744h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15745i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15746j;

    public SdtsdtBitacora() {
        this(new u0(SdtsdtBitacora.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15736k.get(str);
    }

    public String getgxTv_SdtsdtBitacora_Accion() {
        return this.f15746j;
    }

    public String getgxTv_SdtsdtBitacora_Autbinw() {
        return this.f15745i;
    }

    public String getgxTv_SdtsdtBitacora_Comentario() {
        return this.f15744h;
    }

    public String getgxTv_SdtsdtBitacora_Logpanel() {
        return this.f15740d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15745i = "";
        this.f15737a = (byte) 1;
        this.f15740d = "";
        this.f15746j = "";
        this.f15744h = "";
        this.f15741e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15743g = false;
        this.f15741e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15739c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15741e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15738b = (short) 0;
                this.f15742f = false;
                if (d0.strcmp2(jVar.h0(), "AutBinw")) {
                    this.f15745i = jVar.m0();
                    this.f15742f = true;
                    if (t02 > 0) {
                        this.f15738b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LogPanel")) {
                    this.f15740d = jVar.m0();
                    this.f15742f = true;
                    if (t02 > 0) {
                        this.f15738b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Accion")) {
                    this.f15746j = jVar.m0();
                    this.f15742f = true;
                    if (t02 > 0) {
                        this.f15738b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Comentario")) {
                    this.f15744h = jVar.m0();
                    this.f15742f = true;
                    if (t02 > 0) {
                        this.f15738b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15742f) {
                    this.f15738b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15739c = (short) (this.f15739c + 1);
                if (this.f15738b == 0 || this.f15743g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15741e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15739c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtBitacora_Accion(String str) {
        this.f15737a = (byte) 0;
        this.f15746j = str;
    }

    public void setgxTv_SdtsdtBitacora_Autbinw(String str) {
        this.f15737a = (byte) 0;
        this.f15745i = str;
    }

    public void setgxTv_SdtsdtBitacora_Comentario(String str) {
        this.f15737a = (byte) 0;
        this.f15744h = str;
    }

    public void setgxTv_SdtsdtBitacora_Logpanel(String str) {
        this.f15737a = (byte) 0;
        this.f15740d = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtBitacora";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("AutBinw", this.f15745i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("LogPanel", this.f15740d);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Accion", this.f15746j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Comentario", this.f15744h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtBitacora(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtBitacora");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtBitacora(u0 u0Var) {
        super(u0Var, "SdtsdtBitacora");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("AutBinw", this.f15745i, false, false);
        AddObjectProperty("LogPanel", this.f15740d, false, false);
        AddObjectProperty("Accion", this.f15746j, false, false);
        AddObjectProperty("Comentario", this.f15744h, false, false);
    }
}
