package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDAccordeon_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f10738o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10739a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10740b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10741c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10742d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10743e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10744f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10745g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10746h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10747i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10748j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10749k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10750l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10751m;

    /* renamed from: n, reason: collision with root package name */
    protected h2.p f10752n;

    public SdtSDAccordeon_Level_DetailSdt() {
        this(new u0(SdtSDAccordeon_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10738o.get(str);
    }

    @k0
    public String getgxTv_SdtSDAccordeon_Level_DetailSdt_Flecha_accord() {
        return this.f10751m;
    }

    public String getgxTv_SdtSDAccordeon_Level_DetailSdt_Flecha_accord_gxi() {
        return this.f10749k;
    }

    public String getgxTv_SdtSDAccordeon_Level_DetailSdt_Gxdynprop() {
        return this.f10743e;
    }

    @k0
    public String getgxTv_SdtSDAccordeon_Level_DetailSdt_Icon_accord() {
        return this.f10750l;
    }

    public String getgxTv_SdtSDAccordeon_Level_DetailSdt_Icon_accord_gxi() {
        return this.f10747i;
    }

    public short getgxTv_SdtSDAccordeon_Level_DetailSdt_Icontype() {
        return this.f10740b;
    }

    public h2.p getgxTv_SdtSDAccordeon_Level_DetailSdt_Sdtatributo() {
        if (this.f10752n == null) {
            this.f10752n = new h2.p(SdtSDTAtributo_SDTAtributoItem.class, "SDTAtributoItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f10739a = (byte) 0;
        return this.f10752n;
    }

    public boolean getgxTv_SdtSDAccordeon_Level_DetailSdt_Sdtatributo_IsNull() {
        return this.f10752n == null;
    }

    public String getgxTv_SdtSDAccordeon_Level_DetailSdt_Title() {
        return this.f10748j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10746h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10739a = (byte) 1;
        this.f10750l = "";
        this.f10747i = "";
        this.f10748j = "";
        this.f10751m = "";
        this.f10749k = "";
        this.f10743e = "";
        this.f10744f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10746h = false;
        this.f10744f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10742d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10744f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10741c = (short) 0;
                this.f10745g = false;
                if (d0.strcmp2(jVar.h0(), "Sdtatributo")) {
                    if (this.f10752n == null) {
                        this.f10752n = new h2.p(SdtSDTAtributo_SDTAtributoItem.class, "SDTAtributoItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f10752n.S(jVar, "Sdtatributo");
                    }
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtatributo")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Icon_accord")) {
                    this.f10750l = jVar.m0();
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icon_accord_GXI")) {
                    this.f10747i = jVar.m0();
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Title")) {
                    this.f10748j = jVar.m0();
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flecha_accord")) {
                    this.f10751m = jVar.m0();
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flecha_accord_GXI")) {
                    this.f10749k = jVar.m0();
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icontype")) {
                    this.f10740b = (short) getnumericvalue(jVar.m0());
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f10743e = jVar.m0();
                    this.f10745g = true;
                    if (t02 > 0) {
                        this.f10741c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10745g) {
                    this.f10741c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10742d = (short) (this.f10742d + 1);
                if (this.f10741c == 0 || this.f10746h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10744f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10742d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f10752n != null) {
            for (int i10 = 0; i10 < this.f10752n.size(); i10++) {
                SdtSDTAtributo_SDTAtributoItem sdtSDTAtributo_SDTAtributoItem = (SdtSDTAtributo_SDTAtributoItem) this.f10752n.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTAtributo.SDTAtributoItem", dVar, f10);
                sdtSDTAtributo_SDTAtributoItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtatributo", f10);
        String str = this.f10750l;
        dVar.b("Icon_accord", (str == null || str.length() != 0) ? d0.trim(this.f10750l) : h2.r.b(this.f10747i));
        dVar.b("Title", d0.trim(this.f10748j));
        String str2 = this.f10751m;
        dVar.b("Flecha_accord", (str2 == null || str2.length() != 0) ? d0.trim(this.f10751m) : h2.r.b(this.f10749k));
        dVar.b("Icontype", d0.trim(d0.str(this.f10740b, 4, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f10743e));
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Flecha_accord(String str) {
        this.f10739a = (byte) 0;
        this.f10751m = str;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Flecha_accord_gxi(String str) {
        this.f10739a = (byte) 0;
        this.f10749k = str;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Gxdynprop(String str) {
        this.f10739a = (byte) 0;
        this.f10743e = str;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Icon_accord(String str) {
        this.f10739a = (byte) 0;
        this.f10750l = str;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Icon_accord_gxi(String str) {
        this.f10739a = (byte) 0;
        this.f10747i = str;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Icontype(short s10) {
        this.f10739a = (byte) 0;
        this.f10740b = s10;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Sdtatributo(h2.p pVar) {
        this.f10739a = (byte) 0;
        this.f10752n = pVar;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Sdtatributo_SetNull() {
        this.f10752n = null;
    }

    public void setgxTv_SdtSDAccordeon_Level_DetailSdt_Title(String str) {
        this.f10739a = (byte) 0;
        this.f10748j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDAccordeon_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10752n != null) {
            this.f10752n.e0(kVar, "Sdtatributo", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Icon_accord", this.f10750l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icon_accord_GXI", this.f10747i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Title", this.f10748j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flecha_accord", this.f10751m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flecha_accord_GXI", this.f10749k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icontype", d0.trim(d0.str(this.f10740b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f10743e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDAccordeon_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDAccordeon_Level_DetailSdt");
        this.f10752n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDAccordeon_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDAccordeon_Level_DetailSdt");
        this.f10752n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f10752n;
        if (pVar != null) {
            AddObjectProperty("Sdtatributo", pVar, false, false);
        }
        AddObjectProperty("Icon_accord", this.f10750l, false, false);
        AddObjectProperty("Icon_accord_GXI", this.f10747i, false, false);
        AddObjectProperty("Title", this.f10748j, false, false);
        AddObjectProperty("Flecha_accord", this.f10751m, false, false);
        AddObjectProperty("Flecha_accord_GXI", this.f10749k, false, false);
        AddObjectProperty("Icontype", Short.valueOf(this.f10740b), false, false);
        AddObjectProperty("Gxdynprop", this.f10743e, false, false);
    }
}
