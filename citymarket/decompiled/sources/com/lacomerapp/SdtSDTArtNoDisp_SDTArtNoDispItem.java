package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTArtNoDisp_SDTArtNoDispItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12244m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12245a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12246b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12247c;

    /* renamed from: d, reason: collision with root package name */
    protected long f12248d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12249e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f12250f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12251g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12252h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12253i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12254j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12255k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12256l;

    public SdtSDTArtNoDisp_SDTArtNoDispItem() {
        this(new u0(SdtSDTArtNoDisp_SDTArtNoDispItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artean(d0.lval(dVar.k("artEan")));
        setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artdescripcion(dVar.k("artDescripcion"));
        setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Cantidad(h2.k.f(dVar.k("cantidad")));
        setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artimage(dVar.k("artImage"));
        setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artprecio(h2.k.f(dVar.k("artPrecio")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12244m.get(str);
    }

    public String getgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artdescripcion() {
        return this.f12254j;
    }

    public long getgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artean() {
        return this.f12248d;
    }

    @k0
    public String getgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artimage() {
        return this.f12256l;
    }

    public String getgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artimage_gxi() {
        return this.f12255k;
    }

    public BigDecimal getgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artprecio() {
        return this.f12250f;
    }

    public BigDecimal getgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Cantidad() {
        return this.f12249e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12253i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12245a = (byte) 1;
        this.f12254j = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12249e = bigDecimal;
        this.f12256l = "";
        this.f12255k = "";
        this.f12250f = bigDecimal;
        this.f12251g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12253i = false;
        this.f12251g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12247c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12251g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12246b = (short) 0;
                this.f12252h = false;
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f12248d = getnumericvalue(jVar.m0());
                    this.f12252h = true;
                    if (t02 > 0) {
                        this.f12246b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artDescripcion")) {
                    this.f12254j = jVar.m0();
                    this.f12252h = true;
                    if (t02 > 0) {
                        this.f12246b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantidad")) {
                    this.f12249e = h2.k.f(jVar.m0());
                    this.f12252h = true;
                    if (t02 > 0) {
                        this.f12246b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artImage")) {
                    this.f12256l = jVar.m0();
                    this.f12252h = true;
                    if (t02 > 0) {
                        this.f12246b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artImage_GXI")) {
                    this.f12255k = jVar.m0();
                    this.f12252h = true;
                    if (t02 > 0) {
                        this.f12246b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artPrecio")) {
                    this.f12250f = h2.k.f(jVar.m0());
                    this.f12252h = true;
                    if (t02 > 0) {
                        this.f12246b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12252h) {
                    this.f12246b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12247c = (short) (this.f12247c + 1);
                if (this.f12246b == 0 || this.f12253i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12251g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12247c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("artEan", d0.trim(d0.str(this.f12248d, 15, 0)));
        dVar.b("artDescripcion", d0.trim(this.f12254j));
        dVar.b("cantidad", d0.trim(d0.str(this.f12249e, 13, 3)));
        String str = this.f12256l;
        dVar.b("artImage", (str == null || str.length() != 0) ? d0.trim(this.f12256l) : h2.r.b(this.f12255k));
        dVar.b("artPrecio", d0.trim(d0.str(this.f12250f, 18, 2)));
    }

    public void setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artdescripcion(String str) {
        this.f12245a = (byte) 0;
        this.f12254j = str;
    }

    public void setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artean(long j10) {
        this.f12245a = (byte) 0;
        this.f12248d = j10;
    }

    public void setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artimage(String str) {
        this.f12245a = (byte) 0;
        this.f12256l = str;
    }

    public void setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artimage_gxi(String str) {
        this.f12245a = (byte) 0;
        this.f12255k = str;
    }

    public void setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Artprecio(BigDecimal bigDecimal) {
        this.f12245a = (byte) 0;
        this.f12250f = bigDecimal;
    }

    public void setgxTv_SdtSDTArtNoDisp_SDTArtNoDispItem_Cantidad(BigDecimal bigDecimal) {
        this.f12245a = (byte) 0;
        this.f12249e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTArtNoDisp.SDTArtNoDispItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("artEan", d0.trim(d0.str(this.f12248d, 15, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artDescripcion", this.f12254j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantidad", d0.trim(d0.strNoRound(this.f12249e, 13, 3)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artImage", this.f12256l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artImage_GXI", this.f12255k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artPrecio", d0.trim(d0.strNoRound(this.f12250f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTArtNoDisp_SDTArtNoDispItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTArtNoDisp_SDTArtNoDispItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTArtNoDisp_SDTArtNoDispItem(u0 u0Var) {
        super(u0Var, "SdtSDTArtNoDisp_SDTArtNoDispItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("artEan", Long.valueOf(this.f12248d), false, false);
        AddObjectProperty("artDescripcion", this.f12254j, false, false);
        AddObjectProperty("cantidad", this.f12249e, false, false);
        AddObjectProperty("artImage", this.f12256l, false, false);
        AddObjectProperty("artImage_GXI", this.f12255k, false, false);
        AddObjectProperty("artPrecio", d0.ltrim(d0.strNoRound(this.f12250f, 18, 2)), false, false);
    }
}
