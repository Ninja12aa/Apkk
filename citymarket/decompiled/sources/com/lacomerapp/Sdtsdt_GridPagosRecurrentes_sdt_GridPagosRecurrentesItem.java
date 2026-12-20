package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f16553q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16554a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16555b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16556c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16557d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16558e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16559f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16560g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16561h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16562i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16563j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16564k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16565l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16566m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16567n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16568o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16569p;

    public Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem() {
        this(new u0(Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16553q.get(str);
    }

    @k0
    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imageamex() {
        return this.f16568o;
    }

    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imageamex_gxi() {
        return this.f16563j;
    }

    @k0
    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagemaster() {
        return this.f16567n;
    }

    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagemaster_gxi() {
        return this.f16562i;
    }

    @k0
    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagepaypal() {
        return this.f16569p;
    }

    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagepaypal_gxi() {
        return this.f16564k;
    }

    @k0
    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagevisa() {
        return this.f16566m;
    }

    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagevisa_gxi() {
        return this.f16561h;
    }

    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Titulo() {
        return this.f16560g;
    }

    public String getgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Total() {
        return this.f16565l;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16560g = "";
        this.f16554a = (byte) 1;
        this.f16566m = "";
        this.f16561h = "";
        this.f16567n = "";
        this.f16562i = "";
        this.f16568o = "";
        this.f16563j = "";
        this.f16569p = "";
        this.f16564k = "";
        this.f16565l = "";
        this.f16557d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16559f = false;
        this.f16557d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16556c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16557d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16555b = (short) 0;
                this.f16558e = false;
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f16560g = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImageVisa")) {
                    this.f16566m = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImageVisa_GXI")) {
                    this.f16561h = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImageMaster")) {
                    this.f16567n = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImageMaster_GXI")) {
                    this.f16562i = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImageAmex")) {
                    this.f16568o = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImageAmex_GXI")) {
                    this.f16563j = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImagePaypal")) {
                    this.f16569p = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImagePaypal_GXI")) {
                    this.f16564k = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f16565l = jVar.m0();
                    this.f16558e = true;
                    if (t02 > 0) {
                        this.f16555b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16558e) {
                    this.f16555b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16556c = (short) (this.f16556c + 1);
                if (this.f16555b == 0 || this.f16559f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16557d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16556c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Titulo", d0.trim(this.f16560g));
        String str = this.f16566m;
        dVar.b("ImageVisa", (str == null || str.length() != 0) ? d0.trim(this.f16566m) : h2.r.b(this.f16561h));
        String str2 = this.f16567n;
        dVar.b("ImageMaster", (str2 == null || str2.length() != 0) ? d0.trim(this.f16567n) : h2.r.b(this.f16562i));
        String str3 = this.f16568o;
        dVar.b("ImageAmex", (str3 == null || str3.length() != 0) ? d0.trim(this.f16568o) : h2.r.b(this.f16563j));
        String str4 = this.f16569p;
        dVar.b("ImagePaypal", (str4 == null || str4.length() != 0) ? d0.trim(this.f16569p) : h2.r.b(this.f16564k));
        dVar.b("Total", d0.trim(this.f16565l));
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imageamex(String str) {
        this.f16554a = (byte) 0;
        this.f16568o = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imageamex_gxi(String str) {
        this.f16554a = (byte) 0;
        this.f16563j = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagemaster(String str) {
        this.f16554a = (byte) 0;
        this.f16567n = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagemaster_gxi(String str) {
        this.f16554a = (byte) 0;
        this.f16562i = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagepaypal(String str) {
        this.f16554a = (byte) 0;
        this.f16569p = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagepaypal_gxi(String str) {
        this.f16554a = (byte) 0;
        this.f16564k = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagevisa(String str) {
        this.f16554a = (byte) 0;
        this.f16566m = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Imagevisa_gxi(String str) {
        this.f16554a = (byte) 0;
        this.f16561h = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Titulo(String str) {
        this.f16554a = (byte) 0;
        this.f16560g = str;
    }

    public void setgxTv_Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem_Total(String str) {
        this.f16554a = (byte) 0;
        this.f16565l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_GridPagosRecurrentes.sdt_GridPagosRecurrentesItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Titulo", this.f16560g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImageVisa", this.f16566m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImageVisa_GXI", this.f16561h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImageMaster", this.f16567n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImageMaster_GXI", this.f16562i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImageAmex", this.f16568o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImageAmex_GXI", this.f16563j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImagePaypal", this.f16569p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImagePaypal_GXI", this.f16564k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", this.f16565l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem(u0 u0Var) {
        super(u0Var, "Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Titulo", this.f16560g, false, false);
        AddObjectProperty("ImageVisa", this.f16566m, false, false);
        AddObjectProperty("ImageVisa_GXI", this.f16561h, false, false);
        AddObjectProperty("ImageMaster", this.f16567n, false, false);
        AddObjectProperty("ImageMaster_GXI", this.f16562i, false, false);
        AddObjectProperty("ImageAmex", this.f16568o, false, false);
        AddObjectProperty("ImageAmex_GXI", this.f16563j, false, false);
        AddObjectProperty("ImagePaypal", this.f16569p, false, false);
        AddObjectProperty("ImagePaypal_GXI", this.f16564k, false, false);
        AddObjectProperty("Total", this.f16565l, false, false);
    }
}
