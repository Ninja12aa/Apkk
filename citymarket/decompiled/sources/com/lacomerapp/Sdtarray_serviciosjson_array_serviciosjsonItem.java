package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtarray_serviciosjson_array_serviciosjsonItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15276i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15277a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15278b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15279c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15280d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15281e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15282f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15283g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15284h;

    public Sdtarray_serviciosjson_array_serviciosjsonItem() {
        this(new u0(Sdtarray_serviciosjson_array_serviciosjsonItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15276i.get(str);
    }

    public short getgxTv_Sdtarray_serviciosjson_array_serviciosjsonItem_Array_serviciosjsonid() {
        return this.f15278b;
    }

    public String getgxTv_Sdtarray_serviciosjson_array_serviciosjsonItem_Array_serviciosjsonjson() {
        return this.f15284h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15283g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15277a = (byte) 1;
        this.f15284h = "";
        this.f15281e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15283g = false;
        this.f15281e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15280d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15281e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15279c = (short) 0;
                this.f15282f = false;
                if (d0.strcmp2(jVar.h0(), "array_serviciosjsonID")) {
                    this.f15278b = (short) getnumericvalue(jVar.m0());
                    this.f15282f = true;
                    if (t02 > 0) {
                        this.f15279c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "array_serviciosjsonJSON")) {
                    this.f15284h = jVar.m0();
                    this.f15282f = true;
                    if (t02 > 0) {
                        this.f15279c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15282f) {
                    this.f15279c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15280d = (short) (this.f15280d + 1);
                if (this.f15279c == 0 || this.f15283g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15281e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15280d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtarray_serviciosjson_array_serviciosjsonItem_Array_serviciosjsonid(short s10) {
        this.f15277a = (byte) 0;
        this.f15278b = s10;
    }

    public void setgxTv_Sdtarray_serviciosjson_array_serviciosjsonItem_Array_serviciosjsonjson(String str) {
        this.f15277a = (byte) 0;
        this.f15284h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "array_serviciosjson.array_serviciosjsonItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("array_serviciosjsonID", d0.trim(d0.str(this.f15278b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("array_serviciosjsonJSON", this.f15284h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtarray_serviciosjson_array_serviciosjsonItem(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtarray_serviciosjson_array_serviciosjsonItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtarray_serviciosjson_array_serviciosjsonItem(u0 u0Var) {
        super(u0Var, "Sdtarray_serviciosjson_array_serviciosjsonItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("array_serviciosjsonID", Short.valueOf(this.f15278b), false, false);
        AddObjectProperty("array_serviciosjsonJSON", this.f15284h, false, false);
    }
}
