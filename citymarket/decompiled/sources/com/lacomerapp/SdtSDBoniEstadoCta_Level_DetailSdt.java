package com.lacomerapp;

import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDBoniEstadoCta_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap D = new HashMap();
    protected String A;
    protected h2.p B;
    protected SdtSdtConsultaCtaBoni C;

    /* renamed from: a, reason: collision with root package name */
    protected byte f10917a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10918b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10919c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10920d;

    /* renamed from: e, reason: collision with root package name */
    protected int f10921e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f10922f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10923g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10924h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10925i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10926j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10927k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10928l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f10929m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f10930n;

    /* renamed from: o, reason: collision with root package name */
    protected Date f10931o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f10932p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f10933q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10934r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10935s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10936t;

    /* renamed from: u, reason: collision with root package name */
    protected String f10937u;

    /* renamed from: v, reason: collision with root package name */
    protected String f10938v;

    /* renamed from: w, reason: collision with root package name */
    protected String f10939w;

    /* renamed from: x, reason: collision with root package name */
    protected String f10940x;

    /* renamed from: y, reason: collision with root package name */
    protected String f10941y;

    /* renamed from: z, reason: collision with root package name */
    protected String f10942z;

    public SdtSDBoniEstadoCta_Level_DetailSdt() {
        this(new u0(SdtSDBoniEstadoCta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) D.get(str);
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Campobusqueda() {
        return this.f10938v;
    }

    public Date getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Date() {
        return this.f10931o;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Empleado() {
        return this.f10939w;
    }

    public Date getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_F1date() {
        return this.f10929m;
    }

    public Date getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_F2date() {
        return this.f10930n;
    }

    @k0
    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Flechaseleccion() {
        return this.A;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f10935s;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Formatoseleccionado() {
        return this.f10942z;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Gxdynprop() {
        return this.f10925i;
    }

    public BigDecimal getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Importetotal() {
        return this.f10922f;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Menuseccion() {
        return this.f10941y;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Nombre() {
        return this.f10940x;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Numtarjeta() {
        return this.f10937u;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Pgmname() {
        return this.f10924h;
    }

    public SdtSdtConsultaCtaBoni getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtconsultactaboni() {
        if (this.C == null) {
            this.C = new SdtSdtConsultaCtaBoni(this.remoteHandle, this.context);
        }
        this.f10917a = (byte) 0;
        return this.C;
    }

    public boolean getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtconsultactaboni_IsNull() {
        return this.C == null;
    }

    public h2.p getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.B == null) {
            this.B = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10917a = (byte) 0;
        return this.B;
    }

    public boolean getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.B == null;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sucursalnombre() {
        return this.f10934r;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Time() {
        return this.f10923g;
    }

    public int getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Timercarrito() {
        return this.f10921e;
    }

    public String getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Titulo() {
        return this.f10936t;
    }

    public int getgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Totalarticulos() {
        return this.f10920d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10933q = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10917a = (byte) 1;
        this.f10934r = "";
        this.A = "";
        this.f10935s = "";
        this.f10922f = h2.k.f28513a;
        this.f10936t = "";
        this.f10929m = d0.nullDate();
        this.f10930n = d0.nullDate();
        this.f10937u = "";
        this.f10938v = "";
        this.f10931o = d0.nullDate();
        this.f10939w = "";
        this.f10940x = "";
        this.f10941y = "";
        this.f10942z = "";
        this.f10923g = "";
        this.f10924h = "";
        this.f10925i = "";
        this.f10926j = "";
        this.f10927k = "";
        this.f10928l = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10933q = false;
        this.f10926j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10919c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10926j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10918b = (short) 0;
                this.f10932p = false;
                if (d0.strcmp2(jVar.h0(), "Sdtconsultactaboni")) {
                    if (this.C == null) {
                        this.C = new SdtSdtConsultaCtaBoni(this.remoteHandle, this.context);
                    }
                    short readxml = this.C.readxml(jVar, "Sdtconsultactaboni");
                    this.f10932p = true;
                    if (readxml > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.B == null) {
                        this.B = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.B.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f10920d = (int) getnumericvalue(jVar.m0());
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f10934r = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.A = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f10935s = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f10922f = h2.k.f(jVar.m0());
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f10936t = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "F1date")) {
                    this.f10929m = (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) ? d0.nullDate() : com.genexus.xml.c.localUtil.ymdtod((int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")));
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "F2date")) {
                    this.f10930n = (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) ? d0.nullDate() : com.genexus.xml.c.localUtil.ymdtod((int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")));
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Numtarjeta")) {
                    this.f10937u = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f10938v = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), HttpHeaders.DATE)) {
                    this.f10931o = (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) ? d0.nullDate() : com.genexus.xml.c.localUtil.ymdtod((int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")));
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f10921e = (int) getnumericvalue(jVar.m0());
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Empleado")) {
                    this.f10939w = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f10940x = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f10941y = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f10942z = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f10923g = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f10924h = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10925i = jVar.m0();
                    this.f10932p = true;
                    if (t02 > 0) {
                        this.f10918b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10932p) {
                    this.f10918b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10919c = (short) (this.f10919c + 1);
                if (this.f10918b == 0 || this.f10933q) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10926j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10919c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "SdtConsultaCtaBoni", dVar);
        SdtSdtConsultaCtaBoni sdtSdtConsultaCtaBoni = this.C;
        if (sdtSdtConsultaCtaBoni != null) {
            sdtSdtConsultaCtaBoni.sdttoentity(j10);
        }
        dVar.b("Sdtconsultactaboni", j10);
        b2.e f10 = b2.a.f5233a.f();
        if (this.B != null) {
            for (int i10 = 0; i10 < this.B.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.B.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f10920d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f10934r));
        String str = this.A;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.A) : h2.r.b(this.f10935s));
        dVar.b("Importetotal", d0.trim(d0.str(this.f10922f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f10936t));
        dVar.b("F1date", d0.dateToCharREST(this.f10929m));
        dVar.b("F2date", d0.dateToCharREST(this.f10930n));
        dVar.b("Numtarjeta", d0.trim(this.f10937u));
        dVar.b("Campobusqueda", d0.trim(this.f10938v));
        dVar.b(HttpHeaders.DATE, d0.dateToCharREST(this.f10931o));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f10921e, 6, 0)));
        dVar.b("Empleado", d0.trim(this.f10939w));
        dVar.b("Nombre", d0.trim(this.f10940x));
        dVar.b("Menuseccion", d0.trim(this.f10941y));
        dVar.b("Formatoseleccionado", d0.trim(this.f10942z));
        dVar.b("Time", d0.trim(this.f10923g));
        dVar.b("Pgmname", d0.trim(this.f10924h));
        dVar.b("Gxdynprop", d0.trim(this.f10925i));
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Campobusqueda(String str) {
        this.f10917a = (byte) 0;
        this.f10938v = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Date(Date date) {
        this.f10917a = (byte) 0;
        this.f10931o = date;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Empleado(String str) {
        this.f10917a = (byte) 0;
        this.f10939w = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_F1date(Date date) {
        this.f10917a = (byte) 0;
        this.f10929m = date;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_F2date(Date date) {
        this.f10917a = (byte) 0;
        this.f10930n = date;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Flechaseleccion(String str) {
        this.f10917a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f10917a = (byte) 0;
        this.f10935s = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f10917a = (byte) 0;
        this.f10942z = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Gxdynprop(String str) {
        this.f10917a = (byte) 0;
        this.f10925i = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f10917a = (byte) 0;
        this.f10922f = bigDecimal;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Menuseccion(String str) {
        this.f10917a = (byte) 0;
        this.f10941y = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Nombre(String str) {
        this.f10917a = (byte) 0;
        this.f10940x = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Numtarjeta(String str) {
        this.f10917a = (byte) 0;
        this.f10937u = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Pgmname(String str) {
        this.f10917a = (byte) 0;
        this.f10924h = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtconsultactaboni(SdtSdtConsultaCtaBoni sdtSdtConsultaCtaBoni) {
        this.f10917a = (byte) 0;
        this.C = sdtSdtConsultaCtaBoni;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtconsultactaboni_SetNull() {
        this.C = null;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f10917a = (byte) 0;
        this.B = pVar;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.B = null;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Sucursalnombre(String str) {
        this.f10917a = (byte) 0;
        this.f10934r = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Time(String str) {
        this.f10917a = (byte) 0;
        this.f10923g = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Timercarrito(int i10) {
        this.f10917a = (byte) 0;
        this.f10921e = i10;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Titulo(String str) {
        this.f10917a = (byte) 0;
        this.f10936t = str;
    }

    public void setgxTv_SdtSDBoniEstadoCta_Level_DetailSdt_Totalarticulos(int i10) {
        this.f10917a = (byte) 0;
        this.f10920d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3 = str2;
        String str4 = str;
        if (d0.strcmp("", str4) == 0) {
            str4 = "SDBoniEstadoCta_Level_DetailSdt";
        }
        kVar.y(str4);
        if (d0.strcmp(d0.left(str3, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str3);
        } else {
            str3 = d0.right(str3, d0.len(str2) - 10);
        }
        if (this.C != null) {
            this.C.writexml(kVar, "Sdtconsultactaboni", d0.strcmp(str3, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/");
        }
        if (this.B != null) {
            this.B.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str3, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f10920d, 8, 0)));
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f10934r);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.A);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f10935s);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f10922f, 12, 2)));
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f10936t);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        this.f10927k = "";
        this.f10928l = d0.trim(d0.str(d0.year(this.f10929m), 10, 0));
        this.f10927k += d0.substring("0000", 1, 4 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.month(this.f10929m), 10, 0));
        this.f10927k += d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.day(this.f10929m), 10, 0));
        String str5 = this.f10927k + d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k = str5;
        kVar.s("F1date", str5);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        this.f10927k = "";
        this.f10928l = d0.trim(d0.str(d0.year(this.f10930n), 10, 0));
        this.f10927k += d0.substring("0000", 1, 4 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.month(this.f10930n), 10, 0));
        this.f10927k += d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.day(this.f10930n), 10, 0));
        String str6 = this.f10927k + d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k = str6;
        kVar.s("F2date", str6);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Numtarjeta", this.f10937u);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f10938v);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        this.f10927k = "";
        this.f10928l = d0.trim(d0.str(d0.year(this.f10931o), 10, 0));
        this.f10927k += d0.substring("0000", 1, 4 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.month(this.f10931o), 10, 0));
        this.f10927k += d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.day(this.f10931o), 10, 0));
        String str7 = this.f10927k + d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k = str7;
        kVar.s(HttpHeaders.DATE, str7);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f10921e, 6, 0)));
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Empleado", this.f10939w);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nombre", this.f10940x);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f10941y);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f10942z);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f10923g);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f10924h);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10925i);
        if (d0.strcmp(str3, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDBoniEstadoCta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDBoniEstadoCta_Level_DetailSdt");
        this.B = null;
        this.C = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDBoniEstadoCta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDBoniEstadoCta_Level_DetailSdt");
        this.B = null;
        this.C = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Object obj = this.C;
        if (obj != null) {
            AddObjectProperty("Sdtconsultactaboni", obj, false, false);
        }
        Object obj2 = this.B;
        if (obj2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", obj2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f10920d), false, false);
        AddObjectProperty("Sucursalnombre", this.f10934r, false, false);
        AddObjectProperty("Flechaseleccion", this.A, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f10935s, false, false);
        AddObjectProperty("Importetotal", this.f10922f, false, false);
        AddObjectProperty("Titulo", this.f10936t, false, false);
        this.f10927k = "";
        this.f10928l = d0.trim(d0.str(d0.year(this.f10929m), 10, 0));
        this.f10927k += d0.substring("0000", 1, 4 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.month(this.f10929m), 10, 0));
        this.f10927k += d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.day(this.f10929m), 10, 0));
        String str = this.f10927k + d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k = str;
        AddObjectProperty("F1date", str, false, false);
        this.f10927k = "";
        this.f10928l = d0.trim(d0.str(d0.year(this.f10930n), 10, 0));
        this.f10927k += d0.substring("0000", 1, 4 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.month(this.f10930n), 10, 0));
        this.f10927k += d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.day(this.f10930n), 10, 0));
        String str2 = this.f10927k + d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k = str2;
        AddObjectProperty("F2date", str2, false, false);
        AddObjectProperty("Numtarjeta", this.f10937u, false, false);
        AddObjectProperty("Campobusqueda", this.f10938v, false, false);
        this.f10927k = "";
        this.f10928l = d0.trim(d0.str(d0.year(this.f10931o), 10, 0));
        this.f10927k += d0.substring("0000", 1, 4 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.month(this.f10931o), 10, 0));
        this.f10927k += d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k += "-";
        this.f10928l = d0.trim(d0.str(d0.day(this.f10931o), 10, 0));
        String str3 = this.f10927k + d0.substring("00", 1, 2 - d0.len(this.f10928l)) + this.f10928l;
        this.f10927k = str3;
        AddObjectProperty(HttpHeaders.DATE, str3, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f10921e), false, false);
        AddObjectProperty("Empleado", this.f10939w, false, false);
        AddObjectProperty("Nombre", this.f10940x, false, false);
        AddObjectProperty("Menuseccion", this.f10941y, false, false);
        AddObjectProperty("Formatoseleccionado", this.f10942z, false, false);
        AddObjectProperty("Time", this.f10923g, false, false);
        AddObjectProperty("Pgmname", this.f10924h, false, false);
        AddObjectProperty("Gxdynprop", this.f10925i, false, false);
    }
}
