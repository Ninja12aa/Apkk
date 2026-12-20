package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPagina extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13127k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13128a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13129b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13130c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13131d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13132e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13133f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13134g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13135h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13136i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13137j;

    public SdtSDTPagina() {
        this(new u0(SdtSDTPagina.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTPagina_Pagina((short) d0.lval(dVar.k("Pagina")));
        setgxTv_SdtSDTPagina_Imagen(dVar.k("Imagen"));
        setgxTv_SdtSDTPagina_Paginablanco((short) d0.lval(dVar.k("PaginaBlanco")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13127k.get(str);
    }

    @k0
    public String getgxTv_SdtSDTPagina_Imagen() {
        return this.f13137j;
    }

    public String getgxTv_SdtSDTPagina_Imagen_gxi() {
        return this.f13136i;
    }

    public short getgxTv_SdtSDTPagina_Pagina() {
        return this.f13129b;
    }

    public short getgxTv_SdtSDTPagina_Paginablanco() {
        return this.f13130c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13135h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13128a = (byte) 1;
        this.f13137j = "";
        this.f13136i = "";
        this.f13133f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13135h = false;
        this.f13133f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13132e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13133f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13131d = (short) 0;
                this.f13134g = false;
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    this.f13129b = (short) getnumericvalue(jVar.m0());
                    this.f13134g = true;
                    if (t02 > 0) {
                        this.f13131d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f13137j = jVar.m0();
                    this.f13134g = true;
                    if (t02 > 0) {
                        this.f13131d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f13136i = jVar.m0();
                    this.f13134g = true;
                    if (t02 > 0) {
                        this.f13131d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PaginaBlanco")) {
                    this.f13130c = (short) getnumericvalue(jVar.m0());
                    this.f13134g = true;
                    if (t02 > 0) {
                        this.f13131d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13134g) {
                    this.f13131d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13132e = (short) (this.f13132e + 1);
                if (this.f13131d == 0 || this.f13135h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13133f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13132e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Pagina", d0.trim(d0.str(this.f13129b, 4, 0)));
        String str = this.f13137j;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f13137j) : h2.r.b(this.f13136i));
        dVar.b("PaginaBlanco", d0.trim(d0.str(this.f13130c, 4, 0)));
    }

    public void setgxTv_SdtSDTPagina_Imagen(String str) {
        this.f13128a = (byte) 0;
        this.f13137j = str;
    }

    public void setgxTv_SdtSDTPagina_Imagen_gxi(String str) {
        this.f13128a = (byte) 0;
        this.f13136i = str;
    }

    public void setgxTv_SdtSDTPagina_Pagina(short s10) {
        this.f13128a = (byte) 0;
        this.f13129b = s10;
    }

    public void setgxTv_SdtSDTPagina_Paginablanco(short s10) {
        this.f13128a = (byte) 0;
        this.f13130c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPagina";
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
        kVar.s("Pagina", d0.trim(d0.str(this.f13129b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen", this.f13137j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f13136i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PaginaBlanco", d0.trim(d0.str(this.f13130c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPagina(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPagina");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPagina(u0 u0Var) {
        super(u0Var, "SdtSDTPagina");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Pagina", Short.valueOf(this.f13129b), false, false);
        AddObjectProperty("Imagen", this.f13137j, false, false);
        AddObjectProperty("Imagen_GXI", this.f13136i, false, false);
        AddObjectProperty("PaginaBlanco", Short.valueOf(this.f13130c), false, false);
    }
}
