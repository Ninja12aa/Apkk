package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDMensajeArtBF_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f11541m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11542a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11543b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11544c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f11545d;

    /* renamed from: e, reason: collision with root package name */
    protected String f11546e;

    /* renamed from: f, reason: collision with root package name */
    protected String f11547f;

    /* renamed from: g, reason: collision with root package name */
    protected String f11548g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f11549h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f11550i;

    /* renamed from: j, reason: collision with root package name */
    protected String f11551j;

    /* renamed from: k, reason: collision with root package name */
    protected String f11552k;

    /* renamed from: l, reason: collision with root package name */
    protected h2.p f11553l;

    public SdtSDMensajeArtBF_Level_DetailSdt() {
        this(new u0(SdtSDMensajeArtBF_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11541m.get(str);
    }

    public String getgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Formatoseleccionado() {
        return this.f11552k;
    }

    public String getgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Gxdynprop() {
        return this.f11547f;
    }

    public String getgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Gxprops_sdtprodbuenfin() {
        return this.f11546e;
    }

    public h2.p getgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Sdtprodbuenfin() {
        if (this.f11553l == null) {
            this.f11553l = new h2.p(SdtSdtProdBuenFin_SdtProdBuenFinItem.class, "SdtProdBuenFinItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11542a = (byte) 0;
        return this.f11553l;
    }

    public boolean getgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Sdtprodbuenfin_IsNull() {
        return this.f11553l == null;
    }

    public String getgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Strmensaje() {
        return this.f11551j;
    }

    public BigDecimal getgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Totalcuenta() {
        return this.f11545d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11546e = "";
        this.f11542a = (byte) 1;
        this.f11551j = "";
        this.f11545d = h2.k.f28513a;
        this.f11552k = "";
        this.f11547f = "";
        this.f11548g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11550i = false;
        this.f11548g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11544c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11548g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11543b = (short) 0;
                this.f11549h = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtprodbuenfin")) {
                    this.f11546e = jVar.m0();
                    this.f11549h = true;
                    if (t02 > 0) {
                        this.f11543b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtprodbuenfin")) {
                    if (this.f11553l == null) {
                        this.f11553l = new h2.p(SdtSdtProdBuenFin_SdtProdBuenFinItem.class, "SdtProdBuenFinItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11553l.S(jVar, "Sdtprodbuenfin");
                    }
                    this.f11549h = true;
                    if (t02 > 0) {
                        this.f11543b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtprodbuenfin")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Strmensaje")) {
                    this.f11551j = jVar.m0();
                    this.f11549h = true;
                    if (t02 > 0) {
                        this.f11543b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Totalcuenta")) {
                    this.f11545d = h2.k.f(jVar.m0());
                    this.f11549h = true;
                    if (t02 > 0) {
                        this.f11543b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f11552k = jVar.m0();
                    this.f11549h = true;
                    if (t02 > 0) {
                        this.f11543b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f11547f = jVar.m0();
                    this.f11549h = true;
                    if (t02 > 0) {
                        this.f11543b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11549h) {
                    this.f11543b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11544c = (short) (this.f11544c + 1);
                if (this.f11543b == 0 || this.f11550i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11548g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11544c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtprodbuenfin", d0.trim(this.f11546e));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11553l != null) {
            for (int i10 = 0; i10 < this.f11553l.size(); i10++) {
                SdtSdtProdBuenFin_SdtProdBuenFinItem sdtSdtProdBuenFin_SdtProdBuenFinItem = (SdtSdtProdBuenFin_SdtProdBuenFinItem) this.f11553l.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SdtProdBuenFin.SdtProdBuenFinItem", dVar, f10);
                sdtSdtProdBuenFin_SdtProdBuenFinItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtprodbuenfin", f10);
        dVar.b("Strmensaje", d0.trim(this.f11551j));
        dVar.b("Totalcuenta", d0.trim(d0.str(this.f11545d, 18, 2)));
        dVar.b("Formatoseleccionado", d0.trim(this.f11552k));
        dVar.b("Gxdynprop", d0.trim(this.f11547f));
    }

    public void setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f11542a = (byte) 0;
        this.f11552k = str;
    }

    public void setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Gxdynprop(String str) {
        this.f11542a = (byte) 0;
        this.f11547f = str;
    }

    public void setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Gxprops_sdtprodbuenfin(String str) {
        this.f11542a = (byte) 0;
        this.f11546e = str;
    }

    public void setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Sdtprodbuenfin(h2.p pVar) {
        this.f11542a = (byte) 0;
        this.f11553l = pVar;
    }

    public void setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Sdtprodbuenfin_SetNull() {
        this.f11553l = null;
    }

    public void setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Strmensaje(String str) {
        this.f11542a = (byte) 0;
        this.f11551j = str;
    }

    public void setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Totalcuenta(BigDecimal bigDecimal) {
        this.f11542a = (byte) 0;
        this.f11545d = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDMensajeArtBF_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtprodbuenfin", this.f11546e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11553l != null) {
            this.f11553l.e0(kVar, "Sdtprodbuenfin", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Strmensaje", this.f11551j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Totalcuenta", d0.trim(d0.strNoRound(this.f11545d, 18, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f11552k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f11547f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDMensajeArtBF_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDMensajeArtBF_Level_DetailSdt");
        this.f11553l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDMensajeArtBF_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDMensajeArtBF_Level_DetailSdt");
        this.f11553l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtprodbuenfin", this.f11546e, false, false);
        h2.p pVar = this.f11553l;
        if (pVar != null) {
            AddObjectProperty("Sdtprodbuenfin", pVar, false, false);
        }
        AddObjectProperty("Strmensaje", this.f11551j, false, false);
        AddObjectProperty("Totalcuenta", d0.ltrim(d0.strNoRound(this.f11545d, 18, 2)), false, false);
        AddObjectProperty("Formatoseleccionado", this.f11552k, false, false);
        AddObjectProperty("Gxdynprop", this.f11547f, false, false);
    }
}
