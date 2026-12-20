package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPromocionCliente_PromoItem_SucItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f16287j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16288a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16289b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16290c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16291d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16292e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16293f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16294g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16295h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16296i;

    public SdtsdtPromocionCliente_PromoItem_SucItem() {
        this(new u0(SdtsdtPromocionCliente_PromoItem_SucItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16287j.get(str);
    }

    public String getgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Id() {
        return this.f16295h;
    }

    public String getgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Nom() {
        return this.f16296i;
    }

    public short getgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Ord() {
        return this.f16289b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16294g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16295h = "";
        this.f16288a = (byte) 1;
        this.f16296i = "";
        this.f16292e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16294g = false;
        this.f16292e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16291d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16292e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16290c = (short) 0;
                this.f16293f = false;
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f16295h = jVar.m0();
                    this.f16293f = true;
                    if (t02 > 0) {
                        this.f16290c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nom")) {
                    this.f16296i = jVar.m0();
                    this.f16293f = true;
                    if (t02 > 0) {
                        this.f16290c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ord")) {
                    this.f16289b = (short) getnumericvalue(jVar.m0());
                    this.f16293f = true;
                    if (t02 > 0) {
                        this.f16290c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16293f) {
                    this.f16290c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16291d = (short) (this.f16291d + 1);
                if (this.f16290c == 0 || this.f16294g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16292e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16291d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("id", d0.trim(this.f16295h));
        dVar.b("nom", d0.trim(this.f16296i));
        dVar.b("Ord", d0.trim(d0.str(this.f16289b, 4, 0)));
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Id(String str) {
        this.f16288a = (byte) 0;
        this.f16295h = str;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Nom(String str) {
        this.f16288a = (byte) 0;
        this.f16296i = str;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Ord(short s10) {
        this.f16288a = (byte) 0;
        this.f16289b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPromocionCliente.PromoItem.SucItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("id", this.f16295h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nom", this.f16296i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Ord", d0.trim(d0.str(this.f16289b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPromocionCliente_PromoItem_SucItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPromocionCliente_PromoItem_SucItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPromocionCliente_PromoItem_SucItem(u0 u0Var) {
        super(u0Var, "SdtsdtPromocionCliente_PromoItem_SucItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("id", this.f16295h, false, false);
        AddObjectProperty("nom", this.f16296i, false, false);
        AddObjectProperty("Ord", Short.valueOf(this.f16289b), false, false);
    }
}
