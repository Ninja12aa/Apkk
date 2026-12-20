package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPaginaVar extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13138k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13139a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13140b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13141c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13142d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13143e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13144f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13145g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13146h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13147i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13148j;

    public SdtSDTPaginaVar() {
        this(new u0(SdtSDTPaginaVar.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTPaginaVar_Pagina(dVar.k("Pagina"));
        setgxTv_SdtSDTPaginaVar_Imagen(dVar.k("Imagen"));
        setgxTv_SdtSDTPaginaVar_Paginablanco(dVar.k("PaginaBlanco"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13138k.get(str);
    }

    @k0
    public String getgxTv_SdtSDTPaginaVar_Imagen() {
        return this.f13148j;
    }

    public String getgxTv_SdtSDTPaginaVar_Imagen_gxi() {
        return this.f13146h;
    }

    public String getgxTv_SdtSDTPaginaVar_Pagina() {
        return this.f13145g;
    }

    public String getgxTv_SdtSDTPaginaVar_Paginablanco() {
        return this.f13147i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13145g = "";
        this.f13139a = (byte) 1;
        this.f13148j = "";
        this.f13146h = "";
        this.f13147i = "";
        this.f13142d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13144f = false;
        this.f13142d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13141c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13142d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13140b = (short) 0;
                this.f13143e = false;
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f13145g = jVar.m0();
                    this.f13143e = true;
                    if (t02 > 0) {
                        this.f13140b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f13148j = jVar.m0();
                    this.f13143e = true;
                    if (t02 > 0) {
                        this.f13140b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f13146h = jVar.m0();
                    this.f13143e = true;
                    if (t02 > 0) {
                        this.f13140b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PaginaBlanco")) {
                    this.f13147i = jVar.m0();
                    this.f13143e = true;
                    if (t02 > 0) {
                        this.f13140b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13143e) {
                    this.f13140b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13141c = (short) (this.f13141c + 1);
                if (this.f13140b == 0 || this.f13144f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13142d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13141c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Pagina", d0.trim(this.f13145g));
        String str = this.f13148j;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f13148j) : h2.r.b(this.f13146h));
        dVar.b("PaginaBlanco", d0.trim(this.f13147i));
    }

    public void setgxTv_SdtSDTPaginaVar_Imagen(String str) {
        this.f13139a = (byte) 0;
        this.f13148j = str;
    }

    public void setgxTv_SdtSDTPaginaVar_Imagen_gxi(String str) {
        this.f13139a = (byte) 0;
        this.f13146h = str;
    }

    public void setgxTv_SdtSDTPaginaVar_Pagina(String str) {
        this.f13139a = (byte) 0;
        this.f13145g = str;
    }

    public void setgxTv_SdtSDTPaginaVar_Paginablanco(String str) {
        this.f13139a = (byte) 0;
        this.f13147i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPaginaVar";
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
        kVar.s("Pagina", this.f13145g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen", this.f13148j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f13146h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PaginaBlanco", this.f13147i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPaginaVar(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPaginaVar");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPaginaVar(u0 u0Var) {
        super(u0Var, "SdtSDTPaginaVar");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Pagina", this.f13145g, false, false);
        AddObjectProperty("Imagen", this.f13148j, false, false);
        AddObjectProperty("Imagen_GXI", this.f13146h, false, false);
        AddObjectProperty("PaginaBlanco", this.f13147i, false, false);
    }
}
