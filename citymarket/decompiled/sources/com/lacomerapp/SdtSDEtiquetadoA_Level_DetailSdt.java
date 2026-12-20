package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDEtiquetadoA_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap B = new HashMap();
    protected h2.p A;

    /* renamed from: a, reason: collision with root package name */
    protected byte f11403a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11404b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11405c;

    /* renamed from: d, reason: collision with root package name */
    protected short f11406d;

    /* renamed from: e, reason: collision with root package name */
    protected long f11407e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11408f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11409g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11410h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11411i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11412j;

    /* renamed from: k, reason: collision with root package name */
    protected Date f11413k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f11414l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f11415m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11416n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11417o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11418p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11419q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11420r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11421s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11422t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11423u;

    /* renamed from: v, reason: collision with root package name */
    protected String f11424v;

    /* renamed from: w, reason: collision with root package name */
    protected String f11425w;

    /* renamed from: x, reason: collision with root package name */
    protected String f11426x;

    /* renamed from: y, reason: collision with root package name */
    protected String f11427y;

    /* renamed from: z, reason: collision with root package name */
    protected h2.p f11428z;

    public SdtSDEtiquetadoA_Level_DetailSdt() {
        this(new u0(SdtSDEtiquetadoA_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) B.get(str);
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Auxserviciojson() {
        return this.f11421s;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Comentario() {
        return this.f11416n;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Descripcion() {
        return this.f11424v;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Gxdynprop() {
        return this.f11409g;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Historialjson() {
        return this.f11419q;
    }

    @k0
    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradioseleccionado() {
        return this.f11427y;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradioseleccionado_gxi() {
        return this.f11418p;
    }

    @k0
    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradiovacio() {
        return this.f11426x;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradiovacio_gxi() {
        return this.f11417o;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Nivel() {
        return this.f11422t;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Nivelanterior() {
        return this.f11423u;
    }

    public long getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Pedidoid() {
        return this.f11407e;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Pgmname() {
        return this.f11408f;
    }

    public short getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Reqcoment() {
        return this.f11404b;
    }

    public h2.p getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtcobrados() {
        if (this.f11428z == null) {
            this.f11428z = new h2.p(SdtSDTArticulosCobrados_cobradosItem.class, "SDTArticulosCobrados.cobradosItem", "http://tempuri.org/", this.remoteHandle);
        }
        this.f11403a = (byte) 0;
        return this.f11428z;
    }

    public boolean getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtcobrados_IsNull() {
        return this.f11428z == null;
    }

    public h2.p getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtnocobrados() {
        if (this.A == null) {
            this.A = new h2.p(SdtSDTArticulosCobrados_noCobradosItem.class, "SDTArticulosCobrados.noCobradosItem", "http://tempuri.org/", this.remoteHandle);
        }
        this.f11403a = (byte) 0;
        return this.A;
    }

    public boolean getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtnocobrados_IsNull() {
        return this.A == null;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Seguridadjson() {
        return this.f11420r;
    }

    public String getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Tipoanterior() {
        return this.f11425w;
    }

    public Date getgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Today() {
        return this.f11413k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11415m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11403a = (byte) 1;
        this.f11416n = "";
        this.f11426x = "";
        this.f11417o = "";
        this.f11427y = "";
        this.f11418p = "";
        this.f11419q = "";
        this.f11413k = d0.nullDate();
        this.f11420r = "";
        this.f11421s = "";
        this.f11408f = "";
        this.f11422t = "";
        this.f11423u = "";
        this.f11424v = "";
        this.f11425w = "";
        this.f11409g = "";
        this.f11410h = "";
        this.f11411i = "";
        this.f11412j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11415m = false;
        this.f11410h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11406d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11410h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11405c = (short) 0;
                this.f11414l = false;
                if (d0.strcmp2(jVar.h0(), "Sdtcobrados")) {
                    if (this.f11428z == null) {
                        this.f11428z = new h2.p(SdtSDTArticulosCobrados_cobradosItem.class, "SDTArticulosCobrados.cobradosItem", "http://tempuri.org/", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11428z.S(jVar, "Sdtcobrados");
                    }
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtcobrados")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtnocobrados")) {
                    if (this.A == null) {
                        this.A = new h2.p(SdtSDTArticulosCobrados_noCobradosItem.class, "SDTArticulosCobrados.noCobradosItem", "http://tempuri.org/", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.A.S(jVar, "Sdtnocobrados");
                    }
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtnocobrados")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Comentario")) {
                    this.f11416n = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icoradiovacio")) {
                    this.f11426x = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icoradiovacio_GXI")) {
                    this.f11417o = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icoradioseleccionado")) {
                    this.f11427y = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icoradioseleccionado_GXI")) {
                    this.f11418p = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Reqcoment")) {
                    this.f11404b = (short) getnumericvalue(jVar.m0());
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Historialjson")) {
                    this.f11419q = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f11407e = getnumericvalue(jVar.m0());
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Today")) {
                    this.f11413k = (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) ? d0.nullDate() : com.genexus.xml.c.localUtil.ymdtod((int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")));
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Seguridadjson")) {
                    this.f11420r = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Auxserviciojson")) {
                    this.f11421s = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11408f = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nivel")) {
                    this.f11422t = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nivelanterior")) {
                    this.f11423u = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcion")) {
                    this.f11424v = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipoanterior")) {
                    this.f11425w = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11409g = jVar.m0();
                    this.f11414l = true;
                    if (t02 > 0) {
                        this.f11405c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11414l) {
                    this.f11405c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11406d = (short) (this.f11406d + 1);
                if (this.f11405c == 0 || this.f11415m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11410h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11406d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11428z != null) {
            for (int i10 = 0; i10 < this.f11428z.size(); i10++) {
                SdtSDTArticulosCobrados_cobradosItem sdtSDTArticulosCobrados_cobradosItem = (SdtSDTArticulosCobrados_cobradosItem) this.f11428z.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTArticulosCobrados.cobradosItem", dVar, f10);
                sdtSDTArticulosCobrados_cobradosItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtcobrados", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.A != null) {
            for (int i11 = 0; i11 < this.A.size(); i11++) {
                SdtSDTArticulosCobrados_noCobradosItem sdtSDTArticulosCobrados_noCobradosItem = (SdtSDTArticulosCobrados_noCobradosItem) this.A.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTArticulosCobrados.noCobradosItem", dVar, f11);
                sdtSDTArticulosCobrados_noCobradosItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtnocobrados", f11);
        dVar.b("Comentario", d0.trim(this.f11416n));
        String str = this.f11426x;
        dVar.b("Icoradiovacio", (str == null || str.length() != 0) ? d0.trim(this.f11426x) : h2.r.b(this.f11417o));
        String str2 = this.f11427y;
        dVar.b("Icoradioseleccionado", (str2 == null || str2.length() != 0) ? d0.trim(this.f11427y) : h2.r.b(this.f11418p));
        dVar.b("Reqcoment", d0.trim(d0.str(this.f11404b, 4, 0)));
        dVar.b("Historialjson", d0.trim(this.f11419q));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f11407e, 10, 0)));
        dVar.b("Today", d0.dateToCharREST(this.f11413k));
        dVar.b("Seguridadjson", d0.trim(this.f11420r));
        dVar.b("Auxserviciojson", d0.trim(this.f11421s));
        dVar.b("Pgmname", d0.trim(this.f11408f));
        dVar.b("Nivel", d0.trim(this.f11422t));
        dVar.b("Nivelanterior", d0.trim(this.f11423u));
        dVar.b("Descripcion", d0.trim(this.f11424v));
        dVar.b("Tipoanterior", d0.trim(this.f11425w));
        dVar.b("Gxdynprop", d0.trim(this.f11409g));
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Auxserviciojson(String str) {
        this.f11403a = (byte) 0;
        this.f11421s = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Comentario(String str) {
        this.f11403a = (byte) 0;
        this.f11416n = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Descripcion(String str) {
        this.f11403a = (byte) 0;
        this.f11424v = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Gxdynprop(String str) {
        this.f11403a = (byte) 0;
        this.f11409g = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Historialjson(String str) {
        this.f11403a = (byte) 0;
        this.f11419q = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradioseleccionado(String str) {
        this.f11403a = (byte) 0;
        this.f11427y = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradioseleccionado_gxi(String str) {
        this.f11403a = (byte) 0;
        this.f11418p = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradiovacio(String str) {
        this.f11403a = (byte) 0;
        this.f11426x = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Icoradiovacio_gxi(String str) {
        this.f11403a = (byte) 0;
        this.f11417o = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Nivel(String str) {
        this.f11403a = (byte) 0;
        this.f11422t = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Nivelanterior(String str) {
        this.f11403a = (byte) 0;
        this.f11423u = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Pedidoid(long j10) {
        this.f11403a = (byte) 0;
        this.f11407e = j10;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Pgmname(String str) {
        this.f11403a = (byte) 0;
        this.f11408f = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Reqcoment(short s10) {
        this.f11403a = (byte) 0;
        this.f11404b = s10;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtcobrados(h2.p pVar) {
        this.f11403a = (byte) 0;
        this.f11428z = pVar;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtcobrados_SetNull() {
        this.f11428z = null;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtnocobrados(h2.p pVar) {
        this.f11403a = (byte) 0;
        this.A = pVar;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Sdtnocobrados_SetNull() {
        this.A = null;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Seguridadjson(String str) {
        this.f11403a = (byte) 0;
        this.f11420r = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Tipoanterior(String str) {
        this.f11403a = (byte) 0;
        this.f11425w = str;
    }

    public void setgxTv_SdtSDEtiquetadoA_Level_DetailSdt_Today(Date date) {
        this.f11403a = (byte) 0;
        this.f11413k = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDEtiquetadoA_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11428z != null) {
            this.f11428z.e0(kVar, "Sdtcobrados", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.A != null) {
            this.A.e0(kVar, "Sdtnocobrados", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Comentario", this.f11416n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icoradiovacio", this.f11426x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icoradiovacio_GXI", this.f11417o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icoradioseleccionado", this.f11427y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icoradioseleccionado_GXI", this.f11418p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Reqcoment", d0.trim(d0.str(this.f11404b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Historialjson", this.f11419q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f11407e, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        this.f11411i = "";
        this.f11412j = d0.trim(d0.str(d0.year(this.f11413k), 10, 0));
        this.f11411i += d0.substring("0000", 1, 4 - d0.len(this.f11412j)) + this.f11412j;
        this.f11411i += "-";
        this.f11412j = d0.trim(d0.str(d0.month(this.f11413k), 10, 0));
        this.f11411i += d0.substring("00", 1, 2 - d0.len(this.f11412j)) + this.f11412j;
        this.f11411i += "-";
        this.f11412j = d0.trim(d0.str(d0.day(this.f11413k), 10, 0));
        String str3 = this.f11411i + d0.substring("00", 1, 2 - d0.len(this.f11412j)) + this.f11412j;
        this.f11411i = str3;
        kVar.s("Today", str3);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Seguridadjson", this.f11420r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Auxserviciojson", this.f11421s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11408f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nivel", this.f11422t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nivelanterior", this.f11423u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcion", this.f11424v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipoanterior", this.f11425w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11409g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDEtiquetadoA_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDEtiquetadoA_Level_DetailSdt");
        this.f11428z = null;
        this.A = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDEtiquetadoA_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDEtiquetadoA_Level_DetailSdt");
        this.f11428z = null;
        this.A = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Object obj = this.f11428z;
        if (obj != null) {
            AddObjectProperty("Sdtcobrados", obj, false, false);
        }
        Object obj2 = this.A;
        if (obj2 != null) {
            AddObjectProperty("Sdtnocobrados", obj2, false, false);
        }
        AddObjectProperty("Comentario", this.f11416n, false, false);
        AddObjectProperty("Icoradiovacio", this.f11426x, false, false);
        AddObjectProperty("Icoradiovacio_GXI", this.f11417o, false, false);
        AddObjectProperty("Icoradioseleccionado", this.f11427y, false, false);
        AddObjectProperty("Icoradioseleccionado_GXI", this.f11418p, false, false);
        AddObjectProperty("Reqcoment", Short.valueOf(this.f11404b), false, false);
        AddObjectProperty("Historialjson", this.f11419q, false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f11407e), false, false);
        this.f11411i = "";
        this.f11412j = d0.trim(d0.str(d0.year(this.f11413k), 10, 0));
        this.f11411i += d0.substring("0000", 1, 4 - d0.len(this.f11412j)) + this.f11412j;
        this.f11411i += "-";
        this.f11412j = d0.trim(d0.str(d0.month(this.f11413k), 10, 0));
        this.f11411i += d0.substring("00", 1, 2 - d0.len(this.f11412j)) + this.f11412j;
        this.f11411i += "-";
        this.f11412j = d0.trim(d0.str(d0.day(this.f11413k), 10, 0));
        String str = this.f11411i + d0.substring("00", 1, 2 - d0.len(this.f11412j)) + this.f11412j;
        this.f11411i = str;
        AddObjectProperty("Today", str, false, false);
        AddObjectProperty("Seguridadjson", this.f11420r, false, false);
        AddObjectProperty("Auxserviciojson", this.f11421s, false, false);
        AddObjectProperty("Pgmname", this.f11408f, false, false);
        AddObjectProperty("Nivel", this.f11422t, false, false);
        AddObjectProperty("Nivelanterior", this.f11423u, false, false);
        AddObjectProperty("Descripcion", this.f11424v, false, false);
        AddObjectProperty("Tipoanterior", this.f11425w, false, false);
        AddObjectProperty("Gxdynprop", this.f11409g, false, false);
    }
}
