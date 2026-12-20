package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDActualizarApp_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10779k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10780a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10781b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10782c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10783d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10784e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10785f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10786g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10787h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10788i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10789j;

    public SdtSDActualizarApp_Level_DetailSdt() {
        this(new u0(SdtSDActualizarApp_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10779k.get(str);
    }

    public String getgxTv_SdtSDActualizarApp_Level_DetailSdt_Formatoseleccionado() {
        return this.f10788i;
    }

    @k0
    public String getgxTv_SdtSDActualizarApp_Level_DetailSdt_Imglogo() {
        return this.f10789j;
    }

    public String getgxTv_SdtSDActualizarApp_Level_DetailSdt_Imglogo_gxi() {
        return this.f10786g;
    }

    public String getgxTv_SdtSDActualizarApp_Level_DetailSdt_Origen() {
        return this.f10787h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10789j = "";
        this.f10780a = (byte) 1;
        this.f10786g = "";
        this.f10787h = "";
        this.f10788i = "";
        this.f10783d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10785f = false;
        this.f10783d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10782c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10783d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10781b = (short) 0;
                this.f10784e = false;
                if (d0.strcmp2(jVar.h0(), "Imglogo")) {
                    this.f10789j = jVar.m0();
                    this.f10784e = true;
                    if (t02 > 0) {
                        this.f10781b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imglogo_GXI")) {
                    this.f10786g = jVar.m0();
                    this.f10784e = true;
                    if (t02 > 0) {
                        this.f10781b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origen")) {
                    this.f10787h = jVar.m0();
                    this.f10784e = true;
                    if (t02 > 0) {
                        this.f10781b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10788i = jVar.m0();
                    this.f10784e = true;
                    if (t02 > 0) {
                        this.f10781b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10784e) {
                    this.f10781b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10782c = (short) (this.f10782c + 1);
                if (this.f10781b == 0 || this.f10785f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10783d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10782c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f10789j;
        dVar.b("Imglogo", (str == null || str.length() != 0) ? d0.trim(this.f10789j) : h2.r.b(this.f10786g));
        dVar.b("Origen", d0.trim(this.f10787h));
        dVar.b("Formatoseleccionado", d0.trim(this.f10788i));
    }

    public void setgxTv_SdtSDActualizarApp_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10780a = (byte) 0;
        this.f10788i = str;
    }

    public void setgxTv_SdtSDActualizarApp_Level_DetailSdt_Imglogo(String str) {
        this.f10780a = (byte) 0;
        this.f10789j = str;
    }

    public void setgxTv_SdtSDActualizarApp_Level_DetailSdt_Imglogo_gxi(String str) {
        this.f10780a = (byte) 0;
        this.f10786g = str;
    }

    public void setgxTv_SdtSDActualizarApp_Level_DetailSdt_Origen(String str) {
        this.f10780a = (byte) 0;
        this.f10787h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDActualizarApp_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Imglogo", this.f10789j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imglogo_GXI", this.f10786g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origen", this.f10787h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10788i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDActualizarApp_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDActualizarApp_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDActualizarApp_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDActualizarApp_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Imglogo", this.f10789j, false, false);
        AddObjectProperty("Imglogo_GXI", this.f10786g, false, false);
        AddObjectProperty("Origen", this.f10787h, false, false);
        AddObjectProperty("Formatoseleccionado", this.f10788i, false, false);
    }
}
