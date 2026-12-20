package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap D = new HashMap();
    protected String A;
    protected String B;
    protected h2.p C;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14729a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14730b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14731c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14732d;

    /* renamed from: e, reason: collision with root package name */
    protected short f14733e;

    /* renamed from: f, reason: collision with root package name */
    protected int f14734f;

    /* renamed from: g, reason: collision with root package name */
    protected int f14735g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f14736h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14737i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14738j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14739k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f14740l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f14741m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14742n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14743o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14744p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14745q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14746r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14747s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14748t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14749u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14750v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14751w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14752x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14753y;

    /* renamed from: z, reason: collision with root package name */
    protected String f14754z;

    public SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) D.get(str);
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Campobusqueda() {
        return this.f14749u;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Cuentamonedero() {
        return this.f14754z;
    }

    @k0
    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Flechaseleccion() {
        return this.A;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14744p;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Formatoseleccionado() {
        return this.f14753y;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Imghtml() {
        return this.f14742n;
    }

    public BigDecimal getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Importetotal() {
        return this.f14736h;
    }

    @k0
    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Logo() {
        return this.B;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Logo_gxi() {
        return this.f14750v;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Menuseccion() {
        return this.f14752x;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Monederocodigo() {
        return this.f14751w;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Pgmname() {
        return this.f14738j;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Puntos() {
        return this.f14748t;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Saldo() {
        return this.f14746r;
    }

    public h2.p getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.C == null) {
            this.C = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14729a = (byte) 0;
        return this.C;
    }

    public boolean getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.C == null;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sucursalnombre() {
        return this.f14743o;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timbres() {
        return this.f14747s;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Time() {
        return this.f14737i;
    }

    public short getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timer1() {
        return this.f14731c;
    }

    public short getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timer2() {
        return this.f14730b;
    }

    public int getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timercarrito() {
        return this.f14735g;
    }

    public String getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Titulo() {
        return this.f14745q;
    }

    public int getgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Totalarticulos() {
        return this.f14734f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14741m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14729a = (byte) 1;
        this.f14743o = "";
        this.A = "";
        this.f14744p = "";
        this.f14736h = h2.k.f28513a;
        this.f14745q = "";
        this.f14746r = "";
        this.f14747s = "";
        this.f14748t = "";
        this.f14742n = "";
        this.f14749u = "";
        this.B = "";
        this.f14750v = "";
        this.f14751w = "";
        this.f14752x = "";
        this.f14753y = "";
        this.f14737i = "";
        this.f14738j = "";
        this.f14754z = "";
        this.f14739k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14741m = false;
        this.f14739k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14733e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14739k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14732d = (short) 0;
                this.f14740l = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.C == null) {
                        this.C = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.C.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14734f = (int) getnumericvalue(jVar.m0());
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14743o = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.A = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14744p = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14736h = h2.k.f(jVar.m0());
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14745q = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Saldo")) {
                    this.f14746r = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbres")) {
                    this.f14747s = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Puntos")) {
                    this.f14748t = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer2")) {
                    this.f14730b = (short) getnumericvalue(jVar.m0());
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer1")) {
                    this.f14731c = (short) getnumericvalue(jVar.m0());
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imghtml")) {
                    this.f14742n = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14749u = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.B = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f14750v = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monederocodigo")) {
                    this.f14751w = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f14735g = (int) getnumericvalue(jVar.m0());
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14752x = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14753y = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f14737i = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14738j = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.f14754z = jVar.m0();
                    this.f14740l = true;
                    if (t02 > 0) {
                        this.f14732d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14740l) {
                    this.f14732d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14733e = (short) (this.f14733e + 1);
                if (this.f14732d == 0 || this.f14741m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14739k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14733e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.C != null) {
            for (int i10 = 0; i10 < this.C.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.C.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14734f, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14743o));
        String str = this.A;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.A) : h2.r.b(this.f14744p));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14736h, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14745q));
        dVar.b("Saldo", d0.trim(this.f14746r));
        dVar.b("Timbres", d0.trim(this.f14747s));
        dVar.b("Puntos", d0.trim(this.f14748t));
        dVar.b("Timer2", d0.trim(d0.str(this.f14730b, 4, 0)));
        dVar.b("Timer1", d0.trim(d0.str(this.f14731c, 4, 0)));
        dVar.b("Imghtml", d0.trim(this.f14742n));
        dVar.b("Campobusqueda", d0.trim(this.f14749u));
        String str2 = this.B;
        dVar.b("Logo", (str2 == null || str2.length() != 0) ? d0.trim(this.B) : h2.r.b(this.f14750v));
        dVar.b("Monederocodigo", d0.trim(this.f14751w));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f14735g, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f14752x));
        dVar.b("Formatoseleccionado", d0.trim(this.f14753y));
        dVar.b("Time", d0.trim(this.f14737i));
        dVar.b("Pgmname", d0.trim(this.f14738j));
        dVar.b("Cuentamonedero", d0.trim(this.f14754z));
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Campobusqueda(String str) {
        this.f14729a = (byte) 0;
        this.f14749u = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Cuentamonedero(String str) {
        this.f14729a = (byte) 0;
        this.f14754z = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14729a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14729a = (byte) 0;
        this.f14744p = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14729a = (byte) 0;
        this.f14753y = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Imghtml(String str) {
        this.f14729a = (byte) 0;
        this.f14742n = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14729a = (byte) 0;
        this.f14736h = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Logo(String str) {
        this.f14729a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Logo_gxi(String str) {
        this.f14729a = (byte) 0;
        this.f14750v = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Menuseccion(String str) {
        this.f14729a = (byte) 0;
        this.f14752x = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Monederocodigo(String str) {
        this.f14729a = (byte) 0;
        this.f14751w = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Pgmname(String str) {
        this.f14729a = (byte) 0;
        this.f14738j = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Puntos(String str) {
        this.f14729a = (byte) 0;
        this.f14748t = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Saldo(String str) {
        this.f14729a = (byte) 0;
        this.f14746r = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14729a = (byte) 0;
        this.C = pVar;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.C = null;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14729a = (byte) 0;
        this.f14743o = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timbres(String str) {
        this.f14729a = (byte) 0;
        this.f14747s = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Time(String str) {
        this.f14729a = (byte) 0;
        this.f14737i = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timer1(short s10) {
        this.f14729a = (byte) 0;
        this.f14731c = s10;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timer2(short s10) {
        this.f14729a = (byte) 0;
        this.f14730b = s10;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Timercarrito(int i10) {
        this.f14729a = (byte) 0;
        this.f14735g = i10;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Titulo(String str) {
        this.f14729a = (byte) 0;
        this.f14745q = str;
    }

    public void setgxTv_SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14729a = (byte) 0;
        this.f14734f = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_AbonaTarjetaVirtual_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.C != null) {
            this.C.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14734f, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14743o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14744p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14736h, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14745q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Saldo", this.f14746r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timbres", this.f14747s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Puntos", this.f14748t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer2", d0.trim(d0.str(this.f14730b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer1", d0.trim(d0.str(this.f14731c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imghtml", this.f14742n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14749u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f14750v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Monederocodigo", this.f14751w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f14735g, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14752x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14753y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f14737i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14738j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.f14754z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt");
        this.C = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_AbonaTarjetaVirtual_Level_DetailSdt");
        this.C = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.C;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14734f), false, false);
        AddObjectProperty("Sucursalnombre", this.f14743o, false, false);
        AddObjectProperty("Flechaseleccion", this.A, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14744p, false, false);
        AddObjectProperty("Importetotal", this.f14736h, false, false);
        AddObjectProperty("Titulo", this.f14745q, false, false);
        AddObjectProperty("Saldo", this.f14746r, false, false);
        AddObjectProperty("Timbres", this.f14747s, false, false);
        AddObjectProperty("Puntos", this.f14748t, false, false);
        AddObjectProperty("Timer2", Short.valueOf(this.f14730b), false, false);
        AddObjectProperty("Timer1", Short.valueOf(this.f14731c), false, false);
        AddObjectProperty("Imghtml", this.f14742n, false, false);
        AddObjectProperty("Campobusqueda", this.f14749u, false, false);
        AddObjectProperty("Logo", this.B, false, false);
        AddObjectProperty("Logo_GXI", this.f14750v, false, false);
        AddObjectProperty("Monederocodigo", this.f14751w, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f14735g), false, false);
        AddObjectProperty("Menuseccion", this.f14752x, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14753y, false, false);
        AddObjectProperty("Time", this.f14737i, false, false);
        AddObjectProperty("Pgmname", this.f14738j, false, false);
        AddObjectProperty("Cuentamonedero", this.f14754z, false, false);
    }
}
