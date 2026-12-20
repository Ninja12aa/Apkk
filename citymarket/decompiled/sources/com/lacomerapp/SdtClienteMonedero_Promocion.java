package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtClienteMonedero_Promocion extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f9481j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9482a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9483b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9484c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9485d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9486e;

    /* renamed from: f, reason: collision with root package name */
    protected String f9487f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9488g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9489h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9490i;

    public SdtClienteMonedero_Promocion() {
        this(new u0(SdtClienteMonedero_Promocion.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtClienteMonedero_Promocion_Promocionid((short) d0.lval(dVar.k("PromocionId")));
        setgxTv_SdtClienteMonedero_Promocion_Promociondescripcion(dVar.k("PromocionDescripcion"));
        setgxTv_SdtClienteMonedero_Promocion_Timbres((short) d0.lval(dVar.k("Timbres")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9481j.get(str);
    }

    public String getgxTv_SdtClienteMonedero_Promocion_Promociondescripcion() {
        return this.f9490i;
    }

    public short getgxTv_SdtClienteMonedero_Promocion_Promocionid() {
        return this.f9483b;
    }

    public short getgxTv_SdtClienteMonedero_Promocion_Timbres() {
        return this.f9484c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9489h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9482a = (byte) 1;
        this.f9490i = "";
        this.f9487f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9489h = false;
        this.f9487f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9486e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9487f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9485d = (short) 0;
                this.f9488g = false;
                if (d0.strcmp2(jVar.h0(), "PromocionId")) {
                    this.f9483b = (short) getnumericvalue(jVar.m0());
                    this.f9488g = true;
                    if (t02 > 0) {
                        this.f9485d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PromocionDescripcion")) {
                    this.f9490i = jVar.m0();
                    this.f9488g = true;
                    if (t02 > 0) {
                        this.f9485d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbres")) {
                    this.f9484c = (short) getnumericvalue(jVar.m0());
                    this.f9488g = true;
                    if (t02 > 0) {
                        this.f9485d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9488g) {
                    this.f9485d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9486e = (short) (this.f9486e + 1);
                if (this.f9485d == 0 || this.f9489h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9487f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9486e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtClienteMonedero_Promocion_Promociondescripcion(String str) {
        this.f9482a = (byte) 0;
        this.f9490i = str;
    }

    public void setgxTv_SdtClienteMonedero_Promocion_Promocionid(short s10) {
        this.f9482a = (byte) 0;
        this.f9483b = s10;
    }

    public void setgxTv_SdtClienteMonedero_Promocion_Timbres(short s10) {
        this.f9482a = (byte) 0;
        this.f9484c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ClienteMonedero.Promocion";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("PromocionId", d0.trim(d0.str(this.f9483b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PromocionDescripcion", this.f9490i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Timbres", d0.trim(d0.str(this.f9484c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtClienteMonedero_Promocion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtClienteMonedero_Promocion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtClienteMonedero_Promocion(u0 u0Var) {
        super(u0Var, "SdtClienteMonedero_Promocion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PromocionId", Short.valueOf(this.f9483b), false, false);
        AddObjectProperty("PromocionDescripcion", this.f9490i, false, false);
        AddObjectProperty("Timbres", Short.valueOf(this.f9484c), false, false);
    }
}
