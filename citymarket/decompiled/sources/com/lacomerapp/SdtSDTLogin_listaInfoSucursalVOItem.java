package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTLogin_listaInfoSucursalVOItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13088k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13089a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13090b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13091c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13092d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13093e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13094f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13095g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13096h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13097i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13098j;

    public SdtSDTLogin_listaInfoSucursalVOItem() {
        this(new u0(SdtSDTLogin_listaInfoSucursalVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13088k.get(str);
    }

    public BigDecimal getgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Costserv() {
        return this.f13094f;
    }

    public String getgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Succdesc() {
        return this.f13098j;
    }

    public long getgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Succid() {
        return this.f13092d;
    }

    public long getgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Succidvirtual() {
        return this.f13093e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13097i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13089a = (byte) 1;
        this.f13098j = "";
        this.f13094f = h2.k.f28513a;
        this.f13095g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13097i = false;
        this.f13095g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13091c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13095g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13090b = (short) 0;
                this.f13096h = false;
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f13092d = getnumericvalue(jVar.m0());
                    this.f13096h = true;
                    if (t02 > 0) {
                        this.f13090b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f13093e = getnumericvalue(jVar.m0());
                    this.f13096h = true;
                    if (t02 > 0) {
                        this.f13090b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDesc")) {
                    this.f13098j = jVar.m0();
                    this.f13096h = true;
                    if (t02 > 0) {
                        this.f13090b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "costServ")) {
                    this.f13094f = h2.k.f(jVar.m0());
                    this.f13096h = true;
                    if (t02 > 0) {
                        this.f13090b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13096h) {
                    this.f13090b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13091c = (short) (this.f13091c + 1);
                if (this.f13090b == 0 || this.f13097i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13095g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13091c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Costserv(BigDecimal bigDecimal) {
        this.f13089a = (byte) 0;
        this.f13094f = bigDecimal;
    }

    public void setgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Succdesc(String str) {
        this.f13089a = (byte) 0;
        this.f13098j = str;
    }

    public void setgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Succid(long j10) {
        this.f13089a = (byte) 0;
        this.f13092d = j10;
    }

    public void setgxTv_SdtSDTLogin_listaInfoSucursalVOItem_Succidvirtual(long j10) {
        this.f13089a = (byte) 0;
        this.f13093e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTLogin.listaInfoSucursalVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("succId", d0.trim(d0.str(this.f13092d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f13093e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDesc", this.f13098j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("costServ", d0.trim(d0.strNoRound(this.f13094f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTLogin_listaInfoSucursalVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTLogin_listaInfoSucursalVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTLogin_listaInfoSucursalVOItem(u0 u0Var) {
        super(u0Var, "SdtSDTLogin_listaInfoSucursalVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("succId", Long.valueOf(this.f13092d), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f13093e), false, false);
        AddObjectProperty("succDesc", this.f13098j, false, false);
        AddObjectProperty("costServ", this.f13094f, false, false);
    }
}
