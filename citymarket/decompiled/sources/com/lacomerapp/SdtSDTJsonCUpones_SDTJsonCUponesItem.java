package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTJsonCUpones_SDTJsonCUponesItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12906j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12907a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12908b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12909c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12910d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12911e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12912f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12913g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12914h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12915i;

    public SdtSDTJsonCUpones_SDTJsonCUponesItem() {
        this(new u0(SdtSDTJsonCUpones_SDTJsonCUponesItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12906j.get(str);
    }

    public String getgxTv_SdtSDTJsonCUpones_SDTJsonCUponesItem_Cupon() {
        return this.f12913g;
    }

    public String getgxTv_SdtSDTJsonCUpones_SDTJsonCUponesItem_Promoid() {
        return this.f12914h;
    }

    public String getgxTv_SdtSDTJsonCUpones_SDTJsonCUponesItem_Upc() {
        return this.f12915i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12913g = "";
        this.f12907a = (byte) 1;
        this.f12914h = "";
        this.f12915i = "";
        this.f12910d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12912f = false;
        this.f12910d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12909c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12910d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12908b = (short) 0;
                this.f12911e = false;
                if (d0.strcmp2(jVar.h0(), "Cupon")) {
                    this.f12913g = jVar.m0();
                    this.f12911e = true;
                    if (t02 > 0) {
                        this.f12908b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PromoId")) {
                    this.f12914h = jVar.m0();
                    this.f12911e = true;
                    if (t02 > 0) {
                        this.f12908b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Upc")) {
                    this.f12915i = jVar.m0();
                    this.f12911e = true;
                    if (t02 > 0) {
                        this.f12908b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12911e) {
                    this.f12908b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12909c = (short) (this.f12909c + 1);
                if (this.f12908b == 0 || this.f12912f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12910d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12909c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTJsonCUpones_SDTJsonCUponesItem_Cupon(String str) {
        this.f12907a = (byte) 0;
        this.f12913g = str;
    }

    public void setgxTv_SdtSDTJsonCUpones_SDTJsonCUponesItem_Promoid(String str) {
        this.f12907a = (byte) 0;
        this.f12914h = str;
    }

    public void setgxTv_SdtSDTJsonCUpones_SDTJsonCUponesItem_Upc(String str) {
        this.f12907a = (byte) 0;
        this.f12915i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTJsonCUpones.SDTJsonCUponesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Cupon", this.f12913g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PromoId", this.f12914h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Upc", this.f12915i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTJsonCUpones_SDTJsonCUponesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTJsonCUpones_SDTJsonCUponesItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTJsonCUpones_SDTJsonCUponesItem(u0 u0Var) {
        super(u0Var, "SdtSDTJsonCUpones_SDTJsonCUponesItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Cupon", this.f12913g, false, false);
        AddObjectProperty("PromoId", this.f12914h, false, false);
        AddObjectProperty("Upc", this.f12915i, false, false);
    }
}
