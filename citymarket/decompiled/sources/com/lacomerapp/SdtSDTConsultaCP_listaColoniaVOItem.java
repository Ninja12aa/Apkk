package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTConsultaCP_listaColoniaVOItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f12447i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12448a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12449b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12450c;

    /* renamed from: d, reason: collision with root package name */
    protected long f12451d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12452e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12453f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12454g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12455h;

    public SdtSDTConsultaCP_listaColoniaVOItem() {
        this(new u0(SdtSDTConsultaCP_listaColoniaVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12447i.get(str);
    }

    public String getgxTv_SdtSDTConsultaCP_listaColoniaVOItem_Descripcion() {
        return this.f12455h;
    }

    public long getgxTv_SdtSDTConsultaCP_listaColoniaVOItem_Dircid() {
        return this.f12451d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12454g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12448a = (byte) 1;
        this.f12455h = "";
        this.f12452e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12454g = false;
        this.f12452e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12450c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12452e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12449b = (short) 0;
                this.f12453f = false;
                if (d0.strcmp2(jVar.h0(), "dircId")) {
                    this.f12451d = getnumericvalue(jVar.m0());
                    this.f12453f = true;
                    if (t02 > 0) {
                        this.f12449b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f12455h = jVar.m0();
                    this.f12453f = true;
                    if (t02 > 0) {
                        this.f12449b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12453f) {
                    this.f12449b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12450c = (short) (this.f12450c + 1);
                if (this.f12449b == 0 || this.f12454g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12452e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12450c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTConsultaCP_listaColoniaVOItem_Descripcion(String str) {
        this.f12448a = (byte) 0;
        this.f12455h = str;
    }

    public void setgxTv_SdtSDTConsultaCP_listaColoniaVOItem_Dircid(long j10) {
        this.f12448a = (byte) 0;
        this.f12451d = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTConsultaCP.listaColoniaVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("dircId", d0.trim(d0.str(this.f12451d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f12455h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTConsultaCP_listaColoniaVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTConsultaCP_listaColoniaVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTConsultaCP_listaColoniaVOItem(u0 u0Var) {
        super(u0Var, "SdtSDTConsultaCP_listaColoniaVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("dircId", Long.valueOf(this.f12451d), false, false);
        AddObjectProperty("descripcion", this.f12455h, false, false);
    }
}
