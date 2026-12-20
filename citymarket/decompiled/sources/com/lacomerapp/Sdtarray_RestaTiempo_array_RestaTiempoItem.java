package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtarray_RestaTiempo_array_RestaTiempoItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f15266j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15267a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15268b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15269c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15270d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15271e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15272f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15273g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15274h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15275i;

    public Sdtarray_RestaTiempo_array_RestaTiempoItem() {
        this(new u0(Sdtarray_RestaTiempo_array_RestaTiempoItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15266j.get(str);
    }

    public short getgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Dias() {
        return this.f15268b;
    }

    public String getgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Versionfinal() {
        return this.f15275i;
    }

    public String getgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Versioninicial() {
        return this.f15274h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15273g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15274h = "";
        this.f15267a = (byte) 1;
        this.f15275i = "";
        this.f15271e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15273g = false;
        this.f15271e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15270d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15271e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15269c = (short) 0;
                this.f15272f = false;
                if (d0.strcmp2(jVar.h0(), "VersionInicial")) {
                    this.f15274h = jVar.m0();
                    this.f15272f = true;
                    if (t02 > 0) {
                        this.f15269c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VersionFinal")) {
                    this.f15275i = jVar.m0();
                    this.f15272f = true;
                    if (t02 > 0) {
                        this.f15269c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "dias")) {
                    this.f15268b = (short) getnumericvalue(jVar.m0());
                    this.f15272f = true;
                    if (t02 > 0) {
                        this.f15269c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15272f) {
                    this.f15269c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15270d = (short) (this.f15270d + 1);
                if (this.f15269c == 0 || this.f15273g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15271e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15270d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Dias(short s10) {
        this.f15267a = (byte) 0;
        this.f15268b = s10;
    }

    public void setgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Versionfinal(String str) {
        this.f15267a = (byte) 0;
        this.f15275i = str;
    }

    public void setgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Versioninicial(String str) {
        this.f15267a = (byte) 0;
        this.f15274h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "array_RestaTiempo.array_RestaTiempoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("VersionInicial", this.f15274h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("VersionFinal", this.f15275i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("dias", d0.trim(d0.str(this.f15268b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtarray_RestaTiempo_array_RestaTiempoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtarray_RestaTiempo_array_RestaTiempoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtarray_RestaTiempo_array_RestaTiempoItem(u0 u0Var) {
        super(u0Var, "Sdtarray_RestaTiempo_array_RestaTiempoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("VersionInicial", this.f15274h, false, false);
        AddObjectProperty("VersionFinal", this.f15275i, false, false);
        AddObjectProperty("dias", Short.valueOf(this.f15268b), false, false);
    }
}
