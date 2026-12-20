package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdPromoClientev3_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f15472o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15473a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15474b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15475c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15476d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15477e;

    /* renamed from: f, reason: collision with root package name */
    protected long f15478f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15479g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15480h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15481i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15482j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15483k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15484l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15485m;

    /* renamed from: n, reason: collision with root package name */
    protected SdtsdtPromocionCliente f15486n;

    public SdtsdPromoClientev3_Level_DetailSdt() {
        this(new u0(SdtsdPromoClientev3_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15472o.get(str);
    }

    public short getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Change_page_grid() {
        return this.f15474b;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Cpanel_origen() {
        return this.f15484l;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Gxdynprop() {
        return this.f15479g;
    }

    @k0
    public String getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Imgcerrarpromo() {
        return this.f15485m;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Imgcerrarpromo_gxi() {
        return this.f15483k;
    }

    public short getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Promo() {
        return this.f15475c;
    }

    public SdtsdtPromocionCliente getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Promocioncliente() {
        if (this.f15486n == null) {
            this.f15486n = new SdtsdtPromocionCliente(this.remoteHandle, this.context);
        }
        this.f15473a = (byte) 0;
        return this.f15486n;
    }

    public boolean getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Promocioncliente_IsNull() {
        return this.f15486n == null;
    }

    public long getgxTv_SdtsdPromoClientev3_Level_DetailSdt_Timer() {
        return this.f15478f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15482j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15485m = "";
        this.f15473a = (byte) 1;
        this.f15483k = "";
        this.f15484l = "";
        this.f15479g = "";
        this.f15480h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15482j = false;
        this.f15480h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15477e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15480h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15476d = (short) 0;
                this.f15481i = false;
                if (d0.strcmp2(jVar.h0(), "Imgcerrarpromo")) {
                    this.f15485m = jVar.m0();
                    this.f15481i = true;
                    if (t02 > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgcerrarpromo_GXI")) {
                    this.f15483k = jVar.m0();
                    this.f15481i = true;
                    if (t02 > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer")) {
                    this.f15478f = getnumericvalue(jVar.m0());
                    this.f15481i = true;
                    if (t02 > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cpanel_origen")) {
                    this.f15484l = jVar.m0();
                    this.f15481i = true;
                    if (t02 > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Change_page_grid")) {
                    this.f15474b = (short) getnumericvalue(jVar.m0());
                    this.f15481i = true;
                    if (t02 > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promo")) {
                    this.f15475c = (short) getnumericvalue(jVar.m0());
                    this.f15481i = true;
                    if (t02 > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promocioncliente")) {
                    if (this.f15486n == null) {
                        this.f15486n = new SdtsdtPromocionCliente(this.remoteHandle, this.context);
                    }
                    short readxml = this.f15486n.readxml(jVar, "Promocioncliente");
                    this.f15481i = true;
                    if (readxml > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15479g = jVar.m0();
                    this.f15481i = true;
                    if (t02 > 0) {
                        this.f15476d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15481i) {
                    this.f15476d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15477e = (short) (this.f15477e + 1);
                if (this.f15476d == 0 || this.f15482j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15480h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15477e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f15485m;
        dVar.b("Imgcerrarpromo", (str == null || str.length() != 0) ? d0.trim(this.f15485m) : h2.r.b(this.f15483k));
        dVar.b("Timer", d0.trim(d0.str(this.f15478f, 10, 0)));
        dVar.b("Cpanel_origen", d0.trim(this.f15484l));
        dVar.b("Change_page_grid", d0.trim(d0.str(this.f15474b, 4, 0)));
        dVar.b("Promo", d0.trim(d0.str(this.f15475c, 4, 0)));
        b2.d j10 = b2.a.f5233a.j("", "sdtPromocionCliente", dVar);
        SdtsdtPromocionCliente sdtsdtPromocionCliente = this.f15486n;
        if (sdtsdtPromocionCliente != null) {
            sdtsdtPromocionCliente.sdttoentity(j10);
        }
        dVar.b("Promocioncliente", j10);
        dVar.b("Gxdynprop", d0.trim(this.f15479g));
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Change_page_grid(short s10) {
        this.f15473a = (byte) 0;
        this.f15474b = s10;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Cpanel_origen(String str) {
        this.f15473a = (byte) 0;
        this.f15484l = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Gxdynprop(String str) {
        this.f15473a = (byte) 0;
        this.f15479g = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Imgcerrarpromo(String str) {
        this.f15473a = (byte) 0;
        this.f15485m = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Imgcerrarpromo_gxi(String str) {
        this.f15473a = (byte) 0;
        this.f15483k = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Promo(short s10) {
        this.f15473a = (byte) 0;
        this.f15475c = s10;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Promocioncliente(SdtsdtPromocionCliente sdtsdtPromocionCliente) {
        this.f15473a = (byte) 0;
        this.f15486n = sdtsdtPromocionCliente;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Promocioncliente_SetNull() {
        this.f15486n = null;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_DetailSdt_Timer(long j10) {
        this.f15473a = (byte) 0;
        this.f15478f = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdPromoClientev3_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Imgcerrarpromo", this.f15485m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgcerrarpromo_GXI", this.f15483k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer", d0.trim(d0.str(this.f15478f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cpanel_origen", this.f15484l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Change_page_grid", d0.trim(d0.str(this.f15474b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promo", d0.trim(d0.str(this.f15475c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15486n != null) {
            this.f15486n.writexml(kVar, "Promocioncliente", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f15479g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtsdPromoClientev3_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdPromoClientev3_Level_DetailSdt");
        this.f15486n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdPromoClientev3_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtsdPromoClientev3_Level_DetailSdt");
        this.f15486n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Imgcerrarpromo", this.f15485m, false, false);
        AddObjectProperty("Imgcerrarpromo_GXI", this.f15483k, false, false);
        AddObjectProperty("Timer", Long.valueOf(this.f15478f), false, false);
        AddObjectProperty("Cpanel_origen", this.f15484l, false, false);
        AddObjectProperty("Change_page_grid", Short.valueOf(this.f15474b), false, false);
        AddObjectProperty("Promo", Short.valueOf(this.f15475c), false, false);
        SdtsdtPromocionCliente sdtsdtPromocionCliente = this.f15486n;
        if (sdtsdtPromocionCliente != null) {
            AddObjectProperty("Promocioncliente", sdtsdtPromocionCliente, false, false);
        }
        AddObjectProperty("Gxdynprop", this.f15479g, false, false);
    }
}
