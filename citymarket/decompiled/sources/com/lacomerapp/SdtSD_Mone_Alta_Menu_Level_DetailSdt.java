package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_Alta_Menu_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap A = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14807a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14808b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14809c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14810d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14811e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f14812f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14813g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14814h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14815i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14816j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14817k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14818l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14819m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14820n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14821o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14822p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14823q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14824r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14825s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14826t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14827u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14828v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14829w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14830x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14831y;

    /* renamed from: z, reason: collision with root package name */
    protected h2.p f14832z;

    public SdtSD_Mone_Alta_Menu_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_Alta_Menu_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) A.get(str);
    }

    @k0
    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Alwayson() {
        return this.f14831y;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Alwayson_gxi() {
        return this.f14825s;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Campobusqueda() {
        return this.f14821o;
    }

    public long getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Codigo() {
        return this.f14811e;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Descripcionmensaje() {
        return this.f14822p;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Flechaseleccion() {
        return this.f14828v;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14818l;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Formatoseleccionado() {
        return this.f14827u;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Img_monedero() {
        return this.f14829w;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Img_monedero_gxi() {
        return this.f14820n;
    }

    public BigDecimal getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Importetotal() {
        return this.f14812f;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Logo() {
        return this.f14830x;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Logo_gxi() {
        return this.f14823q;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Mensajedescripcion() {
        return this.f14824r;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Menuseccion() {
        return this.f14826t;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Pgmname() {
        return this.f14813g;
    }

    public h2.p getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f14832z == null) {
            this.f14832z = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14807a = (byte) 0;
        return this.f14832z;
    }

    public boolean getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f14832z == null;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sucursalnombre() {
        return this.f14817k;
    }

    public String getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Titulo() {
        return this.f14819m;
    }

    public int getgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Totalarticulos() {
        return this.f14810d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14816j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14807a = (byte) 1;
        this.f14817k = "";
        this.f14828v = "";
        this.f14818l = "";
        this.f14812f = h2.k.f28513a;
        this.f14819m = "";
        this.f14829w = "";
        this.f14820n = "";
        this.f14821o = "";
        this.f14822p = "";
        this.f14830x = "";
        this.f14823q = "";
        this.f14824r = "";
        this.f14831y = "";
        this.f14825s = "";
        this.f14826t = "";
        this.f14827u = "";
        this.f14813g = "";
        this.f14814h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14816j = false;
        this.f14814h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14809c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14814h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14808b = (short) 0;
                this.f14815i = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f14832z == null) {
                        this.f14832z = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f14832z.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14810d = (int) getnumericvalue(jVar.m0());
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14817k = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f14828v = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14818l = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14812f = h2.k.f(jVar.m0());
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14819m = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_monedero")) {
                    this.f14829w = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_monedero_GXI")) {
                    this.f14820n = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14821o = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f14822p = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.f14830x = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f14823q = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mensajedescripcion")) {
                    this.f14824r = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Codigo")) {
                    this.f14811e = getnumericvalue(jVar.m0());
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.f14831y = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f14825s = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14826t = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14827u = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14813g = jVar.m0();
                    this.f14815i = true;
                    if (t02 > 0) {
                        this.f14808b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14815i) {
                    this.f14808b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14809c = (short) (this.f14809c + 1);
                if (this.f14808b == 0 || this.f14816j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14814h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14809c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f14832z != null) {
            for (int i10 = 0; i10 < this.f14832z.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f14832z.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14810d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14817k));
        String str = this.f14828v;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f14828v) : h2.r.b(this.f14818l));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14812f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14819m));
        String str2 = this.f14829w;
        dVar.b("Img_monedero", (str2 == null || str2.length() != 0) ? d0.trim(this.f14829w) : h2.r.b(this.f14820n));
        dVar.b("Campobusqueda", d0.trim(this.f14821o));
        dVar.b("Descripcionmensaje", d0.trim(this.f14822p));
        String str3 = this.f14830x;
        dVar.b("Logo", (str3 == null || str3.length() != 0) ? d0.trim(this.f14830x) : h2.r.b(this.f14823q));
        dVar.b("Mensajedescripcion", d0.trim(this.f14824r));
        dVar.b("Codigo", d0.trim(d0.str(this.f14811e, 10, 0)));
        String str4 = this.f14831y;
        dVar.b("Alwayson", (str4 == null || str4.length() != 0) ? d0.trim(this.f14831y) : h2.r.b(this.f14825s));
        dVar.b("Menuseccion", d0.trim(this.f14826t));
        dVar.b("Formatoseleccionado", d0.trim(this.f14827u));
        dVar.b("Pgmname", d0.trim(this.f14813g));
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Alwayson(String str) {
        this.f14807a = (byte) 0;
        this.f14831y = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f14807a = (byte) 0;
        this.f14825s = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Campobusqueda(String str) {
        this.f14807a = (byte) 0;
        this.f14821o = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Codigo(long j10) {
        this.f14807a = (byte) 0;
        this.f14811e = j10;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f14807a = (byte) 0;
        this.f14822p = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14807a = (byte) 0;
        this.f14828v = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14807a = (byte) 0;
        this.f14818l = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14807a = (byte) 0;
        this.f14827u = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Img_monedero(String str) {
        this.f14807a = (byte) 0;
        this.f14829w = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Img_monedero_gxi(String str) {
        this.f14807a = (byte) 0;
        this.f14820n = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14807a = (byte) 0;
        this.f14812f = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Logo(String str) {
        this.f14807a = (byte) 0;
        this.f14830x = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Logo_gxi(String str) {
        this.f14807a = (byte) 0;
        this.f14823q = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Mensajedescripcion(String str) {
        this.f14807a = (byte) 0;
        this.f14824r = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Menuseccion(String str) {
        this.f14807a = (byte) 0;
        this.f14826t = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Pgmname(String str) {
        this.f14807a = (byte) 0;
        this.f14813g = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14807a = (byte) 0;
        this.f14832z = pVar;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f14832z = null;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14807a = (byte) 0;
        this.f14817k = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Titulo(String str) {
        this.f14807a = (byte) 0;
        this.f14819m = str;
    }

    public void setgxTv_SdtSD_Mone_Alta_Menu_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14807a = (byte) 0;
        this.f14810d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_Alta_Menu_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f14832z != null) {
            this.f14832z.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14810d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14817k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f14828v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14818l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14812f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14819m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_monedero", this.f14829w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_monedero_GXI", this.f14820n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14821o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f14822p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo", this.f14830x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f14823q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Mensajedescripcion", this.f14824r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Codigo", d0.trim(d0.str(this.f14811e, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.f14831y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f14825s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14826t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14827u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14813g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_Alta_Menu_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_Alta_Menu_Level_DetailSdt");
        this.f14832z = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_Alta_Menu_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_Alta_Menu_Level_DetailSdt");
        this.f14832z = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f14832z;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14810d), false, false);
        AddObjectProperty("Sucursalnombre", this.f14817k, false, false);
        AddObjectProperty("Flechaseleccion", this.f14828v, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14818l, false, false);
        AddObjectProperty("Importetotal", this.f14812f, false, false);
        AddObjectProperty("Titulo", this.f14819m, false, false);
        AddObjectProperty("Img_monedero", this.f14829w, false, false);
        AddObjectProperty("Img_monedero_GXI", this.f14820n, false, false);
        AddObjectProperty("Campobusqueda", this.f14821o, false, false);
        AddObjectProperty("Descripcionmensaje", this.f14822p, false, false);
        AddObjectProperty("Logo", this.f14830x, false, false);
        AddObjectProperty("Logo_GXI", this.f14823q, false, false);
        AddObjectProperty("Mensajedescripcion", this.f14824r, false, false);
        AddObjectProperty("Codigo", Long.valueOf(this.f14811e), false, false);
        AddObjectProperty("Alwayson", this.f14831y, false, false);
        AddObjectProperty("Alwayson_GXI", this.f14825s, false, false);
        AddObjectProperty("Menuseccion", this.f14826t, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14827u, false, false);
        AddObjectProperty("Pgmname", this.f14813g, false, false);
    }
}
