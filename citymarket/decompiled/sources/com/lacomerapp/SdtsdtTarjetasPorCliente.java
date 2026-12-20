package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtTarjetasPorCliente extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f16389k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16390a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16391b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16392c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16393d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16394e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16395f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16396g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16397h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16398i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f16399j;

    public SdtsdtTarjetasPorCliente() {
        this(new u0(SdtsdtTarjetasPorCliente.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16389k.get(str);
    }

    public BigDecimal getgxTv_SdtsdtTarjetasPorCliente_Estatus() {
        return this.f16394e;
    }

    public h2.p getgxTv_SdtsdtTarjetasPorCliente_Listainfotarjetavo() {
        if (this.f16399j == null) {
            this.f16399j = new h2.p(SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem.class, "sdtTarjetasPorCliente.listaInfoTarjetaVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16390a = (byte) 0;
        this.f16391b = (byte) 0;
        return this.f16399j;
    }

    public boolean getgxTv_SdtsdtTarjetasPorCliente_Listainfotarjetavo_IsNull() {
        return this.f16399j == null;
    }

    public byte getgxTv_SdtsdtTarjetasPorCliente_Listainfotarjetavo_N() {
        return this.f16390a;
    }

    public String getgxTv_SdtsdtTarjetasPorCliente_Mensaje() {
        return this.f16398i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16390a = (byte) 1;
        this.f16391b = (byte) 1;
        this.f16398i = "";
        this.f16394e = h2.k.f28513a;
        this.f16395f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16397h = false;
        this.f16395f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16393d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16395f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16392c = (short) 0;
                this.f16396g = false;
                if (d0.strcmp2(jVar.h0(), "listaInfoTarjetaVO")) {
                    if (this.f16399j == null) {
                        this.f16399j = new h2.p(SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem.class, "sdtTarjetasPorCliente.listaInfoTarjetaVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f16399j.T(jVar, "listaInfoTarjetaVO", "listaInfoTarjetaVOItem");
                    }
                    this.f16396g = true;
                    if (t02 > 0) {
                        this.f16392c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaInfoTarjetaVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f16398i = jVar.m0();
                    this.f16396g = true;
                    if (t02 > 0) {
                        this.f16392c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f16394e = h2.k.f(jVar.m0());
                    this.f16396g = true;
                    if (t02 > 0) {
                        this.f16392c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16396g) {
                    this.f16392c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16393d = (short) (this.f16393d + 1);
                if (this.f16392c == 0 || this.f16397h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16395f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16393d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_Estatus(BigDecimal bigDecimal) {
        this.f16391b = (byte) 0;
        this.f16394e = bigDecimal;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_Listainfotarjetavo(h2.p pVar) {
        this.f16390a = (byte) 0;
        this.f16391b = (byte) 0;
        this.f16399j = pVar;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_Listainfotarjetavo_SetNull() {
        this.f16390a = (byte) 1;
        this.f16399j = null;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_Mensaje(String str) {
        this.f16391b = (byte) 0;
        this.f16398i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtTarjetasPorCliente";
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
        if (this.f16399j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f16399j.f0(kVar, "listaInfoTarjetaVO", str3, "listaInfoTarjetaVOItem", str3);
        }
        kVar.s("mensaje", this.f16398i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.strNoRound(this.f16394e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtTarjetasPorCliente(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtTarjetasPorCliente");
        this.f16399j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtTarjetasPorCliente(u0 u0Var) {
        super(u0Var, "SdtsdtTarjetasPorCliente");
        this.f16399j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f16399j;
        if (pVar != null) {
            AddObjectProperty("listaInfoTarjetaVO", pVar, false, false);
        }
        AddObjectProperty("mensaje", this.f16398i, false, false);
        AddObjectProperty("estatus", this.f16394e, false, false);
    }
}
