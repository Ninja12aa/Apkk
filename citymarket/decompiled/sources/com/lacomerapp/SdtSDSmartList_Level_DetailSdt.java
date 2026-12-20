package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDSmartList_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12185m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12186a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12187b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12188c;

    /* renamed from: d, reason: collision with root package name */
    protected long f12189d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12190e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12191f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12192g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12193h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12194i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12195j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12196k;

    /* renamed from: l, reason: collision with root package name */
    protected h2.p f12197l;

    public SdtSDSmartList_Level_DetailSdt() {
        this(new u0(SdtSDSmartList_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12185m.get(str);
    }

    public h2.p getgxTv_SdtSDSmartList_Level_DetailSdt_Articulos() {
        if (this.f12197l == null) {
            this.f12197l = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12186a = (byte) 0;
        return this.f12197l;
    }

    public boolean getgxTv_SdtSDSmartList_Level_DetailSdt_Articulos_IsNull() {
        return this.f12197l == null;
    }

    public String getgxTv_SdtSDSmartList_Level_DetailSdt_Gxprops_articulos() {
        return this.f12190e;
    }

    @k0
    public String getgxTv_SdtSDSmartList_Level_DetailSdt_Iconocerrar() {
        return this.f12196k;
    }

    public String getgxTv_SdtSDSmartList_Level_DetailSdt_Iconocerrar_gxi() {
        return this.f12194i;
    }

    public String getgxTv_SdtSDSmartList_Level_DetailSdt_Listadesc() {
        return this.f12195j;
    }

    public long getgxTv_SdtSDSmartList_Level_DetailSdt_Listaid() {
        return this.f12189d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12193h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12190e = "";
        this.f12186a = (byte) 1;
        this.f12196k = "";
        this.f12194i = "";
        this.f12195j = "";
        this.f12191f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12193h = false;
        this.f12191f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12188c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12191f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12187b = (short) 0;
                this.f12192g = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_articulos")) {
                    this.f12190e = jVar.m0();
                    this.f12192g = true;
                    if (t02 > 0) {
                        this.f12187b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulos")) {
                    if (this.f12197l == null) {
                        this.f12197l = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f12197l.S(jVar, "Articulos");
                    }
                    this.f12192g = true;
                    if (t02 > 0) {
                        this.f12187b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Articulos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Iconocerrar")) {
                    this.f12196k = jVar.m0();
                    this.f12192g = true;
                    if (t02 > 0) {
                        this.f12187b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocerrar_GXI")) {
                    this.f12194i = jVar.m0();
                    this.f12192g = true;
                    if (t02 > 0) {
                        this.f12187b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Listaid")) {
                    this.f12189d = getnumericvalue(jVar.m0());
                    this.f12192g = true;
                    if (t02 > 0) {
                        this.f12187b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Listadesc")) {
                    this.f12195j = jVar.m0();
                    this.f12192g = true;
                    if (t02 > 0) {
                        this.f12187b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12192g) {
                    this.f12187b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12188c = (short) (this.f12188c + 1);
                if (this.f12187b == 0 || this.f12193h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12191f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12188c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_articulos", d0.trim(this.f12190e));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f12197l != null) {
            for (int i10 = 0; i10 < this.f12197l.size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f12197l.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", dVar, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Articulos", f10);
        String str = this.f12196k;
        dVar.b("Iconocerrar", (str == null || str.length() != 0) ? d0.trim(this.f12196k) : h2.r.b(this.f12194i));
        dVar.b("Listaid", d0.trim(d0.str(this.f12189d, 10, 0)));
        dVar.b("Listadesc", d0.trim(this.f12195j));
    }

    public void setgxTv_SdtSDSmartList_Level_DetailSdt_Articulos(h2.p pVar) {
        this.f12186a = (byte) 0;
        this.f12197l = pVar;
    }

    public void setgxTv_SdtSDSmartList_Level_DetailSdt_Articulos_SetNull() {
        this.f12197l = null;
    }

    public void setgxTv_SdtSDSmartList_Level_DetailSdt_Gxprops_articulos(String str) {
        this.f12186a = (byte) 0;
        this.f12190e = str;
    }

    public void setgxTv_SdtSDSmartList_Level_DetailSdt_Iconocerrar(String str) {
        this.f12186a = (byte) 0;
        this.f12196k = str;
    }

    public void setgxTv_SdtSDSmartList_Level_DetailSdt_Iconocerrar_gxi(String str) {
        this.f12186a = (byte) 0;
        this.f12194i = str;
    }

    public void setgxTv_SdtSDSmartList_Level_DetailSdt_Listadesc(String str) {
        this.f12186a = (byte) 0;
        this.f12195j = str;
    }

    public void setgxTv_SdtSDSmartList_Level_DetailSdt_Listaid(long j10) {
        this.f12186a = (byte) 0;
        this.f12189d = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDSmartList_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_articulos", this.f12190e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f12197l != null) {
            this.f12197l.e0(kVar, "Articulos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Iconocerrar", this.f12196k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocerrar_GXI", this.f12194i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Listaid", d0.trim(d0.str(this.f12189d, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Listadesc", this.f12195j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDSmartList_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDSmartList_Level_DetailSdt");
        this.f12197l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDSmartList_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDSmartList_Level_DetailSdt");
        this.f12197l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_articulos", this.f12190e, false, false);
        h2.p pVar = this.f12197l;
        if (pVar != null) {
            AddObjectProperty("Articulos", pVar, false, false);
        }
        AddObjectProperty("Iconocerrar", this.f12196k, false, false);
        AddObjectProperty("Iconocerrar_GXI", this.f12194i, false, false);
        AddObjectProperty("Listaid", Long.valueOf(this.f12189d), false, false);
        AddObjectProperty("Listadesc", this.f12195j, false, false);
    }
}
