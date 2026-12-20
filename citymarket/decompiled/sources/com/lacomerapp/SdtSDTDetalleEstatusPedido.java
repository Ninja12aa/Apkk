package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTDetalleEstatusPedido extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12651k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12652a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12653b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12654c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12655d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12656e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12657f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12658g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12659h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12660i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtSDTDetalleEstatusPedido_cabecero f12661j;

    public SdtSDTDetalleEstatusPedido() {
        this(new u0(SdtSDTDetalleEstatusPedido.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTDetalleEstatusPedido_Mesnaje(dVar.k("mesnaje"));
        setgxTv_SdtSDTDetalleEstatusPedido_Estatus(h2.k.f(dVar.k("estatus")));
        b2.d dVar2 = (b2.d) dVar.a("cabecero");
        if (dVar2 != null) {
            if (this.f12661j == null) {
                this.f12661j = new SdtSDTDetalleEstatusPedido_cabecero(this.remoteHandle, this.context);
            }
            this.f12661j.entitytosdt(dVar2);
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12651k.get(str);
    }

    public SdtSDTDetalleEstatusPedido_cabecero getgxTv_SdtSDTDetalleEstatusPedido_Cabecero() {
        if (this.f12661j == null) {
            this.f12661j = new SdtSDTDetalleEstatusPedido_cabecero(this.remoteHandle, this.context);
        }
        this.f12653b = (byte) 0;
        this.f12652a = (byte) 0;
        return this.f12661j;
    }

    public boolean getgxTv_SdtSDTDetalleEstatusPedido_Cabecero_IsNull() {
        return this.f12661j == null;
    }

    public byte getgxTv_SdtSDTDetalleEstatusPedido_Cabecero_N() {
        return this.f12653b;
    }

    public BigDecimal getgxTv_SdtSDTDetalleEstatusPedido_Estatus() {
        return this.f12656e;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_Mesnaje() {
        return this.f12660i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12660i = "";
        this.f12652a = (byte) 1;
        this.f12656e = h2.k.f28513a;
        this.f12653b = (byte) 1;
        this.f12657f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12659h = false;
        this.f12657f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12655d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12657f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12654c = (short) 0;
                this.f12658g = false;
                if (d0.strcmp2(jVar.h0(), "mesnaje")) {
                    this.f12660i = jVar.m0();
                    this.f12658g = true;
                    if (t02 > 0) {
                        this.f12654c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f12656e = h2.k.f(jVar.m0());
                    this.f12658g = true;
                    if (t02 > 0) {
                        this.f12654c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cabecero")) {
                    if (this.f12661j == null) {
                        this.f12661j = new SdtSDTDetalleEstatusPedido_cabecero(this.remoteHandle, this.context);
                    }
                    short readxml = this.f12661j.readxml(jVar, "cabecero");
                    this.f12658g = true;
                    if (readxml > 0) {
                        this.f12654c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12658g) {
                    this.f12654c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12655d = (short) (this.f12655d + 1);
                if (this.f12654c == 0 || this.f12659h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12657f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12655d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_Cabecero(SdtSDTDetalleEstatusPedido_cabecero sdtSDTDetalleEstatusPedido_cabecero) {
        this.f12653b = (byte) 0;
        this.f12652a = (byte) 0;
        this.f12661j = sdtSDTDetalleEstatusPedido_cabecero;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_Cabecero_SetNull() {
        this.f12653b = (byte) 1;
        this.f12661j = null;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_Estatus(BigDecimal bigDecimal) {
        this.f12652a = (byte) 0;
        this.f12656e = bigDecimal;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_Mesnaje(String str) {
        this.f12652a = (byte) 0;
        this.f12660i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDetalleEstatusPedido";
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
        kVar.s("mesnaje", this.f12660i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.strNoRound(this.f12656e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12661j != null) {
            this.f12661j.writexml(kVar, "cabecero", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTDetalleEstatusPedido(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDetalleEstatusPedido");
        this.f12661j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTDetalleEstatusPedido(u0 u0Var) {
        super(u0Var, "SdtSDTDetalleEstatusPedido");
        this.f12661j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mesnaje", this.f12660i, false, false);
        AddObjectProperty("estatus", this.f12656e, false, false);
        SdtSDTDetalleEstatusPedido_cabecero sdtSDTDetalleEstatusPedido_cabecero = this.f12661j;
        if (sdtSDTDetalleEstatusPedido_cabecero != null) {
            AddObjectProperty("cabecero", sdtSDTDetalleEstatusPedido_cabecero, false, false);
        }
    }
}
