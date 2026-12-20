package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_ConsultaTarjeta extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f14346l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14347a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14348b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14349c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14350d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f14351e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f14352f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14353g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14354h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14355i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14356j;

    /* renamed from: k, reason: collision with root package name */
    protected h2.p f14357k;

    public SdtSDT_Mone_Response_ConsultaTarjeta() {
        this(new u0(SdtSDT_Mone_Response_ConsultaTarjeta.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14346l.get(str);
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Clieid() {
        return this.f14352f;
    }

    public h2.p getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Listatarjetasvo() {
        if (this.f14357k == null) {
            this.f14357k = new h2.p(SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem.class, "SDT_Mone_Response_ConsultaTarjeta.listaTarjetasVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14348b = (byte) 0;
        this.f14347a = (byte) 0;
        return this.f14357k;
    }

    public boolean getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Listatarjetasvo_IsNull() {
        return this.f14357k == null;
    }

    public byte getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Listatarjetasvo_N() {
        return this.f14348b;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Mensaje() {
        return this.f14356j;
    }

    public BigDecimal getgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Status() {
        return this.f14351e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f14351e = bigDecimal;
        this.f14347a = (byte) 1;
        this.f14348b = (byte) 1;
        this.f14356j = "";
        this.f14352f = bigDecimal;
        this.f14353g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14355i = false;
        this.f14353g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14350d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14353g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14349c = (short) 0;
                this.f14354h = false;
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f14351e = h2.k.f(jVar.m0());
                    this.f14354h = true;
                    if (t02 > 0) {
                        this.f14349c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "listaTarjetasVO")) {
                    if (this.f14357k == null) {
                        this.f14357k = new h2.p(SdtSDT_Mone_Response_ConsultaTarjeta_listaTarjetasVOItem.class, "SDT_Mone_Response_ConsultaTarjeta.listaTarjetasVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f14357k.T(jVar, "listaTarjetasVO", "listaTarjetasVOItem");
                    }
                    this.f14354h = true;
                    if (t02 > 0) {
                        this.f14349c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaTarjetasVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f14356j = jVar.m0();
                    this.f14354h = true;
                    if (t02 > 0) {
                        this.f14349c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f14352f = h2.k.f(jVar.m0());
                    this.f14354h = true;
                    if (t02 > 0) {
                        this.f14349c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14354h) {
                    this.f14349c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14350d = (short) (this.f14350d + 1);
                if (this.f14349c == 0 || this.f14355i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14353g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14350d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Clieid(BigDecimal bigDecimal) {
        this.f14347a = (byte) 0;
        this.f14352f = bigDecimal;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Listatarjetasvo(h2.p pVar) {
        this.f14348b = (byte) 0;
        this.f14347a = (byte) 0;
        this.f14357k = pVar;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Listatarjetasvo_SetNull() {
        this.f14348b = (byte) 1;
        this.f14357k = null;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Mensaje(String str) {
        this.f14347a = (byte) 0;
        this.f14356j = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaTarjeta_Status(BigDecimal bigDecimal) {
        this.f14347a = (byte) 0;
        this.f14351e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_ConsultaTarjeta";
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
        kVar.s("status", d0.trim(d0.strNoRound(this.f14351e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f14357k != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f14357k.f0(kVar, "listaTarjetasVO", str3, "listaTarjetasVOItem", str3);
        }
        kVar.s("mensaje", this.f14356j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.strNoRound(this.f14352f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_ConsultaTarjeta(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_ConsultaTarjeta");
        this.f14357k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Response_ConsultaTarjeta(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_ConsultaTarjeta");
        this.f14357k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("status", this.f14351e, false, false);
        h2.p pVar = this.f14357k;
        if (pVar != null) {
            AddObjectProperty("listaTarjetasVO", pVar, false, false);
        }
        AddObjectProperty("mensaje", this.f14356j, false, false);
        AddObjectProperty("clieId", this.f14352f, false, false);
    }
}
