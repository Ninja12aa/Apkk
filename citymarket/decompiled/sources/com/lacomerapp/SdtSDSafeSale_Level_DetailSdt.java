package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDSafeSale_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: z, reason: collision with root package name */
    private static HashMap f12077z = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12078a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12079b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12080c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12081d;

    /* renamed from: e, reason: collision with root package name */
    protected int f12082e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12083f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f12084g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12085h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12086i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12087j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12088k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12089l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12090m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12091n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12092o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12093p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12094q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12095r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12096s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12097t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12098u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12099v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12100w;

    /* renamed from: x, reason: collision with root package name */
    protected h2.p f12101x;

    /* renamed from: y, reason: collision with root package name */
    protected h2.p f12102y;

    public SdtSDSafeSale_Level_DetailSdt() {
        this(new u0(SdtSDSafeSale_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12077z.get(str);
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Aux_pgmname() {
        return this.f12098u;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Campobusqueda() {
        return this.f12095r;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Descripcionmensaje() {
        return this.f12094q;
    }

    @k0
    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Flechaseleccion() {
        return this.f12100w;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f12092o;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Formatoseleccionado() {
        return this.f12096s;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Gxdynprop() {
        return this.f12087j;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Gxprops_sdtseguimientosf() {
        return this.f12085h;
    }

    public BigDecimal getgxTv_SdtSDSafeSale_Level_DetailSdt_Importetotal() {
        return this.f12084g;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Menuseccion() {
        return this.f12097t;
    }

    public long getgxTv_SdtSDSafeSale_Level_DetailSdt_Pedidoid() {
        return this.f12083f;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Pgmname() {
        return this.f12086i;
    }

    public h2.p getgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtseguimientosf() {
        if (this.f12101x == null) {
            this.f12101x = new h2.p(SdtSDTSeguimientoSF.class, "SDTSeguimientoSF", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12078a = (byte) 0;
        return this.f12101x;
    }

    public boolean getgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtseguimientosf_IsNull() {
        return this.f12101x == null;
    }

    public h2.p getgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f12102y == null) {
            this.f12102y = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12078a = (byte) 0;
        return this.f12102y;
    }

    public boolean getgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f12102y == null;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Strclieid() {
        return this.f12099v;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Sucursalnombre() {
        return this.f12091n;
    }

    public int getgxTv_SdtSDSafeSale_Level_DetailSdt_Timercarrito() {
        return this.f12082e;
    }

    public String getgxTv_SdtSDSafeSale_Level_DetailSdt_Titulo() {
        return this.f12093p;
    }

    public short getgxTv_SdtSDSafeSale_Level_DetailSdt_Totalarticulos() {
        return this.f12079b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12090m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12085h = "";
        this.f12078a = (byte) 1;
        this.f12091n = "";
        this.f12100w = "";
        this.f12092o = "";
        this.f12084g = h2.k.f28513a;
        this.f12093p = "";
        this.f12094q = "";
        this.f12095r = "";
        this.f12096s = "";
        this.f12097t = "";
        this.f12098u = "";
        this.f12099v = "";
        this.f12086i = "";
        this.f12087j = "";
        this.f12088k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12090m = false;
        this.f12088k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12081d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12088k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12080c = (short) 0;
                this.f12089l = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtseguimientosf")) {
                    this.f12085h = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtseguimientosf")) {
                    if (this.f12101x == null) {
                        this.f12101x = new h2.p(SdtSDTSeguimientoSF.class, "SDTSeguimientoSF", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f12101x.S(jVar, "Sdtseguimientosf");
                    }
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtseguimientosf")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f12102y == null) {
                        this.f12102y = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f12102y.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f12079b = (short) getnumericvalue(jVar.m0());
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f12091n = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f12100w = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f12092o = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f12084g = h2.k.f(jVar.m0());
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f12093p = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f12094q = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f12095r = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f12082e = (int) getnumericvalue(jVar.m0());
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f12096s = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f12097t = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Aux_pgmname")) {
                    this.f12098u = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Strclieid")) {
                    this.f12099v = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f12083f = getnumericvalue(jVar.m0());
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f12086i = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f12087j = jVar.m0();
                    this.f12089l = true;
                    if (t02 > 0) {
                        this.f12080c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12089l) {
                    this.f12080c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12081d = (short) (this.f12081d + 1);
                if (this.f12080c == 0 || this.f12090m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12088k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12081d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtseguimientosf", d0.trim(this.f12085h));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f12101x != null) {
            for (int i10 = 0; i10 < this.f12101x.size(); i10++) {
                SdtSDTSeguimientoSF sdtSDTSeguimientoSF = (SdtSDTSeguimientoSF) this.f12101x.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSeguimientoSF", dVar, f10);
                sdtSDTSeguimientoSF.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtseguimientosf", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f12102y != null) {
            for (int i11 = 0; i11 < this.f12102y.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f12102y.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f12079b, 4, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f12091n));
        String str = this.f12100w;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f12100w) : h2.r.b(this.f12092o));
        dVar.b("Importetotal", d0.trim(d0.str(this.f12084g, 18, 2)));
        dVar.b("Titulo", d0.trim(this.f12093p));
        dVar.b("Descripcionmensaje", d0.trim(this.f12094q));
        dVar.b("Campobusqueda", d0.trim(this.f12095r));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f12082e, 6, 0)));
        dVar.b("Formatoseleccionado", d0.trim(this.f12096s));
        dVar.b("Menuseccion", d0.trim(this.f12097t));
        dVar.b("Aux_pgmname", d0.trim(this.f12098u));
        dVar.b("Strclieid", d0.trim(this.f12099v));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f12083f, 10, 0)));
        dVar.b("Pgmname", d0.trim(this.f12086i));
        dVar.b("Gxdynprop", d0.trim(this.f12087j));
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Aux_pgmname(String str) {
        this.f12078a = (byte) 0;
        this.f12098u = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Campobusqueda(String str) {
        this.f12078a = (byte) 0;
        this.f12095r = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f12078a = (byte) 0;
        this.f12094q = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Flechaseleccion(String str) {
        this.f12078a = (byte) 0;
        this.f12100w = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f12078a = (byte) 0;
        this.f12092o = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f12078a = (byte) 0;
        this.f12096s = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Gxdynprop(String str) {
        this.f12078a = (byte) 0;
        this.f12087j = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Gxprops_sdtseguimientosf(String str) {
        this.f12078a = (byte) 0;
        this.f12085h = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f12078a = (byte) 0;
        this.f12084g = bigDecimal;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Menuseccion(String str) {
        this.f12078a = (byte) 0;
        this.f12097t = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Pedidoid(long j10) {
        this.f12078a = (byte) 0;
        this.f12083f = j10;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Pgmname(String str) {
        this.f12078a = (byte) 0;
        this.f12086i = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtseguimientosf(h2.p pVar) {
        this.f12078a = (byte) 0;
        this.f12101x = pVar;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtseguimientosf_SetNull() {
        this.f12101x = null;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f12078a = (byte) 0;
        this.f12102y = pVar;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f12102y = null;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Strclieid(String str) {
        this.f12078a = (byte) 0;
        this.f12099v = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Sucursalnombre(String str) {
        this.f12078a = (byte) 0;
        this.f12091n = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Timercarrito(int i10) {
        this.f12078a = (byte) 0;
        this.f12082e = i10;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Titulo(String str) {
        this.f12078a = (byte) 0;
        this.f12093p = str;
    }

    public void setgxTv_SdtSDSafeSale_Level_DetailSdt_Totalarticulos(short s10) {
        this.f12078a = (byte) 0;
        this.f12079b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDSafeSale_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtseguimientosf", this.f12085h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f12101x != null) {
            this.f12101x.e0(kVar, "Sdtseguimientosf", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f12102y != null) {
            this.f12102y.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f12079b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f12091n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f12100w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f12092o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f12084g, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f12093p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f12094q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f12095r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f12082e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f12096s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f12097t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Aux_pgmname", this.f12098u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Strclieid", this.f12099v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f12083f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f12086i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f12087j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDSafeSale_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDSafeSale_Level_DetailSdt");
        this.f12101x = null;
        this.f12102y = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDSafeSale_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDSafeSale_Level_DetailSdt");
        this.f12101x = null;
        this.f12102y = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtseguimientosf", this.f12085h, false, false);
        h2.p pVar = this.f12101x;
        if (pVar != null) {
            AddObjectProperty("Sdtseguimientosf", pVar, false, false);
        }
        h2.p pVar2 = this.f12102y;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Short.valueOf(this.f12079b), false, false);
        AddObjectProperty("Sucursalnombre", this.f12091n, false, false);
        AddObjectProperty("Flechaseleccion", this.f12100w, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f12092o, false, false);
        AddObjectProperty("Importetotal", d0.ltrim(d0.strNoRound(this.f12084g, 18, 2)), false, false);
        AddObjectProperty("Titulo", this.f12093p, false, false);
        AddObjectProperty("Descripcionmensaje", this.f12094q, false, false);
        AddObjectProperty("Campobusqueda", this.f12095r, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f12082e), false, false);
        AddObjectProperty("Formatoseleccionado", this.f12096s, false, false);
        AddObjectProperty("Menuseccion", this.f12097t, false, false);
        AddObjectProperty("Aux_pgmname", this.f12098u, false, false);
        AddObjectProperty("Strclieid", this.f12099v, false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f12083f), false, false);
        AddObjectProperty("Pgmname", this.f12086i, false, false);
        AddObjectProperty("Gxdynprop", this.f12087j, false, false);
    }
}
