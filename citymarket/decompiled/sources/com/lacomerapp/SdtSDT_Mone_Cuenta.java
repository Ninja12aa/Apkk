package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Cuenta extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f14280l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14281a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14282b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14283c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14284d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14285e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14286f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14287g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14288h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14289i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14290j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14291k;

    public SdtSDT_Mone_Cuenta() {
        this(new u0(SdtSDT_Mone_Cuenta.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14280l.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Cuenta_Cuentaemail() {
        return this.f14291k;
    }

    public byte getgxTv_SdtSDT_Mone_Cuenta_Cuentafavorito() {
        return this.f14282b;
    }

    public String getgxTv_SdtSDT_Mone_Cuenta_Cuentamonedero() {
        return this.f14290j;
    }

    public String getgxTv_SdtSDT_Mone_Cuenta_Cuentanombre() {
        return this.f14285e;
    }

    public String getgxTv_SdtSDT_Mone_Cuenta_Cuentastatus() {
        return this.f14286f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14289i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14290j = "";
        this.f14281a = (byte) 1;
        this.f14291k = "";
        this.f14285e = "";
        this.f14286f = "";
        this.f14287g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14289i = false;
        this.f14287g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14284d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14287g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14283c = (short) 0;
                this.f14288h = false;
                if (d0.strcmp2(jVar.h0(), "CuentaMonedero")) {
                    this.f14290j = jVar.m0();
                    this.f14288h = true;
                    if (t02 > 0) {
                        this.f14283c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaEmail")) {
                    this.f14291k = jVar.m0();
                    this.f14288h = true;
                    if (t02 > 0) {
                        this.f14283c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaNombre")) {
                    this.f14285e = jVar.m0();
                    this.f14288h = true;
                    if (t02 > 0) {
                        this.f14283c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaStatus")) {
                    this.f14286f = jVar.m0();
                    this.f14288h = true;
                    if (t02 > 0) {
                        this.f14283c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CuentaFavorito")) {
                    this.f14282b = (byte) getnumericvalue(jVar.m0());
                    this.f14288h = true;
                    if (t02 > 0) {
                        this.f14283c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14288h) {
                    this.f14283c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14284d = (short) (this.f14284d + 1);
                if (this.f14283c == 0 || this.f14289i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14287g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14284d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("CuentaMonedero", d0.trim(this.f14290j));
        dVar.b("CuentaEmail", d0.trim(this.f14291k));
        dVar.b("CuentaNombre", d0.trim(this.f14285e));
        dVar.b("CuentaStatus", d0.trim(this.f14286f));
        dVar.b("CuentaFavorito", d0.trim(d0.str(this.f14282b, 1, 0)));
    }

    public void setgxTv_SdtSDT_Mone_Cuenta_Cuentaemail(String str) {
        this.f14281a = (byte) 0;
        this.f14291k = str;
    }

    public void setgxTv_SdtSDT_Mone_Cuenta_Cuentafavorito(byte b10) {
        this.f14281a = (byte) 0;
        this.f14282b = b10;
    }

    public void setgxTv_SdtSDT_Mone_Cuenta_Cuentamonedero(String str) {
        this.f14281a = (byte) 0;
        this.f14290j = str;
    }

    public void setgxTv_SdtSDT_Mone_Cuenta_Cuentanombre(String str) {
        this.f14281a = (byte) 0;
        this.f14285e = str;
    }

    public void setgxTv_SdtSDT_Mone_Cuenta_Cuentastatus(String str) {
        this.f14281a = (byte) 0;
        this.f14286f = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Cuenta";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("CuentaMonedero", this.f14290j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaEmail", this.f14291k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaNombre", this.f14285e);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaStatus", this.f14286f);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CuentaFavorito", d0.trim(d0.str(this.f14282b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Cuenta(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Cuenta");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Cuenta(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Cuenta");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("CuentaMonedero", this.f14290j, false, false);
        AddObjectProperty("CuentaEmail", this.f14291k, false, false);
        AddObjectProperty("CuentaNombre", this.f14285e, false, false);
        AddObjectProperty("CuentaStatus", this.f14286f, false, false);
        AddObjectProperty("CuentaFavorito", Byte.valueOf(this.f14282b), false, false);
    }
}
