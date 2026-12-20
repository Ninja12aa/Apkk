package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsd_SuscripcionPlus_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f15712x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15713a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15714b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15715c;

    /* renamed from: d, reason: collision with root package name */
    protected int f15716d;

    /* renamed from: e, reason: collision with root package name */
    protected int f15717e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15718f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15719g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15720h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15721i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15722j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15723k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15724l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15725m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15726n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15727o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15728p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15729q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15730r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15731s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15732t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15733u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15734v;

    /* renamed from: w, reason: collision with root package name */
    protected h2.p f15735w;

    public Sdtsd_SuscripcionPlus_Level_DetailSdt() {
        this(new u0(Sdtsd_SuscripcionPlus_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15712x.get(str);
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Campobusqueda() {
        return this.f15728p;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Descripcionmensaje() {
        return this.f15727o;
    }

    @k0
    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Flechaseleccion() {
        return this.f15732t;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f15724l;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Formatoseleccionado() {
        return this.f15731s;
    }

    @k0
    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Img_logoplus() {
        return this.f15733u;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Img_logoplus_gxi() {
        return this.f15726n;
    }

    @k0
    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Imgcerrar() {
        return this.f15734v;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Imgcerrar_gxi() {
        return this.f15729q;
    }

    public BigDecimal getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Importetotal() {
        return this.f15718f;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Menuseccion() {
        return this.f15730r;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Pgmname() {
        return this.f15719g;
    }

    public h2.p getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f15735w == null) {
            this.f15735w = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15713a = (byte) 0;
        return this.f15735w;
    }

    public boolean getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f15735w == null;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sucursalnombre() {
        return this.f15723k;
    }

    public int getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Timercarrito() {
        return this.f15717e;
    }

    public String getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Titulo() {
        return this.f15725m;
    }

    public int getgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Totalarticulos() {
        return this.f15716d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15722j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15713a = (byte) 1;
        this.f15723k = "";
        this.f15732t = "";
        this.f15724l = "";
        this.f15718f = h2.k.f28513a;
        this.f15725m = "";
        this.f15733u = "";
        this.f15726n = "";
        this.f15727o = "";
        this.f15728p = "";
        this.f15734v = "";
        this.f15729q = "";
        this.f15730r = "";
        this.f15731s = "";
        this.f15719g = "";
        this.f15720h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15722j = false;
        this.f15720h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15715c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15720h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15714b = (short) 0;
                this.f15721i = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f15735w == null) {
                        this.f15735w = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15735w.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f15716d = (int) getnumericvalue(jVar.m0());
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f15723k = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f15732t = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f15724l = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f15718f = h2.k.f(jVar.m0());
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f15725m = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_logoplus")) {
                    this.f15733u = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_logoplus_GXI")) {
                    this.f15726n = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f15727o = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f15728p = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgcerrar")) {
                    this.f15734v = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgcerrar_GXI")) {
                    this.f15729q = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f15717e = (int) getnumericvalue(jVar.m0());
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f15730r = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f15731s = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f15719g = jVar.m0();
                    this.f15721i = true;
                    if (t02 > 0) {
                        this.f15714b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15721i) {
                    this.f15714b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15715c = (short) (this.f15715c + 1);
                if (this.f15714b == 0 || this.f15722j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15720h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15715c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15735w != null) {
            for (int i10 = 0; i10 < this.f15735w.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f15735w.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f15716d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f15723k));
        String str = this.f15732t;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f15732t) : h2.r.b(this.f15724l));
        dVar.b("Importetotal", d0.trim(d0.str(this.f15718f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f15725m));
        String str2 = this.f15733u;
        dVar.b("Img_logoplus", (str2 == null || str2.length() != 0) ? d0.trim(this.f15733u) : h2.r.b(this.f15726n));
        dVar.b("Descripcionmensaje", d0.trim(this.f15727o));
        dVar.b("Campobusqueda", d0.trim(this.f15728p));
        String str3 = this.f15734v;
        dVar.b("Imgcerrar", (str3 == null || str3.length() != 0) ? d0.trim(this.f15734v) : h2.r.b(this.f15729q));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f15717e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f15730r));
        dVar.b("Formatoseleccionado", d0.trim(this.f15731s));
        dVar.b("Pgmname", d0.trim(this.f15719g));
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Campobusqueda(String str) {
        this.f15713a = (byte) 0;
        this.f15728p = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f15713a = (byte) 0;
        this.f15727o = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Flechaseleccion(String str) {
        this.f15713a = (byte) 0;
        this.f15732t = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f15713a = (byte) 0;
        this.f15724l = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f15713a = (byte) 0;
        this.f15731s = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Img_logoplus(String str) {
        this.f15713a = (byte) 0;
        this.f15733u = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Img_logoplus_gxi(String str) {
        this.f15713a = (byte) 0;
        this.f15726n = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Imgcerrar(String str) {
        this.f15713a = (byte) 0;
        this.f15734v = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Imgcerrar_gxi(String str) {
        this.f15713a = (byte) 0;
        this.f15729q = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f15713a = (byte) 0;
        this.f15718f = bigDecimal;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Menuseccion(String str) {
        this.f15713a = (byte) 0;
        this.f15730r = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Pgmname(String str) {
        this.f15713a = (byte) 0;
        this.f15719g = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f15713a = (byte) 0;
        this.f15735w = pVar;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f15735w = null;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Sucursalnombre(String str) {
        this.f15713a = (byte) 0;
        this.f15723k = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Timercarrito(int i10) {
        this.f15713a = (byte) 0;
        this.f15717e = i10;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Titulo(String str) {
        this.f15713a = (byte) 0;
        this.f15725m = str;
    }

    public void setgxTv_Sdtsd_SuscripcionPlus_Level_DetailSdt_Totalarticulos(int i10) {
        this.f15713a = (byte) 0;
        this.f15716d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sd_SuscripcionPlus_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f15735w != null) {
            this.f15735w.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f15716d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f15723k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f15732t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f15724l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f15718f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f15725m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_logoplus", this.f15733u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_logoplus_GXI", this.f15726n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f15727o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f15728p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgcerrar", this.f15734v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgcerrar_GXI", this.f15729q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f15717e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f15730r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f15731s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f15719g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public Sdtsd_SuscripcionPlus_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsd_SuscripcionPlus_Level_DetailSdt");
        this.f15735w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsd_SuscripcionPlus_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "Sdtsd_SuscripcionPlus_Level_DetailSdt");
        this.f15735w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f15735w;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f15716d), false, false);
        AddObjectProperty("Sucursalnombre", this.f15723k, false, false);
        AddObjectProperty("Flechaseleccion", this.f15732t, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f15724l, false, false);
        AddObjectProperty("Importetotal", this.f15718f, false, false);
        AddObjectProperty("Titulo", this.f15725m, false, false);
        AddObjectProperty("Img_logoplus", this.f15733u, false, false);
        AddObjectProperty("Img_logoplus_GXI", this.f15726n, false, false);
        AddObjectProperty("Descripcionmensaje", this.f15727o, false, false);
        AddObjectProperty("Campobusqueda", this.f15728p, false, false);
        AddObjectProperty("Imgcerrar", this.f15734v, false, false);
        AddObjectProperty("Imgcerrar_GXI", this.f15729q, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f15717e), false, false);
        AddObjectProperty("Menuseccion", this.f15730r, false, false);
        AddObjectProperty("Formatoseleccionado", this.f15731s, false, false);
        AddObjectProperty("Pgmname", this.f15719g, false, false);
    }
}
