package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_MisPedidos_Listado_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap D = new HashMap();
    protected String A;
    protected h2.p B;
    protected h2.p C;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14703a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14704b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14705c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14706d;

    /* renamed from: e, reason: collision with root package name */
    protected int f14707e;

    /* renamed from: f, reason: collision with root package name */
    protected int f14708f;

    /* renamed from: g, reason: collision with root package name */
    protected long f14709g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f14710h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14711i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14712j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14713k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14714l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14715m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14716n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f14717o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f14718p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14719q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14720r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14721s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14722t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14723u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14724v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14725w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14726x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14727y;

    /* renamed from: z, reason: collision with root package name */
    protected String f14728z;

    public SdtSD_MisPedidos_Listado_Level_DetailSdt() {
        this(new u0(SdtSD_MisPedidos_Listado_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) D.get(str);
    }

    public h2.p getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Arr_sdt_mispedidos() {
        if (this.B == null) {
            this.B = new h2.p(SdtSDT_MisPedidos.class, "SDT_MisPedidos", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14703a = (byte) 0;
        return this.B;
    }

    public boolean getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Arr_sdt_mispedidos_IsNull() {
        return this.B == null;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Autbinw() {
        return this.f14725w;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Campobusqueda() {
        return this.f14722t;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Candidatostoken() {
        return this.f14728z;
    }

    public long getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Clienteid() {
        return this.f14709g;
    }

    @k0
    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Flechaseleccion() {
        return this.A;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14720r;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Formatoseleccionado() {
        return this.f14724v;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxdyncall() {
        return this.f14715m;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxdynprop() {
        return this.f14714l;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxprops_arr_sdt_mispedidos() {
        return this.f14711i;
    }

    public BigDecimal getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Importetotal() {
        return this.f14710h;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Menuseccion() {
        return this.f14723u;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Pgmname() {
        return this.f14713k;
    }

    public h2.p getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.C == null) {
            this.C = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14703a = (byte) 0;
        return this.C;
    }

    public boolean getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.C == null;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Serviciocandidatosjson() {
        return this.f14727y;
    }

    public int getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sucursalid() {
        return this.f14708f;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sucursalnombre() {
        return this.f14719q;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Time() {
        return this.f14712j;
    }

    public int getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Timercarrito() {
        return this.f14707e;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Titulo() {
        return this.f14721s;
    }

    public String getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Tokenrestric() {
        return this.f14726x;
    }

    public int getgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Totalarticulos() {
        return this.f14706d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14718p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14711i = "";
        this.f14703a = (byte) 1;
        this.f14719q = "";
        this.A = "";
        this.f14720r = "";
        this.f14710h = h2.k.f28513a;
        this.f14721s = "";
        this.f14722t = "";
        this.f14723u = "";
        this.f14724v = "";
        this.f14712j = "";
        this.f14713k = "";
        this.f14725w = "";
        this.f14726x = "";
        this.f14727y = "";
        this.f14728z = "";
        this.f14714l = "";
        this.f14715m = "";
        this.f14716n = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14718p = false;
        this.f14716n = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14705c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14716n) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14704b = (short) 0;
                this.f14717o = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_arr_sdt_mispedidos")) {
                    this.f14711i = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Arr_sdt_mispedidos")) {
                    if (this.B == null) {
                        this.B = new h2.p(SdtSDT_MisPedidos.class, "SDT_MisPedidos", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.B.S(jVar, "Arr_sdt_mispedidos");
                    }
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Arr_sdt_mispedidos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.C == null) {
                        this.C = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.C.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14706d = (int) getnumericvalue(jVar.m0());
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14719q = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.A = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14720r = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14710h = h2.k.f(jVar.m0());
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14721s = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14722t = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f14707e = (int) getnumericvalue(jVar.m0());
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14723u = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14724v = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f14712j = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f14709g = getnumericvalue(jVar.m0());
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14713k = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f14725w = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tokenrestric")) {
                    this.f14726x = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Serviciocandidatosjson")) {
                    this.f14727y = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f14708f = (int) getnumericvalue(jVar.m0());
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Candidatostoken")) {
                    this.f14728z = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f14714l = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdyncall")) {
                    this.f14715m = jVar.m0();
                    this.f14717o = true;
                    if (t02 > 0) {
                        this.f14704b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14717o) {
                    this.f14704b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14705c = (short) (this.f14705c + 1);
                if (this.f14704b == 0 || this.f14718p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14716n);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14705c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_arr_sdt_mispedidos", d0.trim(this.f14711i));
        b2.e f10 = b2.a.f5233a.f();
        if (this.B != null) {
            for (int i10 = 0; i10 < this.B.size(); i10++) {
                SdtSDT_MisPedidos sdtSDT_MisPedidos = (SdtSDT_MisPedidos) this.B.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_MisPedidos", dVar, f10);
                sdtSDT_MisPedidos.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Arr_sdt_mispedidos", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.C != null) {
            for (int i11 = 0; i11 < this.C.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.C.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14706d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14719q));
        String str = this.A;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.A) : h2.r.b(this.f14720r));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14710h, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14721s));
        dVar.b("Campobusqueda", d0.trim(this.f14722t));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f14707e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f14723u));
        dVar.b("Formatoseleccionado", d0.trim(this.f14724v));
        dVar.b("Time", d0.trim(this.f14712j));
        dVar.b("Clienteid", d0.trim(d0.str(this.f14709g, 10, 0)));
        dVar.b("Pgmname", d0.trim(this.f14713k));
        dVar.b("Autbinw", d0.trim(this.f14725w));
        dVar.b("Tokenrestric", d0.trim(this.f14726x));
        dVar.b("Serviciocandidatosjson", d0.trim(this.f14727y));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f14708f, 8, 0)));
        dVar.b("Candidatostoken", d0.trim(this.f14728z));
        dVar.b("Gxdynprop", d0.trim(this.f14714l));
        dVar.b("Gxdyncall", d0.trim(this.f14715m));
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Arr_sdt_mispedidos(h2.p pVar) {
        this.f14703a = (byte) 0;
        this.B = pVar;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Arr_sdt_mispedidos_SetNull() {
        this.B = null;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Autbinw(String str) {
        this.f14703a = (byte) 0;
        this.f14725w = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Campobusqueda(String str) {
        this.f14703a = (byte) 0;
        this.f14722t = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Candidatostoken(String str) {
        this.f14703a = (byte) 0;
        this.f14728z = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Clienteid(long j10) {
        this.f14703a = (byte) 0;
        this.f14709g = j10;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14703a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14703a = (byte) 0;
        this.f14720r = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14703a = (byte) 0;
        this.f14724v = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxdyncall(String str) {
        this.f14703a = (byte) 0;
        this.f14715m = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxdynprop(String str) {
        this.f14703a = (byte) 0;
        this.f14714l = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Gxprops_arr_sdt_mispedidos(String str) {
        this.f14703a = (byte) 0;
        this.f14711i = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14703a = (byte) 0;
        this.f14710h = bigDecimal;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Menuseccion(String str) {
        this.f14703a = (byte) 0;
        this.f14723u = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Pgmname(String str) {
        this.f14703a = (byte) 0;
        this.f14713k = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14703a = (byte) 0;
        this.C = pVar;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.C = null;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Serviciocandidatosjson(String str) {
        this.f14703a = (byte) 0;
        this.f14727y = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sucursalid(int i10) {
        this.f14703a = (byte) 0;
        this.f14708f = i10;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14703a = (byte) 0;
        this.f14719q = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Time(String str) {
        this.f14703a = (byte) 0;
        this.f14712j = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Timercarrito(int i10) {
        this.f14703a = (byte) 0;
        this.f14707e = i10;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Titulo(String str) {
        this.f14703a = (byte) 0;
        this.f14721s = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Tokenrestric(String str) {
        this.f14703a = (byte) 0;
        this.f14726x = str;
    }

    public void setgxTv_SdtSD_MisPedidos_Listado_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14703a = (byte) 0;
        this.f14706d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_MisPedidos_Listado_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_arr_sdt_mispedidos", this.f14711i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.B != null) {
            this.B.e0(kVar, "Arr_sdt_mispedidos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.C != null) {
            this.C.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14706d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14719q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14720r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14710h, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14721s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14722t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f14707e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14723u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14724v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f14712j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f14709g, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14713k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f14725w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tokenrestric", this.f14726x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Serviciocandidatosjson", this.f14727y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f14708f, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Candidatostoken", this.f14728z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f14714l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdyncall", this.f14715m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_MisPedidos_Listado_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_MisPedidos_Listado_Level_DetailSdt");
        this.B = null;
        this.C = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_MisPedidos_Listado_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_MisPedidos_Listado_Level_DetailSdt");
        this.B = null;
        this.C = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_arr_sdt_mispedidos", this.f14711i, false, false);
        h2.p pVar = this.B;
        if (pVar != null) {
            AddObjectProperty("Arr_sdt_mispedidos", pVar, false, false);
        }
        h2.p pVar2 = this.C;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14706d), false, false);
        AddObjectProperty("Sucursalnombre", this.f14719q, false, false);
        AddObjectProperty("Flechaseleccion", this.A, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14720r, false, false);
        AddObjectProperty("Importetotal", this.f14710h, false, false);
        AddObjectProperty("Titulo", this.f14721s, false, false);
        AddObjectProperty("Campobusqueda", this.f14722t, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f14707e), false, false);
        AddObjectProperty("Menuseccion", this.f14723u, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14724v, false, false);
        AddObjectProperty("Time", this.f14712j, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f14709g), false, false);
        AddObjectProperty("Pgmname", this.f14713k, false, false);
        AddObjectProperty("Autbinw", this.f14725w, false, false);
        AddObjectProperty("Tokenrestric", this.f14726x, false, false);
        AddObjectProperty("Serviciocandidatosjson", this.f14727y, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f14708f), false, false);
        AddObjectProperty("Candidatostoken", this.f14728z, false, false);
        AddObjectProperty("Gxdynprop", this.f14714l, false, false);
        AddObjectProperty("Gxdyncall", this.f14715m, false, false);
    }
}
