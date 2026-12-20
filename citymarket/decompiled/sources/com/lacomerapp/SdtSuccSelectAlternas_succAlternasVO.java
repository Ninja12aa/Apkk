package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSuccSelectAlternas_succAlternasVO extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f15246k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15247a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15248b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15249c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15250d;

    /* renamed from: e, reason: collision with root package name */
    protected long f15251e;

    /* renamed from: f, reason: collision with root package name */
    protected String f15252f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15253g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15254h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15255i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15256j;

    public SdtSuccSelectAlternas_succAlternasVO() {
        this(new u0(SdtSuccSelectAlternas_succAlternasVO.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15246k.get(str);
    }

    public String getgxTv_SdtSuccSelectAlternas_succAlternasVO_Descsucc() {
        return this.f15255i;
    }

    public long getgxTv_SdtSuccSelectAlternas_succAlternasVO_Idsucc() {
        return this.f15250d;
    }

    public long getgxTv_SdtSuccSelectAlternas_succAlternasVO_Idsuccvirtual() {
        return this.f15251e;
    }

    public String getgxTv_SdtSuccSelectAlternas_succAlternasVO_Succfmt() {
        return this.f15256j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15254h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15255i = "";
        this.f15247a = (byte) 1;
        this.f15256j = "";
        this.f15252f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15254h = false;
        this.f15252f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15249c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15252f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15248b = (short) 0;
                this.f15253g = false;
                if (d0.strcmp2(jVar.h0(), "descSucc")) {
                    this.f15255i = jVar.m0();
                    this.f15253g = true;
                    if (t02 > 0) {
                        this.f15248b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSucc")) {
                    this.f15250d = getnumericvalue(jVar.m0());
                    this.f15253g = true;
                    if (t02 > 0) {
                        this.f15248b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSuccVirtual")) {
                    this.f15251e = getnumericvalue(jVar.m0());
                    this.f15253g = true;
                    if (t02 > 0) {
                        this.f15248b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succFmt")) {
                    this.f15256j = jVar.m0();
                    this.f15253g = true;
                    if (t02 > 0) {
                        this.f15248b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15253g) {
                    this.f15248b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15249c = (short) (this.f15249c + 1);
                if (this.f15248b == 0 || this.f15254h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15252f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15249c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("descSucc", d0.trim(this.f15255i));
        dVar.b("idSucc", d0.trim(d0.str(this.f15250d, 10, 0)));
        dVar.b("idSuccVirtual", d0.trim(d0.str(this.f15251e, 10, 0)));
        dVar.b("succFmt", d0.trim(this.f15256j));
    }

    public void setgxTv_SdtSuccSelectAlternas_succAlternasVO_Descsucc(String str) {
        this.f15247a = (byte) 0;
        this.f15255i = str;
    }

    public void setgxTv_SdtSuccSelectAlternas_succAlternasVO_Idsucc(long j10) {
        this.f15247a = (byte) 0;
        this.f15250d = j10;
    }

    public void setgxTv_SdtSuccSelectAlternas_succAlternasVO_Idsuccvirtual(long j10) {
        this.f15247a = (byte) 0;
        this.f15251e = j10;
    }

    public void setgxTv_SdtSuccSelectAlternas_succAlternasVO_Succfmt(String str) {
        this.f15247a = (byte) 0;
        this.f15256j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SuccSelectAlternas.succAlternasVO";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("descSucc", this.f15255i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSucc", d0.trim(d0.str(this.f15250d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSuccVirtual", d0.trim(d0.str(this.f15251e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succFmt", this.f15256j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSuccSelectAlternas_succAlternasVO(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSuccSelectAlternas_succAlternasVO");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSuccSelectAlternas_succAlternasVO(u0 u0Var) {
        super(u0Var, "SdtSuccSelectAlternas_succAlternasVO");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("descSucc", this.f15255i, false, false);
        AddObjectProperty("idSucc", Long.valueOf(this.f15250d), false, false);
        AddObjectProperty("idSuccVirtual", Long.valueOf(this.f15251e), false, false);
        AddObjectProperty("succFmt", this.f15256j, false, false);
    }
}
