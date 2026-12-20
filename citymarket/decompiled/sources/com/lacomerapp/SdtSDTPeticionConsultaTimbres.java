package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPeticionConsultaTimbres extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13187i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13188a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13189b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13190c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13191d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13192e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13193f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13194g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13195h;

    public SdtSDTPeticionConsultaTimbres() {
        this(new u0(SdtSDTPeticionConsultaTimbres.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13187i.get(str);
    }

    public String getgxTv_SdtSDTPeticionConsultaTimbres_Artean() {
        return this.f13195h;
    }

    public long getgxTv_SdtSDTPeticionConsultaTimbres_Pedido() {
        return this.f13191d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13194g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13188a = (byte) 1;
        this.f13195h = "";
        this.f13192e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13194g = false;
        this.f13192e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13190c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13192e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13189b = (short) 0;
                this.f13193f = false;
                if (d0.strcmp2(jVar.h0(), "pedido")) {
                    this.f13191d = getnumericvalue(jVar.m0());
                    this.f13193f = true;
                    if (t02 > 0) {
                        this.f13189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f13195h = jVar.m0();
                    this.f13193f = true;
                    if (t02 > 0) {
                        this.f13189b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13193f) {
                    this.f13189b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13190c = (short) (this.f13190c + 1);
                if (this.f13189b == 0 || this.f13194g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13192e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13190c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPeticionConsultaTimbres_Artean(String str) {
        this.f13188a = (byte) 0;
        this.f13195h = str;
    }

    public void setgxTv_SdtSDTPeticionConsultaTimbres_Pedido(long j10) {
        this.f13188a = (byte) 0;
        this.f13191d = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPeticionConsultaTimbres";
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
        kVar.s("pedido", d0.trim(d0.str(this.f13191d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f13195h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPeticionConsultaTimbres(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPeticionConsultaTimbres");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPeticionConsultaTimbres(u0 u0Var) {
        super(u0Var, "SdtSDTPeticionConsultaTimbres");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pedido", Long.valueOf(this.f13191d), false, false);
        AddObjectProperty("artEan", this.f13195h, false, false);
    }
}
