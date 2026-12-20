package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f14465i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14466a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14467b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14468c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14469d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14470e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14471f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14472g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14473h;

    public SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem() {
        this(new u0(SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14465i.get(str);
    }

    public String getgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Id() {
        return this.f14472g;
    }

    public String getgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Nombre() {
        return this.f14473h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14472g = "";
        this.f14466a = (byte) 1;
        this.f14473h = "";
        this.f14469d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14471f = false;
        this.f14469d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14468c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14469d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14467b = (short) 0;
                this.f14470e = false;
                if (d0.strcmp2(jVar.h0(), "ID")) {
                    this.f14472g = jVar.m0();
                    this.f14470e = true;
                    if (t02 > 0) {
                        this.f14467b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f14473h = jVar.m0();
                    this.f14470e = true;
                    if (t02 > 0) {
                        this.f14467b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14470e) {
                    this.f14467b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14468c = (short) (this.f14468c + 1);
                if (this.f14467b == 0 || this.f14471f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14469d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14468c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ID", d0.trim(this.f14472g));
        dVar.b("Nombre", d0.trim(this.f14473h));
    }

    public void setgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Id(String str) {
        this.f14466a = (byte) 0;
        this.f14472g = str;
    }

    public void setgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Nombre(String str) {
        this.f14466a = (byte) 0;
        this.f14473h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_TipoPromocion.SDT_Mone_TipoPromocionItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("ID", this.f14472g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Nombre", this.f14473h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ID", this.f14472g, false, false);
        AddObjectProperty("Nombre", this.f14473h, false, false);
    }
}
