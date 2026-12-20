package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_TipoPromociones extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f14406k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14407a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14408b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14409c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14410d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14411e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14412f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14413g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14414h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14415i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f14416j;

    public SdtSDT_Mone_Response_TipoPromociones() {
        this(new u0(SdtSDT_Mone_Response_TipoPromociones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14406k.get(str);
    }

    public long getgxTv_SdtSDT_Mone_Response_TipoPromociones_Estatus() {
        return this.f14411e;
    }

    public h2.p getgxTv_SdtSDT_Mone_Response_TipoPromociones_Listpromovo() {
        if (this.f14416j == null) {
            this.f14416j = new h2.p(SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem.class, "SDT_Mone_Response_TipoPromociones.listPromoVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14407a = (byte) 0;
        this.f14408b = (byte) 0;
        return this.f14416j;
    }

    public boolean getgxTv_SdtSDT_Mone_Response_TipoPromociones_Listpromovo_IsNull() {
        return this.f14416j == null;
    }

    public byte getgxTv_SdtSDT_Mone_Response_TipoPromociones_Listpromovo_N() {
        return this.f14407a;
    }

    public String getgxTv_SdtSDT_Mone_Response_TipoPromociones_Mensaje() {
        return this.f14415i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14414h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14407a = (byte) 1;
        this.f14408b = (byte) 1;
        this.f14415i = "";
        this.f14412f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14414h = false;
        this.f14412f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14410d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14412f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14409c = (short) 0;
                this.f14413g = false;
                if (d0.strcmp2(jVar.h0(), "listPromoVO")) {
                    if (this.f14416j == null) {
                        this.f14416j = new h2.p(SdtSDT_Mone_Response_TipoPromociones_listPromoVOItem.class, "SDT_Mone_Response_TipoPromociones.listPromoVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f14416j.T(jVar, "listPromoVO", "listPromoVOItem");
                    }
                    this.f14413g = true;
                    if (t02 > 0) {
                        this.f14409c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listPromoVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f14415i = jVar.m0();
                    this.f14413g = true;
                    if (t02 > 0) {
                        this.f14409c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f14411e = getnumericvalue(jVar.m0());
                    this.f14413g = true;
                    if (t02 > 0) {
                        this.f14409c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14413g) {
                    this.f14409c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14410d = (short) (this.f14410d + 1);
                if (this.f14409c == 0 || this.f14414h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14412f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14410d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_TipoPromociones_Estatus(long j10) {
        this.f14408b = (byte) 0;
        this.f14411e = j10;
    }

    public void setgxTv_SdtSDT_Mone_Response_TipoPromociones_Listpromovo(h2.p pVar) {
        this.f14407a = (byte) 0;
        this.f14408b = (byte) 0;
        this.f14416j = pVar;
    }

    public void setgxTv_SdtSDT_Mone_Response_TipoPromociones_Listpromovo_SetNull() {
        this.f14407a = (byte) 1;
        this.f14416j = null;
    }

    public void setgxTv_SdtSDT_Mone_Response_TipoPromociones_Mensaje(String str) {
        this.f14408b = (byte) 0;
        this.f14415i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_TipoPromociones";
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
        if (this.f14416j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f14416j.f0(kVar, "listPromoVO", str3, "listPromoVOItem", str3);
        }
        kVar.s("mensaje", this.f14415i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f14411e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_TipoPromociones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_TipoPromociones");
        this.f14416j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Response_TipoPromociones(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_TipoPromociones");
        this.f14416j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f14416j;
        if (pVar != null) {
            AddObjectProperty("listPromoVO", pVar, false, false);
        }
        AddObjectProperty("mensaje", this.f14415i, false, false);
        AddObjectProperty("estatus", Long.valueOf(this.f14411e), false, false);
    }
}
