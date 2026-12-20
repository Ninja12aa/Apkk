package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f16400o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16401a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16402b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16403c;

    /* renamed from: d, reason: collision with root package name */
    protected int f16404d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16405e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16406f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16407g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16408h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16409i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16410j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16411k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16412l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16413m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16414n;

    public SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem() {
        this(new u0(SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16400o.get(str);
    }

    public BigDecimal getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Clieid() {
        return this.f16406f;
    }

    public BigDecimal getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Idtipo() {
        return this.f16405e;
    }

    public String getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Notarjeta() {
        return this.f16413m;
    }

    public String getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Notarjetaformato() {
        return this.f16414n;
    }

    public int getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Tarjetaid() {
        return this.f16404d;
    }

    public String getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Tipo() {
        return this.f16411k;
    }

    public String getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Titular() {
        return this.f16412l;
    }

    public String getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Token() {
        return this.f16410j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16409i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16401a = (byte) 1;
        this.f16410j = "";
        this.f16411k = "";
        this.f16412l = "";
        this.f16413m = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16405e = bigDecimal;
        this.f16414n = "";
        this.f16406f = bigDecimal;
        this.f16407g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16409i = false;
        this.f16407g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16403c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16407g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16402b = (short) 0;
                this.f16408h = false;
                if (d0.strcmp2(jVar.h0(), "tarjetaId")) {
                    this.f16404d = (int) getnumericvalue(jVar.m0());
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f16410j = jVar.m0();
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f16411k = jVar.m0();
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titular")) {
                    this.f16412l = jVar.m0();
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f16413m = jVar.m0();
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipo")) {
                    this.f16405e = h2.k.f(jVar.m0());
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjetaFormato")) {
                    this.f16414n = jVar.m0();
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f16406f = h2.k.f(jVar.m0());
                    this.f16408h = true;
                    if (t02 > 0) {
                        this.f16402b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16408h) {
                    this.f16402b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16403c = (short) (this.f16403c + 1);
                if (this.f16402b == 0 || this.f16409i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16407g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16403c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Clieid(BigDecimal bigDecimal) {
        this.f16401a = (byte) 0;
        this.f16406f = bigDecimal;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Idtipo(BigDecimal bigDecimal) {
        this.f16401a = (byte) 0;
        this.f16405e = bigDecimal;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Notarjeta(String str) {
        this.f16401a = (byte) 0;
        this.f16413m = str;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Notarjetaformato(String str) {
        this.f16401a = (byte) 0;
        this.f16414n = str;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Tarjetaid(int i10) {
        this.f16401a = (byte) 0;
        this.f16404d = i10;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Tipo(String str) {
        this.f16401a = (byte) 0;
        this.f16411k = str;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Titular(String str) {
        this.f16401a = (byte) 0;
        this.f16412l = str;
    }

    public void setgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Token(String str) {
        this.f16401a = (byte) 0;
        this.f16410j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtTarjetasPorCliente.listaInfoTarjetaVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tarjetaId", d0.trim(d0.str(this.f16404d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f16410j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", this.f16411k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titular", this.f16412l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f16413m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipo", d0.trim(d0.strNoRound(this.f16405e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjetaFormato", this.f16414n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.strNoRound(this.f16406f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem(u0 u0Var) {
        super(u0Var, "SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tarjetaId", Integer.valueOf(this.f16404d), false, false);
        AddObjectProperty("token", this.f16410j, false, false);
        AddObjectProperty("tipo", this.f16411k, false, false);
        AddObjectProperty("titular", this.f16412l, false, false);
        AddObjectProperty("noTarjeta", this.f16413m, false, false);
        AddObjectProperty("idTipo", this.f16405e, false, false);
        AddObjectProperty("noTarjetaFormato", this.f16414n, false, false);
        AddObjectProperty("clieId", this.f16406f, false, false);
    }
}
