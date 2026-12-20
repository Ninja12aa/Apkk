package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDListas_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap J = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected h2.p H;
    protected h2.p I;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11515a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11516b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11517c;

    /* renamed from: d, reason: collision with root package name */
    protected short f11518d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11519e;

    /* renamed from: f, reason: collision with root package name */
    protected int f11520f;

    /* renamed from: g, reason: collision with root package name */
    protected int f11521g;

    /* renamed from: h, reason: collision with root package name */
    protected int f11522h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f11523i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11524j;

    /* renamed from: k, reason: collision with root package name */
    protected String f11525k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11526l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11527m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f11528n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f11529o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11530p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11531q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11532r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11533s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11534t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11535u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11536v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11537w;

    /* renamed from: x, reason: collision with root package name */
    protected String f11538x;

    /* renamed from: y, reason: collision with root package name */
    protected String f11539y;

    /* renamed from: z, reason: collision with root package name */
    protected String f11540z;

    public SdtSDListas_Level_DetailSdt() {
        this(new u0(SdtSDListas_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) J.get(str);
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Campobusqueda() {
        return this.f11538x;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Descripcionmensaje() {
        return this.f11539y;
    }

    @k0
    public String getgxTv_SdtSDListas_Level_DetailSdt_Flechaseleccion() {
        return this.C;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f11531q;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Formatoseleccionado() {
        return this.f11540z;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Gxdynprop() {
        return this.f11526l;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Gxprops_sdtlistas() {
        return this.f11524j;
    }

    public short getgxTv_SdtSDListas_Level_DetailSdt_Icono() {
        return this.f11516b;
    }

    @k0
    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen1() {
        return this.D;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen1_gxi() {
        return this.f11534t;
    }

    @k0
    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen2() {
        return this.E;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen2_gxi() {
        return this.f11535u;
    }

    @k0
    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen3() {
        return this.F;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen3_gxi() {
        return this.f11536v;
    }

    @k0
    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen4() {
        return this.G;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Imagen4_gxi() {
        return this.f11537w;
    }

    public BigDecimal getgxTv_SdtSDListas_Level_DetailSdt_Importetotal() {
        return this.f11523i;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Menuseccion() {
        return this.A;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Nombrelista() {
        return this.f11533s;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Pgmname() {
        return this.f11525k;
    }

    public h2.p getgxTv_SdtSDListas_Level_DetailSdt_Sdtlistas() {
        if (this.H == null) {
            this.H = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11515a = (byte) 0;
        return this.H;
    }

    public boolean getgxTv_SdtSDListas_Level_DetailSdt_Sdtlistas_IsNull() {
        return this.H == null;
    }

    public h2.p getgxTv_SdtSDListas_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.I == null) {
            this.I = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11515a = (byte) 0;
        return this.I;
    }

    public boolean getgxTv_SdtSDListas_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.I == null;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Stringclieid() {
        return this.B;
    }

    public int getgxTv_SdtSDListas_Level_DetailSdt_Sucursalid() {
        return this.f11522h;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Sucursalnombre() {
        return this.f11530p;
    }

    public int getgxTv_SdtSDListas_Level_DetailSdt_Timer() {
        return this.f11520f;
    }

    public int getgxTv_SdtSDListas_Level_DetailSdt_Timercarrito() {
        return this.f11521g;
    }

    public String getgxTv_SdtSDListas_Level_DetailSdt_Titulo() {
        return this.f11532r;
    }

    public int getgxTv_SdtSDListas_Level_DetailSdt_Totalarticulos() {
        return this.f11519e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11529o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11524j = "";
        this.f11515a = (byte) 1;
        this.f11530p = "";
        this.C = "";
        this.f11531q = "";
        this.f11523i = h2.k.f28513a;
        this.f11532r = "";
        this.f11533s = "";
        this.D = "";
        this.f11534t = "";
        this.E = "";
        this.f11535u = "";
        this.F = "";
        this.f11536v = "";
        this.G = "";
        this.f11537w = "";
        this.f11538x = "";
        this.f11539y = "";
        this.f11540z = "";
        this.A = "";
        this.B = "";
        this.f11525k = "";
        this.f11526l = "";
        this.f11527m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11529o = false;
        this.f11527m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11518d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11527m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11517c = (short) 0;
                this.f11528n = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtlistas")) {
                    this.f11524j = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                    if (this.H == null) {
                        this.H = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.H.S(jVar, "Sdtlistas");
                    }
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistas")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.I == null) {
                        this.I = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.I.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f11519e = (int) getnumericvalue(jVar.m0());
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f11530p = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.C = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f11531q = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f11523i = h2.k.f(jVar.m0());
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f11532r = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombrelista")) {
                    this.f11533s = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1")) {
                    this.D = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen1_GXI")) {
                    this.f11534t = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2")) {
                    this.E = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen2_GXI")) {
                    this.f11535u = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3")) {
                    this.F = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen3_GXI")) {
                    this.f11536v = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4")) {
                    this.G = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen4_GXI")) {
                    this.f11537w = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.f11516b = (short) getnumericvalue(jVar.m0());
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer")) {
                    this.f11520f = (int) getnumericvalue(jVar.m0());
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f11538x = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f11539y = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f11521g = (int) getnumericvalue(jVar.m0());
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11540z = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.A = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Stringclieid")) {
                    this.B = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11525k = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f11522h = (int) getnumericvalue(jVar.m0());
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11526l = jVar.m0();
                    this.f11528n = true;
                    if (t02 > 0) {
                        this.f11517c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11528n) {
                    this.f11517c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11518d = (short) (this.f11518d + 1);
                if (this.f11517c == 0 || this.f11529o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11527m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11518d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtlistas", d0.trim(this.f11524j));
        b2.e f10 = b2.a.f5233a.f();
        if (this.H != null) {
            for (int i10 = 0; i10 < this.H.size(); i10++) {
                SdtSDTLista sdtSDTLista = (SdtSDTLista) this.H.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTLista", dVar, f10);
                sdtSDTLista.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtlistas", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.I != null) {
            for (int i11 = 0; i11 < this.I.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.I.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f11519e, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f11530p));
        String str = this.C;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.C) : h2.r.b(this.f11531q));
        dVar.b("Importetotal", d0.trim(d0.str(this.f11523i, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f11532r));
        dVar.b("Nombrelista", d0.trim(this.f11533s));
        String str2 = this.D;
        dVar.b("Imagen1", (str2 == null || str2.length() != 0) ? d0.trim(this.D) : h2.r.b(this.f11534t));
        String str3 = this.E;
        dVar.b("Imagen2", (str3 == null || str3.length() != 0) ? d0.trim(this.E) : h2.r.b(this.f11535u));
        String str4 = this.F;
        dVar.b("Imagen3", (str4 == null || str4.length() != 0) ? d0.trim(this.F) : h2.r.b(this.f11536v));
        String str5 = this.G;
        dVar.b("Imagen4", (str5 == null || str5.length() != 0) ? d0.trim(this.G) : h2.r.b(this.f11537w));
        dVar.b("Icono", d0.trim(d0.str(this.f11516b, 4, 0)));
        dVar.b("Timer", d0.trim(d0.str(this.f11520f, 6, 0)));
        dVar.b("Campobusqueda", d0.trim(this.f11538x));
        dVar.b("Descripcionmensaje", d0.trim(this.f11539y));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f11521g, 6, 0)));
        dVar.b("Formatoseleccionado", d0.trim(this.f11540z));
        dVar.b("Menuseccion", d0.trim(this.A));
        dVar.b("Stringclieid", d0.trim(this.B));
        dVar.b("Pgmname", d0.trim(this.f11525k));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f11522h, 8, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f11526l));
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Campobusqueda(String str) {
        this.f11515a = (byte) 0;
        this.f11538x = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f11515a = (byte) 0;
        this.f11539y = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Flechaseleccion(String str) {
        this.f11515a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f11515a = (byte) 0;
        this.f11531q = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11515a = (byte) 0;
        this.f11540z = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Gxdynprop(String str) {
        this.f11515a = (byte) 0;
        this.f11526l = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Gxprops_sdtlistas(String str) {
        this.f11515a = (byte) 0;
        this.f11524j = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Icono(short s10) {
        this.f11515a = (byte) 0;
        this.f11516b = s10;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen1(String str) {
        this.f11515a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen1_gxi(String str) {
        this.f11515a = (byte) 0;
        this.f11534t = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen2(String str) {
        this.f11515a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen2_gxi(String str) {
        this.f11515a = (byte) 0;
        this.f11535u = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen3(String str) {
        this.f11515a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen3_gxi(String str) {
        this.f11515a = (byte) 0;
        this.f11536v = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen4(String str) {
        this.f11515a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Imagen4_gxi(String str) {
        this.f11515a = (byte) 0;
        this.f11537w = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f11515a = (byte) 0;
        this.f11523i = bigDecimal;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Menuseccion(String str) {
        this.f11515a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Nombrelista(String str) {
        this.f11515a = (byte) 0;
        this.f11533s = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Pgmname(String str) {
        this.f11515a = (byte) 0;
        this.f11525k = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Sdtlistas(h2.p pVar) {
        this.f11515a = (byte) 0;
        this.H = pVar;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Sdtlistas_SetNull() {
        this.H = null;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f11515a = (byte) 0;
        this.I = pVar;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.I = null;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Stringclieid(String str) {
        this.f11515a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Sucursalid(int i10) {
        this.f11515a = (byte) 0;
        this.f11522h = i10;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Sucursalnombre(String str) {
        this.f11515a = (byte) 0;
        this.f11530p = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Timer(int i10) {
        this.f11515a = (byte) 0;
        this.f11520f = i10;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Timercarrito(int i10) {
        this.f11515a = (byte) 0;
        this.f11521g = i10;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Titulo(String str) {
        this.f11515a = (byte) 0;
        this.f11532r = str;
    }

    public void setgxTv_SdtSDListas_Level_DetailSdt_Totalarticulos(int i10) {
        this.f11515a = (byte) 0;
        this.f11519e = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDListas_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtlistas", this.f11524j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.H != null) {
            this.H.e0(kVar, "Sdtlistas", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.I != null) {
            this.I.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f11519e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f11530p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f11531q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f11523i, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f11532r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nombrelista", this.f11533s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen1_GXI", this.f11534t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2", this.E);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen2_GXI", this.f11535u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3", this.F);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen3_GXI", this.f11536v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4", this.G);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagen4_GXI", this.f11537w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icono", d0.trim(d0.str(this.f11516b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer", d0.trim(d0.str(this.f11520f, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f11538x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f11539y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f11521g, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11540z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Stringclieid", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11525k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f11522h, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11526l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDListas_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDListas_Level_DetailSdt");
        this.H = null;
        this.I = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDListas_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDListas_Level_DetailSdt");
        this.H = null;
        this.I = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtlistas", this.f11524j, false, false);
        h2.p pVar = this.H;
        if (pVar != null) {
            AddObjectProperty("Sdtlistas", pVar, false, false);
        }
        h2.p pVar2 = this.I;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f11519e), false, false);
        AddObjectProperty("Sucursalnombre", this.f11530p, false, false);
        AddObjectProperty("Flechaseleccion", this.C, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f11531q, false, false);
        AddObjectProperty("Importetotal", this.f11523i, false, false);
        AddObjectProperty("Titulo", this.f11532r, false, false);
        AddObjectProperty("Nombrelista", this.f11533s, false, false);
        AddObjectProperty("Imagen1", this.D, false, false);
        AddObjectProperty("Imagen1_GXI", this.f11534t, false, false);
        AddObjectProperty("Imagen2", this.E, false, false);
        AddObjectProperty("Imagen2_GXI", this.f11535u, false, false);
        AddObjectProperty("Imagen3", this.F, false, false);
        AddObjectProperty("Imagen3_GXI", this.f11536v, false, false);
        AddObjectProperty("Imagen4", this.G, false, false);
        AddObjectProperty("Imagen4_GXI", this.f11537w, false, false);
        AddObjectProperty("Icono", Short.valueOf(this.f11516b), false, false);
        AddObjectProperty("Timer", Integer.valueOf(this.f11520f), false, false);
        AddObjectProperty("Campobusqueda", this.f11538x, false, false);
        AddObjectProperty("Descripcionmensaje", this.f11539y, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f11521g), false, false);
        AddObjectProperty("Formatoseleccionado", this.f11540z, false, false);
        AddObjectProperty("Menuseccion", this.A, false, false);
        AddObjectProperty("Stringclieid", this.B, false, false);
        AddObjectProperty("Pgmname", this.f11525k, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f11522h), false, false);
        AddObjectProperty("Gxdynprop", this.f11526l, false, false);
    }
}
