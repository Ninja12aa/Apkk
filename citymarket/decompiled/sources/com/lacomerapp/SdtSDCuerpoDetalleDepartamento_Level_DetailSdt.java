package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDCuerpoDetalleDepartamento_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f11093x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11094a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11095b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11096c;

    /* renamed from: d, reason: collision with root package name */
    protected long f11097d;

    /* renamed from: e, reason: collision with root package name */
    protected long f11098e;

    /* renamed from: f, reason: collision with root package name */
    protected long f11099f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11100g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11101h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11102i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11103j;

    /* renamed from: k, reason: collision with root package name */
    protected String f11104k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11105l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11106m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f11107n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f11108o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11109p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11110q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11111r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11112s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11113t;

    /* renamed from: u, reason: collision with root package name */
    protected String f11114u;

    /* renamed from: v, reason: collision with root package name */
    protected h2.p f11115v;

    /* renamed from: w, reason: collision with root package name */
    protected h2.p f11116w;

    public SdtSDCuerpoDetalleDepartamento_Level_DetailSdt() {
        this(new u0(SdtSDCuerpoDetalleDepartamento_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11093x.get(str);
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Autbinw() {
        return this.f11114u;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Cadenafiltroatributo() {
        return this.f11111r;
    }

    public long getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Carritoid() {
        return this.f11098e;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Formatoseleccionado() {
        return this.f11112s;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxdyncall() {
        return this.f11105l;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxdynprop() {
        return this.f11104k;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxprops_sdtpaginado() {
        return this.f11101h;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxprops_sdtproductos() {
        return this.f11100g;
    }

    public long getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Idsucursal() {
        return this.f11099f;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Msgv() {
        return this.f11113t;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Oprecio() {
        return this.f11110q;
    }

    public long getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Pasilloseleccionadoid() {
        return this.f11097d;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Pgmname() {
        return this.f11102i;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Rprecio() {
        return this.f11109p;
    }

    public h2.p getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtpaginado() {
        if (this.f11116w == null) {
            this.f11116w = new h2.p(SdtsdtPaginado.class, "sdtPaginado", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11094a = (byte) 0;
        return this.f11116w;
    }

    public boolean getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtpaginado_IsNull() {
        return this.f11116w == null;
    }

    public h2.p getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtproductos() {
        if (this.f11115v == null) {
            this.f11115v = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11094a = (byte) 0;
        return this.f11115v;
    }

    public boolean getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtproductos_IsNull() {
        return this.f11115v == null;
    }

    public String getgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Time() {
        return this.f11103j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11108o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11100g = "";
        this.f11094a = (byte) 1;
        this.f11101h = "";
        this.f11109p = "";
        this.f11110q = "";
        this.f11111r = "";
        this.f11102i = "";
        this.f11103j = "";
        this.f11112s = "";
        this.f11113t = "";
        this.f11114u = "";
        this.f11104k = "";
        this.f11105l = "";
        this.f11106m = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11108o = false;
        this.f11106m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11096c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11106m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11095b = (short) 0;
                this.f11107n = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtproductos")) {
                    this.f11100g = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtpaginado")) {
                    this.f11101h = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtproductos")) {
                    if (this.f11115v == null) {
                        this.f11115v = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11115v.S(jVar, "Sdtproductos");
                    }
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtproductos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtpaginado")) {
                    if (this.f11116w == null) {
                        this.f11116w = new h2.p(SdtsdtPaginado.class, "sdtPaginado", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11116w.S(jVar, "Sdtpaginado");
                    }
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtpaginado")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Rprecio")) {
                    this.f11109p = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Oprecio")) {
                    this.f11110q = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cadenafiltroatributo")) {
                    this.f11111r = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11102i = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pasilloseleccionadoid")) {
                    this.f11097d = getnumericvalue(jVar.m0());
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11103j = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f11098e = getnumericvalue(jVar.m0());
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11112s = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Msgv")) {
                    this.f11113t = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f11114u = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Idsucursal")) {
                    this.f11099f = getnumericvalue(jVar.m0());
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11104k = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdyncall")) {
                    this.f11105l = jVar.m0();
                    this.f11107n = true;
                    if (t02 > 0) {
                        this.f11095b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11107n) {
                    this.f11095b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11096c = (short) (this.f11096c + 1);
                if (this.f11095b == 0 || this.f11108o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11106m);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11096c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtproductos", d0.trim(this.f11100g));
        dVar.b("Gxprops_sdtpaginado", d0.trim(this.f11101h));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11115v != null) {
            for (int i10 = 0; i10 < this.f11115v.size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f11115v.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", dVar, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtproductos", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f11116w != null) {
            for (int i11 = 0; i11 < this.f11116w.size(); i11++) {
                SdtsdtPaginado sdtsdtPaginado = (SdtsdtPaginado) this.f11116w.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "sdtPaginado", dVar, f11);
                sdtsdtPaginado.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtpaginado", f11);
        dVar.b("Rprecio", d0.trim(this.f11109p));
        dVar.b("Oprecio", d0.trim(this.f11110q));
        dVar.b("Cadenafiltroatributo", d0.trim(this.f11111r));
        dVar.b("Pgmname", d0.trim(this.f11102i));
        dVar.b("Pasilloseleccionadoid", d0.trim(d0.str(this.f11097d, 10, 0)));
        dVar.b("Time", d0.trim(this.f11103j));
        dVar.b("Carritoid", d0.trim(d0.str(this.f11098e, 14, 0)));
        dVar.b("Formatoseleccionado", d0.trim(this.f11112s));
        dVar.b("Msgv", d0.trim(this.f11113t));
        dVar.b("Autbinw", d0.trim(this.f11114u));
        dVar.b("Idsucursal", d0.trim(d0.str(this.f11099f, 10, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f11104k));
        dVar.b("Gxdyncall", d0.trim(this.f11105l));
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Autbinw(String str) {
        this.f11094a = (byte) 0;
        this.f11114u = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Cadenafiltroatributo(String str) {
        this.f11094a = (byte) 0;
        this.f11111r = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Carritoid(long j10) {
        this.f11094a = (byte) 0;
        this.f11098e = j10;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11094a = (byte) 0;
        this.f11112s = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxdyncall(String str) {
        this.f11094a = (byte) 0;
        this.f11105l = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxdynprop(String str) {
        this.f11094a = (byte) 0;
        this.f11104k = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxprops_sdtpaginado(String str) {
        this.f11094a = (byte) 0;
        this.f11101h = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Gxprops_sdtproductos(String str) {
        this.f11094a = (byte) 0;
        this.f11100g = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Idsucursal(long j10) {
        this.f11094a = (byte) 0;
        this.f11099f = j10;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Msgv(String str) {
        this.f11094a = (byte) 0;
        this.f11113t = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Oprecio(String str) {
        this.f11094a = (byte) 0;
        this.f11110q = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Pasilloseleccionadoid(long j10) {
        this.f11094a = (byte) 0;
        this.f11097d = j10;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Pgmname(String str) {
        this.f11094a = (byte) 0;
        this.f11102i = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Rprecio(String str) {
        this.f11094a = (byte) 0;
        this.f11109p = str;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtpaginado(h2.p pVar) {
        this.f11094a = (byte) 0;
        this.f11116w = pVar;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtpaginado_SetNull() {
        this.f11116w = null;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtproductos(h2.p pVar) {
        this.f11094a = (byte) 0;
        this.f11115v = pVar;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Sdtproductos_SetNull() {
        this.f11115v = null;
    }

    public void setgxTv_SdtSDCuerpoDetalleDepartamento_Level_DetailSdt_Time(String str) {
        this.f11094a = (byte) 0;
        this.f11103j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDCuerpoDetalleDepartamento_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtproductos", this.f11100g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxprops_sdtpaginado", this.f11101h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11115v != null) {
            this.f11115v.e0(kVar, "Sdtproductos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11116w != null) {
            this.f11116w.e0(kVar, "Sdtpaginado", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Rprecio", this.f11109p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Oprecio", this.f11110q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cadenafiltroatributo", this.f11111r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11102i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pasilloseleccionadoid", d0.trim(d0.str(this.f11097d, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11103j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f11098e, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11112s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Msgv", this.f11113t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f11114u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Idsucursal", d0.trim(d0.str(this.f11099f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11104k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdyncall", this.f11105l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDCuerpoDetalleDepartamento_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDCuerpoDetalleDepartamento_Level_DetailSdt");
        this.f11115v = null;
        this.f11116w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDCuerpoDetalleDepartamento_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDCuerpoDetalleDepartamento_Level_DetailSdt");
        this.f11115v = null;
        this.f11116w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtproductos", this.f11100g, false, false);
        AddObjectProperty("Gxprops_sdtpaginado", this.f11101h, false, false);
        h2.p pVar = this.f11115v;
        if (pVar != null) {
            AddObjectProperty("Sdtproductos", pVar, false, false);
        }
        h2.p pVar2 = this.f11116w;
        if (pVar2 != null) {
            AddObjectProperty("Sdtpaginado", pVar2, false, false);
        }
        AddObjectProperty("Rprecio", this.f11109p, false, false);
        AddObjectProperty("Oprecio", this.f11110q, false, false);
        AddObjectProperty("Cadenafiltroatributo", this.f11111r, false, false);
        AddObjectProperty("Pgmname", this.f11102i, false, false);
        AddObjectProperty("Pasilloseleccionadoid", Long.valueOf(this.f11097d), false, false);
        AddObjectProperty("Time", this.f11103j, false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f11098e), false, false);
        AddObjectProperty("Formatoseleccionado", this.f11112s, false, false);
        AddObjectProperty("Msgv", this.f11113t, false, false);
        AddObjectProperty("Autbinw", this.f11114u, false, false);
        AddObjectProperty("Idsucursal", Long.valueOf(this.f11099f), false, false);
        AddObjectProperty("Gxdynprop", this.f11104k, false, false);
        AddObjectProperty("Gxdyncall", this.f11105l, false, false);
    }
}
