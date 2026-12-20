package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPalabraClave extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13160k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13161a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13162b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13163c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13164d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13165e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13166f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13167g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13168h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13169i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13170j;

    public SdtSDTPalabraClave() {
        this(new u0(SdtSDTPalabraClave.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTPalabraClave_Num((short) d0.lval(dVar.k("Num")));
        setgxTv_SdtSDTPalabraClave_Palabraclave(dVar.k("PalabraClave"));
        setgxTv_SdtSDTPalabraClave_Img_borrar(dVar.k("Img_borrar"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13160k.get(str);
    }

    @k0
    public String getgxTv_SdtSDTPalabraClave_Img_borrar() {
        return this.f13170j;
    }

    public String getgxTv_SdtSDTPalabraClave_Img_borrar_gxi() {
        return this.f13169i;
    }

    public short getgxTv_SdtSDTPalabraClave_Num() {
        return this.f13162b;
    }

    public String getgxTv_SdtSDTPalabraClave_Palabraclave() {
        return this.f13168h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13167g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13161a = (byte) 1;
        this.f13168h = "";
        this.f13170j = "";
        this.f13169i = "";
        this.f13165e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13167g = false;
        this.f13165e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13164d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13165e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13163c = (short) 0;
                this.f13166f = false;
                if (d0.strcmp2(jVar.h0(), "Num")) {
                    this.f13162b = (short) getnumericvalue(jVar.m0());
                    this.f13166f = true;
                    if (t02 > 0) {
                        this.f13163c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PalabraClave")) {
                    this.f13168h = jVar.m0();
                    this.f13166f = true;
                    if (t02 > 0) {
                        this.f13163c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_borrar")) {
                    this.f13170j = jVar.m0();
                    this.f13166f = true;
                    if (t02 > 0) {
                        this.f13163c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_borrar_GXI")) {
                    this.f13169i = jVar.m0();
                    this.f13166f = true;
                    if (t02 > 0) {
                        this.f13163c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13166f) {
                    this.f13163c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13164d = (short) (this.f13164d + 1);
                if (this.f13163c == 0 || this.f13167g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13165e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13164d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Num", d0.trim(d0.str(this.f13162b, 4, 0)));
        dVar.b("PalabraClave", d0.trim(this.f13168h));
        String str = this.f13170j;
        dVar.b("Img_borrar", (str == null || str.length() != 0) ? d0.trim(this.f13170j) : h2.r.b(this.f13169i));
    }

    public void setgxTv_SdtSDTPalabraClave_Img_borrar(String str) {
        this.f13161a = (byte) 0;
        this.f13170j = str;
    }

    public void setgxTv_SdtSDTPalabraClave_Img_borrar_gxi(String str) {
        this.f13161a = (byte) 0;
        this.f13169i = str;
    }

    public void setgxTv_SdtSDTPalabraClave_Num(short s10) {
        this.f13161a = (byte) 0;
        this.f13162b = s10;
    }

    public void setgxTv_SdtSDTPalabraClave_Palabraclave(String str) {
        this.f13161a = (byte) 0;
        this.f13168h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPalabraClave";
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
        kVar.s("Num", d0.trim(d0.str(this.f13162b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PalabraClave", this.f13168h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Img_borrar", this.f13170j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Img_borrar_GXI", this.f13169i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPalabraClave(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPalabraClave");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPalabraClave(u0 u0Var) {
        super(u0Var, "SdtSDTPalabraClave");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Num", Short.valueOf(this.f13162b), false, false);
        AddObjectProperty("PalabraClave", this.f13168h, false, false);
        AddObjectProperty("Img_borrar", this.f13170j, false, false);
        AddObjectProperty("Img_borrar_GXI", this.f13169i, false, false);
    }
}
