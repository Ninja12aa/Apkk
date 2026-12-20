package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPaginado extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f16103k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16104a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16105b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16106c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16107d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16108e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16109f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16110g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16111h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16112i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16113j;

    public SdtsdtPaginado() {
        this(new u0(SdtsdtPaginado.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtPaginado_Pagina(dVar.k("Pagina"));
        setgxTv_SdtsdtPaginado_Paginaseleccionada(dVar.k("PaginaSeleccionada"));
        setgxTv_SdtsdtPaginado_Imagen(dVar.k("Imagen"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16103k.get(str);
    }

    @k0
    public String getgxTv_SdtsdtPaginado_Imagen() {
        return this.f16113j;
    }

    public String getgxTv_SdtsdtPaginado_Imagen_gxi() {
        return this.f16112i;
    }

    public String getgxTv_SdtsdtPaginado_Pagina() {
        return this.f16110g;
    }

    public String getgxTv_SdtsdtPaginado_Paginaseleccionada() {
        return this.f16111h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16110g = "";
        this.f16104a = (byte) 1;
        this.f16111h = "";
        this.f16113j = "";
        this.f16112i = "";
        this.f16107d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16109f = false;
        this.f16107d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16106c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16107d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16105b = (short) 0;
                this.f16108e = false;
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f16110g = jVar.m0();
                    this.f16108e = true;
                    if (t02 > 0) {
                        this.f16105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PaginaSeleccionada")) {
                    this.f16111h = jVar.m0();
                    this.f16108e = true;
                    if (t02 > 0) {
                        this.f16105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f16113j = jVar.m0();
                    this.f16108e = true;
                    if (t02 > 0) {
                        this.f16105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f16112i = jVar.m0();
                    this.f16108e = true;
                    if (t02 > 0) {
                        this.f16105b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16108e) {
                    this.f16105b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16106c = (short) (this.f16106c + 1);
                if (this.f16105b == 0 || this.f16109f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16107d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16106c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Pagina", d0.trim(this.f16110g));
        dVar.b("PaginaSeleccionada", d0.trim(this.f16111h));
        String str = this.f16113j;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f16113j) : h2.r.b(this.f16112i));
    }

    public void setgxTv_SdtsdtPaginado_Imagen(String str) {
        this.f16104a = (byte) 0;
        this.f16113j = str;
    }

    public void setgxTv_SdtsdtPaginado_Imagen_gxi(String str) {
        this.f16104a = (byte) 0;
        this.f16112i = str;
    }

    public void setgxTv_SdtsdtPaginado_Pagina(String str) {
        this.f16104a = (byte) 0;
        this.f16110g = str;
    }

    public void setgxTv_SdtsdtPaginado_Paginaseleccionada(String str) {
        this.f16104a = (byte) 0;
        this.f16111h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPaginado";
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
        kVar.s("Pagina", this.f16110g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PaginaSeleccionada", this.f16111h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen", this.f16113j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f16112i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPaginado(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPaginado");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPaginado(u0 u0Var) {
        super(u0Var, "SdtsdtPaginado");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Pagina", this.f16110g, false, false);
        AddObjectProperty("PaginaSeleccionada", this.f16111h, false, false);
        AddObjectProperty("Imagen", this.f16113j, false, false);
        AddObjectProperty("Imagen_GXI", this.f16112i, false, false);
    }
}
