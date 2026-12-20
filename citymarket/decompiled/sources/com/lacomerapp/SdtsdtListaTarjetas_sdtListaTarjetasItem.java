package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtListaTarjetas_sdtListaTarjetasItem extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f16068n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16069a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16070b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16071c;

    /* renamed from: d, reason: collision with root package name */
    protected int f16072d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16073e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16074f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16075g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16076h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16077i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16078j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16079k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16080l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16081m;

    public SdtsdtListaTarjetas_sdtListaTarjetasItem() {
        this(new u0(SdtsdtListaTarjetas_sdtListaTarjetasItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16068n.get(str);
    }

    public BigDecimal getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Clieid() {
        return this.f16074f;
    }

    public BigDecimal getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Idtipo() {
        return this.f16073e;
    }

    public String getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Notarjeta() {
        return this.f16081m;
    }

    public int getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tarjetaid() {
        return this.f16072d;
    }

    public String getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tipo() {
        return this.f16079k;
    }

    public String getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Titular() {
        return this.f16080l;
    }

    public String getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Token() {
        return this.f16078j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16077i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16069a = (byte) 1;
        this.f16078j = "";
        this.f16079k = "";
        this.f16080l = "";
        this.f16081m = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16073e = bigDecimal;
        this.f16074f = bigDecimal;
        this.f16075g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16077i = false;
        this.f16075g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16071c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16075g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16070b = (short) 0;
                this.f16076h = false;
                if (d0.strcmp2(jVar.h0(), "tarjetaId")) {
                    this.f16072d = (int) getnumericvalue(jVar.m0());
                    this.f16076h = true;
                    if (t02 > 0) {
                        this.f16070b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f16078j = jVar.m0();
                    this.f16076h = true;
                    if (t02 > 0) {
                        this.f16070b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f16079k = jVar.m0();
                    this.f16076h = true;
                    if (t02 > 0) {
                        this.f16070b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titular")) {
                    this.f16080l = jVar.m0();
                    this.f16076h = true;
                    if (t02 > 0) {
                        this.f16070b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f16081m = jVar.m0();
                    this.f16076h = true;
                    if (t02 > 0) {
                        this.f16070b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipo")) {
                    this.f16073e = h2.k.f(jVar.m0());
                    this.f16076h = true;
                    if (t02 > 0) {
                        this.f16070b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f16074f = h2.k.f(jVar.m0());
                    this.f16076h = true;
                    if (t02 > 0) {
                        this.f16070b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16076h) {
                    this.f16070b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16071c = (short) (this.f16071c + 1);
                if (this.f16070b == 0 || this.f16077i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16075g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16071c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tarjetaId", d0.trim(d0.str(this.f16072d, 8, 0)));
        dVar.b("token", d0.trim(this.f16078j));
        dVar.b("tipo", d0.trim(this.f16079k));
        dVar.b("titular", d0.trim(this.f16080l));
        dVar.b("noTarjeta", d0.trim(this.f16081m));
        dVar.b("idTipo", d0.trim(d0.str(this.f16073e, 10, 5)));
        dVar.b("clieId", d0.trim(d0.str(this.f16074f, 10, 5)));
    }

    public void setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Clieid(BigDecimal bigDecimal) {
        this.f16069a = (byte) 0;
        this.f16074f = bigDecimal;
    }

    public void setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Idtipo(BigDecimal bigDecimal) {
        this.f16069a = (byte) 0;
        this.f16073e = bigDecimal;
    }

    public void setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Notarjeta(String str) {
        this.f16069a = (byte) 0;
        this.f16081m = str;
    }

    public void setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tarjetaid(int i10) {
        this.f16069a = (byte) 0;
        this.f16072d = i10;
    }

    public void setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tipo(String str) {
        this.f16069a = (byte) 0;
        this.f16079k = str;
    }

    public void setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Titular(String str) {
        this.f16069a = (byte) 0;
        this.f16080l = str;
    }

    public void setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Token(String str) {
        this.f16069a = (byte) 0;
        this.f16078j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtListaTarjetas.sdtListaTarjetasItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tarjetaId", d0.trim(d0.str(this.f16072d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f16078j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", this.f16079k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titular", this.f16080l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f16081m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipo", d0.trim(d0.strNoRound(this.f16073e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.strNoRound(this.f16074f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtListaTarjetas_sdtListaTarjetasItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtListaTarjetas_sdtListaTarjetasItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtListaTarjetas_sdtListaTarjetasItem(u0 u0Var) {
        super(u0Var, "SdtsdtListaTarjetas_sdtListaTarjetasItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tarjetaId", Integer.valueOf(this.f16072d), false, false);
        AddObjectProperty("token", this.f16078j, false, false);
        AddObjectProperty("tipo", this.f16079k, false, false);
        AddObjectProperty("titular", this.f16080l, false, false);
        AddObjectProperty("noTarjeta", this.f16081m, false, false);
        AddObjectProperty("idTipo", this.f16073e, false, false);
        AddObjectProperty("clieId", this.f16074f, false, false);
    }
}
