package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones_regaloXporYItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f13435m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13436a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13437b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13438c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13439d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13440e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13441f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13442g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13443h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13444i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13445j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13446k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13447l;

    public SdtSDTPromociones_regaloXporYItem() {
        this(new u0(SdtSDTPromociones_regaloXporYItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13435m.get(str);
    }

    public BigDecimal getgxTv_SdtSDTPromociones_regaloXporYItem_Cantidad() {
        return this.f13440e;
    }

    public String getgxTv_SdtSDTPromociones_regaloXporYItem_Descripcion() {
        return this.f13446k;
    }

    public long getgxTv_SdtSDTPromociones_regaloXporYItem_Folio() {
        return this.f13439d;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_regaloXporYItem_Precioregular() {
        return this.f13441f;
    }

    public String getgxTv_SdtSDTPromociones_regaloXporYItem_Promocartulina() {
        return this.f13447l;
    }

    public String getgxTv_SdtSDTPromociones_regaloXporYItem_Upc() {
        return this.f13445j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13444i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13445j = "";
        this.f13436a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f13440e = bigDecimal;
        this.f13446k = "";
        this.f13447l = "";
        this.f13441f = bigDecimal;
        this.f13442g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13444i = false;
        this.f13442g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13438c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13442g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13437b = (short) 0;
                this.f13443h = false;
                if (d0.strcmp2(jVar.h0(), "upc")) {
                    this.f13445j = jVar.m0();
                    this.f13443h = true;
                    if (t02 > 0) {
                        this.f13437b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "folio")) {
                    this.f13439d = getnumericvalue(jVar.m0());
                    this.f13443h = true;
                    if (t02 > 0) {
                        this.f13437b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantidad")) {
                    this.f13440e = h2.k.f(jVar.m0());
                    this.f13443h = true;
                    if (t02 > 0) {
                        this.f13437b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f13446k = jVar.m0();
                    this.f13443h = true;
                    if (t02 > 0) {
                        this.f13437b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promoCartulina")) {
                    this.f13447l = jVar.m0();
                    this.f13443h = true;
                    if (t02 > 0) {
                        this.f13437b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "precioRegular")) {
                    this.f13441f = h2.k.f(jVar.m0());
                    this.f13443h = true;
                    if (t02 > 0) {
                        this.f13437b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13443h) {
                    this.f13437b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13438c = (short) (this.f13438c + 1);
                if (this.f13437b == 0 || this.f13444i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13442g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13438c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_regaloXporYItem_Cantidad(BigDecimal bigDecimal) {
        this.f13436a = (byte) 0;
        this.f13440e = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_regaloXporYItem_Descripcion(String str) {
        this.f13436a = (byte) 0;
        this.f13446k = str;
    }

    public void setgxTv_SdtSDTPromociones_regaloXporYItem_Folio(long j10) {
        this.f13436a = (byte) 0;
        this.f13439d = j10;
    }

    public void setgxTv_SdtSDTPromociones_regaloXporYItem_Precioregular(BigDecimal bigDecimal) {
        this.f13436a = (byte) 0;
        this.f13441f = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_regaloXporYItem_Promocartulina(String str) {
        this.f13436a = (byte) 0;
        this.f13447l = str;
    }

    public void setgxTv_SdtSDTPromociones_regaloXporYItem_Upc(String str) {
        this.f13436a = (byte) 0;
        this.f13445j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones.regaloXporYItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("upc", this.f13445j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("folio", d0.trim(d0.str(this.f13439d, 12, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantidad", d0.trim(d0.strNoRound(this.f13440e, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f13446k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promoCartulina", this.f13447l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("precioRegular", d0.trim(d0.strNoRound(this.f13441f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPromociones_regaloXporYItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones_regaloXporYItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPromociones_regaloXporYItem(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones_regaloXporYItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("upc", this.f13445j, false, false);
        AddObjectProperty("folio", Long.valueOf(this.f13439d), false, false);
        AddObjectProperty("cantidad", this.f13440e, false, false);
        AddObjectProperty("descripcion", this.f13446k, false, false);
        AddObjectProperty("promoCartulina", this.f13447l, false, false);
        AddObjectProperty("precioRegular", d0.ltrim(d0.strNoRound(this.f13441f, 18, 2)), false, false);
    }
}
