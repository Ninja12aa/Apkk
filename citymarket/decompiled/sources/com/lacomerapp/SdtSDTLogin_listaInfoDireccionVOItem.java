package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTLogin_listaInfoDireccionVOItem extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f13074n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13075a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13076b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13077c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13078d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13079e;

    /* renamed from: f, reason: collision with root package name */
    protected long f13080f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f13081g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13082h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13083i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13084j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f13085k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13086l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13087m;

    public SdtSDTLogin_listaInfoDireccionVOItem() {
        this(new u0(SdtSDTLogin_listaInfoDireccionVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13074n.get(str);
    }

    public BigDecimal getgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Costserv() {
        return this.f13081g;
    }

    public String getgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Dircdesc() {
        return this.f13087m;
    }

    public boolean getgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Serviciodomicilio() {
        return this.f13083i;
    }

    public String getgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Succdesc() {
        return this.f13086l;
    }

    public long getgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Succid() {
        return this.f13078d;
    }

    public long getgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Succidvirtual() {
        return this.f13079e;
    }

    public long getgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Tipdir() {
        return this.f13080f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13085k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13075a = (byte) 1;
        this.f13086l = "";
        this.f13087m = "";
        this.f13081g = h2.k.f28513a;
        this.f13082h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13085k = false;
        this.f13082h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13077c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13082h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13076b = (short) 0;
                this.f13084j = false;
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f13078d = getnumericvalue(jVar.m0());
                    this.f13084j = true;
                    if (t02 > 0) {
                        this.f13076b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f13079e = getnumericvalue(jVar.m0());
                    this.f13084j = true;
                    if (t02 > 0) {
                        this.f13076b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDesc")) {
                    this.f13086l = jVar.m0();
                    this.f13084j = true;
                    if (t02 > 0) {
                        this.f13076b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "dircDesc")) {
                    this.f13087m = jVar.m0();
                    this.f13084j = true;
                    if (t02 > 0) {
                        this.f13076b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "servicioDomicilio")) {
                    this.f13083i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13084j = true;
                    if (t02 > 0) {
                        this.f13076b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "costServ")) {
                    this.f13081g = h2.k.f(jVar.m0());
                    this.f13084j = true;
                    if (t02 > 0) {
                        this.f13076b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipDir")) {
                    this.f13080f = getnumericvalue(jVar.m0());
                    this.f13084j = true;
                    if (t02 > 0) {
                        this.f13076b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13084j) {
                    this.f13076b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13077c = (short) (this.f13077c + 1);
                if (this.f13076b == 0 || this.f13085k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13082h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13077c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Costserv(BigDecimal bigDecimal) {
        this.f13075a = (byte) 0;
        this.f13081g = bigDecimal;
    }

    public void setgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Dircdesc(String str) {
        this.f13075a = (byte) 0;
        this.f13087m = str;
    }

    public void setgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Serviciodomicilio(boolean z10) {
        this.f13075a = (byte) 0;
        this.f13083i = z10;
    }

    public void setgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Succdesc(String str) {
        this.f13075a = (byte) 0;
        this.f13086l = str;
    }

    public void setgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Succid(long j10) {
        this.f13075a = (byte) 0;
        this.f13078d = j10;
    }

    public void setgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Succidvirtual(long j10) {
        this.f13075a = (byte) 0;
        this.f13079e = j10;
    }

    public void setgxTv_SdtSDTLogin_listaInfoDireccionVOItem_Tipdir(long j10) {
        this.f13075a = (byte) 0;
        this.f13080f = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTLogin.listaInfoDireccionVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("succId", d0.trim(d0.str(this.f13078d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f13079e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDesc", this.f13086l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("dircDesc", this.f13087m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("servicioDomicilio", d0.booltostr(this.f13083i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("costServ", d0.trim(d0.strNoRound(this.f13081g, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipDir", d0.trim(d0.str(this.f13080f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTLogin_listaInfoDireccionVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTLogin_listaInfoDireccionVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTLogin_listaInfoDireccionVOItem(u0 u0Var) {
        super(u0Var, "SdtSDTLogin_listaInfoDireccionVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("succId", Long.valueOf(this.f13078d), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f13079e), false, false);
        AddObjectProperty("succDesc", this.f13086l, false, false);
        AddObjectProperty("dircDesc", this.f13087m, false, false);
        AddObjectProperty("servicioDomicilio", Boolean.valueOf(this.f13083i), false, false);
        AddObjectProperty("costServ", this.f13081g, false, false);
        AddObjectProperty("tipDir", Long.valueOf(this.f13080f), false, false);
    }
}
