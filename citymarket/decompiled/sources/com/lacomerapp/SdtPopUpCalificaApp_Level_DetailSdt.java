package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtPopUpCalificaApp_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10043k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10044a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10045b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10046c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10047d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10048e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10049f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10050g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10051h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10052i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10053j;

    public SdtPopUpCalificaApp_Level_DetailSdt() {
        this(new u0(SdtPopUpCalificaApp_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10043k.get(str);
    }

    @k0
    public String getgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Estrellas() {
        return this.f10053j;
    }

    public String getgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Estrellas_gxi() {
        return this.f10051h;
    }

    @k0
    public String getgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Logo() {
        return this.f10052i;
    }

    public String getgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Logo_gxi() {
        return this.f10050g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10052i = "";
        this.f10044a = (byte) 1;
        this.f10050g = "";
        this.f10053j = "";
        this.f10051h = "";
        this.f10047d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10049f = false;
        this.f10047d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10046c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10047d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10045b = (short) 0;
                this.f10048e = false;
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.f10052i = jVar.m0();
                    this.f10048e = true;
                    if (t02 > 0) {
                        this.f10045b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f10050g = jVar.m0();
                    this.f10048e = true;
                    if (t02 > 0) {
                        this.f10045b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Estrellas")) {
                    this.f10053j = jVar.m0();
                    this.f10048e = true;
                    if (t02 > 0) {
                        this.f10045b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Estrellas_GXI")) {
                    this.f10051h = jVar.m0();
                    this.f10048e = true;
                    if (t02 > 0) {
                        this.f10045b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10048e) {
                    this.f10045b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10046c = (short) (this.f10046c + 1);
                if (this.f10045b == 0 || this.f10049f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10047d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10046c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f10052i;
        dVar.b("Logo", (str == null || str.length() != 0) ? d0.trim(this.f10052i) : h2.r.b(this.f10050g));
        String str2 = this.f10053j;
        dVar.b("Estrellas", (str2 == null || str2.length() != 0) ? d0.trim(this.f10053j) : h2.r.b(this.f10051h));
    }

    public void setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Estrellas(String str) {
        this.f10044a = (byte) 0;
        this.f10053j = str;
    }

    public void setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Estrellas_gxi(String str) {
        this.f10044a = (byte) 0;
        this.f10051h = str;
    }

    public void setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Logo(String str) {
        this.f10044a = (byte) 0;
        this.f10052i = str;
    }

    public void setgxTv_SdtPopUpCalificaApp_Level_DetailSdt_Logo_gxi(String str) {
        this.f10044a = (byte) 0;
        this.f10050g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PopUpCalificaApp_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Logo", this.f10052i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f10050g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Estrellas", this.f10053j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Estrellas_GXI", this.f10051h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtPopUpCalificaApp_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPopUpCalificaApp_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPopUpCalificaApp_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtPopUpCalificaApp_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Logo", this.f10052i, false, false);
        AddObjectProperty("Logo_GXI", this.f10050g, false, false);
        AddObjectProperty("Estrellas", this.f10053j, false, false);
        AddObjectProperty("Estrellas_GXI", this.f10051h, false, false);
    }
}
