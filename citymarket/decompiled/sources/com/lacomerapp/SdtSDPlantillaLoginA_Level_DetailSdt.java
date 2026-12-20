package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDPlantillaLoginA_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap I = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected h2.p H;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11800a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11801b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11802c;

    /* renamed from: d, reason: collision with root package name */
    protected short f11803d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11804e;

    /* renamed from: f, reason: collision with root package name */
    protected int f11805f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f11806g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11807h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11808i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11809j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11810k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11811l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11812m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11813n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11814o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11815p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11816q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11817r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11818s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11819t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11820u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11821v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11822w;

    /* renamed from: x, reason: collision with root package name */
    protected String f11823x;

    /* renamed from: y, reason: collision with root package name */
    protected String f11824y;

    /* renamed from: z, reason: collision with root package name */
    protected String f11825z;

    public SdtSDPlantillaLoginA_Level_DetailSdt() {
        this(new u0(SdtSDPlantillaLoginA_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) I.get(str);
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Biodescription() {
        return this.f11823x;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Biotitle() {
        return this.f11822w;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Campobusqueda() {
        return this.f11817r;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Clave() {
        return this.f11816q;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Codigovermn() {
        return this.f11819t;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Descripcionmensaje() {
        return this.f11820u;
    }

    public short getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Dummy() {
        return this.f11801b;
    }

    @k0
    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Flechaseleccion() {
        return this.D;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11812m;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Formatoseleccionado() {
        return this.f11825z;
    }

    @k0
    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Icon_bio() {
        return this.G;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Icon_bio_gxi() {
        return this.f11821v;
    }

    public BigDecimal getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Importetotal() {
        return this.f11806g;
    }

    @k0
    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logo() {
        return this.F;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logo_gxi() {
        return this.f11818s;
    }

    @k0
    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logoimage() {
        return this.E;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logoimage_gxi() {
        return this.f11814o;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Menuseccion() {
        return this.f11824y;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Origen() {
        return this.C;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Origenotp() {
        return this.A;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Pgmname() {
        return this.f11807h;
    }

    public h2.p getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.H == null) {
            this.H = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11800a = (byte) 0;
        return this.H;
    }

    public boolean getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.H == null;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sucursalnombre() {
        return this.f11811l;
    }

    public int getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Timercarrito() {
        return this.f11805f;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Titulo() {
        return this.f11813n;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Tokenorigen() {
        return this.B;
    }

    public int getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Totalarticulos() {
        return this.f11804e;
    }

    public String getgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Usuario() {
        return this.f11815p;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11810k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11800a = (byte) 1;
        this.f11811l = "";
        this.D = "";
        this.f11812m = "";
        this.f11806g = h2.k.f28513a;
        this.f11813n = "";
        this.E = "";
        this.f11814o = "";
        this.f11815p = "";
        this.f11816q = "";
        this.f11817r = "";
        this.F = "";
        this.f11818s = "";
        this.f11819t = "";
        this.f11820u = "";
        this.G = "";
        this.f11821v = "";
        this.f11822w = "";
        this.f11823x = "";
        this.f11824y = "";
        this.f11825z = "";
        this.A = "";
        this.B = "";
        this.f11807h = "";
        this.C = "";
        this.f11808i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11810k = false;
        this.f11808i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11803d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11808i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11802c = (short) 0;
                this.f11809j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.H == null) {
                        this.H = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.H.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11804e = (int) getnumericvalue(jVar.m0());
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11811l = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.D = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11812m = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11806g = h2.k.f(jVar.m0());
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11813n = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logoimage")) {
                    this.E = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logoimage_GXI")) {
                    this.f11814o = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Usuario")) {
                    this.f11815p = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clave")) {
                    this.f11816q = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11817r = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.F = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f11818s = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Codigovermn")) {
                    this.f11819t = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f11820u = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icon_bio")) {
                    this.G = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icon_bio_GXI")) {
                    this.f11821v = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Biotitle")) {
                    this.f11822w = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Biodescription")) {
                    this.f11823x = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11805f = (int) getnumericvalue(jVar.m0());
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Dummy")) {
                    this.f11801b = (short) getnumericvalue(jVar.m0());
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f11824y = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11825z = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origenotp")) {
                    this.A = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tokenorigen")) {
                    this.B = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11807h = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Origen")) {
                    this.C = jVar.m0();
                    this.f11809j = true;
                    if (t02 > 0) {
                        this.f11802c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11809j) {
                    this.f11802c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11803d = (short) (this.f11803d + 1);
                if (this.f11802c == 0 || this.f11810k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11808i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11803d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.H != null) {
            for (int i10 = 0; i10 < this.H.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.H.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11804e, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11811l));
        String str = this.D;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.D) : h2.r.b(this.f11812m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11806g, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11813n));
        String str2 = this.E;
        dVar.b("Logoimage", (str2 == null || str2.length() != 0) ? d0.trim(this.E) : h2.r.b(this.f11814o));
        dVar.b("Usuario", d0.trim(this.f11815p));
        dVar.b("Clave", d0.trim(this.f11816q));
        dVar.b("Campobusqueda", d0.trim(this.f11817r));
        String str3 = this.F;
        dVar.b("Logo", (str3 == null || str3.length() != 0) ? d0.trim(this.F) : h2.r.b(this.f11818s));
        dVar.b("Codigovermn", d0.trim(this.f11819t));
        dVar.b("Descripcionmensaje", d0.trim(this.f11820u));
        String str4 = this.G;
        dVar.b("Icon_bio", (str4 == null || str4.length() != 0) ? d0.trim(this.G) : h2.r.b(this.f11821v));
        dVar.b("Biotitle", d0.trim(this.f11822w));
        dVar.b("Biodescription", d0.trim(this.f11823x));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11805f, 6, 0)));
        dVar.b("Dummy", d0.trim(d0.str(this.f11801b, 4, 0)));
        dVar.b("Menuseccion", d0.trim(this.f11824y));
        dVar.b("Formatoseleccionado", d0.trim(this.f11825z));
        dVar.b("Origenotp", d0.trim(this.A));
        dVar.b("Tokenorigen", d0.trim(this.B));
        dVar.b("Pgmname", d0.trim(this.f11807h));
        dVar.b("Origen", d0.trim(this.C));
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Biodescription(String str) {
        this.f11800a = (byte) 0;
        this.f11823x = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Biotitle(String str) {
        this.f11800a = (byte) 0;
        this.f11822w = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Campobusqueda(String str) {
        this.f11800a = (byte) 0;
        this.f11817r = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Clave(String str) {
        this.f11800a = (byte) 0;
        this.f11816q = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Codigovermn(String str) {
        this.f11800a = (byte) 0;
        this.f11819t = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11800a = (byte) 0;
        this.f11820u = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Dummy(short s10) {
        this.f11800a = (byte) 0;
        this.f11801b = s10;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11800a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11800a = (byte) 0;
        this.f11812m = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11800a = (byte) 0;
        this.f11825z = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Icon_bio(String str) {
        this.f11800a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Icon_bio_gxi(String str) {
        this.f11800a = (byte) 0;
        this.f11821v = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11800a = (byte) 0;
        this.f11806g = bigDecimal;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logo(String str) {
        this.f11800a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logo_gxi(String str) {
        this.f11800a = (byte) 0;
        this.f11818s = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logoimage(String str) {
        this.f11800a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Logoimage_gxi(String str) {
        this.f11800a = (byte) 0;
        this.f11814o = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Menuseccion(String str) {
        this.f11800a = (byte) 0;
        this.f11824y = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Origen(String str) {
        this.f11800a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Origenotp(String str) {
        this.f11800a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Pgmname(String str) {
        this.f11800a = (byte) 0;
        this.f11807h = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11800a = (byte) 0;
        this.H = pVar;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.H = null;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11800a = (byte) 0;
        this.f11811l = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Timercarrito(int i10) {
        this.f11800a = (byte) 0;
        this.f11805f = i10;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Titulo(String str) {
        this.f11800a = (byte) 0;
        this.f11813n = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Tokenorigen(String str) {
        this.f11800a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11800a = (byte) 0;
        this.f11804e = i10;
    }

    public void setgxTv_SdtSDPlantillaLoginA_Level_DetailSdt_Usuario(String str) {
        this.f11800a = (byte) 0;
        this.f11815p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDPlantillaLoginA_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.H != null) {
            this.H.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11804e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11811l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11812m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11806g, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11813n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logoimage", this.E);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logoimage_GXI", this.f11814o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Usuario", this.f11815p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clave", this.f11816q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11817r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo", this.F);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Logo_GXI", this.f11818s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Codigovermn", this.f11819t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f11820u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icon_bio", this.G);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icon_bio_GXI", this.f11821v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Biotitle", this.f11822w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Biodescription", this.f11823x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11805f, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Dummy", d0.trim(d0.str(this.f11801b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f11824y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11825z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origenotp", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tokenorigen", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11807h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Origen", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDPlantillaLoginA_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDPlantillaLoginA_Level_DetailSdt");
        this.H = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDPlantillaLoginA_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDPlantillaLoginA_Level_DetailSdt");
        this.H = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.H;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11804e), false, false);
        AddObjectProperty("Sucursalnombre", this.f11811l, false, false);
        AddObjectProperty("Flechaseleccion", this.D, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11812m, false, false);
        AddObjectProperty("Importetotal", this.f11806g, false, false);
        AddObjectProperty("Titulo", this.f11813n, false, false);
        AddObjectProperty("Logoimage", this.E, false, false);
        AddObjectProperty("Logoimage_GXI", this.f11814o, false, false);
        AddObjectProperty("Usuario", this.f11815p, false, false);
        AddObjectProperty("Clave", this.f11816q, false, false);
        AddObjectProperty("Campobusqueda", this.f11817r, false, false);
        AddObjectProperty("Logo", this.F, false, false);
        AddObjectProperty("Logo_GXI", this.f11818s, false, false);
        AddObjectProperty("Codigovermn", this.f11819t, false, false);
        AddObjectProperty("Descripcionmensaje", this.f11820u, false, false);
        AddObjectProperty("Icon_bio", this.G, false, false);
        AddObjectProperty("Icon_bio_GXI", this.f11821v, false, false);
        AddObjectProperty("Biotitle", this.f11822w, false, false);
        AddObjectProperty("Biodescription", this.f11823x, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11805f), false, false);
        AddObjectProperty("Dummy", Short.valueOf(this.f11801b), false, false);
        AddObjectProperty("Menuseccion", this.f11824y, false, false);
        AddObjectProperty("Formatoseleccionado", this.f11825z, false, false);
        AddObjectProperty("Origenotp", this.A, false, false);
        AddObjectProperty("Tokenorigen", this.B, false, false);
        AddObjectProperty("Pgmname", this.f11807h, false, false);
        AddObjectProperty("Origen", this.C, false, false);
    }
}
