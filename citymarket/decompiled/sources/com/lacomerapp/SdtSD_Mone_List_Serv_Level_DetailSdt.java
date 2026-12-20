package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_List_Serv_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f14911x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14912a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14913b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14914c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14915d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f14916e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14917f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14918g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14919h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14920i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14921j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f14922k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14923l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14924m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14925n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14926o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14927p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14928q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14929r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14930s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14931t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14932u;

    /* renamed from: v, reason: collision with root package name */
    protected h2.p f14933v;

    /* renamed from: w, reason: collision with root package name */
    protected h2.p f14934w;

    public SdtSD_Mone_List_Serv_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_List_Serv_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14911x.get(str);
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Campobusqueda() {
        return this.f14927p;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Cuentamonedero() {
        return this.f14930s;
    }

    @k0
    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Flechaseleccion() {
        return this.f14931t;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14924m;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Formatoseleccionado() {
        return this.f14929r;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Gxdynprop() {
        return this.f14919h;
    }

    @k0
    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Img_tarjetav() {
        return this.f14932u;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Img_tarjetav_gxi() {
        return this.f14926o;
    }

    public BigDecimal getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Importetotal() {
        return this.f14916e;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Menuseccion() {
        return this.f14928q;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Pgmname() {
        return this.f14918g;
    }

    public h2.p getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtbiller_cat() {
        if (this.f14933v == null) {
            this.f14933v = new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14912a = (byte) 0;
        return this.f14933v;
    }

    public boolean getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtbiller_cat_IsNull() {
        return this.f14933v == null;
    }

    public h2.p getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.f14934w == null) {
            this.f14934w = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14912a = (byte) 0;
        return this.f14934w;
    }

    public boolean getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.f14934w == null;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sucursalnombre() {
        return this.f14923l;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Time() {
        return this.f14917f;
    }

    public String getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Titulo() {
        return this.f14925n;
    }

    public int getgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Totalarticulos() {
        return this.f14915d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14922k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14912a = (byte) 1;
        this.f14923l = "";
        this.f14931t = "";
        this.f14924m = "";
        this.f14916e = h2.k.f28513a;
        this.f14925n = "";
        this.f14932u = "";
        this.f14926o = "";
        this.f14927p = "";
        this.f14928q = "";
        this.f14929r = "";
        this.f14917f = "";
        this.f14918g = "";
        this.f14930s = "";
        this.f14919h = "";
        this.f14920i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14922k = false;
        this.f14920i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14914c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14920i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14913b = (short) 0;
                this.f14921j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtbiller_cat")) {
                    if (this.f14933v == null) {
                        this.f14933v = new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f14933v.S(jVar, "Sdtbiller_cat");
                    }
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtbiller_cat")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.f14934w == null) {
                        this.f14934w = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f14934w.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14915d = (int) getnumericvalue(jVar.m0());
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14923l = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.f14931t = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14924m = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14916e = h2.k.f(jVar.m0());
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14925n = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_tarjetav")) {
                    this.f14932u = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_tarjetav_GXI")) {
                    this.f14926o = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14927p = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14928q = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14929r = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f14917f = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14918g = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.f14930s = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f14919h = jVar.m0();
                    this.f14921j = true;
                    if (t02 > 0) {
                        this.f14913b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14921j) {
                    this.f14913b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14914c = (short) (this.f14914c + 1);
                if (this.f14913b == 0 || this.f14922k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14920i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14914c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f14933v != null) {
            for (int i10 = 0; i10 < this.f14933v.size(); i10++) {
                SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem = (SdtSDTBiller_Cat_SDTBiller_CatItem) this.f14933v.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTBiller_Cat.SDTBiller_CatItem", dVar, f10);
                sdtSDTBiller_Cat_SDTBiller_CatItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtbiller_cat", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f14934w != null) {
            for (int i11 = 0; i11 < this.f14934w.size(); i11++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.f14934w.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f11);
                sdtSDTSugerenciaBusqueda.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f11);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14915d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14923l));
        String str = this.f14931t;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.f14931t) : h2.r.b(this.f14924m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14916e, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14925n));
        String str2 = this.f14932u;
        dVar.b("Img_tarjetav", (str2 == null || str2.length() != 0) ? d0.trim(this.f14932u) : h2.r.b(this.f14926o));
        dVar.b("Campobusqueda", d0.trim(this.f14927p));
        dVar.b("Menuseccion", d0.trim(this.f14928q));
        dVar.b("Formatoseleccionado", d0.trim(this.f14929r));
        dVar.b("Time", d0.trim(this.f14917f));
        dVar.b("Pgmname", d0.trim(this.f14918g));
        dVar.b("Cuentamonedero", d0.trim(this.f14930s));
        dVar.b("Gxdynprop", d0.trim(this.f14919h));
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Campobusqueda(String str) {
        this.f14912a = (byte) 0;
        this.f14927p = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Cuentamonedero(String str) {
        this.f14912a = (byte) 0;
        this.f14930s = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14912a = (byte) 0;
        this.f14931t = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14912a = (byte) 0;
        this.f14924m = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14912a = (byte) 0;
        this.f14929r = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Gxdynprop(String str) {
        this.f14912a = (byte) 0;
        this.f14919h = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Img_tarjetav(String str) {
        this.f14912a = (byte) 0;
        this.f14932u = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Img_tarjetav_gxi(String str) {
        this.f14912a = (byte) 0;
        this.f14926o = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14912a = (byte) 0;
        this.f14916e = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Menuseccion(String str) {
        this.f14912a = (byte) 0;
        this.f14928q = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Pgmname(String str) {
        this.f14912a = (byte) 0;
        this.f14918g = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtbiller_cat(h2.p pVar) {
        this.f14912a = (byte) 0;
        this.f14933v = pVar;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtbiller_cat_SetNull() {
        this.f14933v = null;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14912a = (byte) 0;
        this.f14934w = pVar;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.f14934w = null;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14912a = (byte) 0;
        this.f14923l = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Time(String str) {
        this.f14912a = (byte) 0;
        this.f14917f = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Titulo(String str) {
        this.f14912a = (byte) 0;
        this.f14925n = str;
    }

    public void setgxTv_SdtSD_Mone_List_Serv_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14912a = (byte) 0;
        this.f14915d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_List_Serv_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f14933v != null) {
            this.f14933v.e0(kVar, "Sdtbiller_cat", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f14934w != null) {
            this.f14934w.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14915d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14923l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.f14931t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14924m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14916e, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14925n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_tarjetav", this.f14932u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_tarjetav_GXI", this.f14926o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14927p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14928q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14929r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f14917f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14918g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.f14930s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f14919h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_List_Serv_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_List_Serv_Level_DetailSdt");
        this.f14933v = null;
        this.f14934w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_List_Serv_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_List_Serv_Level_DetailSdt");
        this.f14933v = null;
        this.f14934w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f14933v;
        if (pVar != null) {
            AddObjectProperty("Sdtbiller_cat", pVar, false, false);
        }
        h2.p pVar2 = this.f14934w;
        if (pVar2 != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar2, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14915d), false, false);
        AddObjectProperty("Sucursalnombre", this.f14923l, false, false);
        AddObjectProperty("Flechaseleccion", this.f14931t, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14924m, false, false);
        AddObjectProperty("Importetotal", this.f14916e, false, false);
        AddObjectProperty("Titulo", this.f14925n, false, false);
        AddObjectProperty("Img_tarjetav", this.f14932u, false, false);
        AddObjectProperty("Img_tarjetav_GXI", this.f14926o, false, false);
        AddObjectProperty("Campobusqueda", this.f14927p, false, false);
        AddObjectProperty("Menuseccion", this.f14928q, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14929r, false, false);
        AddObjectProperty("Time", this.f14917f, false, false);
        AddObjectProperty("Pgmname", this.f14918g, false, false);
        AddObjectProperty("Cuentamonedero", this.f14930s, false, false);
        AddObjectProperty("Gxdynprop", this.f14919h, false, false);
    }
}
