package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_TarjetaVirtual_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap G = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected h2.p F;

    /* renamed from: a, reason: collision with root package name */
    protected byte f15013a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15014b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15015c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15016d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15017e;

    /* renamed from: f, reason: collision with root package name */
    protected int f15018f;

    /* renamed from: g, reason: collision with root package name */
    protected int f15019g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f15020h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15021i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15022j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15023k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f15024l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f15025m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15026n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15027o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15028p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15029q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15030r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15031s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15032t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15033u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15034v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15035w;

    /* renamed from: x, reason: collision with root package name */
    protected String f15036x;

    /* renamed from: y, reason: collision with root package name */
    protected String f15037y;

    /* renamed from: z, reason: collision with root package name */
    protected String f15038z;

    public SdtSD_Mone_TarjetaVirtual_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_TarjetaVirtual_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) G.get(str);
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Campobusqueda() {
        return this.f15033u;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Cuentaemail() {
        return this.C;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Cuentamonedero() {
        return this.B;
    }

    @k0
    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Flechaseleccion() {
        return this.D;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f15028p;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Formatoseleccionado() {
        return this.f15037y;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Imghtml() {
        return this.f15026n;
    }

    public BigDecimal getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Importetotal() {
        return this.f15020h;
    }

    @k0
    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Logo() {
        return this.E;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Logo_gxi() {
        return this.f15034v;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Menuseccion() {
        return this.f15036x;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Monederocodigo() {
        return this.f15035w;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Origenotp() {
        return this.f15038z;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Pgmname() {
        return this.f15022j;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Puntos() {
        return this.f15030r;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Saldo() {
        return this.f15032t;
    }

    public h2.p getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.F == null) {
            this.F = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15013a = (byte) 0;
        return this.F;
    }

    public boolean getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.F == null;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sucursalnombre() {
        return this.f15027o;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timbres() {
        return this.f15031s;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Time() {
        return this.f15021i;
    }

    public short getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timer1() {
        return this.f15015c;
    }

    public short getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timer2() {
        return this.f15014b;
    }

    public int getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timercarrito() {
        return this.f15019g;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Titulo() {
        return this.f15029q;
    }

    public String getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Tokenorigen() {
        return this.A;
    }

    public int getgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Totalarticulos() {
        return this.f15018f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15025m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15013a = (byte) 1;
        this.f15027o = "";
        this.D = "";
        this.f15028p = "";
        this.f15020h = h2.k.f28513a;
        this.f15029q = "";
        this.f15030r = "";
        this.f15031s = "";
        this.f15032t = "";
        this.f15026n = "";
        this.f15033u = "";
        this.E = "";
        this.f15034v = "";
        this.f15035w = "";
        this.f15036x = "";
        this.f15037y = "";
        this.f15038z = "";
        this.A = "";
        this.f15021i = "";
        this.f15022j = "";
        this.B = "";
        this.C = "";
        this.f15023k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15025m = false;
        this.f15023k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15017e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15023k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15016d = (short) 0;
                this.f15024l = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.F == null) {
                        this.F = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.F.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f15018f = (int) getnumericvalue(jVar.m0());
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f15027o = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.D = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f15028p = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f15020h = h2.k.f(jVar.m0());
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f15029q = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Puntos")) {
                    this.f15030r = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbres")) {
                    this.f15031s = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Saldo")) {
                    this.f15032t = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer2")) {
                    this.f15014b = (short) getnumericvalue(jVar.m0());
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer1")) {
                    this.f15015c = (short) getnumericvalue(jVar.m0());
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imghtml")) {
                    this.f15026n = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f15033u = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.E = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f15034v = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monederocodigo")) {
                    this.f15035w = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f15019g = (int) getnumericvalue(jVar.m0());
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f15036x = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f15037y = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origenotp")) {
                    this.f15038z = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tokenorigen")) {
                    this.A = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f15021i = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f15022j = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.B = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentaemail")) {
                    this.C = jVar.m0();
                    this.f15024l = true;
                    if (t02 > 0) {
                        this.f15016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15024l) {
                    this.f15016d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15017e = (short) (this.f15017e + 1);
                if (this.f15016d == 0 || this.f15025m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15023k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15017e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.F != null) {
            for (int i10 = 0; i10 < this.F.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.F.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f15018f, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f15027o));
        String str = this.D;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.D) : h2.r.b(this.f15028p));
        dVar.b("Importetotal", d0.trim(d0.str(this.f15020h, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f15029q));
        dVar.b("Puntos", d0.trim(this.f15030r));
        dVar.b("Timbres", d0.trim(this.f15031s));
        dVar.b("Saldo", d0.trim(this.f15032t));
        dVar.b("Timer2", d0.trim(d0.str(this.f15014b, 4, 0)));
        dVar.b("Timer1", d0.trim(d0.str(this.f15015c, 4, 0)));
        dVar.b("Imghtml", d0.trim(this.f15026n));
        dVar.b("Campobusqueda", d0.trim(this.f15033u));
        String str2 = this.E;
        dVar.b("Logo", (str2 == null || str2.length() != 0) ? d0.trim(this.E) : h2.r.b(this.f15034v));
        dVar.b("Monederocodigo", d0.trim(this.f15035w));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f15019g, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f15036x));
        dVar.b("Formatoseleccionado", d0.trim(this.f15037y));
        dVar.b("Origenotp", d0.trim(this.f15038z));
        dVar.b("Tokenorigen", d0.trim(this.A));
        dVar.b("Time", d0.trim(this.f15021i));
        dVar.b("Pgmname", d0.trim(this.f15022j));
        dVar.b("Cuentamonedero", d0.trim(this.B));
        dVar.b("Cuentaemail", d0.trim(this.C));
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Campobusqueda(String str) {
        this.f15013a = (byte) 0;
        this.f15033u = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Cuentaemail(String str) {
        this.f15013a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Cuentamonedero(String str) {
        this.f15013a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Flechaseleccion(String str) {
        this.f15013a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f15013a = (byte) 0;
        this.f15028p = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f15013a = (byte) 0;
        this.f15037y = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Imghtml(String str) {
        this.f15013a = (byte) 0;
        this.f15026n = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f15013a = (byte) 0;
        this.f15020h = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Logo(String str) {
        this.f15013a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Logo_gxi(String str) {
        this.f15013a = (byte) 0;
        this.f15034v = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Menuseccion(String str) {
        this.f15013a = (byte) 0;
        this.f15036x = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Monederocodigo(String str) {
        this.f15013a = (byte) 0;
        this.f15035w = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Origenotp(String str) {
        this.f15013a = (byte) 0;
        this.f15038z = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Pgmname(String str) {
        this.f15013a = (byte) 0;
        this.f15022j = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Puntos(String str) {
        this.f15013a = (byte) 0;
        this.f15030r = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Saldo(String str) {
        this.f15013a = (byte) 0;
        this.f15032t = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f15013a = (byte) 0;
        this.F = pVar;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.F = null;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Sucursalnombre(String str) {
        this.f15013a = (byte) 0;
        this.f15027o = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timbres(String str) {
        this.f15013a = (byte) 0;
        this.f15031s = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Time(String str) {
        this.f15013a = (byte) 0;
        this.f15021i = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timer1(short s10) {
        this.f15013a = (byte) 0;
        this.f15015c = s10;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timer2(short s10) {
        this.f15013a = (byte) 0;
        this.f15014b = s10;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Timercarrito(int i10) {
        this.f15013a = (byte) 0;
        this.f15019g = i10;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Titulo(String str) {
        this.f15013a = (byte) 0;
        this.f15029q = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Tokenorigen(String str) {
        this.f15013a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSD_Mone_TarjetaVirtual_Level_DetailSdt_Totalarticulos(int i10) {
        this.f15013a = (byte) 0;
        this.f15018f = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_TarjetaVirtual_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.F != null) {
            this.F.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f15018f, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f15027o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f15028p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f15020h, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f15029q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Puntos", this.f15030r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timbres", this.f15031s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Saldo", this.f15032t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer2", d0.trim(d0.str(this.f15014b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer1", d0.trim(d0.str(this.f15015c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imghtml", this.f15026n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f15033u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo", this.E);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f15034v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monederocodigo", this.f15035w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f15019g, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f15036x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f15037y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origenotp", this.f15038z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tokenorigen", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f15021i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f15022j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentaemail", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_TarjetaVirtual_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_TarjetaVirtual_Level_DetailSdt");
        this.F = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_TarjetaVirtual_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_TarjetaVirtual_Level_DetailSdt");
        this.F = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.F;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f15018f), false, false);
        AddObjectProperty("Sucursalnombre", this.f15027o, false, false);
        AddObjectProperty("Flechaseleccion", this.D, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f15028p, false, false);
        AddObjectProperty("Importetotal", this.f15020h, false, false);
        AddObjectProperty("Titulo", this.f15029q, false, false);
        AddObjectProperty("Puntos", this.f15030r, false, false);
        AddObjectProperty("Timbres", this.f15031s, false, false);
        AddObjectProperty("Saldo", this.f15032t, false, false);
        AddObjectProperty("Timer2", Short.valueOf(this.f15014b), false, false);
        AddObjectProperty("Timer1", Short.valueOf(this.f15015c), false, false);
        AddObjectProperty("Imghtml", this.f15026n, false, false);
        AddObjectProperty("Campobusqueda", this.f15033u, false, false);
        AddObjectProperty("Logo", this.E, false, false);
        AddObjectProperty("Logo_GXI", this.f15034v, false, false);
        AddObjectProperty("Monederocodigo", this.f15035w, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f15019g), false, false);
        AddObjectProperty("Menuseccion", this.f15036x, false, false);
        AddObjectProperty("Formatoseleccionado", this.f15037y, false, false);
        AddObjectProperty("Origenotp", this.f15038z, false, false);
        AddObjectProperty("Tokenorigen", this.A, false, false);
        AddObjectProperty("Time", this.f15021i, false, false);
        AddObjectProperty("Pgmname", this.f15022j, false, false);
        AddObjectProperty("Cuentamonedero", this.B, false, false);
        AddObjectProperty("Cuentaemail", this.C, false, false);
    }
}
