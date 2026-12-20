package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPrTicketCarrito extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f16235k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16236a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16237b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16238c;

    /* renamed from: d, reason: collision with root package name */
    protected int f16239d;

    /* renamed from: e, reason: collision with root package name */
    protected long f16240e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16241f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16242g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16243h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16244i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16245j;

    public SdtsdtPrTicketCarrito() {
        this(new u0(SdtsdtPrTicketCarrito.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16235k.get(str);
    }

    public long getgxTv_SdtsdtPrTicketCarrito_Carritoid() {
        return this.f16240e;
    }

    public String getgxTv_SdtsdtPrTicketCarrito_Strclieid() {
        return this.f16244i;
    }

    public int getgxTv_SdtsdtPrTicketCarrito_Sucursalid() {
        return this.f16239d;
    }

    public String getgxTv_SdtsdtPrTicketCarrito_Ticketno() {
        return this.f16245j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16243h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16244i = "";
        this.f16236a = (byte) 1;
        this.f16245j = "";
        this.f16241f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16243h = false;
        this.f16241f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16238c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16241f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16237b = (short) 0;
                this.f16242g = false;
                if (d0.strcmp2(jVar.h0(), "strClieId")) {
                    this.f16244i = jVar.m0();
                    this.f16242g = true;
                    if (t02 > 0) {
                        this.f16237b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f16239d = (int) getnumericvalue(jVar.m0());
                    this.f16242g = true;
                    if (t02 > 0) {
                        this.f16237b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TicketNo")) {
                    this.f16245j = jVar.m0();
                    this.f16242g = true;
                    if (t02 > 0) {
                        this.f16237b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoId")) {
                    this.f16240e = getnumericvalue(jVar.m0());
                    this.f16242g = true;
                    if (t02 > 0) {
                        this.f16237b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16242g) {
                    this.f16237b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16238c = (short) (this.f16238c + 1);
                if (this.f16237b == 0 || this.f16243h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16241f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16238c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtPrTicketCarrito_Carritoid(long j10) {
        this.f16236a = (byte) 0;
        this.f16240e = j10;
    }

    public void setgxTv_SdtsdtPrTicketCarrito_Strclieid(String str) {
        this.f16236a = (byte) 0;
        this.f16244i = str;
    }

    public void setgxTv_SdtsdtPrTicketCarrito_Sucursalid(int i10) {
        this.f16236a = (byte) 0;
        this.f16239d = i10;
    }

    public void setgxTv_SdtsdtPrTicketCarrito_Ticketno(String str) {
        this.f16236a = (byte) 0;
        this.f16245j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPrTicketCarrito";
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
        kVar.s("strClieId", this.f16244i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f16239d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TicketNo", this.f16245j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoId", d0.trim(d0.str(this.f16240e, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPrTicketCarrito(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPrTicketCarrito");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPrTicketCarrito(u0 u0Var) {
        super(u0Var, "SdtsdtPrTicketCarrito");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("strClieId", this.f16244i, false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f16239d), false, false);
        AddObjectProperty("TicketNo", this.f16245j, false, false);
        AddObjectProperty("CarritoId", Long.valueOf(this.f16240e), false, false);
    }
}
