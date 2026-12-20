package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDArtSimilar_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f10858p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10859a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10860b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10861c;

    /* renamed from: d, reason: collision with root package name */
    protected int f10862d;

    /* renamed from: e, reason: collision with root package name */
    protected long f10863e;

    /* renamed from: f, reason: collision with root package name */
    protected long f10864f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10865g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10866h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f10867i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f10868j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10869k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10870l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10871m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10872n;

    /* renamed from: o, reason: collision with root package name */
    protected h2.p f10873o;

    public SdtSDArtSimilar_Level_DetailSdt() {
        this(new u0(SdtSDArtSimilar_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10858p.get(str);
    }

    public h2.p getgxTv_SdtSDArtSimilar_Level_DetailSdt_Articulos() {
        if (this.f10873o == null) {
            this.f10873o = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10859a = (byte) 0;
        return this.f10873o;
    }

    public boolean getgxTv_SdtSDArtSimilar_Level_DetailSdt_Articulos_IsNull() {
        return this.f10873o == null;
    }

    public String getgxTv_SdtSDArtSimilar_Level_DetailSdt_Autbinw() {
        return this.f10870l;
    }

    public long getgxTv_SdtSDArtSimilar_Level_DetailSdt_Carritoid() {
        return this.f10863e;
    }

    public long getgxTv_SdtSDArtSimilar_Level_DetailSdt_Clienteid() {
        return this.f10864f;
    }

    public String getgxTv_SdtSDArtSimilar_Level_DetailSdt_Formato() {
        return this.f10871m;
    }

    public String getgxTv_SdtSDArtSimilar_Level_DetailSdt_Gxprops_articulos() {
        return this.f10865g;
    }

    @k0
    public String getgxTv_SdtSDArtSimilar_Level_DetailSdt_Iconocerrar() {
        return this.f10872n;
    }

    public String getgxTv_SdtSDArtSimilar_Level_DetailSdt_Iconocerrar_gxi() {
        return this.f10869k;
    }

    public int getgxTv_SdtSDArtSimilar_Level_DetailSdt_Sucursalid() {
        return this.f10862d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10868j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10865g = "";
        this.f10859a = (byte) 1;
        this.f10872n = "";
        this.f10869k = "";
        this.f10870l = "";
        this.f10871m = "";
        this.f10866h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10868j = false;
        this.f10866h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10861c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10866h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10860b = (short) 0;
                this.f10867i = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_articulos")) {
                    this.f10865g = jVar.m0();
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulos")) {
                    if (this.f10873o == null) {
                        this.f10873o = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10873o.S(jVar, "Articulos");
                    }
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Articulos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Iconocerrar")) {
                    this.f10872n = jVar.m0();
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Iconocerrar_GXI")) {
                    this.f10869k = jVar.m0();
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f10863e = getnumericvalue(jVar.m0());
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f10870l = jVar.m0();
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.f10871m = jVar.m0();
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f10864f = getnumericvalue(jVar.m0());
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f10862d = (int) getnumericvalue(jVar.m0());
                    this.f10867i = true;
                    if (t02 > 0) {
                        this.f10860b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10867i) {
                    this.f10860b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10861c = (short) (this.f10861c + 1);
                if (this.f10860b == 0 || this.f10868j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10866h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10861c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_articulos", d0.trim(this.f10865g));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10873o != null) {
            for (int i10 = 0; i10 < this.f10873o.size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f10873o.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", dVar, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Articulos", f10);
        String str = this.f10872n;
        dVar.b("Iconocerrar", (str == null || str.length() != 0) ? d0.trim(this.f10872n) : h2.r.b(this.f10869k));
        dVar.b("Carritoid", d0.trim(d0.str(this.f10863e, 14, 0)));
        dVar.b("Autbinw", d0.trim(this.f10870l));
        dVar.b("Formato", d0.trim(this.f10871m));
        dVar.b("Clienteid", d0.trim(d0.str(this.f10864f, 10, 0)));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f10862d, 8, 0)));
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Articulos(h2.p pVar) {
        this.f10859a = (byte) 0;
        this.f10873o = pVar;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Articulos_SetNull() {
        this.f10873o = null;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Autbinw(String str) {
        this.f10859a = (byte) 0;
        this.f10870l = str;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Carritoid(long j10) {
        this.f10859a = (byte) 0;
        this.f10863e = j10;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Clienteid(long j10) {
        this.f10859a = (byte) 0;
        this.f10864f = j10;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Formato(String str) {
        this.f10859a = (byte) 0;
        this.f10871m = str;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Gxprops_articulos(String str) {
        this.f10859a = (byte) 0;
        this.f10865g = str;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Iconocerrar(String str) {
        this.f10859a = (byte) 0;
        this.f10872n = str;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Iconocerrar_gxi(String str) {
        this.f10859a = (byte) 0;
        this.f10869k = str;
    }

    public void setgxTv_SdtSDArtSimilar_Level_DetailSdt_Sucursalid(int i10) {
        this.f10859a = (byte) 0;
        this.f10862d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDArtSimilar_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_articulos", this.f10865g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f10873o != null) {
            this.f10873o.e0(kVar, "Articulos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Iconocerrar", this.f10872n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Iconocerrar_GXI", this.f10869k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f10863e, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f10870l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formato", this.f10871m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f10864f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f10862d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDArtSimilar_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDArtSimilar_Level_DetailSdt");
        this.f10873o = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDArtSimilar_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDArtSimilar_Level_DetailSdt");
        this.f10873o = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_articulos", this.f10865g, false, false);
        h2.p pVar = this.f10873o;
        if (pVar != null) {
            AddObjectProperty("Articulos", pVar, false, false);
        }
        AddObjectProperty("Iconocerrar", this.f10872n, false, false);
        AddObjectProperty("Iconocerrar_GXI", this.f10869k, false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f10863e), false, false);
        AddObjectProperty("Autbinw", this.f10870l, false, false);
        AddObjectProperty("Formato", this.f10871m, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f10864f), false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f10862d), false, false);
    }
}
