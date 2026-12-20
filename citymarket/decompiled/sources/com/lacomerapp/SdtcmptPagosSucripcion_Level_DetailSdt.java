package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcmptPagosSucripcion_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15352i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15353a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15354b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15355c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15356d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15357e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15358f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15359g;

    /* renamed from: h, reason: collision with root package name */
    protected h2.p f15360h;

    public SdtcmptPagosSucripcion_Level_DetailSdt() {
        this(new u0(SdtcmptPagosSucripcion_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15352i.get(str);
    }

    public String getgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Gxprops_sdt_gridpagosrecurrentes() {
        return this.f15356d;
    }

    public h2.p getgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Sdt_gridpagosrecurrentes() {
        if (this.f15360h == null) {
            this.f15360h = new h2.p(Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.class, "sdt_GridPagosRecurrentesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15353a = (byte) 0;
        return this.f15360h;
    }

    public boolean getgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Sdt_gridpagosrecurrentes_IsNull() {
        return this.f15360h == null;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15356d = "";
        this.f15353a = (byte) 1;
        this.f15357e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15359g = false;
        this.f15357e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15355c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15357e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15354b = (short) 0;
                this.f15358f = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdt_gridpagosrecurrentes")) {
                    this.f15356d = jVar.m0();
                    this.f15358f = true;
                    if (t02 > 0) {
                        this.f15354b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdt_gridpagosrecurrentes")) {
                    if (this.f15360h == null) {
                        this.f15360h = new h2.p(Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.class, "sdt_GridPagosRecurrentesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15360h.S(jVar, "Sdt_gridpagosrecurrentes");
                    }
                    this.f15358f = true;
                    if (t02 > 0) {
                        this.f15354b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdt_gridpagosrecurrentes")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15358f) {
                    this.f15354b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15355c = (short) (this.f15355c + 1);
                if (this.f15354b == 0 || this.f15359g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15357e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15355c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdt_gridpagosrecurrentes", d0.trim(this.f15356d));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15360h != null) {
            for (int i10 = 0; i10 < this.f15360h.size(); i10++) {
                Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem = (Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem) this.f15360h.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdt_GridPagosRecurrentes.sdt_GridPagosRecurrentesItem", dVar, f10);
                sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdt_gridpagosrecurrentes", f10);
    }

    public void setgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Gxprops_sdt_gridpagosrecurrentes(String str) {
        this.f15353a = (byte) 0;
        this.f15356d = str;
    }

    public void setgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Sdt_gridpagosrecurrentes(h2.p pVar) {
        this.f15353a = (byte) 0;
        this.f15360h = pVar;
    }

    public void setgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Sdt_gridpagosrecurrentes_SetNull() {
        this.f15360h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cmptPagosSucripcion_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdt_gridpagosrecurrentes", this.f15356d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15360h != null) {
            this.f15360h.e0(kVar, "Sdt_gridpagosrecurrentes", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.t();
    }

    public SdtcmptPagosSucripcion_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcmptPagosSucripcion_Level_DetailSdt");
        this.f15360h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcmptPagosSucripcion_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcmptPagosSucripcion_Level_DetailSdt");
        this.f15360h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdt_gridpagosrecurrentes", this.f15356d, false, false);
        h2.p pVar = this.f15360h;
        if (pVar != null) {
            AddObjectProperty("Sdt_gridpagosrecurrentes", pVar, false, false);
        }
    }
}
