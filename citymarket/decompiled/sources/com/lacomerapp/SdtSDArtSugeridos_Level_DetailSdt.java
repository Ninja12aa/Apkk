package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDArtSugeridos_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f10874q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10875a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10876b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10877c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10878d;

    /* renamed from: e, reason: collision with root package name */
    protected long f10879e;

    /* renamed from: f, reason: collision with root package name */
    protected long f10880f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10881g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10882h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f10883i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f10884j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10885k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10886l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10887m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10888n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10889o;

    /* renamed from: p, reason: collision with root package name */
    protected h2.p f10890p;

    public SdtSDArtSugeridos_Level_DetailSdt() {
        this(new u0(SdtSDArtSugeridos_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10874q.get(str);
    }

    public h2.p getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Articulos() {
        if (this.f10890p == null) {
            this.f10890p = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10875a = (byte) 0;
        return this.f10890p;
    }

    public boolean getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Articulos_IsNull() {
        return this.f10890p == null;
    }

    public long getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Carritoid() {
        return this.f10879e;
    }

    public long getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Clienteid() {
        return this.f10880f;
    }

    public String getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Formato() {
        return this.f10887m;
    }

    public String getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Gxprops_articulos() {
        return this.f10881g;
    }

    @k0
    public String getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Iconocerrar() {
        return this.f10888n;
    }

    public String getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Iconocerrar_gxi() {
        return this.f10885k;
    }

    public int getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Sucursalid() {
        return this.f10878d;
    }

    @k0
    public String getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Volvermostrar() {
        return this.f10889o;
    }

    public String getgxTv_SdtSDArtSugeridos_Level_DetailSdt_Volvermostrar_gxi() {
        return this.f10886l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10884j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10881g = "";
        this.f10875a = (byte) 1;
        this.f10888n = "";
        this.f10885k = "";
        this.f10889o = "";
        this.f10886l = "";
        this.f10887m = "";
        this.f10882h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10884j = false;
        this.f10882h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10877c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10882h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10876b = (short) 0;
                this.f10883i = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_articulos")) {
                    this.f10881g = jVar.m0();
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulos")) {
                    if (this.f10890p == null) {
                        this.f10890p = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10890p.S(jVar, "Articulos");
                    }
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Articulos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Iconocerrar")) {
                    this.f10888n = jVar.m0();
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocerrar_GXI")) {
                    this.f10885k = jVar.m0();
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Volvermostrar")) {
                    this.f10889o = jVar.m0();
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Volvermostrar_GXI")) {
                    this.f10886l = jVar.m0();
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f10879e = getnumericvalue(jVar.m0());
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.f10887m = jVar.m0();
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f10880f = getnumericvalue(jVar.m0());
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f10878d = (int) getnumericvalue(jVar.m0());
                    this.f10883i = true;
                    if (t02 > 0) {
                        this.f10876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10883i) {
                    this.f10876b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10877c = (short) (this.f10877c + 1);
                if (this.f10876b == 0 || this.f10884j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10882h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10877c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_articulos", d0.trim(this.f10881g));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10890p != null) {
            for (int i10 = 0; i10 < this.f10890p.size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f10890p.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", dVar, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Articulos", f10);
        String str = this.f10888n;
        dVar.b("Iconocerrar", (str == null || str.length() != 0) ? d0.trim(this.f10888n) : h2.r.b(this.f10885k));
        String str2 = this.f10889o;
        dVar.b("Volvermostrar", (str2 == null || str2.length() != 0) ? d0.trim(this.f10889o) : h2.r.b(this.f10886l));
        dVar.b("Carritoid", d0.trim(d0.str(this.f10879e, 14, 0)));
        dVar.b("Formato", d0.trim(this.f10887m));
        dVar.b("Clienteid", d0.trim(d0.str(this.f10880f, 10, 0)));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f10878d, 8, 0)));
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Articulos(h2.p pVar) {
        this.f10875a = (byte) 0;
        this.f10890p = pVar;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Articulos_SetNull() {
        this.f10890p = null;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Carritoid(long j10) {
        this.f10875a = (byte) 0;
        this.f10879e = j10;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Clienteid(long j10) {
        this.f10875a = (byte) 0;
        this.f10880f = j10;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Formato(String str) {
        this.f10875a = (byte) 0;
        this.f10887m = str;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Gxprops_articulos(String str) {
        this.f10875a = (byte) 0;
        this.f10881g = str;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Iconocerrar(String str) {
        this.f10875a = (byte) 0;
        this.f10888n = str;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Iconocerrar_gxi(String str) {
        this.f10875a = (byte) 0;
        this.f10885k = str;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Sucursalid(int i10) {
        this.f10875a = (byte) 0;
        this.f10878d = i10;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Volvermostrar(String str) {
        this.f10875a = (byte) 0;
        this.f10889o = str;
    }

    public void setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Volvermostrar_gxi(String str) {
        this.f10875a = (byte) 0;
        this.f10886l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDArtSugeridos_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_articulos", this.f10881g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f10890p != null) {
            this.f10890p.e0(kVar, "Articulos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Iconocerrar", this.f10888n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocerrar_GXI", this.f10885k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Volvermostrar", this.f10889o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Volvermostrar_GXI", this.f10886l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f10879e, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formato", this.f10887m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f10880f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f10878d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDArtSugeridos_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDArtSugeridos_Level_DetailSdt");
        this.f10890p = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDArtSugeridos_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDArtSugeridos_Level_DetailSdt");
        this.f10890p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_articulos", this.f10881g, false, false);
        h2.p pVar = this.f10890p;
        if (pVar != null) {
            AddObjectProperty("Articulos", pVar, false, false);
        }
        AddObjectProperty("Iconocerrar", this.f10888n, false, false);
        AddObjectProperty("Iconocerrar_GXI", this.f10885k, false, false);
        AddObjectProperty("Volvermostrar", this.f10889o, false, false);
        AddObjectProperty("Volvermostrar_GXI", this.f10886l, false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f10879e), false, false);
        AddObjectProperty("Formato", this.f10887m, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f10880f), false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f10878d), false, false);
    }
}
