package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f14210i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14211a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14212b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14213c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14214d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14215e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14216f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14217g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14218h;

    public SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem() {
        this(new u0(SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14210i.get(str);
    }

    public String getgxTv_SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem_K() {
        return this.f14218h;
    }

    public int getgxTv_SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem_V() {
        return this.f14214d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14217g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14218h = "";
        this.f14211a = (byte) 1;
        this.f14215e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14217g = false;
        this.f14215e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14213c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14215e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14212b = (short) 0;
                this.f14216f = false;
                if (d0.strcmp2(jVar.h0(), "k")) {
                    this.f14218h = jVar.m0();
                    this.f14216f = true;
                    if (t02 > 0) {
                        this.f14212b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "v")) {
                    this.f14214d = (int) getnumericvalue(jVar.m0());
                    this.f14216f = true;
                    if (t02 > 0) {
                        this.f14212b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14216f) {
                    this.f14212b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14213c = (short) (this.f14213c + 1);
                if (this.f14212b == 0 || this.f14217g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14215e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14213c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem_K(String str) {
        this.f14211a = (byte) 0;
        this.f14218h = str;
    }

    public void setgxTv_SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem_V(int i10) {
        this.f14211a = (byte) 0;
        this.f14214d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTValidaRecargaServicio.SDTValidaRecargaServicioItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("k", this.f14218h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("v", d0.trim(d0.str(this.f14214d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem(u0 u0Var) {
        super(u0Var, "SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("k", this.f14218h, false, false);
        AddObjectProperty("v", Integer.valueOf(this.f14214d), false, false);
    }
}
