package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDDepartamentos_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap C = new HashMap();
    protected h2.p A;
    protected h2.p B;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11183a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11184b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11185c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11186d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11187e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f11188f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11189g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11190h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11191i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11192j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11193k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11194l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11195m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11196n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11197o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11198p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11199q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11200r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11201s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11202t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11203u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11204v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11205w;

    /* renamed from: x, reason: collision with root package name */
    protected String f11206x;

    /* renamed from: y, reason: collision with root package name */
    protected String f11207y;

    /* renamed from: z, reason: collision with root package name */
    protected String f11208z;

    public SdtSDDepartamentos_Level_DetailSdt() {
        this(new u0(SdtSDDepartamentos_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) C.get(str);
    }

    @k0
    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Alwayson() {
        return this.f11206x;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Alwayson_gxi() {
        return this.f11199q;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Autbinw() {
        return this.f11204v;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Campobusqueda() {
        return this.f11197o;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Descripcionmensaje() {
        return this.f11198p;
    }

    @k0
    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Flechaseleccion() {
        return this.f11205w;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11195m;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Formatoseleccionado() {
        return this.f11203u;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Gxdynprop() {
        return this.f11190h;
    }

    @k0
    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocancelacion() {
        return this.f11208z;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocancelacion_gxi() {
        return this.f11201s;
    }

    @k0
    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocierraaviso() {
        return this.f11207y;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocierraaviso_gxi() {
        return this.f11200r;
    }

    public BigDecimal getgxTv_SdtSDDepartamentos_Level_DetailSdt_Importetotal() {
        return this.f11188f;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Menuseccion() {
        return this.f11202t;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Pgmname() {
        return this.f11189g;
    }

    public h2.p getgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtdepartamentooff() {
        if (this.A == null) {
            this.A = new h2.p(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class, "SDTDepartamentoOffItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11183a = (byte) 0;
        return this.A;
    }

    public boolean getgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtdepartamentooff_IsNull() {
        return this.A == null;
    }

    public h2.p getgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.B == null) {
            this.B = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11183a = (byte) 0;
        return this.B;
    }

    public boolean getgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.B == null;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Sucursalnombre() {
        return this.f11194l;
    }

    public int getgxTv_SdtSDDepartamentos_Level_DetailSdt_Timercarrito() {
        return this.f11187e;
    }

    public String getgxTv_SdtSDDepartamentos_Level_DetailSdt_Titulo() {
        return this.f11196n;
    }

    public int getgxTv_SdtSDDepartamentos_Level_DetailSdt_Totalarticulos() {
        return this.f11186d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11193k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11183a = (byte) 1;
        this.f11194l = "";
        this.f11205w = "";
        this.f11195m = "";
        this.f11188f = h2.k.f28513a;
        this.f11196n = "";
        this.f11197o = "";
        this.f11198p = "";
        this.f11206x = "";
        this.f11199q = "";
        this.f11207y = "";
        this.f11200r = "";
        this.f11208z = "";
        this.f11201s = "";
        this.f11202t = "";
        this.f11203u = "";
        this.f11189g = "";
        this.f11204v = "";
        this.f11190h = "";
        this.f11191i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11193k = false;
        this.f11191i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11185c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11191i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11184b = (short) 0;
                this.f11192j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtdepartamentooff")) {
                    if (this.A == null) {
                        this.A = new h2.p(SdtSDTDepartamentoOff_SDTDepartamentoOffItem.class, "SDTDepartamentoOffItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.A.S(jVar, "Sdtdepartamentooff");
                    }
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtdepartamentooff")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.B == null) {
                        this.B = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.B.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11186d = (int) getnumericvalue(jVar.m0());
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11194l = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f11205w = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11195m = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11188f = h2.k.f(jVar.m0());
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11196n = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11197o = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f11198p = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.f11206x = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f11199q = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocierraaviso")) {
                    this.f11207y = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocierraaviso_GXI")) {
                    this.f11200r = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocancelacion")) {
                    this.f11208z = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocancelacion_GXI")) {
                    this.f11201s = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11187e = (int) getnumericvalue(jVar.m0());
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11202t = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11203u = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11189g = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f11204v = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11190h = jVar.m0();
                    this.f11192j = true;
                    if (t02 > 0) {
                        this.f11184b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11192j) {
                    this.f11184b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11185c = (short) (this.f11185c + 1);
                if (this.f11184b == 0 || this.f11193k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11191i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11185c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.A != null) {
            for (int i10 = 0; i10 < this.A.size(); i10++) {
                SdtSDTDepartamentoOff_SDTDepartamentoOffItem sdtSDTDepartamentoOff_SDTDepartamentoOffItem = (SdtSDTDepartamentoOff_SDTDepartamentoOffItem) this.A.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTDepartamentoOff.SDTDepartamentoOffItem", dVar, f10);
                sdtSDTDepartamentoOff_SDTDepartamentoOffItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtdepartamentooff", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.B != null) {
            for (int i11 = 0; i11 < this.B.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.B.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11186d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11194l));
        String str = this.f11205w;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f11205w) : h2.r.b(this.f11195m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11188f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11196n));
        dVar.b("Campobusqueda", d0.trim(this.f11197o));
        dVar.b("Descripcionmensaje", d0.trim(this.f11198p));
        String str2 = this.f11206x;
        dVar.b("Alwayson", (str2 == null || str2.length() != 0) ? d0.trim(this.f11206x) : h2.r.b(this.f11199q));
        String str3 = this.f11207y;
        dVar.b("Iconocierraaviso", (str3 == null || str3.length() != 0) ? d0.trim(this.f11207y) : h2.r.b(this.f11200r));
        String str4 = this.f11208z;
        dVar.b("Iconocancelacion", (str4 == null || str4.length() != 0) ? d0.trim(this.f11208z) : h2.r.b(this.f11201s));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11187e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11202t));
        dVar.b("Formatoseleccionado", d0.trim(this.f11203u));
        dVar.b("Pgmname", d0.trim(this.f11189g));
        dVar.b("Autbinw", d0.trim(this.f11204v));
        dVar.b("Gxdynprop", d0.trim(this.f11190h));
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Alwayson(String str) {
        this.f11183a = (byte) 0;
        this.f11206x = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f11183a = (byte) 0;
        this.f11199q = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Autbinw(String str) {
        this.f11183a = (byte) 0;
        this.f11204v = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Campobusqueda(String str) {
        this.f11183a = (byte) 0;
        this.f11197o = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11183a = (byte) 0;
        this.f11198p = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11183a = (byte) 0;
        this.f11205w = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11183a = (byte) 0;
        this.f11195m = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11183a = (byte) 0;
        this.f11203u = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Gxdynprop(String str) {
        this.f11183a = (byte) 0;
        this.f11190h = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocancelacion(String str) {
        this.f11183a = (byte) 0;
        this.f11208z = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocancelacion_gxi(String str) {
        this.f11183a = (byte) 0;
        this.f11201s = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocierraaviso(String str) {
        this.f11183a = (byte) 0;
        this.f11207y = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Iconocierraaviso_gxi(String str) {
        this.f11183a = (byte) 0;
        this.f11200r = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11183a = (byte) 0;
        this.f11188f = bigDecimal;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Menuseccion(String str) {
        this.f11183a = (byte) 0;
        this.f11202t = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Pgmname(String str) {
        this.f11183a = (byte) 0;
        this.f11189g = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtdepartamentooff(h2.p pVar) {
        this.f11183a = (byte) 0;
        this.A = pVar;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtdepartamentooff_SetNull() {
        this.A = null;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11183a = (byte) 0;
        this.B = pVar;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.B = null;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11183a = (byte) 0;
        this.f11194l = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Timercarrito(int i10) {
        this.f11183a = (byte) 0;
        this.f11187e = i10;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Titulo(String str) {
        this.f11183a = (byte) 0;
        this.f11196n = str;
    }

    public void setgxTv_SdtSDDepartamentos_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11183a = (byte) 0;
        this.f11186d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDDepartamentos_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.A != null) {
            this.A.e0(kVar, "Sdtdepartamentooff", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.B != null) {
            this.B.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11186d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11194l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f11205w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11195m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11188f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11196n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11197o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f11198p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.f11206x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f11199q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocierraaviso", this.f11207y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocierraaviso_GXI", this.f11200r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocancelacion", this.f11208z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocancelacion_GXI", this.f11201s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11187e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11202t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11203u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11189g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f11204v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11190h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDDepartamentos_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDDepartamentos_Level_DetailSdt");
        this.A = null;
        this.B = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDDepartamentos_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDDepartamentos_Level_DetailSdt");
        this.A = null;
        this.B = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.A;
        if (pVar != null) {
            AddObjectProperty("Sdtdepartamentooff", pVar, false, false);
        }
        h2.p pVar2 = this.B;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11186d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11194l, false, false);
        AddObjectProperty("Flechaseleccion", this.f11205w, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11195m, false, false);
        AddObjectProperty("Importetotal", this.f11188f, false, false);
        AddObjectProperty("Titulo", this.f11196n, false, false);
        AddObjectProperty("Campobusqueda", this.f11197o, false, false);
        AddObjectProperty("Descripcionmensaje", this.f11198p, false, false);
        AddObjectProperty("Alwayson", this.f11206x, false, false);
        AddObjectProperty("Alwayson_GXI", this.f11199q, false, false);
        AddObjectProperty("Iconocierraaviso", this.f11207y, false, false);
        AddObjectProperty("Iconocierraaviso_GXI", this.f11200r, false, false);
        AddObjectProperty("Iconocancelacion", this.f11208z, false, false);
        AddObjectProperty("Iconocancelacion_GXI", this.f11201s, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11187e), false, false);
        AddObjectProperty("Menuseccion", this.f11202t, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11203u, false, false);
        AddObjectProperty("Pgmname", this.f11189g, false, false);
        AddObjectProperty("Autbinw", this.f11204v, false, false);
        AddObjectProperty("Gxdynprop", this.f11190h, false, false);
    }
}
