package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDPlantillaMisDir_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap F = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected h2.p D;
    protected h2.p E;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11852a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11853b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11854c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11855d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11856e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f11857f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11858g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11859h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11860i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11861j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11862k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f11863l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11864m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11865n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11866o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11867p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11868q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11869r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11870s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11871t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11872u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11873v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11874w;

    /* renamed from: x, reason: collision with root package name */
    protected String f11875x;

    /* renamed from: y, reason: collision with root package name */
    protected String f11876y;

    /* renamed from: z, reason: collision with root package name */
    protected String f11877z;

    public SdtSDPlantillaMisDir_Level_DetailSdt() {
        this(new u0(SdtSDPlantillaMisDir_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) F.get(str);
    }

    @k0
    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Alwayson() {
        return this.C;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Alwayson_gxi() {
        return this.f11871t;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Autbinw() {
        return this.f11876y;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Campobusqueda() {
        return this.f11867p;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Descripcionmensaje() {
        return this.f11868q;
    }

    @k0
    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Flechaseleccion() {
        return this.A;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11865n;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Formatoseleccionado() {
        return this.f11873v;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Gxdynprop() {
        return this.f11860i;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Gxprops_sdtdirecciones() {
        return this.f11858g;
    }

    public BigDecimal getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Importetotal() {
        return this.f11857f;
    }

    @k0
    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Logo() {
        return this.B;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Logo_gxi() {
        return this.f11869r;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Menuseccion() {
        return this.f11872u;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Monederocodigo() {
        return this.f11870s;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Origenotp() {
        return this.f11874w;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Pgmname() {
        return this.f11859h;
    }

    public h2.p getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtdirecciones() {
        if (this.D == null) {
            this.D = new h2.p(SdtSDTDirecciones_SDTDireccionesItem.class, "SDTDireccionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11852a = (byte) 0;
        return this.D;
    }

    public boolean getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtdirecciones_IsNull() {
        return this.D == null;
    }

    public h2.p getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.E == null) {
            this.E = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11852a = (byte) 0;
        return this.E;
    }

    public boolean getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.E == null;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Stringclieid() {
        return this.f11877z;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sucursalnombre() {
        return this.f11864m;
    }

    public int getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Timercarrito() {
        return this.f11856e;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Titulo() {
        return this.f11866o;
    }

    public String getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Tokenorigen() {
        return this.f11875x;
    }

    public int getgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Totalarticulos() {
        return this.f11855d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11863l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11858g = "";
        this.f11852a = (byte) 1;
        this.f11864m = "";
        this.A = "";
        this.f11865n = "";
        this.f11857f = h2.k.f28513a;
        this.f11866o = "";
        this.f11867p = "";
        this.f11868q = "";
        this.B = "";
        this.f11869r = "";
        this.f11870s = "";
        this.C = "";
        this.f11871t = "";
        this.f11872u = "";
        this.f11873v = "";
        this.f11874w = "";
        this.f11875x = "";
        this.f11859h = "";
        this.f11876y = "";
        this.f11877z = "";
        this.f11860i = "";
        this.f11861j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11863l = false;
        this.f11861j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11854c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11861j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11853b = (short) 0;
                this.f11862k = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtdirecciones")) {
                    this.f11858g = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtdirecciones")) {
                    if (this.D == null) {
                        this.D = new h2.p(SdtSDTDirecciones_SDTDireccionesItem.class, "SDTDireccionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.D.S(jVar, "Sdtdirecciones");
                    }
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtdirecciones")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.E == null) {
                        this.E = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.E.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11855d = (int) getnumericvalue(jVar.m0());
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11864m = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.A = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11865n = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11857f = h2.k.f(jVar.m0());
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11866o = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11867p = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f11868q = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.B = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f11869r = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monederocodigo")) {
                    this.f11870s = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.C = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f11871t = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11856e = (int) getnumericvalue(jVar.m0());
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11872u = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11873v = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origenotp")) {
                    this.f11874w = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tokenorigen")) {
                    this.f11875x = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11859h = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f11876y = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Stringclieid")) {
                    this.f11877z = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11860i = jVar.m0();
                    this.f11862k = true;
                    if (t02 > 0) {
                        this.f11853b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11862k) {
                    this.f11853b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11854c = (short) (this.f11854c + 1);
                if (this.f11853b == 0 || this.f11863l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11861j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11854c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtdirecciones", d0.trim(this.f11858g));
        b2.e f10 = b2.a.f5233a.f();
        if (this.D != null) {
            for (int i10 = 0; i10 < this.D.size(); i10++) {
                SdtSDTDirecciones_SDTDireccionesItem sdtSDTDirecciones_SDTDireccionesItem = (SdtSDTDirecciones_SDTDireccionesItem) this.D.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTDirecciones.SDTDireccionesItem", dVar, f10);
                sdtSDTDirecciones_SDTDireccionesItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtdirecciones", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.E != null) {
            for (int i11 = 0; i11 < this.E.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.E.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11855d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11864m));
        String str = this.A;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.A) : h2.r.b(this.f11865n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11857f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11866o));
        dVar.b("Campobusqueda", d0.trim(this.f11867p));
        dVar.b("Descripcionmensaje", d0.trim(this.f11868q));
        String str2 = this.B;
        dVar.b("Logo", (str2 == null || str2.length() != 0) ? d0.trim(this.B) : h2.r.b(this.f11869r));
        dVar.b("Monederocodigo", d0.trim(this.f11870s));
        String str3 = this.C;
        dVar.b("Alwayson", (str3 == null || str3.length() != 0) ? d0.trim(this.C) : h2.r.b(this.f11871t));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11856e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11872u));
        dVar.b("Formatoseleccionado", d0.trim(this.f11873v));
        dVar.b("Origenotp", d0.trim(this.f11874w));
        dVar.b("Tokenorigen", d0.trim(this.f11875x));
        dVar.b("Pgmname", d0.trim(this.f11859h));
        dVar.b("Autbinw", d0.trim(this.f11876y));
        dVar.b("Stringclieid", d0.trim(this.f11877z));
        dVar.b("Gxdynprop", d0.trim(this.f11860i));
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Alwayson(String str) {
        this.f11852a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f11852a = (byte) 0;
        this.f11871t = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Autbinw(String str) {
        this.f11852a = (byte) 0;
        this.f11876y = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Campobusqueda(String str) {
        this.f11852a = (byte) 0;
        this.f11867p = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11852a = (byte) 0;
        this.f11868q = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11852a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11852a = (byte) 0;
        this.f11865n = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11852a = (byte) 0;
        this.f11873v = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Gxdynprop(String str) {
        this.f11852a = (byte) 0;
        this.f11860i = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Gxprops_sdtdirecciones(String str) {
        this.f11852a = (byte) 0;
        this.f11858g = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11852a = (byte) 0;
        this.f11857f = bigDecimal;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Logo(String str) {
        this.f11852a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Logo_gxi(String str) {
        this.f11852a = (byte) 0;
        this.f11869r = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Menuseccion(String str) {
        this.f11852a = (byte) 0;
        this.f11872u = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Monederocodigo(String str) {
        this.f11852a = (byte) 0;
        this.f11870s = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Origenotp(String str) {
        this.f11852a = (byte) 0;
        this.f11874w = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Pgmname(String str) {
        this.f11852a = (byte) 0;
        this.f11859h = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtdirecciones(h2.p pVar) {
        this.f11852a = (byte) 0;
        this.D = pVar;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtdirecciones_SetNull() {
        this.D = null;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11852a = (byte) 0;
        this.E = pVar;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.E = null;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Stringclieid(String str) {
        this.f11852a = (byte) 0;
        this.f11877z = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11852a = (byte) 0;
        this.f11864m = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Timercarrito(int i10) {
        this.f11852a = (byte) 0;
        this.f11856e = i10;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Titulo(String str) {
        this.f11852a = (byte) 0;
        this.f11866o = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Tokenorigen(String str) {
        this.f11852a = (byte) 0;
        this.f11875x = str;
    }

    public void setgxTv_SdtSDPlantillaMisDir_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11852a = (byte) 0;
        this.f11855d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDPlantillaMisDir_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtdirecciones", this.f11858g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.D != null) {
            this.D.e0(kVar, "Sdtdirecciones", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.E != null) {
            this.E.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11855d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11864m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11865n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11857f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11866o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11867p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f11868q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f11869r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monederocodigo", this.f11870s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f11871t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11856e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11872u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11873v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origenotp", this.f11874w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tokenorigen", this.f11875x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11859h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f11876y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Stringclieid", this.f11877z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11860i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDPlantillaMisDir_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDPlantillaMisDir_Level_DetailSdt");
        this.D = null;
        this.E = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDPlantillaMisDir_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDPlantillaMisDir_Level_DetailSdt");
        this.D = null;
        this.E = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtdirecciones", this.f11858g, false, false);
        h2.p pVar = this.D;
        if (pVar != null) {
            AddObjectProperty("Sdtdirecciones", pVar, false, false);
        }
        h2.p pVar2 = this.E;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11855d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11864m, false, false);
        AddObjectProperty("Flechaseleccion", this.A, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11865n, false, false);
        AddObjectProperty("Importetotal", this.f11857f, false, false);
        AddObjectProperty("Titulo", this.f11866o, false, false);
        AddObjectProperty("Campobusqueda", this.f11867p, false, false);
        AddObjectProperty("Descripcionmensaje", this.f11868q, false, false);
        AddObjectProperty("Logo", this.B, false, false);
        AddObjectProperty("Logo_GXI", this.f11869r, false, false);
        AddObjectProperty("Monederocodigo", this.f11870s, false, false);
        AddObjectProperty("Alwayson", this.C, false, false);
        AddObjectProperty("Alwayson_GXI", this.f11871t, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11856e), false, false);
        AddObjectProperty("Menuseccion", this.f11872u, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11873v, false, false);
        AddObjectProperty("Origenotp", this.f11874w, false, false);
        AddObjectProperty("Tokenorigen", this.f11875x, false, false);
        AddObjectProperty("Pgmname", this.f11859h, false, false);
        AddObjectProperty("Autbinw", this.f11876y, false, false);
        AddObjectProperty("Stringclieid", this.f11877z, false, false);
        AddObjectProperty("Gxdynprop", this.f11860i, false, false);
    }
}
