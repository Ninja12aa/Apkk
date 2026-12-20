package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTCombinadoPaypal extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12396m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12397a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12398b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12399c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12400d;

    /* renamed from: e, reason: collision with root package name */
    protected int f12401e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12402f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f12403g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12404h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12405i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f12406j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12407k;

    /* renamed from: l, reason: collision with root package name */
    protected h2.p f12408l;

    public SdtSDTCombinadoPaypal() {
        this(new u0(SdtSDTCombinadoPaypal.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12396m.get(str);
    }

    public h2.p getgxTv_SdtSDTCombinadoPaypal_Paymentlist() {
        if (this.f12408l == null) {
            this.f12408l = new h2.p(SdtSDTCombinadoPaypal_paymentListItem.class, "SDTCombinadoPaypal.paymentListItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12398b = (byte) 0;
        this.f12397a = (byte) 0;
        return this.f12408l;
    }

    public boolean getgxTv_SdtSDTCombinadoPaypal_Paymentlist_IsNull() {
        return this.f12408l == null;
    }

    public byte getgxTv_SdtSDTCombinadoPaypal_Paymentlist_N() {
        return this.f12398b;
    }

    public long getgxTv_SdtSDTCombinadoPaypal_Pediid() {
        return this.f12402f;
    }

    public String getgxTv_SdtSDTCombinadoPaypal_Promociones() {
        return this.f12407k;
    }

    public int getgxTv_SdtSDTCombinadoPaypal_Succid() {
        return this.f12401e;
    }

    public BigDecimal getgxTv_SdtSDTCombinadoPaypal_Totprevcupon() {
        return this.f12403g;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12406j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12397a = (byte) 1;
        this.f12403g = h2.k.f28513a;
        this.f12407k = "";
        this.f12398b = (byte) 1;
        this.f12404h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12406j = false;
        this.f12404h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12400d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12404h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12399c = (short) 0;
                this.f12405i = false;
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f12402f = getnumericvalue(jVar.m0());
                    this.f12405i = true;
                    if (t02 > 0) {
                        this.f12399c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f12401e = (int) getnumericvalue(jVar.m0());
                    this.f12405i = true;
                    if (t02 > 0) {
                        this.f12399c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totPrevCupon")) {
                    this.f12403g = h2.k.f(jVar.m0());
                    this.f12405i = true;
                    if (t02 > 0) {
                        this.f12399c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promociones")) {
                    this.f12407k = jVar.m0();
                    this.f12405i = true;
                    if (t02 > 0) {
                        this.f12399c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "paymentList")) {
                    if (this.f12408l == null) {
                        this.f12408l = new h2.p(SdtSDTCombinadoPaypal_paymentListItem.class, "SDTCombinadoPaypal.paymentListItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12408l.T(jVar, "paymentList", "paymentListItem");
                    }
                    this.f12405i = true;
                    if (t02 > 0) {
                        this.f12399c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "paymentList")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12405i) {
                    this.f12399c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12400d = (short) (this.f12400d + 1);
                if (this.f12399c == 0 || this.f12406j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12404h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12400d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_Paymentlist(h2.p pVar) {
        this.f12398b = (byte) 0;
        this.f12397a = (byte) 0;
        this.f12408l = pVar;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_Paymentlist_SetNull() {
        this.f12398b = (byte) 1;
        this.f12408l = null;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_Pediid(long j10) {
        this.f12397a = (byte) 0;
        this.f12402f = j10;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_Promociones(String str) {
        this.f12397a = (byte) 0;
        this.f12407k = str;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_Succid(int i10) {
        this.f12397a = (byte) 0;
        this.f12401e = i10;
    }

    public void setgxTv_SdtSDTCombinadoPaypal_Totprevcupon(BigDecimal bigDecimal) {
        this.f12397a = (byte) 0;
        this.f12403g = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTCombinadoPaypal";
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
        kVar.s("pediId", d0.trim(d0.str(this.f12402f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f12401e, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totPrevCupon", d0.trim(d0.strNoRound(this.f12403g, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promociones", this.f12407k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12408l != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12408l.f0(kVar, "paymentList", str3, "paymentListItem", str3);
        }
        kVar.t();
    }

    public SdtSDTCombinadoPaypal(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTCombinadoPaypal");
        this.f12408l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTCombinadoPaypal(u0 u0Var) {
        super(u0Var, "SdtSDTCombinadoPaypal");
        this.f12408l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pediId", Long.valueOf(this.f12402f), false, false);
        AddObjectProperty("succId", Integer.valueOf(this.f12401e), false, false);
        AddObjectProperty("totPrevCupon", d0.ltrim(d0.strNoRound(this.f12403g, 18, 2)), false, false);
        AddObjectProperty("promociones", this.f12407k, false, false);
        h2.p pVar = this.f12408l;
        if (pVar != null) {
            AddObjectProperty("paymentList", pVar, false, false);
        }
    }
}
