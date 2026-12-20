package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_Saldo_listaSaldosItem extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f14389q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14390a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14391b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14392c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f14393d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f14394e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f14395f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f14396g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f14397h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14398i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14399j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f14400k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14401l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14402m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14403n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14404o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14405p;

    public SdtSDT_Mone_Response_Saldo_listaSaldosItem() {
        this(new u0(SdtSDT_Mone_Response_Saldo_listaSaldosItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14389q.get(str);
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Activa() {
        return this.f14396g;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Canjeactivo() {
        return this.f14393d;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Casilla() {
        return this.f14394e;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Descripcion() {
        return this.f14403n;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Numero() {
        return this.f14397h;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Saldopromo() {
        return this.f14395f;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivafin() {
        return this.f14401l;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivaini() {
        return this.f14402m;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjefin() {
        return this.f14404o;
    }

    public String getgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjeini() {
        return this.f14405p;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f14393d = bigDecimal;
        this.f14390a = (byte) 1;
        this.f14401l = "";
        this.f14402m = "";
        this.f14394e = bigDecimal;
        this.f14403n = "";
        this.f14404o = "";
        this.f14395f = bigDecimal;
        this.f14405p = "";
        this.f14396g = bigDecimal;
        this.f14397h = bigDecimal;
        this.f14398i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14400k = false;
        this.f14398i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14392c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14398i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14391b = (short) 0;
                this.f14399j = false;
                if (d0.strcmp2(jVar.h0(), "canjeActivo")) {
                    this.f14393d = h2.k.f(jVar.m0());
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigActivaFin")) {
                    this.f14401l = jVar.m0();
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigActivaIni")) {
                    this.f14402m = jVar.m0();
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "casilla")) {
                    this.f14394e = h2.k.f(jVar.m0());
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f14403n = jVar.m0();
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigCanjeFin")) {
                    this.f14404o = jVar.m0();
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "saldoPromo")) {
                    this.f14395f = h2.k.f(jVar.m0());
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigCanjeIni")) {
                    this.f14405p = jVar.m0();
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "activa")) {
                    this.f14396g = h2.k.f(jVar.m0());
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numero")) {
                    this.f14397h = h2.k.f(jVar.m0());
                    this.f14399j = true;
                    if (t02 > 0) {
                        this.f14391b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14399j) {
                    this.f14391b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14392c = (short) (this.f14392c + 1);
                if (this.f14391b == 0 || this.f14400k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14398i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14392c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Activa(BigDecimal bigDecimal) {
        this.f14390a = (byte) 0;
        this.f14396g = bigDecimal;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Canjeactivo(BigDecimal bigDecimal) {
        this.f14390a = (byte) 0;
        this.f14393d = bigDecimal;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Casilla(BigDecimal bigDecimal) {
        this.f14390a = (byte) 0;
        this.f14394e = bigDecimal;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Descripcion(String str) {
        this.f14390a = (byte) 0;
        this.f14403n = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Numero(BigDecimal bigDecimal) {
        this.f14390a = (byte) 0;
        this.f14397h = bigDecimal;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Saldopromo(BigDecimal bigDecimal) {
        this.f14390a = (byte) 0;
        this.f14395f = bigDecimal;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivafin(String str) {
        this.f14390a = (byte) 0;
        this.f14401l = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigactivaini(String str) {
        this.f14390a = (byte) 0;
        this.f14402m = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjefin(String str) {
        this.f14390a = (byte) 0;
        this.f14404o = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_Saldo_listaSaldosItem_Vigcanjeini(String str) {
        this.f14390a = (byte) 0;
        this.f14405p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_Saldo.listaSaldosItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("canjeActivo", d0.trim(d0.strNoRound(this.f14393d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("vigActivaFin", this.f14401l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("vigActivaIni", this.f14402m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("casilla", d0.trim(d0.strNoRound(this.f14394e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f14403n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("vigCanjeFin", this.f14404o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("saldoPromo", d0.trim(d0.strNoRound(this.f14395f, 12, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("vigCanjeIni", this.f14405p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("activa", d0.trim(d0.strNoRound(this.f14396g, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numero", d0.trim(d0.strNoRound(this.f14397h, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_Saldo_listaSaldosItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_Saldo_listaSaldosItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Response_Saldo_listaSaldosItem(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_Saldo_listaSaldosItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("canjeActivo", this.f14393d, false, false);
        AddObjectProperty("vigActivaFin", this.f14401l, false, false);
        AddObjectProperty("vigActivaIni", this.f14402m, false, false);
        AddObjectProperty("casilla", this.f14394e, false, false);
        AddObjectProperty("descripcion", this.f14403n, false, false);
        AddObjectProperty("vigCanjeFin", this.f14404o, false, false);
        AddObjectProperty("saldoPromo", this.f14395f, false, false);
        AddObjectProperty("vigCanjeIni", this.f14405p, false, false);
        AddObjectProperty("activa", this.f14396g, false, false);
        AddObjectProperty("numero", this.f14397h, false, false);
    }
}
