package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_Saldo_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap F = new HashMap();
    protected String A;
    protected String B;
    protected h2.p C;
    protected h2.p D;
    protected SdtSDT_Mone_Saldo_Header E;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14987a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14988b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14989c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14990d;

    /* renamed from: e, reason: collision with root package name */
    protected int f14991e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14992f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f14993g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14994h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14995i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14996j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14997k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14998l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14999m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f15000n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f15001o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15002p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15003q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15004r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15005s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15006t;

    /* renamed from: u, reason: collision with root package name */
    protected String f15007u;

    /* renamed from: v, reason: collision with root package name */
    protected String f15008v;

    /* renamed from: w, reason: collision with root package name */
    protected String f15009w;

    /* renamed from: x, reason: collision with root package name */
    protected String f15010x;

    /* renamed from: y, reason: collision with root package name */
    protected String f15011y;

    /* renamed from: z, reason: collision with root package name */
    protected String f15012z;

    public SdtSD_Mone_Saldo_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_Saldo_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) F.get(str);
    }

    @k0
    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Alwayson() {
        return this.B;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Alwayson_gxi() {
        return this.f15007u;
    }

    public h2.p getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Arr_sdt_mone_saldo_linea() {
        if (this.C == null) {
            this.C = new h2.p(SdtSDT_Mone_Saldo_Linea.class, "SDT_Mone_Saldo_Linea", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14987a = (byte) 0;
        return this.C;
    }

    public boolean getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Arr_sdt_mone_saldo_linea_IsNull() {
        return this.C == null;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Autbinw() {
        return this.f15011y;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Campobusqueda() {
        return this.f15006t;
    }

    public long getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Clienteid() {
        return this.f14992f;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Cuentamonedero() {
        return this.f15010x;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Flechaseleccion() {
        return this.f15012z;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f15003q;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Formatoseleccionado() {
        return this.f15009w;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Gxprops_arr_sdt_mone_saldo_linea() {
        return this.f14994h;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Gxprops_sdtsugerenciabusqueda() {
        return this.f14995i;
    }

    @k0
    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Img_saldomon() {
        return this.A;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Img_saldomon_gxi() {
        return this.f15005s;
    }

    public BigDecimal getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Importetotal() {
        return this.f14993g;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Menuseccion() {
        return this.f15008v;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Pgmname() {
        return this.f14998l;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Porigen() {
        return this.f14997k;
    }

    public SdtSDT_Mone_Saldo_Header getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdt_mone_saldo_header() {
        if (this.E == null) {
            this.E = new SdtSDT_Mone_Saldo_Header(this.remoteHandle, this.context);
        }
        this.f14987a = (byte) 0;
        return this.E;
    }

    public boolean getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdt_mone_saldo_header_IsNull() {
        return this.E == null;
    }

    public h2.p getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.D == null) {
            this.D = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14987a = (byte) 0;
        return this.D;
    }

    public boolean getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.D == null;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sucursalnombre() {
        return this.f15002p;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Time() {
        return this.f14996j;
    }

    public int getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Timercarrito() {
        return this.f14991e;
    }

    public String getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Titulo() {
        return this.f15004r;
    }

    public int getgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Totalarticulos() {
        return this.f14990d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15001o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14994h = "";
        this.f14987a = (byte) 1;
        this.f14995i = "";
        this.f15002p = "";
        this.f15012z = "";
        this.f15003q = "";
        this.f14993g = h2.k.f28513a;
        this.f15004r = "";
        this.A = "";
        this.f15005s = "";
        this.f15006t = "";
        this.B = "";
        this.f15007u = "";
        this.f15008v = "";
        this.f15009w = "";
        this.f14996j = "";
        this.f14997k = "";
        this.f15010x = "";
        this.f14998l = "";
        this.f15011y = "";
        this.f14999m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15001o = false;
        this.f14999m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14989c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14999m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14988b = (short) 0;
                this.f15000n = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_arr_sdt_mone_saldo_linea")) {
                    this.f14994h = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtsugerenciabusqueda")) {
                    this.f14995i = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Arr_sdt_mone_saldo_linea")) {
                    if (this.C == null) {
                        this.C = new h2.p(SdtSDT_Mone_Saldo_Linea.class, "SDT_Mone_Saldo_Linea", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.C.S(jVar, "Arr_sdt_mone_saldo_linea");
                    }
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Arr_sdt_mone_saldo_linea")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.D == null) {
                        this.D = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.D.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14990d = (int) getnumericvalue(jVar.m0());
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f15002p = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f15012z = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f15003q = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14993g = h2.k.f(jVar.m0());
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f15004r = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_saldomon")) {
                    this.A = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_saldomon_GXI")) {
                    this.f15005s = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdt_mone_saldo_header")) {
                    if (this.E == null) {
                        this.E = new SdtSDT_Mone_Saldo_Header(this.remoteHandle, this.context);
                    }
                    short readxml = this.E.readxml(jVar, "Sdt_mone_saldo_header");
                    this.f15000n = true;
                    if (readxml > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f15006t = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.B = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f15007u = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f14991e = (int) getnumericvalue(jVar.m0());
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f15008v = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f15009w = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f14996j = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Porigen")) {
                    this.f14997k = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.f15010x = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f14992f = getnumericvalue(jVar.m0());
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14998l = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f15011y = jVar.m0();
                    this.f15000n = true;
                    if (t02 > 0) {
                        this.f14988b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15000n) {
                    this.f14988b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14989c = (short) (this.f14989c + 1);
                if (this.f14988b == 0 || this.f15001o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14999m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14989c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_arr_sdt_mone_saldo_linea", d0.trim(this.f14994h));
        dVar.b("Gxprops_sdtsugerenciabusqueda", d0.trim(this.f14995i));
        b2.e f10 = b2.a.f5233a.f();
        if (this.C != null) {
            for (int i10 = 0; i10 < this.C.size(); i10++) {
                SdtSDT_Mone_Saldo_Linea sdtSDT_Mone_Saldo_Linea = (SdtSDT_Mone_Saldo_Linea) this.C.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDT_Mone_Saldo_Linea", dVar, f10);
                sdtSDT_Mone_Saldo_Linea.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Arr_sdt_mone_saldo_linea", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.D != null) {
            for (int i11 = 0; i11 < this.D.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.D.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14990d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f15002p));
        String str = this.f15012z;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f15012z) : h2.r.b(this.f15003q));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14993g, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f15004r));
        String str2 = this.A;
        dVar.b("Img_saldomon", (str2 == null || str2.length() != 0) ? d0.trim(this.A) : h2.r.b(this.f15005s));
        b2.d j10 = b2.a.f5233a.j("", "SDT_Mone_Saldo_Header", dVar);
        SdtSDT_Mone_Saldo_Header sdtSDT_Mone_Saldo_Header = this.E;
        if (sdtSDT_Mone_Saldo_Header != null) {
            sdtSDT_Mone_Saldo_Header.sdttoentity(j10);
        }
        dVar.b("Sdt_mone_saldo_header", j10);
        dVar.b("Campobusqueda", d0.trim(this.f15006t));
        String str3 = this.B;
        dVar.b("Alwayson", (str3 == null || str3.length() != 0) ? d0.trim(this.B) : h2.r.b(this.f15007u));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f14991e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f15008v));
        dVar.b("Formatoseleccionado", d0.trim(this.f15009w));
        dVar.b("Time", d0.trim(this.f14996j));
        dVar.b("Porigen", d0.trim(this.f14997k));
        dVar.b("Cuentamonedero", d0.trim(this.f15010x));
        dVar.b("Clienteid", d0.trim(d0.str(this.f14992f, 10, 0)));
        dVar.b("Pgmname", d0.trim(this.f14998l));
        dVar.b("Autbinw", d0.trim(this.f15011y));
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Alwayson(String str) {
        this.f14987a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f14987a = (byte) 0;
        this.f15007u = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Arr_sdt_mone_saldo_linea(h2.p pVar) {
        this.f14987a = (byte) 0;
        this.C = pVar;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Arr_sdt_mone_saldo_linea_SetNull() {
        this.C = null;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Autbinw(String str) {
        this.f14987a = (byte) 0;
        this.f15011y = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Campobusqueda(String str) {
        this.f14987a = (byte) 0;
        this.f15006t = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Clienteid(long j10) {
        this.f14987a = (byte) 0;
        this.f14992f = j10;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Cuentamonedero(String str) {
        this.f14987a = (byte) 0;
        this.f15010x = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14987a = (byte) 0;
        this.f15012z = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14987a = (byte) 0;
        this.f15003q = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14987a = (byte) 0;
        this.f15009w = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Gxprops_arr_sdt_mone_saldo_linea(String str) {
        this.f14987a = (byte) 0;
        this.f14994h = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Gxprops_sdtsugerenciabusqueda(String str) {
        this.f14987a = (byte) 0;
        this.f14995i = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Img_saldomon(String str) {
        this.f14987a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Img_saldomon_gxi(String str) {
        this.f14987a = (byte) 0;
        this.f15005s = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14987a = (byte) 0;
        this.f14993g = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Menuseccion(String str) {
        this.f14987a = (byte) 0;
        this.f15008v = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Pgmname(String str) {
        this.f14987a = (byte) 0;
        this.f14998l = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Porigen(String str) {
        this.f14987a = (byte) 0;
        this.f14997k = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdt_mone_saldo_header(SdtSDT_Mone_Saldo_Header sdtSDT_Mone_Saldo_Header) {
        this.f14987a = (byte) 0;
        this.E = sdtSDT_Mone_Saldo_Header;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdt_mone_saldo_header_SetNull() {
        this.E = null;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14987a = (byte) 0;
        this.D = pVar;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.D = null;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14987a = (byte) 0;
        this.f15002p = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Time(String str) {
        this.f14987a = (byte) 0;
        this.f14996j = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Timercarrito(int i10) {
        this.f14987a = (byte) 0;
        this.f14991e = i10;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Titulo(String str) {
        this.f14987a = (byte) 0;
        this.f15004r = str;
    }

    public void setgxTv_SdtSD_Mone_Saldo_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14987a = (byte) 0;
        this.f14990d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_Saldo_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_arr_sdt_mone_saldo_linea", this.f14994h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtsugerenciabusqueda", this.f14995i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.C != null) {
            this.C.e0(kVar, "Arr_sdt_mone_saldo_linea", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.D != null) {
            this.D.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14990d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f15002p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f15012z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f15003q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14993g, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f15004r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_saldomon", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_saldomon_GXI", this.f15005s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.E != null) {
            this.E.writexml(kVar, "Sdt_mone_saldo_header", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f15006t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f15007u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f14991e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f15008v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f15009w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f14996j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Porigen", this.f14997k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.f15010x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f14992f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14998l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f15011y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_Saldo_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_Saldo_Level_DetailSdt");
        this.C = null;
        this.D = null;
        this.E = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_Saldo_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_Saldo_Level_DetailSdt");
        this.C = null;
        this.D = null;
        this.E = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_arr_sdt_mone_saldo_linea", this.f14994h, false, false);
        AddObjectProperty("Gxprops_sdtsugerenciabusqueda", this.f14995i, false, false);
        h2.p pVar = this.C;
        if (pVar != null) {
            AddObjectProperty("Arr_sdt_mone_saldo_linea", pVar, false, false);
        }
        h2.p pVar2 = this.D;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14990d), false, false);
        AddObjectProperty("Sucursalnombre", this.f15002p, false, false);
        AddObjectProperty("Flechaseleccion", this.f15012z, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f15003q, false, false);
        AddObjectProperty("Importetotal", this.f14993g, false, false);
        AddObjectProperty("Titulo", this.f15004r, false, false);
        AddObjectProperty("Img_saldomon", this.A, false, false);
        AddObjectProperty("Img_saldomon_GXI", this.f15005s, false, false);
        SdtSDT_Mone_Saldo_Header sdtSDT_Mone_Saldo_Header = this.E;
        if (sdtSDT_Mone_Saldo_Header != null) {
            AddObjectProperty("Sdt_mone_saldo_header", sdtSDT_Mone_Saldo_Header, false, false);
        }
        AddObjectProperty("Campobusqueda", this.f15006t, false, false);
        AddObjectProperty("Alwayson", this.B, false, false);
        AddObjectProperty("Alwayson_GXI", this.f15007u, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f14991e), false, false);
        AddObjectProperty("Menuseccion", this.f15008v, false, false);
        AddObjectProperty("Formatoseleccionado", this.f15009w, false, false);
        AddObjectProperty("Time", this.f14996j, false, false);
        AddObjectProperty("Porigen", this.f14997k, false, false);
        AddObjectProperty("Cuentamonedero", this.f15010x, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f14992f), false, false);
        AddObjectProperty("Pgmname", this.f14998l, false, false);
        AddObjectProperty("Autbinw", this.f15011y, false, false);
    }
}
