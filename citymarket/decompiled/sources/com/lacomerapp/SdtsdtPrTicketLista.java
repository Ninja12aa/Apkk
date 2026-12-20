package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPrTicketLista extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f16246m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16247a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16248b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16249c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16250d;

    /* renamed from: e, reason: collision with root package name */
    protected int f16251e;

    /* renamed from: f, reason: collision with root package name */
    protected int f16252f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16253g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16254h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16255i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16256j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16257k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16258l;

    public SdtsdtPrTicketLista() {
        this(new u0(SdtsdtPrTicketLista.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16246m.get(str);
    }

    public int getgxTv_SdtsdtPrTicketLista_Listaid() {
        return this.f16252f;
    }

    public String getgxTv_SdtsdtPrTicketLista_Nombrelista() {
        return this.f16257k;
    }

    public String getgxTv_SdtsdtPrTicketLista_Strclieid() {
        return this.f16256j;
    }

    public int getgxTv_SdtsdtPrTicketLista_Sucursalid() {
        return this.f16251e;
    }

    public String getgxTv_SdtsdtPrTicketLista_Ticketno() {
        return this.f16258l;
    }

    public short getgxTv_SdtsdtPrTicketLista_Tipoaccion() {
        return this.f16248b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16255i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16247a = (byte) 1;
        this.f16256j = "";
        this.f16257k = "";
        this.f16258l = "";
        this.f16253g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16255i = false;
        this.f16253g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16250d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16253g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16249c = (short) 0;
                this.f16254h = false;
                if (d0.strcmp2(jVar.h0(), "TipoAccion")) {
                    this.f16248b = (short) getnumericvalue(jVar.m0());
                    this.f16254h = true;
                    if (t02 > 0) {
                        this.f16249c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "strClieId")) {
                    this.f16256j = jVar.m0();
                    this.f16254h = true;
                    if (t02 > 0) {
                        this.f16249c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f16251e = (int) getnumericvalue(jVar.m0());
                    this.f16254h = true;
                    if (t02 > 0) {
                        this.f16249c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NombreLista")) {
                    this.f16257k = jVar.m0();
                    this.f16254h = true;
                    if (t02 > 0) {
                        this.f16249c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ListaId")) {
                    this.f16252f = (int) getnumericvalue(jVar.m0());
                    this.f16254h = true;
                    if (t02 > 0) {
                        this.f16249c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TicketNo")) {
                    this.f16258l = jVar.m0();
                    this.f16254h = true;
                    if (t02 > 0) {
                        this.f16249c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16254h) {
                    this.f16249c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16250d = (short) (this.f16250d + 1);
                if (this.f16249c == 0 || this.f16255i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16253g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16250d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtPrTicketLista_Listaid(int i10) {
        this.f16247a = (byte) 0;
        this.f16252f = i10;
    }

    public void setgxTv_SdtsdtPrTicketLista_Nombrelista(String str) {
        this.f16247a = (byte) 0;
        this.f16257k = str;
    }

    public void setgxTv_SdtsdtPrTicketLista_Strclieid(String str) {
        this.f16247a = (byte) 0;
        this.f16256j = str;
    }

    public void setgxTv_SdtsdtPrTicketLista_Sucursalid(int i10) {
        this.f16247a = (byte) 0;
        this.f16251e = i10;
    }

    public void setgxTv_SdtsdtPrTicketLista_Ticketno(String str) {
        this.f16247a = (byte) 0;
        this.f16258l = str;
    }

    public void setgxTv_SdtsdtPrTicketLista_Tipoaccion(short s10) {
        this.f16247a = (byte) 0;
        this.f16248b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPrTicketLista";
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
        kVar.s("TipoAccion", d0.trim(d0.str(this.f16248b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("strClieId", this.f16256j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f16251e, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NombreLista", this.f16257k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ListaId", d0.trim(d0.str(this.f16252f, 6, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TicketNo", this.f16258l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPrTicketLista(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPrTicketLista");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPrTicketLista(u0 u0Var) {
        super(u0Var, "SdtsdtPrTicketLista");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("TipoAccion", Short.valueOf(this.f16248b), false, false);
        AddObjectProperty("strClieId", this.f16256j, false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f16251e), false, false);
        AddObjectProperty("NombreLista", this.f16257k, false, false);
        AddObjectProperty("ListaId", Integer.valueOf(this.f16252f), false, false);
        AddObjectProperty("TicketNo", this.f16258l, false, false);
    }
}
