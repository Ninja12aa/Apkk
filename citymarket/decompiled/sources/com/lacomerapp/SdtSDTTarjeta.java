package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTTarjeta extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f14103k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14104a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14105b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14106c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14107d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14108e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14109f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14110g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14111h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14112i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f14113j;

    public SdtSDTTarjeta() {
        this(new u0(SdtSDTTarjeta.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14103k.get(str);
    }

    public long getgxTv_SdtSDTTarjeta_Estatus() {
        return this.f14108e;
    }

    public h2.p getgxTv_SdtSDTTarjeta_Listainfotarjetavo() {
        if (this.f14113j == null) {
            this.f14113j = new h2.p(SdtSDTTarjeta_listaInfoTarjetaVOItem.class, "SDTTarjeta.listaInfoTarjetaVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14104a = (byte) 0;
        this.f14105b = (byte) 0;
        return this.f14113j;
    }

    public boolean getgxTv_SdtSDTTarjeta_Listainfotarjetavo_IsNull() {
        return this.f14113j == null;
    }

    public byte getgxTv_SdtSDTTarjeta_Listainfotarjetavo_N() {
        return this.f14104a;
    }

    public String getgxTv_SdtSDTTarjeta_Mensaje() {
        return this.f14112i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14111h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14104a = (byte) 1;
        this.f14105b = (byte) 1;
        this.f14112i = "";
        this.f14109f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14111h = false;
        this.f14109f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14107d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14109f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14106c = (short) 0;
                this.f14110g = false;
                if (d0.strcmp2(jVar.h0(), "listaInfoTarjetaVO")) {
                    if (this.f14113j == null) {
                        this.f14113j = new h2.p(SdtSDTTarjeta_listaInfoTarjetaVOItem.class, "SDTTarjeta.listaInfoTarjetaVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f14113j.T(jVar, "listaInfoTarjetaVO", "listaInfoTarjetaVOItem");
                    }
                    this.f14110g = true;
                    if (t02 > 0) {
                        this.f14106c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaInfoTarjetaVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f14112i = jVar.m0();
                    this.f14110g = true;
                    if (t02 > 0) {
                        this.f14106c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f14108e = getnumericvalue(jVar.m0());
                    this.f14110g = true;
                    if (t02 > 0) {
                        this.f14106c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14110g) {
                    this.f14106c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14107d = (short) (this.f14107d + 1);
                if (this.f14106c == 0 || this.f14111h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14109f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14107d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTTarjeta_Estatus(long j10) {
        this.f14105b = (byte) 0;
        this.f14108e = j10;
    }

    public void setgxTv_SdtSDTTarjeta_Listainfotarjetavo(h2.p pVar) {
        this.f14104a = (byte) 0;
        this.f14105b = (byte) 0;
        this.f14113j = pVar;
    }

    public void setgxTv_SdtSDTTarjeta_Listainfotarjetavo_SetNull() {
        this.f14104a = (byte) 1;
        this.f14113j = null;
    }

    public void setgxTv_SdtSDTTarjeta_Mensaje(String str) {
        this.f14105b = (byte) 0;
        this.f14112i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTTarjeta";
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
        if (this.f14113j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f14113j.f0(kVar, "listaInfoTarjetaVO", str3, "listaInfoTarjetaVOItem", str3);
        }
        kVar.s("mensaje", this.f14112i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f14108e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTTarjeta(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTTarjeta");
        this.f14113j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTTarjeta(u0 u0Var) {
        super(u0Var, "SdtSDTTarjeta");
        this.f14113j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f14113j;
        if (pVar != null) {
            AddObjectProperty("listaInfoTarjetaVO", pVar, false, false);
        }
        AddObjectProperty("mensaje", this.f14112i, false, false);
        AddObjectProperty("estatus", Long.valueOf(this.f14108e), false, false);
    }
}
