package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtClienteMonedero extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9470k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9471a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9472b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9473c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9474d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f9475e;

    /* renamed from: f, reason: collision with root package name */
    protected String f9476f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9477g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9478h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9479i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f9480j;

    public SdtClienteMonedero() {
        this(new u0(SdtClienteMonedero.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtClienteMonedero_Monedero(dVar.k("Monedero"));
        setgxTv_SdtClienteMonedero_Pesos(h2.k.f(dVar.k("Pesos")));
        List<b2.d> list = (List) dVar.a("Promociones");
        if (list != null) {
            this.f9480j = getgxTv_SdtClienteMonedero_Promociones();
            for (b2.d dVar2 : list) {
                SdtClienteMonedero_Promocion sdtClienteMonedero_Promocion = new SdtClienteMonedero_Promocion();
                sdtClienteMonedero_Promocion.entitytosdt(dVar2);
                this.f9480j.add(sdtClienteMonedero_Promocion);
            }
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9470k.get(str);
    }

    public String getgxTv_SdtClienteMonedero_Monedero() {
        return this.f9479i;
    }

    public BigDecimal getgxTv_SdtClienteMonedero_Pesos() {
        return this.f9475e;
    }

    public h2.p getgxTv_SdtClienteMonedero_Promociones() {
        if (this.f9480j == null) {
            this.f9480j = new h2.p(SdtClienteMonedero_Promocion.class, "ClienteMonedero.Promocion", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f9472b = (byte) 0;
        this.f9471a = (byte) 0;
        return this.f9480j;
    }

    public boolean getgxTv_SdtClienteMonedero_Promociones_IsNull() {
        return this.f9480j == null;
    }

    public byte getgxTv_SdtClienteMonedero_Promociones_N() {
        return this.f9472b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9479i = "";
        this.f9471a = (byte) 1;
        this.f9475e = h2.k.f28513a;
        this.f9472b = (byte) 1;
        this.f9476f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9478h = false;
        this.f9476f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9474d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9476f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9473c = (short) 0;
                this.f9477g = false;
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.f9479i = jVar.m0();
                    this.f9477g = true;
                    if (t02 > 0) {
                        this.f9473c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pesos")) {
                    this.f9475e = h2.k.f(jVar.m0());
                    this.f9477g = true;
                    if (t02 > 0) {
                        this.f9473c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promociones")) {
                    if (this.f9480j == null) {
                        this.f9480j = new h2.p(SdtClienteMonedero_Promocion.class, "ClienteMonedero.Promocion", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f9480j.T(jVar, "Promociones", "Promocion");
                    }
                    this.f9477g = true;
                    if (t02 > 0) {
                        this.f9473c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Promociones")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f9477g) {
                    this.f9473c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9474d = (short) (this.f9474d + 1);
                if (this.f9473c == 0 || this.f9478h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9476f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9474d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtClienteMonedero_Monedero(String str) {
        this.f9471a = (byte) 0;
        this.f9479i = str;
    }

    public void setgxTv_SdtClienteMonedero_Pesos(BigDecimal bigDecimal) {
        this.f9471a = (byte) 0;
        this.f9475e = bigDecimal;
    }

    public void setgxTv_SdtClienteMonedero_Promociones(h2.p pVar) {
        this.f9472b = (byte) 0;
        this.f9471a = (byte) 0;
        this.f9480j = pVar;
    }

    public void setgxTv_SdtClienteMonedero_Promociones_SetNull() {
        this.f9472b = (byte) 1;
        this.f9480j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ClienteMonedero";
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
        kVar.s("Monedero", this.f9479i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Pesos", d0.trim(d0.strNoRound(this.f9475e, 12, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f9480j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f9480j.f0(kVar, "Promociones", str3, "Promocion", str3);
        }
        kVar.t();
    }

    public SdtClienteMonedero(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtClienteMonedero");
        this.f9480j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtClienteMonedero(u0 u0Var) {
        super(u0Var, "SdtClienteMonedero");
        this.f9480j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Monedero", this.f9479i, false, false);
        AddObjectProperty("Pesos", this.f9475e, false, false);
        h2.p pVar = this.f9480j;
        if (pVar != null) {
            AddObjectProperty("Promociones", pVar, false, false);
        }
    }
}
