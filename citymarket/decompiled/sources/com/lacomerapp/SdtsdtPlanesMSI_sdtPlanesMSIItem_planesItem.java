package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f16207q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16208a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16209b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16210c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16211d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f16212e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f16213f;

    /* renamed from: g, reason: collision with root package name */
    protected short f16214g;

    /* renamed from: h, reason: collision with root package name */
    protected short f16215h;

    /* renamed from: i, reason: collision with root package name */
    protected long f16216i;

    /* renamed from: j, reason: collision with root package name */
    protected long f16217j;

    /* renamed from: k, reason: collision with root package name */
    protected long f16218k;

    /* renamed from: l, reason: collision with root package name */
    protected long f16219l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16220m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f16221n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f16222o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16223p;

    public SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem() {
        this(new u0(SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Id(d0.lval(dVar.k("id")));
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Meses(d0.lval(dVar.k("meses")));
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomax(d0.lval(dVar.k("montoMax")));
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomin(d0.lval(dVar.k("montoMin")));
        setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montominimporte(dVar.k("montoMinImporte"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16207q.get(str);
    }

    public long getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Id() {
        return this.f16216i;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Id_N() {
        return this.f16208a;
    }

    public long getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Meses() {
        return this.f16217j;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Meses_N() {
        return this.f16210c;
    }

    public long getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomax() {
        return this.f16218k;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomax_N() {
        return this.f16211d;
    }

    public long getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomin() {
        return this.f16219l;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomin_N() {
        return this.f16212e;
    }

    public String getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montominimporte() {
        return this.f16223p;
    }

    public byte getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montominimporte_N() {
        return this.f16213f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16222o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16208a = (byte) 1;
        this.f16209b = (byte) 1;
        this.f16210c = (byte) 1;
        this.f16211d = (byte) 1;
        this.f16212e = (byte) 1;
        this.f16223p = "";
        this.f16213f = (byte) 1;
        this.f16220m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16222o = false;
        this.f16220m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16215h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16220m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16214g = (short) 0;
                this.f16221n = false;
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f16216i = getnumericvalue(jVar.m0());
                    this.f16221n = true;
                    if (t02 > 0) {
                        this.f16214g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "meses")) {
                    this.f16217j = getnumericvalue(jVar.m0());
                    this.f16221n = true;
                    if (t02 > 0) {
                        this.f16214g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "montoMax")) {
                    this.f16218k = getnumericvalue(jVar.m0());
                    this.f16221n = true;
                    if (t02 > 0) {
                        this.f16214g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "montoMin")) {
                    this.f16219l = getnumericvalue(jVar.m0());
                    this.f16221n = true;
                    if (t02 > 0) {
                        this.f16214g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "montoMinImporte")) {
                    this.f16223p = jVar.m0();
                    this.f16221n = true;
                    if (t02 > 0) {
                        this.f16214g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16221n) {
                    this.f16214g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16215h = (short) (this.f16215h + 1);
                if (this.f16214g == 0 || this.f16222o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16220m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16215h * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("id", d0.trim(d0.str(this.f16216i, 10, 0)));
        dVar.b("meses", d0.trim(d0.str(this.f16217j, 10, 0)));
        dVar.b("montoMax", d0.trim(d0.str(this.f16218k, 10, 0)));
        dVar.b("montoMin", d0.trim(d0.str(this.f16219l, 10, 0)));
        dVar.b("montoMinImporte", d0.trim(this.f16223p));
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Id(long j10) {
        this.f16208a = (byte) 0;
        this.f16209b = (byte) 0;
        this.f16216i = j10;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Meses(long j10) {
        this.f16210c = (byte) 0;
        this.f16209b = (byte) 0;
        this.f16217j = j10;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomax(long j10) {
        this.f16211d = (byte) 0;
        this.f16209b = (byte) 0;
        this.f16218k = j10;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montomin(long j10) {
        this.f16212e = (byte) 0;
        this.f16209b = (byte) 0;
        this.f16219l = j10;
    }

    public void setgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montominimporte(String str) {
        this.f16213f = (byte) 0;
        this.f16209b = (byte) 0;
        this.f16223p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPlanesMSI.sdtPlanesMSIItem.planesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("id", d0.trim(d0.str(this.f16216i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("meses", d0.trim(d0.str(this.f16217j, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("montoMax", d0.trim(d0.str(this.f16218k, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("montoMin", d0.trim(d0.str(this.f16219l, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("montoMinImporte", this.f16223p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem(u0 u0Var) {
        super(u0Var, "SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f16208a != 1) {
            AddObjectProperty("id", Long.valueOf(this.f16216i), false, false);
        }
        if (this.f16210c != 1) {
            AddObjectProperty("meses", Long.valueOf(this.f16217j), false, false);
        }
        if (this.f16211d != 1) {
            AddObjectProperty("montoMax", Long.valueOf(this.f16218k), false, false);
        }
        if (this.f16212e != 1) {
            AddObjectProperty("montoMin", Long.valueOf(this.f16219l), false, false);
        }
        if (this.f16213f != 1) {
            AddObjectProperty("montoMinImporte", this.f16223p, false, false);
        }
    }
}
