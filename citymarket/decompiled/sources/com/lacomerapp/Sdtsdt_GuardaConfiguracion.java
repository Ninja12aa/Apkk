package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_GuardaConfiguracion extends com.genexus.xml.c {

    /* renamed from: z, reason: collision with root package name */
    private static HashMap f16570z = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16571a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16572b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16573c;

    /* renamed from: d, reason: collision with root package name */
    protected String f16574d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f16575e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16576f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16577g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16578h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16579i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16580j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16581k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16582l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16583m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16584n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16585o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16586p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16587q;

    /* renamed from: r, reason: collision with root package name */
    protected String f16588r;

    /* renamed from: s, reason: collision with root package name */
    protected String f16589s;

    /* renamed from: t, reason: collision with root package name */
    protected String f16590t;

    /* renamed from: u, reason: collision with root package name */
    protected String f16591u;

    /* renamed from: v, reason: collision with root package name */
    protected String f16592v;

    /* renamed from: w, reason: collision with root package name */
    protected String f16593w;

    /* renamed from: x, reason: collision with root package name */
    protected String f16594x;

    /* renamed from: y, reason: collision with root package name */
    protected String f16595y;

    public Sdtsdt_GuardaConfiguracion() {
        this(new u0(Sdtsdt_GuardaConfiguracion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16570z.get(str);
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_direcciones() {
        return this.f16579i;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliocodpos() {
        return this.f16594x;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliodir() {
        return this.f16592v;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliodirlsel() {
        return this.f16593w;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliosucursal() {
        return this.f16590t;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliosucursalid() {
        return this.f16589s;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliotipoentrega() {
        return this.f16591u;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_normalexpress() {
        return this.f16595y;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_sdtfechas() {
        return this.f16578h;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_sdthorarios() {
        return this.f16577g;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_comentario() {
        return this.f16580j;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_direccion() {
        return this.f16581k;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_horario() {
        return this.f16582l;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_horario1() {
        return this.f16583m;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_llamada() {
        return this.f16584n;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_llamadasimilar() {
        return this.f16585o;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_sucursal() {
        return this.f16586p;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_tipoentrega() {
        return this.f16587q;
    }

    public String getgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_tipoenvio() {
        return this.f16588r;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16580j = "";
        this.f16571a = (byte) 1;
        this.f16581k = "";
        this.f16582l = "";
        this.f16583m = "";
        this.f16584n = "";
        this.f16585o = "";
        this.f16586p = "";
        this.f16587q = "";
        this.f16588r = "";
        this.f16577g = "";
        this.f16578h = "";
        this.f16589s = "";
        this.f16590t = "";
        this.f16591u = "";
        this.f16592v = "";
        this.f16593w = "";
        this.f16594x = "";
        this.f16579i = "";
        this.f16595y = "";
        this.f16574d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16576f = false;
        this.f16574d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16573c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16574d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16572b = (short) 0;
                this.f16575e = false;
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_COMENTARIO")) {
                    this.f16580j = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_DIRECCION")) {
                    this.f16581k = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_HORARIO")) {
                    this.f16582l = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_HORARIO1")) {
                    this.f16583m = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_LLAMADA")) {
                    this.f16584n = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_LLAMADASIMILAR")) {
                    this.f16585o = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_SUCURSAL")) {
                    this.f16586p = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_TIPOENTREGA")) {
                    this.f16587q = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_SECCION_TIPOENVIO")) {
                    this.f16588r = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_SDTHORARIOS")) {
                    this.f16577g = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_SDTFECHAS")) {
                    this.f16578h = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_DOMICILIOSUCURSALID")) {
                    this.f16589s = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_DOMICILIOSUCURSAL")) {
                    this.f16590t = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_DOMICILIOTIPOENTREGA")) {
                    this.f16591u = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_DOMICILIODIR")) {
                    this.f16592v = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_DOMICILIODIRLSEL")) {
                    this.f16593w = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_DOMICILIOCODPOS")) {
                    this.f16594x = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_DIRECCIONES")) {
                    this.f16579i = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CHECK_HORARIO_NORMALEXPRESS")) {
                    this.f16595y = jVar.m0();
                    this.f16575e = true;
                    if (t02 > 0) {
                        this.f16572b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16575e) {
                    this.f16572b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16573c = (short) (this.f16573c + 1);
                if (this.f16572b == 0 || this.f16576f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16574d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16573c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_direcciones(String str) {
        this.f16571a = (byte) 0;
        this.f16579i = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliocodpos(String str) {
        this.f16571a = (byte) 0;
        this.f16594x = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliodir(String str) {
        this.f16571a = (byte) 0;
        this.f16592v = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliodirlsel(String str) {
        this.f16571a = (byte) 0;
        this.f16593w = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliosucursal(String str) {
        this.f16571a = (byte) 0;
        this.f16590t = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliosucursalid(String str) {
        this.f16571a = (byte) 0;
        this.f16589s = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_domiciliotipoentrega(String str) {
        this.f16571a = (byte) 0;
        this.f16591u = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_normalexpress(String str) {
        this.f16571a = (byte) 0;
        this.f16595y = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_sdtfechas(String str) {
        this.f16571a = (byte) 0;
        this.f16578h = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_horario_sdthorarios(String str) {
        this.f16571a = (byte) 0;
        this.f16577g = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_comentario(String str) {
        this.f16571a = (byte) 0;
        this.f16580j = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_direccion(String str) {
        this.f16571a = (byte) 0;
        this.f16581k = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_horario(String str) {
        this.f16571a = (byte) 0;
        this.f16582l = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_horario1(String str) {
        this.f16571a = (byte) 0;
        this.f16583m = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_llamada(String str) {
        this.f16571a = (byte) 0;
        this.f16584n = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_llamadasimilar(String str) {
        this.f16571a = (byte) 0;
        this.f16585o = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_sucursal(String str) {
        this.f16571a = (byte) 0;
        this.f16586p = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_tipoentrega(String str) {
        this.f16571a = (byte) 0;
        this.f16587q = str;
    }

    public void setgxTv_Sdtsdt_GuardaConfiguracion_Check_seccion_tipoenvio(String str) {
        this.f16571a = (byte) 0;
        this.f16588r = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_GuardaConfiguracion";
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
        kVar.s("CHECK_SECCION_COMENTARIO", this.f16580j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_DIRECCION", this.f16581k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_HORARIO", this.f16582l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_HORARIO1", this.f16583m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_LLAMADA", this.f16584n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_LLAMADASIMILAR", this.f16585o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_SUCURSAL", this.f16586p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_TIPOENTREGA", this.f16587q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_SECCION_TIPOENVIO", this.f16588r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_SDTHORARIOS", this.f16577g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_SDTFECHAS", this.f16578h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_DOMICILIOSUCURSALID", this.f16589s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_DOMICILIOSUCURSAL", this.f16590t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_DOMICILIOTIPOENTREGA", this.f16591u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_DOMICILIODIR", this.f16592v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_DOMICILIODIRLSEL", this.f16593w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_DOMICILIOCODPOS", this.f16594x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_DIRECCIONES", this.f16579i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CHECK_HORARIO_NORMALEXPRESS", this.f16595y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_GuardaConfiguracion(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_GuardaConfiguracion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_GuardaConfiguracion(u0 u0Var) {
        super(u0Var, "Sdtsdt_GuardaConfiguracion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("CHECK_SECCION_COMENTARIO", this.f16580j, false, false);
        AddObjectProperty("CHECK_SECCION_DIRECCION", this.f16581k, false, false);
        AddObjectProperty("CHECK_SECCION_HORARIO", this.f16582l, false, false);
        AddObjectProperty("CHECK_SECCION_HORARIO1", this.f16583m, false, false);
        AddObjectProperty("CHECK_SECCION_LLAMADA", this.f16584n, false, false);
        AddObjectProperty("CHECK_SECCION_LLAMADASIMILAR", this.f16585o, false, false);
        AddObjectProperty("CHECK_SECCION_SUCURSAL", this.f16586p, false, false);
        AddObjectProperty("CHECK_SECCION_TIPOENTREGA", this.f16587q, false, false);
        AddObjectProperty("CHECK_SECCION_TIPOENVIO", this.f16588r, false, false);
        AddObjectProperty("CHECK_HORARIO_SDTHORARIOS", this.f16577g, false, false);
        AddObjectProperty("CHECK_HORARIO_SDTFECHAS", this.f16578h, false, false);
        AddObjectProperty("CHECK_HORARIO_DOMICILIOSUCURSALID", this.f16589s, false, false);
        AddObjectProperty("CHECK_HORARIO_DOMICILIOSUCURSAL", this.f16590t, false, false);
        AddObjectProperty("CHECK_HORARIO_DOMICILIOTIPOENTREGA", this.f16591u, false, false);
        AddObjectProperty("CHECK_HORARIO_DOMICILIODIR", this.f16592v, false, false);
        AddObjectProperty("CHECK_HORARIO_DOMICILIODIRLSEL", this.f16593w, false, false);
        AddObjectProperty("CHECK_HORARIO_DOMICILIOCODPOS", this.f16594x, false, false);
        AddObjectProperty("CHECK_HORARIO_DIRECCIONES", this.f16579i, false, false);
        AddObjectProperty("CHECK_HORARIO_NORMALEXPRESS", this.f16595y, false, false);
    }
}
