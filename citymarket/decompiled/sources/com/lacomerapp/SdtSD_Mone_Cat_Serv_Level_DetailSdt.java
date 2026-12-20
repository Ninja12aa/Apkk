package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_Cat_Serv_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap A = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14859a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14860b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14861c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14862d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f14863e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14864f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14865g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14866h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14867i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14868j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f14869k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f14870l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14871m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14872n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14873o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14874p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14875q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14876r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14877s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14878t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14879u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14880v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14881w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14882x;

    /* renamed from: y, reason: collision with root package name */
    protected h2.p f14883y;

    /* renamed from: z, reason: collision with root package name */
    protected h2.p f14884z;

    public SdtSD_Mone_Cat_Serv_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_Cat_Serv_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) A.get(str);
    }

    @k0
    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Alwayson() {
        return this.f14882x;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Alwayson_gxi() {
        return this.f14876r;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Campobusqueda() {
        return this.f14875q;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Cuentamonedero() {
        return this.f14879u;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Flechaseleccion() {
        return this.f14880v;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14872n;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Formatoseleccionado() {
        return this.f14878t;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Gxdynprop() {
        return this.f14867i;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Gxprops_sdtbiller_cat() {
        return this.f14864f;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Img_tarjetav() {
        return this.f14881w;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Img_tarjetav_gxi() {
        return this.f14874p;
    }

    public BigDecimal getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Importetotal() {
        return this.f14863e;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Menuseccion() {
        return this.f14877s;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Pgmname() {
        return this.f14866h;
    }

    public h2.p getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtbiller_cat() {
        if (this.f14883y == null) {
            this.f14883y = new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14859a = (byte) 0;
        return this.f14883y;
    }

    public boolean getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtbiller_cat_IsNull() {
        return this.f14883y == null;
    }

    public h2.p getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f14884z == null) {
            this.f14884z = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14859a = (byte) 0;
        return this.f14884z;
    }

    public boolean getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f14884z == null;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sucursalnombre() {
        return this.f14871m;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Time() {
        return this.f14865g;
    }

    public String getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Titulo() {
        return this.f14873o;
    }

    public int getgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Totalarticulos() {
        return this.f14862d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14870l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14864f = "";
        this.f14859a = (byte) 1;
        this.f14871m = "";
        this.f14880v = "";
        this.f14872n = "";
        this.f14863e = h2.k.f28513a;
        this.f14873o = "";
        this.f14881w = "";
        this.f14874p = "";
        this.f14875q = "";
        this.f14882x = "";
        this.f14876r = "";
        this.f14877s = "";
        this.f14878t = "";
        this.f14865g = "";
        this.f14866h = "";
        this.f14879u = "";
        this.f14867i = "";
        this.f14868j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14870l = false;
        this.f14868j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14861c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14868j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14860b = (short) 0;
                this.f14869k = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtbiller_cat")) {
                    this.f14864f = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtbiller_cat")) {
                    if (this.f14883y == null) {
                        this.f14883y = new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f14883y.S(jVar, "Sdtbiller_cat");
                    }
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtbiller_cat")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f14884z == null) {
                        this.f14884z = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f14884z.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14862d = (int) getnumericvalue(jVar.m0());
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14871m = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f14880v = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14872n = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14863e = h2.k.f(jVar.m0());
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14873o = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_tarjetav")) {
                    this.f14881w = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_tarjetav_GXI")) {
                    this.f14874p = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14875q = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.f14882x = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f14876r = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14877s = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14878t = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f14865g = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14866h = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.f14879u = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f14867i = jVar.m0();
                    this.f14869k = true;
                    if (t02 > 0) {
                        this.f14860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14869k) {
                    this.f14860b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14861c = (short) (this.f14861c + 1);
                if (this.f14860b == 0 || this.f14870l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14868j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14861c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtbiller_cat", d0.trim(this.f14864f));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f14883y != null) {
            for (int i10 = 0; i10 < this.f14883y.size(); i10++) {
                SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem = (SdtSDTBiller_Cat_SDTBiller_CatItem) this.f14883y.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTBiller_Cat.SDTBiller_CatItem", dVar, f10);
                sdtSDTBiller_Cat_SDTBiller_CatItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtbiller_cat", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f14884z != null) {
            for (int i11 = 0; i11 < this.f14884z.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f14884z.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14862d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14871m));
        String str = this.f14880v;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f14880v) : h2.r.b(this.f14872n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14863e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14873o));
        String str2 = this.f14881w;
        dVar.b("Img_tarjetav", (str2 == null || str2.length() != 0) ? d0.trim(this.f14881w) : h2.r.b(this.f14874p));
        dVar.b("Campobusqueda", d0.trim(this.f14875q));
        String str3 = this.f14882x;
        dVar.b("Alwayson", (str3 == null || str3.length() != 0) ? d0.trim(this.f14882x) : h2.r.b(this.f14876r));
        dVar.b("Menuseccion", d0.trim(this.f14877s));
        dVar.b("Formatoseleccionado", d0.trim(this.f14878t));
        dVar.b("Time", d0.trim(this.f14865g));
        dVar.b("Pgmname", d0.trim(this.f14866h));
        dVar.b("Cuentamonedero", d0.trim(this.f14879u));
        dVar.b("Gxdynprop", d0.trim(this.f14867i));
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Alwayson(String str) {
        this.f14859a = (byte) 0;
        this.f14882x = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f14859a = (byte) 0;
        this.f14876r = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Campobusqueda(String str) {
        this.f14859a = (byte) 0;
        this.f14875q = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Cuentamonedero(String str) {
        this.f14859a = (byte) 0;
        this.f14879u = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14859a = (byte) 0;
        this.f14880v = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14859a = (byte) 0;
        this.f14872n = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14859a = (byte) 0;
        this.f14878t = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Gxdynprop(String str) {
        this.f14859a = (byte) 0;
        this.f14867i = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Gxprops_sdtbiller_cat(String str) {
        this.f14859a = (byte) 0;
        this.f14864f = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Img_tarjetav(String str) {
        this.f14859a = (byte) 0;
        this.f14881w = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Img_tarjetav_gxi(String str) {
        this.f14859a = (byte) 0;
        this.f14874p = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14859a = (byte) 0;
        this.f14863e = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Menuseccion(String str) {
        this.f14859a = (byte) 0;
        this.f14877s = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Pgmname(String str) {
        this.f14859a = (byte) 0;
        this.f14866h = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtbiller_cat(h2.p pVar) {
        this.f14859a = (byte) 0;
        this.f14883y = pVar;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtbiller_cat_SetNull() {
        this.f14883y = null;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14859a = (byte) 0;
        this.f14884z = pVar;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f14884z = null;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14859a = (byte) 0;
        this.f14871m = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Time(String str) {
        this.f14859a = (byte) 0;
        this.f14865g = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Titulo(String str) {
        this.f14859a = (byte) 0;
        this.f14873o = str;
    }

    public void setgxTv_SdtSD_Mone_Cat_Serv_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14859a = (byte) 0;
        this.f14862d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_Cat_Serv_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtbiller_cat", this.f14864f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f14883y != null) {
            this.f14883y.e0(kVar, "Sdtbiller_cat", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f14884z != null) {
            this.f14884z.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14862d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14871m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f14880v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14872n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14863e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14873o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_tarjetav", this.f14881w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_tarjetav_GXI", this.f14874p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14875q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.f14882x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f14876r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14877s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14878t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f14865g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14866h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.f14879u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f14867i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_Cat_Serv_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_Cat_Serv_Level_DetailSdt");
        this.f14883y = null;
        this.f14884z = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_Cat_Serv_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_Cat_Serv_Level_DetailSdt");
        this.f14883y = null;
        this.f14884z = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtbiller_cat", this.f14864f, false, false);
        h2.p pVar = this.f14883y;
        if (pVar != null) {
            AddObjectProperty("Sdtbiller_cat", pVar, false, false);
        }
        h2.p pVar2 = this.f14884z;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14862d), false, false);
        AddObjectProperty("Sucursalnombre", this.f14871m, false, false);
        AddObjectProperty("Flechaseleccion", this.f14880v, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14872n, false, false);
        AddObjectProperty("Importetotal", this.f14863e, false, false);
        AddObjectProperty("Titulo", this.f14873o, false, false);
        AddObjectProperty("Img_tarjetav", this.f14881w, false, false);
        AddObjectProperty("Img_tarjetav_GXI", this.f14874p, false, false);
        AddObjectProperty("Campobusqueda", this.f14875q, false, false);
        AddObjectProperty("Alwayson", this.f14882x, false, false);
        AddObjectProperty("Alwayson_GXI", this.f14876r, false, false);
        AddObjectProperty("Menuseccion", this.f14877s, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14878t, false, false);
        AddObjectProperty("Time", this.f14865g, false, false);
        AddObjectProperty("Pgmname", this.f14866h, false, false);
        AddObjectProperty("Cuentamonedero", this.f14879u, false, false);
        AddObjectProperty("Gxdynprop", this.f14867i, false, false);
    }
}
