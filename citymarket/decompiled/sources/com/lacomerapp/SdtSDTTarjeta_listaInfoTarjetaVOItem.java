package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTTarjeta_listaInfoTarjetaVOItem extends com.genexus.xml.c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f14167t = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14168a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14169b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14170c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14171d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14172e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14173f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14174g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14175h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14176i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14177j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14178k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14179l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14180m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14181n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14182o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14183p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14184q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14185r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14186s;

    public SdtSDTTarjeta_listaInfoTarjetaVOItem() {
        this(new u0(SdtSDTTarjeta_listaInfoTarjetaVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14167t.get(str);
    }

    public boolean getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Agregado() {
        return this.f14175h;
    }

    @k0
    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Check() {
        return this.f14186s;
    }

    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Check_gxi() {
        return this.f14184q;
    }

    public long getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Clieid() {
        return this.f14173f;
    }

    public long getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Idtipo() {
        return this.f14172e;
    }

    @k0
    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Logo() {
        return this.f14185r;
    }

    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Logo_gxi() {
        return this.f14183p;
    }

    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Notarjeta() {
        return this.f14181n;
    }

    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Notarjetaformato() {
        return this.f14182o;
    }

    public int getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Tarjetaid() {
        return this.f14171d;
    }

    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Tipo() {
        return this.f14179l;
    }

    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Titular() {
        return this.f14180m;
    }

    public String getgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Token() {
        return this.f14178k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14177j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14168a = (byte) 1;
        this.f14178k = "";
        this.f14179l = "";
        this.f14180m = "";
        this.f14181n = "";
        this.f14182o = "";
        this.f14185r = "";
        this.f14183p = "";
        this.f14186s = "";
        this.f14184q = "";
        this.f14174g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14177j = false;
        this.f14174g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14170c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14174g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14169b = (short) 0;
                this.f14176i = false;
                if (d0.strcmp2(jVar.h0(), "tarjetaId")) {
                    this.f14171d = (int) getnumericvalue(jVar.m0());
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f14178k = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f14179l = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titular")) {
                    this.f14180m = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f14181n = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjetaFormato")) {
                    this.f14182o = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipo")) {
                    this.f14172e = getnumericvalue(jVar.m0());
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f14173f = getnumericvalue(jVar.m0());
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.f14185r = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f14183p = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Check")) {
                    this.f14186s = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Check_GXI")) {
                    this.f14184q = jVar.m0();
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Agregado")) {
                    this.f14175h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14176i = true;
                    if (t02 > 0) {
                        this.f14169b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14176i) {
                    this.f14169b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14170c = (short) (this.f14170c + 1);
                if (this.f14169b == 0 || this.f14177j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14174g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14170c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Agregado(boolean z10) {
        this.f14168a = (byte) 0;
        this.f14175h = z10;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Check(String str) {
        this.f14168a = (byte) 0;
        this.f14186s = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Check_gxi(String str) {
        this.f14168a = (byte) 0;
        this.f14184q = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Clieid(long j10) {
        this.f14168a = (byte) 0;
        this.f14173f = j10;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Idtipo(long j10) {
        this.f14168a = (byte) 0;
        this.f14172e = j10;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Logo(String str) {
        this.f14168a = (byte) 0;
        this.f14185r = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Logo_gxi(String str) {
        this.f14168a = (byte) 0;
        this.f14183p = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Notarjeta(String str) {
        this.f14168a = (byte) 0;
        this.f14181n = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Notarjetaformato(String str) {
        this.f14168a = (byte) 0;
        this.f14182o = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Tarjetaid(int i10) {
        this.f14168a = (byte) 0;
        this.f14171d = i10;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Tipo(String str) {
        this.f14168a = (byte) 0;
        this.f14179l = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Titular(String str) {
        this.f14168a = (byte) 0;
        this.f14180m = str;
    }

    public void setgxTv_SdtSDTTarjeta_listaInfoTarjetaVOItem_Token(String str) {
        this.f14168a = (byte) 0;
        this.f14178k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTTarjeta.listaInfoTarjetaVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tarjetaId", d0.trim(d0.str(this.f14171d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f14178k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", this.f14179l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titular", this.f14180m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f14181n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjetaFormato", this.f14182o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipo", d0.trim(d0.str(this.f14172e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f14173f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Logo", this.f14185r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Logo_GXI", this.f14183p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Check", this.f14186s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Check_GXI", this.f14184q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Agregado", d0.booltostr(this.f14175h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTTarjeta_listaInfoTarjetaVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTTarjeta_listaInfoTarjetaVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTTarjeta_listaInfoTarjetaVOItem(u0 u0Var) {
        super(u0Var, "SdtSDTTarjeta_listaInfoTarjetaVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tarjetaId", Integer.valueOf(this.f14171d), false, false);
        AddObjectProperty("token", this.f14178k, false, false);
        AddObjectProperty("tipo", this.f14179l, false, false);
        AddObjectProperty("titular", this.f14180m, false, false);
        AddObjectProperty("noTarjeta", this.f14181n, false, false);
        AddObjectProperty("noTarjetaFormato", this.f14182o, false, false);
        AddObjectProperty("idTipo", Long.valueOf(this.f14172e), false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f14173f), false, false);
        AddObjectProperty("Logo", this.f14185r, false, false);
        AddObjectProperty("Logo_GXI", this.f14183p, false, false);
        AddObjectProperty("Check", this.f14186s, false, false);
        AddObjectProperty("Check_GXI", this.f14184q, false, false);
        AddObjectProperty("Agregado", Boolean.valueOf(this.f14175h), false, false);
    }
}
