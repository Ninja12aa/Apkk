package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDInfoAccordeon_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: w, reason: collision with root package name */
    private static HashMap f11466w = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11467a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11468b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11469c;

    /* renamed from: d, reason: collision with root package name */
    protected String f11470d;

    /* renamed from: e, reason: collision with root package name */
    protected String f11471e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f11472f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f11473g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11474h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11475i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11476j;

    /* renamed from: k, reason: collision with root package name */
    protected String f11477k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11478l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11479m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11480n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11481o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11482p;

    /* renamed from: q, reason: collision with root package name */
    protected String f11483q;

    /* renamed from: r, reason: collision with root package name */
    protected String f11484r;

    /* renamed from: s, reason: collision with root package name */
    protected String f11485s;

    /* renamed from: t, reason: collision with root package name */
    protected String f11486t;

    /* renamed from: u, reason: collision with root package name */
    protected h2.p f11487u;

    /* renamed from: v, reason: collision with root package name */
    protected SdtSDTDetalleAccordeon f11488v;

    public SdtSDInfoAccordeon_Level_DetailSdt() {
        this(new u0(SdtSDInfoAccordeon_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11466w.get(str);
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Descripcion() {
        return this.f11480n;
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Gxdynprop() {
        return this.f11470d;
    }

    @k0
    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img1() {
        return this.f11486t;
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img1_gxi() {
        return this.f11479m;
    }

    @k0
    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img2() {
        return this.f11484r;
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img2_gxi() {
        return this.f11477k;
    }

    @k0
    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img3() {
        return this.f11485s;
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img3_gxi() {
        return this.f11478l;
    }

    @k0
    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img4() {
        return this.f11481o;
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img4_gxi() {
        return this.f11474h;
    }

    @k0
    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img5() {
        return this.f11482p;
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img5_gxi() {
        return this.f11475i;
    }

    @k0
    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img6() {
        return this.f11483q;
    }

    public String getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img6_gxi() {
        return this.f11476j;
    }

    public h2.p getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Listasellos() {
        if (this.f11487u == null) {
            this.f11487u = new h2.p(SdtSDTSelloImg_SDTSelloImgItem.class, "SDTSelloImgItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11467a = (byte) 0;
        return this.f11487u;
    }

    public boolean getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Listasellos_IsNull() {
        return this.f11487u == null;
    }

    public SdtSDTDetalleAccordeon getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Sdtdetalleaccordeon() {
        if (this.f11488v == null) {
            this.f11488v = new SdtSDTDetalleAccordeon(this.remoteHandle, this.context);
        }
        this.f11467a = (byte) 0;
        return this.f11488v;
    }

    public boolean getgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Sdtdetalleaccordeon_IsNull() {
        return this.f11488v == null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11467a = (byte) 1;
        this.f11481o = "";
        this.f11474h = "";
        this.f11482p = "";
        this.f11475i = "";
        this.f11483q = "";
        this.f11476j = "";
        this.f11484r = "";
        this.f11477k = "";
        this.f11485s = "";
        this.f11478l = "";
        this.f11486t = "";
        this.f11479m = "";
        this.f11480n = "";
        this.f11470d = "";
        this.f11471e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11473g = false;
        this.f11471e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11469c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11471e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11468b = (short) 0;
                this.f11472f = false;
                if (d0.strcmp2(jVar.h0(), "Listasellos")) {
                    if (this.f11487u == null) {
                        this.f11487u = new h2.p(SdtSDTSelloImg_SDTSelloImgItem.class, "SDTSelloImgItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11487u.S(jVar, "Listasellos");
                    }
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Listasellos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Sdtdetalleaccordeon")) {
                    if (this.f11488v == null) {
                        this.f11488v = new SdtSDTDetalleAccordeon(this.remoteHandle, this.context);
                    }
                    short readxml = this.f11488v.readxml(jVar, "Sdtdetalleaccordeon");
                    this.f11472f = true;
                    if (readxml > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img4")) {
                    this.f11481o = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img4_GXI")) {
                    this.f11474h = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img5")) {
                    this.f11482p = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img5_GXI")) {
                    this.f11475i = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img6")) {
                    this.f11483q = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img6_GXI")) {
                    this.f11476j = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img2")) {
                    this.f11484r = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img2_GXI")) {
                    this.f11477k = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img3")) {
                    this.f11485s = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img3_GXI")) {
                    this.f11478l = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img1")) {
                    this.f11486t = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img1_GXI")) {
                    this.f11479m = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcion")) {
                    this.f11480n = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11470d = jVar.m0();
                    this.f11472f = true;
                    if (t02 > 0) {
                        this.f11468b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11472f) {
                    this.f11468b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11469c = (short) (this.f11469c + 1);
                if (this.f11468b == 0 || this.f11473g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11471e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11469c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11487u != null) {
            for (int i10 = 0; i10 < this.f11487u.size(); i10++) {
                SdtSDTSelloImg_SDTSelloImgItem sdtSDTSelloImg_SDTSelloImgItem = (SdtSDTSelloImg_SDTSelloImgItem) this.f11487u.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSelloImg.SDTSelloImgItem", dVar, f10);
                sdtSDTSelloImg_SDTSelloImgItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Listasellos", f10);
        b2.d j10 = b2.a.f5233a.j("", "SDTDetalleAccordeon", dVar);
        SdtSDTDetalleAccordeon sdtSDTDetalleAccordeon = this.f11488v;
        if (sdtSDTDetalleAccordeon != null) {
            sdtSDTDetalleAccordeon.sdttoentity(j10);
        }
        dVar.b("Sdtdetalleaccordeon", j10);
        String str = this.f11481o;
        dVar.b("Img4", (str == null || str.length() != 0) ? d0.trim(this.f11481o) : h2.r.b(this.f11474h));
        String str2 = this.f11482p;
        dVar.b("Img5", (str2 == null || str2.length() != 0) ? d0.trim(this.f11482p) : h2.r.b(this.f11475i));
        String str3 = this.f11483q;
        dVar.b("Img6", (str3 == null || str3.length() != 0) ? d0.trim(this.f11483q) : h2.r.b(this.f11476j));
        String str4 = this.f11484r;
        dVar.b("Img2", (str4 == null || str4.length() != 0) ? d0.trim(this.f11484r) : h2.r.b(this.f11477k));
        String str5 = this.f11485s;
        dVar.b("Img3", (str5 == null || str5.length() != 0) ? d0.trim(this.f11485s) : h2.r.b(this.f11478l));
        String str6 = this.f11486t;
        dVar.b("Img1", (str6 == null || str6.length() != 0) ? d0.trim(this.f11486t) : h2.r.b(this.f11479m));
        dVar.b("Descripcion", d0.trim(this.f11480n));
        dVar.b("Gxdynprop", d0.trim(this.f11470d));
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Descripcion(String str) {
        this.f11467a = (byte) 0;
        this.f11480n = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Gxdynprop(String str) {
        this.f11467a = (byte) 0;
        this.f11470d = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img1(String str) {
        this.f11467a = (byte) 0;
        this.f11486t = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img1_gxi(String str) {
        this.f11467a = (byte) 0;
        this.f11479m = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img2(String str) {
        this.f11467a = (byte) 0;
        this.f11484r = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img2_gxi(String str) {
        this.f11467a = (byte) 0;
        this.f11477k = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img3(String str) {
        this.f11467a = (byte) 0;
        this.f11485s = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img3_gxi(String str) {
        this.f11467a = (byte) 0;
        this.f11478l = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img4(String str) {
        this.f11467a = (byte) 0;
        this.f11481o = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img4_gxi(String str) {
        this.f11467a = (byte) 0;
        this.f11474h = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img5(String str) {
        this.f11467a = (byte) 0;
        this.f11482p = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img5_gxi(String str) {
        this.f11467a = (byte) 0;
        this.f11475i = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img6(String str) {
        this.f11467a = (byte) 0;
        this.f11483q = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img6_gxi(String str) {
        this.f11467a = (byte) 0;
        this.f11476j = str;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Listasellos(h2.p pVar) {
        this.f11467a = (byte) 0;
        this.f11487u = pVar;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Listasellos_SetNull() {
        this.f11487u = null;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Sdtdetalleaccordeon(SdtSDTDetalleAccordeon sdtSDTDetalleAccordeon) {
        this.f11467a = (byte) 0;
        this.f11488v = sdtSDTDetalleAccordeon;
    }

    public void setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Sdtdetalleaccordeon_SetNull() {
        this.f11488v = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDInfoAccordeon_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f11487u != null) {
            this.f11487u.e0(kVar, "Listasellos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        if (this.f11488v != null) {
            this.f11488v.writexml(kVar, "Sdtdetalleaccordeon", d0.strcmp(str2, "http://tempuri.org/") != 0 ? "http://tempuri.org/" : "[*:nosend]http://tempuri.org/");
        }
        kVar.s("Img4", this.f11481o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img4_GXI", this.f11474h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img5", this.f11482p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img5_GXI", this.f11475i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img6", this.f11483q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img6_GXI", this.f11476j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img2", this.f11484r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img2_GXI", this.f11477k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img3", this.f11485s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img3_GXI", this.f11478l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img1", this.f11486t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img1_GXI", this.f11479m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcion", this.f11480n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11470d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDInfoAccordeon_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDInfoAccordeon_Level_DetailSdt");
        this.f11487u = null;
        this.f11488v = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDInfoAccordeon_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDInfoAccordeon_Level_DetailSdt");
        this.f11487u = null;
        this.f11488v = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f11487u;
        if (pVar != null) {
            AddObjectProperty("Listasellos", pVar, false, false);
        }
        SdtSDTDetalleAccordeon sdtSDTDetalleAccordeon = this.f11488v;
        if (sdtSDTDetalleAccordeon != null) {
            AddObjectProperty("Sdtdetalleaccordeon", sdtSDTDetalleAccordeon, false, false);
        }
        AddObjectProperty("Img4", this.f11481o, false, false);
        AddObjectProperty("Img4_GXI", this.f11474h, false, false);
        AddObjectProperty("Img5", this.f11482p, false, false);
        AddObjectProperty("Img5_GXI", this.f11475i, false, false);
        AddObjectProperty("Img6", this.f11483q, false, false);
        AddObjectProperty("Img6_GXI", this.f11476j, false, false);
        AddObjectProperty("Img2", this.f11484r, false, false);
        AddObjectProperty("Img2_GXI", this.f11477k, false, false);
        AddObjectProperty("Img3", this.f11485s, false, false);
        AddObjectProperty("Img3_GXI", this.f11478l, false, false);
        AddObjectProperty("Img1", this.f11486t, false, false);
        AddObjectProperty("Img1_GXI", this.f11479m, false, false);
        AddObjectProperty("Descripcion", this.f11480n, false, false);
        AddObjectProperty("Gxdynprop", this.f11470d, false, false);
    }
}
