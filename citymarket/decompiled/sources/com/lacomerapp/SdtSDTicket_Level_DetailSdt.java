package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTicket_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap N = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected h2.p L;
    protected h2.p M;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14586a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14587b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14588c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14589d;

    /* renamed from: e, reason: collision with root package name */
    protected short f14590e;

    /* renamed from: f, reason: collision with root package name */
    protected int f14591f;

    /* renamed from: g, reason: collision with root package name */
    protected int f14592g;

    /* renamed from: h, reason: collision with root package name */
    protected int f14593h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f14594i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14595j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14596k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14597l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14598m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14599n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f14600o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f14601p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14602q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14603r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14604s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14605t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14606u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14607v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14608w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14609x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14610y;

    /* renamed from: z, reason: collision with root package name */
    protected String f14611z;

    public SdtSDTicket_Level_DetailSdt() {
        this(new u0(SdtSDTicket_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) N.get(str);
    }

    @k0
    public String getgxTv_SdtSDTicket_Level_DetailSdt_Alwayson() {
        return this.K;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Alwayson_gxi() {
        return this.B;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Campobusqueda() {
        return this.f14611z;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Descripcionmensaje() {
        return this.A;
    }

    @k0
    public String getgxTv_SdtSDTicket_Level_DetailSdt_Flechaseleccion() {
        return this.F;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14603r;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Formatoseleccionado() {
        return this.D;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Gxdynprop() {
        return this.f14598m;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Gxprops_sdtlistas() {
        return this.f14595j;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Gxprops_sdtsugerenciabusqueda() {
        return this.f14596k;
    }

    public short getgxTv_SdtSDTicket_Level_DetailSdt_Icono() {
        return this.f14588c;
    }

    @k0
    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen1() {
        return this.G;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen1_gxi() {
        return this.f14607v;
    }

    @k0
    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen2() {
        return this.H;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen2_gxi() {
        return this.f14608w;
    }

    @k0
    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen3() {
        return this.I;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen3_gxi() {
        return this.f14609x;
    }

    @k0
    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen4() {
        return this.J;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Imagen4_gxi() {
        return this.f14610y;
    }

    public BigDecimal getgxTv_SdtSDTicket_Level_DetailSdt_Importetotal() {
        return this.f14594i;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Menuseccion() {
        return this.C;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Nombrelista() {
        return this.f14606u;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Pgmname() {
        return this.f14597l;
    }

    public h2.p getgxTv_SdtSDTicket_Level_DetailSdt_Sdtlistas() {
        if (this.L == null) {
            this.L = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14586a = (byte) 0;
        return this.L;
    }

    public boolean getgxTv_SdtSDTicket_Level_DetailSdt_Sdtlistas_IsNull() {
        return this.L == null;
    }

    public h2.p getgxTv_SdtSDTicket_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.M == null) {
            this.M = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14586a = (byte) 0;
        return this.M;
    }

    public boolean getgxTv_SdtSDTicket_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.M == null;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Stringclieid() {
        return this.E;
    }

    public int getgxTv_SdtSDTicket_Level_DetailSdt_Sucursalid() {
        return this.f14593h;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Sucursalnombre() {
        return this.f14602q;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Ticketnumero() {
        return this.f14605t;
    }

    public short getgxTv_SdtSDTicket_Level_DetailSdt_Tiempo1() {
        return this.f14587b;
    }

    public int getgxTv_SdtSDTicket_Level_DetailSdt_Timercarrito() {
        return this.f14592g;
    }

    public String getgxTv_SdtSDTicket_Level_DetailSdt_Titulo() {
        return this.f14604s;
    }

    public int getgxTv_SdtSDTicket_Level_DetailSdt_Totalarticulos() {
        return this.f14591f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14601p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14595j = "";
        this.f14586a = (byte) 1;
        this.f14596k = "";
        this.f14602q = "";
        this.F = "";
        this.f14603r = "";
        this.f14594i = h2.k.f28513a;
        this.f14604s = "";
        this.f14605t = "";
        this.f14606u = "";
        this.G = "";
        this.f14607v = "";
        this.H = "";
        this.f14608w = "";
        this.I = "";
        this.f14609x = "";
        this.J = "";
        this.f14610y = "";
        this.f14611z = "";
        this.A = "";
        this.K = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.f14597l = "";
        this.E = "";
        this.f14598m = "";
        this.f14599n = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14601p = false;
        this.f14599n = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14590e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14599n) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14589d = (short) 0;
                this.f14600o = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtlistas")) {
                    this.f14595j = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtsugerenciabusqueda")) {
                    this.f14596k = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                    if (this.L == null) {
                        this.L = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.L.S(jVar, "Sdtlistas");
                    }
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.M == null) {
                        this.M = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.M.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14591f = (int) getnumericvalue(jVar.m0());
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14602q = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.F = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14603r = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14594i = h2.k.f(jVar.m0());
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14604s = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ticketnumero")) {
                    this.f14605t = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tiempo1")) {
                    this.f14587b = (short) getnumericvalue(jVar.m0());
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombrelista")) {
                    this.f14606u = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1")) {
                    this.G = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1_GXI")) {
                    this.f14607v = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2")) {
                    this.H = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2_GXI")) {
                    this.f14608w = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3")) {
                    this.I = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3_GXI")) {
                    this.f14609x = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4")) {
                    this.J = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4_GXI")) {
                    this.f14610y = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14611z = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.A = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.K = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.B = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f14592g = (int) getnumericvalue(jVar.m0());
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.f14588c = (short) getnumericvalue(jVar.m0());
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.C = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.D = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14597l = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Stringclieid")) {
                    this.E = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f14593h = (int) getnumericvalue(jVar.m0());
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f14598m = jVar.m0();
                    this.f14600o = true;
                    if (t02 > 0) {
                        this.f14589d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14600o) {
                    this.f14589d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14590e = (short) (this.f14590e + 1);
                if (this.f14589d == 0 || this.f14601p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14599n);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14590e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtlistas", d0.trim(this.f14595j));
        dVar.b("Gxprops_sdtsugerenciabusqueda", d0.trim(this.f14596k));
        b2.e f10 = b2.a.f5233a.f();
        if (this.L != null) {
            for (int i10 = 0; i10 < this.L.size(); i10++) {
                SdtSDTLista sdtSDTLista = (SdtSDTLista) this.L.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTLista", dVar, f10);
                sdtSDTLista.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtlistas", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.M != null) {
            for (int i11 = 0; i11 < this.M.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.M.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14591f, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14602q));
        String str = this.F;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.F) : h2.r.b(this.f14603r));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14594i, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14604s));
        dVar.b("Ticketnumero", d0.trim(this.f14605t));
        dVar.b("Tiempo1", d0.trim(d0.str(this.f14587b, 4, 0)));
        dVar.b("Nombrelista", d0.trim(this.f14606u));
        String str2 = this.G;
        dVar.b("Imagen1", (str2 == null || str2.length() != 0) ? d0.trim(this.G) : h2.r.b(this.f14607v));
        String str3 = this.H;
        dVar.b("Imagen2", (str3 == null || str3.length() != 0) ? d0.trim(this.H) : h2.r.b(this.f14608w));
        String str4 = this.I;
        dVar.b("Imagen3", (str4 == null || str4.length() != 0) ? d0.trim(this.I) : h2.r.b(this.f14609x));
        String str5 = this.J;
        dVar.b("Imagen4", (str5 == null || str5.length() != 0) ? d0.trim(this.J) : h2.r.b(this.f14610y));
        dVar.b("Campobusqueda", d0.trim(this.f14611z));
        dVar.b("Descripcionmensaje", d0.trim(this.A));
        String str6 = this.K;
        dVar.b("Alwayson", (str6 == null || str6.length() != 0) ? d0.trim(this.K) : h2.r.b(this.B));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f14592g, 6, 0)));
        dVar.b("Icono", d0.trim(d0.str(this.f14588c, 4, 0)));
        dVar.b("Menuseccion", d0.trim(this.C));
        dVar.b("Formatoseleccionado", d0.trim(this.D));
        dVar.b("Pgmname", d0.trim(this.f14597l));
        dVar.b("Stringclieid", d0.trim(this.E));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f14593h, 8, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f14598m));
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Alwayson(String str) {
        this.f14586a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f14586a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Campobusqueda(String str) {
        this.f14586a = (byte) 0;
        this.f14611z = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f14586a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14586a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14586a = (byte) 0;
        this.f14603r = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14586a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Gxdynprop(String str) {
        this.f14586a = (byte) 0;
        this.f14598m = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Gxprops_sdtlistas(String str) {
        this.f14586a = (byte) 0;
        this.f14595j = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Gxprops_sdtsugerenciabusqueda(String str) {
        this.f14586a = (byte) 0;
        this.f14596k = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Icono(short s10) {
        this.f14586a = (byte) 0;
        this.f14588c = s10;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen1(String str) {
        this.f14586a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen1_gxi(String str) {
        this.f14586a = (byte) 0;
        this.f14607v = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen2(String str) {
        this.f14586a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen2_gxi(String str) {
        this.f14586a = (byte) 0;
        this.f14608w = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen3(String str) {
        this.f14586a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen3_gxi(String str) {
        this.f14586a = (byte) 0;
        this.f14609x = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen4(String str) {
        this.f14586a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Imagen4_gxi(String str) {
        this.f14586a = (byte) 0;
        this.f14610y = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14586a = (byte) 0;
        this.f14594i = bigDecimal;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Menuseccion(String str) {
        this.f14586a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Nombrelista(String str) {
        this.f14586a = (byte) 0;
        this.f14606u = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Pgmname(String str) {
        this.f14586a = (byte) 0;
        this.f14597l = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Sdtlistas(h2.p pVar) {
        this.f14586a = (byte) 0;
        this.L = pVar;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Sdtlistas_SetNull() {
        this.L = null;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14586a = (byte) 0;
        this.M = pVar;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.M = null;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Stringclieid(String str) {
        this.f14586a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Sucursalid(int i10) {
        this.f14586a = (byte) 0;
        this.f14593h = i10;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14586a = (byte) 0;
        this.f14602q = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Ticketnumero(String str) {
        this.f14586a = (byte) 0;
        this.f14605t = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Tiempo1(short s10) {
        this.f14586a = (byte) 0;
        this.f14587b = s10;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Timercarrito(int i10) {
        this.f14586a = (byte) 0;
        this.f14592g = i10;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Titulo(String str) {
        this.f14586a = (byte) 0;
        this.f14604s = str;
    }

    public void setgxTv_SdtSDTicket_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14586a = (byte) 0;
        this.f14591f = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTicket_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtlistas", this.f14595j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtsugerenciabusqueda", this.f14596k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.L != null) {
            this.L.e0(kVar, "Sdtlistas", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.M != null) {
            this.M.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14591f, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14602q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.F);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14603r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14594i, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14604s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ticketnumero", this.f14605t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tiempo1", d0.trim(d0.str(this.f14587b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nombrelista", this.f14606u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1", this.G);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1_GXI", this.f14607v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2", this.H);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2_GXI", this.f14608w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3", this.I);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3_GXI", this.f14609x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4", this.J);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4_GXI", this.f14610y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14611z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.K);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f14592g, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icono", d0.trim(d0.str(this.f14588c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14597l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Stringclieid", this.E);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f14593h, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f14598m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDTicket_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTicket_Level_DetailSdt");
        this.L = null;
        this.M = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTicket_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDTicket_Level_DetailSdt");
        this.L = null;
        this.M = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtlistas", this.f14595j, false, false);
        AddObjectProperty("Gxprops_sdtsugerenciabusqueda", this.f14596k, false, false);
        h2.p pVar = this.L;
        if (pVar != null) {
            AddObjectProperty("Sdtlistas", pVar, false, false);
        }
        h2.p pVar2 = this.M;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14591f), false, false);
        AddObjectProperty("Sucursalnombre", this.f14602q, false, false);
        AddObjectProperty("Flechaseleccion", this.F, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14603r, false, false);
        AddObjectProperty("Importetotal", this.f14594i, false, false);
        AddObjectProperty("Titulo", this.f14604s, false, false);
        AddObjectProperty("Ticketnumero", this.f14605t, false, false);
        AddObjectProperty("Tiempo1", Short.valueOf(this.f14587b), false, false);
        AddObjectProperty("Nombrelista", this.f14606u, false, false);
        AddObjectProperty("Imagen1", this.G, false, false);
        AddObjectProperty("Imagen1_GXI", this.f14607v, false, false);
        AddObjectProperty("Imagen2", this.H, false, false);
        AddObjectProperty("Imagen2_GXI", this.f14608w, false, false);
        AddObjectProperty("Imagen3", this.I, false, false);
        AddObjectProperty("Imagen3_GXI", this.f14609x, false, false);
        AddObjectProperty("Imagen4", this.J, false, false);
        AddObjectProperty("Imagen4_GXI", this.f14610y, false, false);
        AddObjectProperty("Campobusqueda", this.f14611z, false, false);
        AddObjectProperty("Descripcionmensaje", this.A, false, false);
        AddObjectProperty("Alwayson", this.K, false, false);
        AddObjectProperty("Alwayson_GXI", this.B, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f14592g), false, false);
        AddObjectProperty("Icono", Short.valueOf(this.f14588c), false, false);
        AddObjectProperty("Menuseccion", this.C, false, false);
        AddObjectProperty("Formatoseleccionado", this.D, false, false);
        AddObjectProperty("Pgmname", this.f14597l, false, false);
        AddObjectProperty("Stringclieid", this.E, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f14593h), false, false);
        AddObjectProperty("Gxdynprop", this.f14598m, false, false);
    }
}
