package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripciones extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16763i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16764a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16765b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16766c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16767d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16768e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16769f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16770g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f16771h;

    public Sdtsdt_Suscripciones() {
        this(new u0(Sdtsdt_Suscripciones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16763i.get(str);
    }

    public h2.p getgxTv_Sdtsdt_Suscripciones_Suscripciones() {
        if (this.f16771h == null) {
            this.f16771h = new h2.p(Sdtsdt_Suscripciones_suscripcionesItem.class, "sdt_Suscripciones.suscripcionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16764a = (byte) 0;
        this.f16765b = (byte) 0;
        return this.f16771h;
    }

    public boolean getgxTv_Sdtsdt_Suscripciones_Suscripciones_IsNull() {
        return this.f16771h == null;
    }

    public byte getgxTv_Sdtsdt_Suscripciones_Suscripciones_N() {
        return this.f16764a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16764a = (byte) 1;
        this.f16765b = (byte) 1;
        this.f16768e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16770g = false;
        this.f16768e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16767d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16768e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16766c = (short) 0;
                this.f16769f = false;
                if (d0.strcmp2(jVar.h0(), "suscripciones")) {
                    if (this.f16771h == null) {
                        this.f16771h = new h2.p(Sdtsdt_Suscripciones_suscripcionesItem.class, "sdt_Suscripciones.suscripcionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f16771h.T(jVar, "suscripciones", "suscripcionesItem");
                    }
                    this.f16769f = true;
                    if (t02 > 0) {
                        this.f16766c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "suscripciones")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f16769f) {
                    this.f16766c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16767d = (short) (this.f16767d + 1);
                if (this.f16766c == 0 || this.f16770g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16768e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16767d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_Suscripciones_Suscripciones(h2.p pVar) {
        this.f16764a = (byte) 0;
        this.f16765b = (byte) 0;
        this.f16771h = pVar;
    }

    public void setgxTv_Sdtsdt_Suscripciones_Suscripciones_SetNull() {
        this.f16764a = (byte) 1;
        this.f16771h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripciones";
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
        if (this.f16771h != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f16771h.f0(kVar, "suscripciones", str3, "suscripcionesItem", str3);
        }
        kVar.t();
    }

    public Sdtsdt_Suscripciones(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripciones");
        this.f16771h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_Suscripciones(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripciones");
        this.f16771h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f16771h;
        if (pVar != null) {
            AddObjectProperty("suscripciones", pVar, false, false);
        }
    }
}
