package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPromociones_beneficiosMonederoItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13386j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13387a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13388b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13389c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13390d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13391e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f13392f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13393g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13394h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13395i;

    public SdtSDTPromociones_beneficiosMonederoItem() {
        this(new u0(SdtSDTPromociones_beneficiosMonederoItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13386j.get(str);
    }

    public byte getgxTv_SdtSDTPromociones_beneficiosMonederoItem_Cotizacionestatus() {
        return this.f13387a;
    }

    public BigDecimal getgxTv_SdtSDTPromociones_beneficiosMonederoItem_Saldo() {
        return this.f13392f;
    }

    public short getgxTv_SdtSDTPromociones_beneficiosMonederoItem_Timbres() {
        return this.f13389c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13395i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13388b = (byte) 1;
        this.f13392f = h2.k.f28513a;
        this.f13393g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13395i = false;
        this.f13393g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13391e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13393g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13390d = (short) 0;
                this.f13394h = false;
                if (d0.strcmp2(jVar.h0(), "cotizacionEstatus")) {
                    this.f13387a = (byte) getnumericvalue(jVar.m0());
                    this.f13394h = true;
                    if (t02 > 0) {
                        this.f13390d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "saldo")) {
                    this.f13392f = h2.k.f(jVar.m0());
                    this.f13394h = true;
                    if (t02 > 0) {
                        this.f13390d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "timbres")) {
                    this.f13389c = (short) getnumericvalue(jVar.m0());
                    this.f13394h = true;
                    if (t02 > 0) {
                        this.f13390d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13394h) {
                    this.f13390d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13391e = (short) (this.f13391e + 1);
                if (this.f13390d == 0 || this.f13395i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13393g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13391e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPromociones_beneficiosMonederoItem_Cotizacionestatus(byte b10) {
        this.f13388b = (byte) 0;
        this.f13387a = b10;
    }

    public void setgxTv_SdtSDTPromociones_beneficiosMonederoItem_Saldo(BigDecimal bigDecimal) {
        this.f13388b = (byte) 0;
        this.f13392f = bigDecimal;
    }

    public void setgxTv_SdtSDTPromociones_beneficiosMonederoItem_Timbres(short s10) {
        this.f13388b = (byte) 0;
        this.f13389c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPromociones.beneficiosMonederoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("cotizacionEstatus", d0.trim(d0.str(this.f13387a, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("saldo", d0.trim(d0.strNoRound(this.f13392f, 8, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("timbres", d0.trim(d0.str(this.f13389c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPromociones_beneficiosMonederoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPromociones_beneficiosMonederoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPromociones_beneficiosMonederoItem(u0 u0Var) {
        super(u0Var, "SdtSDTPromociones_beneficiosMonederoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("cotizacionEstatus", Byte.valueOf(this.f13387a), false, false);
        AddObjectProperty("saldo", this.f13392f, false, false);
        AddObjectProperty("timbres", Short.valueOf(this.f13389c), false, false);
    }
}
