package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTArticuloTimbres_ArticuloItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12257k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12258a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12259b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12260c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12261d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12262e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12263f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12264g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12265h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12266i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f12267j;

    public SdtSDTArticuloTimbres_ArticuloItem() {
        this(new u0(SdtSDTArticuloTimbres_ArticuloItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12257k.get(str);
    }

    public short getgxTv_SdtSDTArticuloTimbres_ArticuloItem_Casilla() {
        return this.f12260c;
    }

    public String getgxTv_SdtSDTArticuloTimbres_ArticuloItem_Codigobarras() {
        return this.f12266i;
    }

    public h2.p getgxTv_SdtSDTArticuloTimbres_ArticuloItem_Preciotimbres() {
        if (this.f12267j == null) {
            this.f12267j = new h2.p(SdtSDTArticuloTimbres_ArticuloItem_TimbreItem.class, "SDTArticuloTimbres.ArticuloItem.TimbreItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12259b = (byte) 0;
        this.f12258a = (byte) 0;
        return this.f12267j;
    }

    public boolean getgxTv_SdtSDTArticuloTimbres_ArticuloItem_Preciotimbres_IsNull() {
        return this.f12267j == null;
    }

    public byte getgxTv_SdtSDTArticuloTimbres_ArticuloItem_Preciotimbres_N() {
        return this.f12259b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12265h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12266i = "";
        this.f12258a = (byte) 1;
        this.f12259b = (byte) 1;
        this.f12263f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12265h = false;
        this.f12263f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12262e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12263f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12261d = (short) 0;
                this.f12264g = false;
                if (d0.strcmp2(jVar.h0(), "CodigoBarras")) {
                    this.f12266i = jVar.m0();
                    this.f12264g = true;
                    if (t02 > 0) {
                        this.f12261d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Casilla")) {
                    this.f12260c = (short) getnumericvalue(jVar.m0());
                    this.f12264g = true;
                    if (t02 > 0) {
                        this.f12261d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioTimbres")) {
                    if (this.f12267j == null) {
                        this.f12267j = new h2.p(SdtSDTArticuloTimbres_ArticuloItem_TimbreItem.class, "SDTArticuloTimbres.ArticuloItem.TimbreItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12267j.T(jVar, "PrecioTimbres", "TimbreItem");
                    }
                    this.f12264g = true;
                    if (t02 > 0) {
                        this.f12261d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "PrecioTimbres")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12264g) {
                    this.f12261d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12262e = (short) (this.f12262e + 1);
                if (this.f12261d == 0 || this.f12265h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12263f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12262e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTArticuloTimbres_ArticuloItem_Casilla(short s10) {
        this.f12258a = (byte) 0;
        this.f12260c = s10;
    }

    public void setgxTv_SdtSDTArticuloTimbres_ArticuloItem_Codigobarras(String str) {
        this.f12258a = (byte) 0;
        this.f12266i = str;
    }

    public void setgxTv_SdtSDTArticuloTimbres_ArticuloItem_Preciotimbres(h2.p pVar) {
        this.f12259b = (byte) 0;
        this.f12258a = (byte) 0;
        this.f12267j = pVar;
    }

    public void setgxTv_SdtSDTArticuloTimbres_ArticuloItem_Preciotimbres_SetNull() {
        this.f12259b = (byte) 1;
        this.f12267j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTArticuloTimbres.ArticuloItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("CodigoBarras", this.f12266i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Casilla", d0.trim(d0.str(this.f12260c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12267j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12267j.f0(kVar, "PrecioTimbres", str3, "TimbreItem", str3);
        }
        kVar.t();
    }

    public SdtSDTArticuloTimbres_ArticuloItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTArticuloTimbres_ArticuloItem");
        this.f12267j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTArticuloTimbres_ArticuloItem(u0 u0Var) {
        super(u0Var, "SdtSDTArticuloTimbres_ArticuloItem");
        this.f12267j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("CodigoBarras", this.f12266i, false, false);
        AddObjectProperty("Casilla", Short.valueOf(this.f12260c), false, false);
        h2.p pVar = this.f12267j;
        if (pVar != null) {
            AddObjectProperty("PrecioTimbres", pVar, false, false);
        }
    }
}
