package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTResponsePuntos extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13708j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13709a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13710b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13711c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13712d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13713e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13714f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13715g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13716h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13717i;

    public SdtSDTResponsePuntos() {
        this(new u0(SdtSDTResponsePuntos.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13708j.get(str);
    }

    public String getgxTv_SdtSDTResponsePuntos_Points_type() {
        return this.f13717i;
    }

    public BigDecimal getgxTv_SdtSDTResponsePuntos_Remaining_mxn() {
        return this.f13712d;
    }

    public BigDecimal getgxTv_SdtSDTResponsePuntos_Remaining_points() {
        return this.f13713e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13717i = "";
        this.f13709a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13712d = bigDecimal;
        this.f13713e = bigDecimal;
        this.f13714f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13716h = false;
        this.f13714f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13711c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13714f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13710b = (short) 0;
                this.f13715g = false;
                if (d0.strcmp2(jVar.h0(), "points_type")) {
                    this.f13717i = jVar.m0();
                    this.f13715g = true;
                    if (t02 > 0) {
                        this.f13710b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "remaining_mxn")) {
                    this.f13712d = h2.k.f(jVar.m0());
                    this.f13715g = true;
                    if (t02 > 0) {
                        this.f13710b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "remaining_points")) {
                    this.f13713e = h2.k.f(jVar.m0());
                    this.f13715g = true;
                    if (t02 > 0) {
                        this.f13710b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13715g) {
                    this.f13710b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13711c = (short) (this.f13711c + 1);
                if (this.f13710b == 0 || this.f13716h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13714f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13711c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTResponsePuntos_Points_type(String str) {
        this.f13709a = (byte) 0;
        this.f13717i = str;
    }

    public void setgxTv_SdtSDTResponsePuntos_Remaining_mxn(BigDecimal bigDecimal) {
        this.f13709a = (byte) 0;
        this.f13712d = bigDecimal;
    }

    public void setgxTv_SdtSDTResponsePuntos_Remaining_points(BigDecimal bigDecimal) {
        this.f13709a = (byte) 0;
        this.f13713e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTResponsePuntos";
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
        kVar.s("points_type", this.f13717i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("remaining_mxn", d0.trim(d0.strNoRound(this.f13712d, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("remaining_points", d0.trim(d0.strNoRound(this.f13713e, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTResponsePuntos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTResponsePuntos");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTResponsePuntos(u0 u0Var) {
        super(u0Var, "SdtSDTResponsePuntos");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("points_type", this.f13717i, false, false);
        AddObjectProperty("remaining_mxn", this.f13712d, false, false);
        AddObjectProperty("remaining_points", this.f13713e, false, false);
    }
}
