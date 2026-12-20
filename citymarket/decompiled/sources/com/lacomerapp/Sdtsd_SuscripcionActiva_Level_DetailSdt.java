package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsd_SuscripcionActiva_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f15691u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15692a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15693b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15694c;

    /* renamed from: d, reason: collision with root package name */
    protected int f15695d;

    /* renamed from: e, reason: collision with root package name */
    protected int f15696e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15697f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15698g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15699h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15700i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15701j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15702k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15703l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15704m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15705n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15706o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15707p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15708q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15709r;

    /* renamed from: s, reason: collision with root package name */
    protected h2.p f15710s;

    /* renamed from: t, reason: collision with root package name */
    protected Sdtsdt_Suscripcion f15711t;

    public Sdtsd_SuscripcionActiva_Level_DetailSdt() {
        this(new u0(Sdtsd_SuscripcionActiva_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15691u.get(str);
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Campobusqueda() {
        return this.f15706o;
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Descripcionmensaje() {
        return this.f15705n;
    }

    @k0
    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Flechaseleccion() {
        return this.f15709r;
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f15703l;
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Formatoseleccionado() {
        return this.f15707p;
    }

    public BigDecimal getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Importetotal() {
        return this.f15697f;
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Menuseccion() {
        return this.f15708q;
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Pgmname() {
        return this.f15698g;
    }

    public Sdtsdt_Suscripcion getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdt_suscripcion() {
        if (this.f15711t == null) {
            this.f15711t = new Sdtsdt_Suscripcion(this.remoteHandle, this.context);
        }
        this.f15692a = (byte) 0;
        return this.f15711t;
    }

    public boolean getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdt_suscripcion_IsNull() {
        return this.f15711t == null;
    }

    public h2.p getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f15710s == null) {
            this.f15710s = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15692a = (byte) 0;
        return this.f15710s;
    }

    public boolean getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f15710s == null;
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sucursalnombre() {
        return this.f15702k;
    }

    public int getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Timercarrito() {
        return this.f15696e;
    }

    public String getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Titulo() {
        return this.f15704m;
    }

    public int getgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Totalarticulos() {
        return this.f15695d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15701j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15692a = (byte) 1;
        this.f15702k = "";
        this.f15709r = "";
        this.f15703l = "";
        this.f15697f = h2.k.f28513a;
        this.f15704m = "";
        this.f15705n = "";
        this.f15706o = "";
        this.f15707p = "";
        this.f15708q = "";
        this.f15698g = "";
        this.f15699h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15701j = false;
        this.f15699h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15694c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15699h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15693b = (short) 0;
                this.f15700i = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f15710s == null) {
                        this.f15710s = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15710s.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f15695d = (int) getnumericvalue(jVar.m0());
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f15702k = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f15709r = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f15703l = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f15697f = h2.k.f(jVar.m0());
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f15704m = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdt_suscripcion")) {
                    if (this.f15711t == null) {
                        this.f15711t = new Sdtsdt_Suscripcion(this.remoteHandle, this.context);
                    }
                    short readxml = this.f15711t.readxml(jVar, "Sdt_suscripcion");
                    this.f15700i = true;
                    if (readxml > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f15705n = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f15706o = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f15696e = (int) getnumericvalue(jVar.m0());
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f15707p = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f15708q = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f15698g = jVar.m0();
                    this.f15700i = true;
                    if (t02 > 0) {
                        this.f15693b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15700i) {
                    this.f15693b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15694c = (short) (this.f15694c + 1);
                if (this.f15693b == 0 || this.f15701j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15699h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15694c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15710s != null) {
            for (int i10 = 0; i10 < this.f15710s.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f15710s.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f15695d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f15702k));
        String str = this.f15709r;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f15709r) : h2.r.b(this.f15703l));
        dVar.b("Importetotal", d0.trim(d0.str(this.f15697f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f15704m));
        b2.d j10 = b2.a.f5233a.j("", "sdt_Suscripcion", dVar);
        Sdtsdt_Suscripcion sdtsdt_Suscripcion = this.f15711t;
        if (sdtsdt_Suscripcion != null) {
            sdtsdt_Suscripcion.sdttoentity(j10);
        }
        dVar.b("Sdt_suscripcion", j10);
        dVar.b("Descripcionmensaje", d0.trim(this.f15705n));
        dVar.b("Campobusqueda", d0.trim(this.f15706o));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f15696e, 6, 0)));
        dVar.b("Formatoseleccionado", d0.trim(this.f15707p));
        dVar.b("Menuseccion", d0.trim(this.f15708q));
        dVar.b("Pgmname", d0.trim(this.f15698g));
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Campobusqueda(String str) {
        this.f15692a = (byte) 0;
        this.f15706o = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f15692a = (byte) 0;
        this.f15705n = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Flechaseleccion(String str) {
        this.f15692a = (byte) 0;
        this.f15709r = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f15692a = (byte) 0;
        this.f15703l = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f15692a = (byte) 0;
        this.f15707p = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f15692a = (byte) 0;
        this.f15697f = bigDecimal;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Menuseccion(String str) {
        this.f15692a = (byte) 0;
        this.f15708q = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Pgmname(String str) {
        this.f15692a = (byte) 0;
        this.f15698g = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdt_suscripcion(Sdtsdt_Suscripcion sdtsdt_Suscripcion) {
        this.f15692a = (byte) 0;
        this.f15711t = sdtsdt_Suscripcion;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdt_suscripcion_SetNull() {
        this.f15711t = null;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f15692a = (byte) 0;
        this.f15710s = pVar;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f15710s = null;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Sucursalnombre(String str) {
        this.f15692a = (byte) 0;
        this.f15702k = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Timercarrito(int i10) {
        this.f15692a = (byte) 0;
        this.f15696e = i10;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Titulo(String str) {
        this.f15692a = (byte) 0;
        this.f15704m = str;
    }

    public void setgxTv_Sdtsd_SuscripcionActiva_Level_DetailSdt_Totalarticulos(int i10) {
        this.f15692a = (byte) 0;
        this.f15695d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sd_SuscripcionActiva_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f15710s != null) {
            this.f15710s.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f15695d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f15702k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f15709r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f15703l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f15697f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f15704m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15711t != null) {
            this.f15711t.writexml(kVar, "Sdt_suscripcion", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f15705n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f15706o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f15696e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f15707p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f15708q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f15698g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public Sdtsd_SuscripcionActiva_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsd_SuscripcionActiva_Level_DetailSdt");
        this.f15710s = null;
        this.f15711t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsd_SuscripcionActiva_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "Sdtsd_SuscripcionActiva_Level_DetailSdt");
        this.f15710s = null;
        this.f15711t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f15710s;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f15695d), false, false);
        AddObjectProperty("Sucursalnombre", this.f15702k, false, false);
        AddObjectProperty("Flechaseleccion", this.f15709r, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f15703l, false, false);
        AddObjectProperty("Importetotal", this.f15697f, false, false);
        AddObjectProperty("Titulo", this.f15704m, false, false);
        Sdtsdt_Suscripcion sdtsdt_Suscripcion = this.f15711t;
        if (sdtsdt_Suscripcion != null) {
            AddObjectProperty("Sdt_suscripcion", sdtsdt_Suscripcion, false, false);
        }
        AddObjectProperty("Descripcionmensaje", this.f15705n, false, false);
        AddObjectProperty("Campobusqueda", this.f15706o, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f15696e), false, false);
        AddObjectProperty("Formatoseleccionado", this.f15707p, false, false);
        AddObjectProperty("Menuseccion", this.f15708q, false, false);
        AddObjectProperty("Pgmname", this.f15698g, false, false);
    }
}
