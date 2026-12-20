package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Saldo_Linea extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f14450o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14451a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14452b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f14453c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f14454d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f14455e;

    /* renamed from: f, reason: collision with root package name */
    protected short f14456f;

    /* renamed from: g, reason: collision with root package name */
    protected short f14457g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14458h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14459i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14460j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14461k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14462l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14463m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14464n;

    public SdtSDT_Mone_Saldo_Linea() {
        this(new u0(SdtSDT_Mone_Saldo_Linea.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDT_Mone_Saldo_Linea_Promocion(dVar.k("Promocion"));
        setgxTv_SdtSDT_Mone_Saldo_Linea_Saldo(dVar.k("Saldo"));
        setgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciapromocion(dVar.k("VigenciaPromocion"));
        setgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciacanje(dVar.k("VigenciaCanje"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14450o.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Linea_Promocion() {
        return this.f14461k;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Linea_Saldo() {
        return this.f14462l;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciacanje() {
        return this.f14464n;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciapromocion() {
        return this.f14463m;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14461k = "";
        this.f14451a = (byte) 1;
        this.f14452b = (byte) 1;
        this.f14462l = "";
        this.f14453c = (byte) 1;
        this.f14463m = "";
        this.f14454d = (byte) 1;
        this.f14464n = "";
        this.f14455e = (byte) 1;
        this.f14458h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14460j = false;
        this.f14458h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14457g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14458h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14456f = (short) 0;
                this.f14459i = false;
                if (d0.strcmp2(jVar.h0(), "Promocion")) {
                    this.f14461k = jVar.m0();
                    this.f14451a = (byte) 0;
                    this.f14459i = true;
                    if (t02 > 0) {
                        this.f14456f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Saldo")) {
                    this.f14462l = jVar.m0();
                    this.f14453c = (byte) 0;
                    this.f14459i = true;
                    if (t02 > 0) {
                        this.f14456f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VigenciaPromocion")) {
                    this.f14463m = jVar.m0();
                    this.f14454d = (byte) 0;
                    this.f14459i = true;
                    if (t02 > 0) {
                        this.f14456f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VigenciaCanje")) {
                    this.f14464n = jVar.m0();
                    this.f14455e = (byte) 0;
                    this.f14459i = true;
                    if (t02 > 0) {
                        this.f14456f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14459i) {
                    this.f14456f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14457g = (short) (this.f14457g + 1);
                if (this.f14456f == 0 || this.f14460j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14458h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14457g * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Promocion", d0.trim(this.f14461k));
        dVar.b("Saldo", d0.trim(this.f14462l));
        dVar.b("VigenciaPromocion", d0.trim(this.f14463m));
        dVar.b("VigenciaCanje", d0.trim(this.f14464n));
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Linea_Promocion(String str) {
        this.f14451a = (byte) 0;
        this.f14452b = (byte) 0;
        this.f14461k = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Linea_Saldo(String str) {
        this.f14453c = (byte) 0;
        this.f14452b = (byte) 0;
        this.f14462l = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciacanje(String str) {
        this.f14455e = (byte) 0;
        this.f14452b = (byte) 0;
        this.f14464n = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Linea_Vigenciapromocion(String str) {
        this.f14454d = (byte) 0;
        this.f14452b = (byte) 0;
        this.f14463m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Saldo_Linea";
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
        if (d0.strcmp("", this.f14461k) != 0 || this.f14451a != 1) {
            kVar.s("Promocion", this.f14461k);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14462l) != 0 || this.f14453c != 1) {
            kVar.s("Saldo", this.f14462l);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14463m) != 0 || this.f14454d != 1) {
            kVar.s("VigenciaPromocion", this.f14463m);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14464n) != 0 || this.f14455e != 1) {
            kVar.s("VigenciaCanje", this.f14464n);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.t();
    }

    public SdtSDT_Mone_Saldo_Linea(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Saldo_Linea");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Saldo_Linea(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Saldo_Linea");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Promocion", this.f14461k, false, false);
        AddObjectProperty("Saldo", this.f14462l, false, false);
        AddObjectProperty("VigenciaPromocion", this.f14463m, false, false);
        AddObjectProperty("VigenciaCanje", this.f14464n, false, false);
    }
}
