package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDPlantillaSucursales_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap U = new HashMap();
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
    protected String L;
    protected String M;
    protected String N;
    protected String O;
    protected String P;
    protected String Q;
    protected String R;
    protected h2.p S;
    protected h2.p T;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11904a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11905b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11906c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11907d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11908e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f11909f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11910g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11911h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11912i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11913j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11914k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f11915l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11916m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11917n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11918o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11919p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11920q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11921r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11922s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11923t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11924u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11925v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11926w;

    /* renamed from: x, reason: collision with root package name */
    protected String f11927x;

    /* renamed from: y, reason: collision with root package name */
    protected String f11928y;

    /* renamed from: z, reason: collision with root package name */
    protected String f11929z;

    public SdtSDPlantillaSucursales_Level_DetailSdt() {
        this(new u0(SdtSDPlantillaSucursales_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) U.get(str);
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Campobusqueda() {
        return this.D;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Descripcionmensaje() {
        return this.E;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Direccion() {
        return this.f11922s;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Distancia() {
        return this.f11921r;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Distancia1() {
        return this.G;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Flechaseleccion() {
        return this.K;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11917n;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Formatoseleccionado() {
        return this.H;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Gxdynprop() {
        return this.f11912i;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imagenurl() {
        return this.J;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgdireccion() {
        return this.M;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgdireccion_gxi() {
        return this.f11923t;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imggps() {
        return this.N;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imggps_gxi() {
        return this.f11924u;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgpin() {
        return this.L;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgpin_gxi() {
        return this.f11920q;
    }

    public BigDecimal getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Importetotal() {
        return this.f11909f;
    }

    public h2.p getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Listasucursales() {
        if (this.S == null) {
            this.S = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11904a = (byte) 0;
        return this.S;
    }

    public boolean getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Listasucursales_IsNull() {
        return this.S == null;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logocity() {
        return this.Q;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logocity_gxi() {
        return this.f11927x;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logofresko() {
        return this.P;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logofresko_gxi() {
        return this.f11926w;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logolacomer() {
        return this.O;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logolacomer_gxi() {
        return this.f11925v;
    }

    @k0
    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logosumesa() {
        return this.R;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logosumesa_gxi() {
        return this.f11928y;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Menuseccion() {
        return this.I;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Pgmname() {
        return this.f11910g;
    }

    public h2.p getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.T == null) {
            this.T = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11904a = (byte) 0;
        return this.T;
    }

    public boolean getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.T == null;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldesc() {
        return this.f11929z;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldescripcion() {
        return this.f11919p;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldireccion() {
        return this.A;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalhorario() {
        return this.C;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalnombre() {
        return this.f11916m;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalnombre1() {
        return this.F;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaltelefono() {
        return this.B;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Time() {
        return this.f11911h;
    }

    public int getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Timercarrito() {
        return this.f11908e;
    }

    public String getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Titulo() {
        return this.f11918o;
    }

    public int getgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Totalarticulos() {
        return this.f11907d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11915l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11904a = (byte) 1;
        this.f11916m = "";
        this.K = "";
        this.f11917n = "";
        this.f11909f = h2.k.f28513a;
        this.f11918o = "";
        this.f11919p = "";
        this.L = "";
        this.f11920q = "";
        this.f11921r = "";
        this.f11922s = "";
        this.M = "";
        this.f11923t = "";
        this.N = "";
        this.f11924u = "";
        this.O = "";
        this.f11925v = "";
        this.P = "";
        this.f11926w = "";
        this.Q = "";
        this.f11927x = "";
        this.R = "";
        this.f11928y = "";
        this.f11929z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.f11910g = "";
        this.f11911h = "";
        this.J = "";
        this.f11912i = "";
        this.f11913j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11915l = false;
        this.f11913j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11906c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11913j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11905b = (short) 0;
                this.f11914k = false;
                if (d0.strcmp2(jVar.h0(), "Listasucursales")) {
                    if (this.S == null) {
                        this.S = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.S.S(jVar, "Listasucursales");
                    }
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Listasucursales")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.T == null) {
                        this.T = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.T.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11907d = (int) getnumericvalue(jVar.m0());
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11916m = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.K = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11917n = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11909f = h2.k.f(jVar.m0());
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11918o = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursaldescripcion")) {
                    this.f11919p = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgpin")) {
                    this.L = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgpin_GXI")) {
                    this.f11920q = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distancia")) {
                    this.f11921r = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Direccion")) {
                    this.f11922s = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgdireccion")) {
                    this.M = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgdireccion_GXI")) {
                    this.f11923t = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imggps")) {
                    this.N = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imggps_GXI")) {
                    this.f11924u = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logolacomer")) {
                    this.O = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logolacomer_GXI")) {
                    this.f11925v = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logofresko")) {
                    this.P = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logofresko_GXI")) {
                    this.f11926w = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logocity")) {
                    this.Q = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logocity_GXI")) {
                    this.f11927x = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logosumesa")) {
                    this.R = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logosumesa_GXI")) {
                    this.f11928y = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursaldesc")) {
                    this.f11929z = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursaldireccion")) {
                    this.A = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursaltelefono")) {
                    this.B = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalhorario")) {
                    this.C = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.D = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.E = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre1")) {
                    this.F = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distancia1")) {
                    this.G = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11908e = (int) getnumericvalue(jVar.m0());
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.H = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.I = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11910g = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11911h = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagenurl")) {
                    this.J = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11912i = jVar.m0();
                    this.f11914k = true;
                    if (t02 > 0) {
                        this.f11905b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11914k) {
                    this.f11905b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11906c = (short) (this.f11906c + 1);
                if (this.f11905b == 0 || this.f11915l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11913j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11906c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.S != null) {
            for (int i10 = 0; i10 < this.S.size(); i10++) {
                SdtSDTSucursales_SDTSucursalesItem sdtSDTSucursales_SDTSucursalesItem = (SdtSDTSucursales_SDTSucursalesItem) this.S.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSucursales.SDTSucursalesItem", dVar, f10);
                sdtSDTSucursales_SDTSucursalesItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Listasucursales", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.T != null) {
            for (int i11 = 0; i11 < this.T.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.T.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11907d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11916m));
        String str = this.K;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.K) : h2.r.b(this.f11917n));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11909f, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11918o));
        dVar.b("Sucursaldescripcion", d0.trim(this.f11919p));
        String str2 = this.L;
        dVar.b("Imgpin", (str2 == null || str2.length() != 0) ? d0.trim(this.L) : h2.r.b(this.f11920q));
        dVar.b("Distancia", d0.trim(this.f11921r));
        dVar.b("Direccion", d0.trim(this.f11922s));
        String str3 = this.M;
        dVar.b("Imgdireccion", (str3 == null || str3.length() != 0) ? d0.trim(this.M) : h2.r.b(this.f11923t));
        String str4 = this.N;
        dVar.b("Imggps", (str4 == null || str4.length() != 0) ? d0.trim(this.N) : h2.r.b(this.f11924u));
        String str5 = this.O;
        dVar.b("Logolacomer", (str5 == null || str5.length() != 0) ? d0.trim(this.O) : h2.r.b(this.f11925v));
        String str6 = this.P;
        dVar.b("Logofresko", (str6 == null || str6.length() != 0) ? d0.trim(this.P) : h2.r.b(this.f11926w));
        String str7 = this.Q;
        dVar.b("Logocity", (str7 == null || str7.length() != 0) ? d0.trim(this.Q) : h2.r.b(this.f11927x));
        String str8 = this.R;
        dVar.b("Logosumesa", (str8 == null || str8.length() != 0) ? d0.trim(this.R) : h2.r.b(this.f11928y));
        dVar.b("Sucursaldesc", d0.trim(this.f11929z));
        dVar.b("Sucursaldireccion", d0.trim(this.A));
        dVar.b("Sucursaltelefono", d0.trim(this.B));
        dVar.b("Sucursalhorario", d0.trim(this.C));
        dVar.b("Campobusqueda", d0.trim(this.D));
        dVar.b("Descripcionmensaje", d0.trim(this.E));
        dVar.b("Sucursalnombre1", d0.trim(this.F));
        dVar.b("Distancia1", d0.trim(this.G));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11908e, 6, 0)));
        dVar.b("Formatoseleccionado", d0.trim(this.H));
        dVar.b("Menuseccion", d0.trim(this.I));
        dVar.b("Pgmname", d0.trim(this.f11910g));
        dVar.b("Time", d0.trim(this.f11911h));
        dVar.b("Imagenurl", d0.trim(this.J));
        dVar.b("Gxdynprop", d0.trim(this.f11912i));
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Campobusqueda(String str) {
        this.f11904a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11904a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Direccion(String str) {
        this.f11904a = (byte) 0;
        this.f11922s = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Distancia(String str) {
        this.f11904a = (byte) 0;
        this.f11921r = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Distancia1(String str) {
        this.f11904a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11904a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11917n = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11904a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Gxdynprop(String str) {
        this.f11904a = (byte) 0;
        this.f11912i = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imagenurl(String str) {
        this.f11904a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgdireccion(String str) {
        this.f11904a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgdireccion_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11923t = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imggps(String str) {
        this.f11904a = (byte) 0;
        this.N = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imggps_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11924u = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgpin(String str) {
        this.f11904a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgpin_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11920q = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11904a = (byte) 0;
        this.f11909f = bigDecimal;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Listasucursales(h2.p pVar) {
        this.f11904a = (byte) 0;
        this.S = pVar;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Listasucursales_SetNull() {
        this.S = null;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logocity(String str) {
        this.f11904a = (byte) 0;
        this.Q = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logocity_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11927x = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logofresko(String str) {
        this.f11904a = (byte) 0;
        this.P = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logofresko_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11926w = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logolacomer(String str) {
        this.f11904a = (byte) 0;
        this.O = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logolacomer_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11925v = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logosumesa(String str) {
        this.f11904a = (byte) 0;
        this.R = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logosumesa_gxi(String str) {
        this.f11904a = (byte) 0;
        this.f11928y = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Menuseccion(String str) {
        this.f11904a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Pgmname(String str) {
        this.f11904a = (byte) 0;
        this.f11910g = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11904a = (byte) 0;
        this.T = pVar;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.T = null;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldesc(String str) {
        this.f11904a = (byte) 0;
        this.f11929z = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldescripcion(String str) {
        this.f11904a = (byte) 0;
        this.f11919p = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldireccion(String str) {
        this.f11904a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalhorario(String str) {
        this.f11904a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11904a = (byte) 0;
        this.f11916m = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalnombre1(String str) {
        this.f11904a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaltelefono(String str) {
        this.f11904a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Time(String str) {
        this.f11904a = (byte) 0;
        this.f11911h = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Timercarrito(int i10) {
        this.f11904a = (byte) 0;
        this.f11908e = i10;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Titulo(String str) {
        this.f11904a = (byte) 0;
        this.f11918o = str;
    }

    public void setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11904a = (byte) 0;
        this.f11907d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDPlantillaSucursales_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.S != null) {
            this.S.e0(kVar, "Listasucursales", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.T != null) {
            this.T.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11907d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11916m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.K);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11917n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11909f, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11918o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursaldescripcion", this.f11919p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgpin", this.L);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgpin_GXI", this.f11920q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Distancia", this.f11921r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Direccion", this.f11922s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgdireccion", this.M);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgdireccion_GXI", this.f11923t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imggps", this.N);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imggps_GXI", this.f11924u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logolacomer", this.O);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logolacomer_GXI", this.f11925v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logofresko", this.P);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logofresko_GXI", this.f11926w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logocity", this.Q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logocity_GXI", this.f11927x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logosumesa", this.R);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logosumesa_GXI", this.f11928y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursaldesc", this.f11929z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursaldireccion", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursaltelefono", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalhorario", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.E);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre1", this.F);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Distancia1", this.G);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11908e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.H);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.I);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11910g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11911h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagenurl", this.J);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11912i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDPlantillaSucursales_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDPlantillaSucursales_Level_DetailSdt");
        this.S = null;
        this.T = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDPlantillaSucursales_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDPlantillaSucursales_Level_DetailSdt");
        this.S = null;
        this.T = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.S;
        if (pVar != null) {
            AddObjectProperty("Listasucursales", pVar, false, false);
        }
        h2.p pVar2 = this.T;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11907d), false, false);
        AddObjectProperty("Sucursalnombre", this.f11916m, false, false);
        AddObjectProperty("Flechaseleccion", this.K, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11917n, false, false);
        AddObjectProperty("Importetotal", this.f11909f, false, false);
        AddObjectProperty("Titulo", this.f11918o, false, false);
        AddObjectProperty("Sucursaldescripcion", this.f11919p, false, false);
        AddObjectProperty("Imgpin", this.L, false, false);
        AddObjectProperty("Imgpin_GXI", this.f11920q, false, false);
        AddObjectProperty("Distancia", this.f11921r, false, false);
        AddObjectProperty("Direccion", this.f11922s, false, false);
        AddObjectProperty("Imgdireccion", this.M, false, false);
        AddObjectProperty("Imgdireccion_GXI", this.f11923t, false, false);
        AddObjectProperty("Imggps", this.N, false, false);
        AddObjectProperty("Imggps_GXI", this.f11924u, false, false);
        AddObjectProperty("Logolacomer", this.O, false, false);
        AddObjectProperty("Logolacomer_GXI", this.f11925v, false, false);
        AddObjectProperty("Logofresko", this.P, false, false);
        AddObjectProperty("Logofresko_GXI", this.f11926w, false, false);
        AddObjectProperty("Logocity", this.Q, false, false);
        AddObjectProperty("Logocity_GXI", this.f11927x, false, false);
        AddObjectProperty("Logosumesa", this.R, false, false);
        AddObjectProperty("Logosumesa_GXI", this.f11928y, false, false);
        AddObjectProperty("Sucursaldesc", this.f11929z, false, false);
        AddObjectProperty("Sucursaldireccion", this.A, false, false);
        AddObjectProperty("Sucursaltelefono", this.B, false, false);
        AddObjectProperty("Sucursalhorario", this.C, false, false);
        AddObjectProperty("Campobusqueda", this.D, false, false);
        AddObjectProperty("Descripcionmensaje", this.E, false, false);
        AddObjectProperty("Sucursalnombre1", this.F, false, false);
        AddObjectProperty("Distancia1", this.G, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11908e), false, false);
        AddObjectProperty("Formatoseleccionado", this.H, false, false);
        AddObjectProperty("Menuseccion", this.I, false, false);
        AddObjectProperty("Pgmname", this.f11910g, false, false);
        AddObjectProperty("Time", this.f11911h, false, false);
        AddObjectProperty("Imagenurl", this.J, false, false);
        AddObjectProperty("Gxdynprop", this.f11912i, false, false);
    }
}
