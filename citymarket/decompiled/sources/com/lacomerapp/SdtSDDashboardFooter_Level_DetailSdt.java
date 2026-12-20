package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDDashboardFooter_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f11165r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11166a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11167b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11168c;

    /* renamed from: d, reason: collision with root package name */
    protected String f11169d;

    /* renamed from: e, reason: collision with root package name */
    protected String f11170e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f11171f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f11172g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11173h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11174i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11175j;

    /* renamed from: k, reason: collision with root package name */
    protected String f11176k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11177l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11178m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11179n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11180o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11181p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11182q;

    public SdtSDDashboardFooter_Level_DetailSdt() {
        this(new u0(SdtSDDashboardFooter_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11165r.get(str);
    }

    @k0
    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_departamentos() {
        return this.f11180o;
    }

    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_departamentos_gxi() {
        return this.f11175j;
    }

    @k0
    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_home() {
        return this.f11178m;
    }

    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_home_gxi() {
        return this.f11173h;
    }

    @k0
    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_listas() {
        return this.f11182q;
    }

    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_listas_gxi() {
        return this.f11177l;
    }

    @k0
    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_monedero() {
        return this.f11181p;
    }

    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_monedero_gxi() {
        return this.f11176k;
    }

    @k0
    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_sucursal() {
        return this.f11179n;
    }

    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_sucursal_gxi() {
        return this.f11174i;
    }

    public String getgxTv_SdtSDDashboardFooter_Level_DetailSdt_Pgmname() {
        return this.f11169d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11178m = "";
        this.f11166a = (byte) 1;
        this.f11173h = "";
        this.f11179n = "";
        this.f11174i = "";
        this.f11180o = "";
        this.f11175j = "";
        this.f11181p = "";
        this.f11176k = "";
        this.f11182q = "";
        this.f11177l = "";
        this.f11169d = "";
        this.f11170e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11172g = false;
        this.f11170e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11168c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11170e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11167b = (short) 0;
                this.f11171f = false;
                if (d0.strcmp2(jVar.h0(), "Img_home")) {
                    this.f11178m = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_home_GXI")) {
                    this.f11173h = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_sucursal")) {
                    this.f11179n = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_sucursal_GXI")) {
                    this.f11174i = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_departamentos")) {
                    this.f11180o = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_departamentos_GXI")) {
                    this.f11175j = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_monedero")) {
                    this.f11181p = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_monedero_GXI")) {
                    this.f11176k = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_listas")) {
                    this.f11182q = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_listas_GXI")) {
                    this.f11177l = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f11169d = jVar.m0();
                    this.f11171f = true;
                    if (t02 > 0) {
                        this.f11167b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11171f) {
                    this.f11167b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11168c = (short) (this.f11168c + 1);
                if (this.f11167b == 0 || this.f11172g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11170e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11168c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f11178m;
        dVar.b("Img_home", (str == null || str.length() != 0) ? d0.trim(this.f11178m) : h2.r.b(this.f11173h));
        String str2 = this.f11179n;
        dVar.b("Img_sucursal", (str2 == null || str2.length() != 0) ? d0.trim(this.f11179n) : h2.r.b(this.f11174i));
        String str3 = this.f11180o;
        dVar.b("Img_departamentos", (str3 == null || str3.length() != 0) ? d0.trim(this.f11180o) : h2.r.b(this.f11175j));
        String str4 = this.f11181p;
        dVar.b("Img_monedero", (str4 == null || str4.length() != 0) ? d0.trim(this.f11181p) : h2.r.b(this.f11176k));
        String str5 = this.f11182q;
        dVar.b("Img_listas", (str5 == null || str5.length() != 0) ? d0.trim(this.f11182q) : h2.r.b(this.f11177l));
        dVar.b("Pgmname", d0.trim(this.f11169d));
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_departamentos(String str) {
        this.f11166a = (byte) 0;
        this.f11180o = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_departamentos_gxi(String str) {
        this.f11166a = (byte) 0;
        this.f11175j = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_home(String str) {
        this.f11166a = (byte) 0;
        this.f11178m = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_home_gxi(String str) {
        this.f11166a = (byte) 0;
        this.f11173h = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_listas(String str) {
        this.f11166a = (byte) 0;
        this.f11182q = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_listas_gxi(String str) {
        this.f11166a = (byte) 0;
        this.f11177l = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_monedero(String str) {
        this.f11166a = (byte) 0;
        this.f11181p = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_monedero_gxi(String str) {
        this.f11166a = (byte) 0;
        this.f11176k = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_sucursal(String str) {
        this.f11166a = (byte) 0;
        this.f11179n = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Img_sucursal_gxi(String str) {
        this.f11166a = (byte) 0;
        this.f11174i = str;
    }

    public void setgxTv_SdtSDDashboardFooter_Level_DetailSdt_Pgmname(String str) {
        this.f11166a = (byte) 0;
        this.f11169d = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDDashboardFooter_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Img_home", this.f11178m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_home_GXI", this.f11173h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_sucursal", this.f11179n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_sucursal_GXI", this.f11174i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_departamentos", this.f11180o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_departamentos_GXI", this.f11175j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_monedero", this.f11181p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_monedero_GXI", this.f11176k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_listas", this.f11182q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_listas_GXI", this.f11177l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f11169d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDDashboardFooter_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDDashboardFooter_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDDashboardFooter_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDDashboardFooter_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Img_home", this.f11178m, false, false);
        AddObjectProperty("Img_home_GXI", this.f11173h, false, false);
        AddObjectProperty("Img_sucursal", this.f11179n, false, false);
        AddObjectProperty("Img_sucursal_GXI", this.f11174i, false, false);
        AddObjectProperty("Img_departamentos", this.f11180o, false, false);
        AddObjectProperty("Img_departamentos_GXI", this.f11175j, false, false);
        AddObjectProperty("Img_monedero", this.f11181p, false, false);
        AddObjectProperty("Img_monedero_GXI", this.f11176k, false, false);
        AddObjectProperty("Img_listas", this.f11182q, false, false);
        AddObjectProperty("Img_listas_GXI", this.f11177l, false, false);
        AddObjectProperty("Pgmname", this.f11169d, false, false);
    }
}
