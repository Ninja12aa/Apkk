package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTArticulosCobrados extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12278k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12279a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12280b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12281c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12282d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12283e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12284f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12285g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12286h;

    /* renamed from: i, reason: collision with root package name */
    protected h2.p f12287i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f12288j;

    public SdtSDTArticulosCobrados() {
        this(new u0(SdtSDTArticulosCobrados.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12278k.get(str);
    }

    public h2.p getgxTv_SdtSDTArticulosCobrados_Cobrados() {
        if (this.f12287i == null) {
            this.f12287i = new h2.p(SdtSDTArticulosCobrados_cobradosItem.class, "SDTArticulosCobrados.cobradosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12279a = (byte) 0;
        this.f12280b = (byte) 0;
        return this.f12287i;
    }

    public boolean getgxTv_SdtSDTArticulosCobrados_Cobrados_IsNull() {
        return this.f12287i == null;
    }

    public byte getgxTv_SdtSDTArticulosCobrados_Cobrados_N() {
        return this.f12279a;
    }

    public h2.p getgxTv_SdtSDTArticulosCobrados_Nocobrados() {
        if (this.f12288j == null) {
            this.f12288j = new h2.p(SdtSDTArticulosCobrados_noCobradosItem.class, "SDTArticulosCobrados.noCobradosItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12281c = (byte) 0;
        this.f12280b = (byte) 0;
        return this.f12288j;
    }

    public boolean getgxTv_SdtSDTArticulosCobrados_Nocobrados_IsNull() {
        return this.f12288j == null;
    }

    public byte getgxTv_SdtSDTArticulosCobrados_Nocobrados_N() {
        return this.f12281c;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12279a = (byte) 1;
        this.f12280b = (byte) 1;
        this.f12281c = (byte) 1;
        this.f12284f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12286h = false;
        this.f12284f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12283e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12284f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12282d = (short) 0;
                this.f12285g = false;
                if (d0.strcmp2(jVar.h0(), "cobrados")) {
                    if (this.f12287i == null) {
                        this.f12287i = new h2.p(SdtSDTArticulosCobrados_cobradosItem.class, "SDTArticulosCobrados.cobradosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12287i.T(jVar, "cobrados", "cobradosItem");
                    }
                    this.f12285g = true;
                    if (t02 > 0) {
                        this.f12282d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "cobrados")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "noCobrados")) {
                    if (this.f12288j == null) {
                        this.f12288j = new h2.p(SdtSDTArticulosCobrados_noCobradosItem.class, "SDTArticulosCobrados.noCobradosItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12288j.T(jVar, "noCobrados", "noCobradosItem");
                    }
                    this.f12285g = true;
                    if (t02 > 0) {
                        this.f12282d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "noCobrados")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12285g) {
                    this.f12282d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12283e = (short) (this.f12283e + 1);
                if (this.f12282d == 0 || this.f12286h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12284f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12283e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTArticulosCobrados_Cobrados(h2.p pVar) {
        this.f12279a = (byte) 0;
        this.f12280b = (byte) 0;
        this.f12287i = pVar;
    }

    public void setgxTv_SdtSDTArticulosCobrados_Cobrados_SetNull() {
        this.f12279a = (byte) 1;
        this.f12287i = null;
    }

    public void setgxTv_SdtSDTArticulosCobrados_Nocobrados(h2.p pVar) {
        this.f12281c = (byte) 0;
        this.f12280b = (byte) 0;
        this.f12288j = pVar;
    }

    public void setgxTv_SdtSDTArticulosCobrados_Nocobrados_SetNull() {
        this.f12281c = (byte) 1;
        this.f12288j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTArticulosCobrados";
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
        if (this.f12287i != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12287i.f0(kVar, "cobrados", str3, "cobradosItem", str3);
        }
        if (this.f12288j != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12288j.f0(kVar, "noCobrados", str4, "noCobradosItem", str4);
        }
        kVar.t();
    }

    public SdtSDTArticulosCobrados(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTArticulosCobrados");
        this.f12287i = null;
        this.f12288j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTArticulosCobrados(u0 u0Var) {
        super(u0Var, "SdtSDTArticulosCobrados");
        this.f12287i = null;
        this.f12288j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f12287i;
        if (pVar != null) {
            AddObjectProperty("cobrados", pVar, false, false);
        }
        h2.p pVar2 = this.f12288j;
        if (pVar2 != null) {
            AddObjectProperty("noCobrados", pVar2, false, false);
        }
    }
}
