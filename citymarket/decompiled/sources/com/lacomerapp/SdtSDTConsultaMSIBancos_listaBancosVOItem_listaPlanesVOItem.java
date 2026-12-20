package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12476k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12477a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12478b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12479c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f12480d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12481e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12482f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12483g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12484h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12485i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12486j;

    public SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem() {
        this(new u0(SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12476k.get(str);
    }

    public String getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Plandes() {
        return this.f12486j;
    }

    public BigDecimal getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planid() {
        return this.f12481e;
    }

    public BigDecimal getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planmes() {
        return this.f12480d;
    }

    public String getgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planmsiid() {
        return this.f12485i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12485i = "";
        this.f12477a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12480d = bigDecimal;
        this.f12481e = bigDecimal;
        this.f12486j = "";
        this.f12482f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12484h = false;
        this.f12482f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12479c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12482f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12478b = (short) 0;
                this.f12483g = false;
                if (d0.strcmp2(jVar.h0(), "planMsiId")) {
                    this.f12485i = jVar.m0();
                    this.f12483g = true;
                    if (t02 > 0) {
                        this.f12478b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planMes")) {
                    this.f12480d = h2.k.f(jVar.m0());
                    this.f12483g = true;
                    if (t02 > 0) {
                        this.f12478b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planId")) {
                    this.f12481e = h2.k.f(jVar.m0());
                    this.f12483g = true;
                    if (t02 > 0) {
                        this.f12478b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "planDes")) {
                    this.f12486j = jVar.m0();
                    this.f12483g = true;
                    if (t02 > 0) {
                        this.f12478b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12483g) {
                    this.f12478b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12479c = (short) (this.f12479c + 1);
                if (this.f12478b == 0 || this.f12484h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12482f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12479c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Plandes(String str) {
        this.f12477a = (byte) 0;
        this.f12486j = str;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planid(BigDecimal bigDecimal) {
        this.f12477a = (byte) 0;
        this.f12481e = bigDecimal;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planmes(BigDecimal bigDecimal) {
        this.f12477a = (byte) 0;
        this.f12480d = bigDecimal;
    }

    public void setgxTv_SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem_Planmsiid(String str) {
        this.f12477a = (byte) 0;
        this.f12485i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTConsultaMSIBancos.listaBancosVOItem.listaPlanesVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("planMsiId", this.f12485i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planMes", d0.trim(d0.strNoRound(this.f12480d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planId", d0.trim(d0.strNoRound(this.f12481e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("planDes", this.f12486j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem(u0 u0Var) {
        super(u0Var, "SdtSDTConsultaMSIBancos_listaBancosVOItem_listaPlanesVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("planMsiId", this.f12485i, false, false);
        AddObjectProperty("planMes", this.f12480d, false, false);
        AddObjectProperty("planId", this.f12481e, false, false);
        AddObjectProperty("planDes", this.f12486j, false, false);
    }
}
