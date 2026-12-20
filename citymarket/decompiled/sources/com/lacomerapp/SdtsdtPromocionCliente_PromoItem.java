package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPromocionCliente_PromoItem extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f16273n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16274a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16275b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16276c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16277d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16278e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16279f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16280g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16281h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16282i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16283j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16284k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16285l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f16286m;

    public SdtsdtPromocionCliente_PromoItem() {
        this(new u0(SdtsdtPromocionCliente_PromoItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16273n.get(str);
    }

    public String getgxTv_SdtsdtPromocionCliente_PromoItem_Id() {
        return this.f16281h;
    }

    @k0
    public String getgxTv_SdtsdtPromocionCliente_PromoItem_Image() {
        return this.f16285l;
    }

    public String getgxTv_SdtsdtPromocionCliente_PromoItem_Image_gxi() {
        return this.f16283j;
    }

    public h2.p getgxTv_SdtsdtPromocionCliente_PromoItem_Suc() {
        if (this.f16286m == null) {
            this.f16286m = new h2.p(SdtsdtPromocionCliente_PromoItem_SucItem.class, "sdtPromocionCliente.PromoItem.SucItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16275b = (byte) 0;
        this.f16274a = (byte) 0;
        return this.f16286m;
    }

    public boolean getgxTv_SdtsdtPromocionCliente_PromoItem_Suc_IsNull() {
        return this.f16286m == null;
    }

    public byte getgxTv_SdtsdtPromocionCliente_PromoItem_Suc_N() {
        return this.f16275b;
    }

    public String getgxTv_SdtsdtPromocionCliente_PromoItem_Tipo() {
        return this.f16284k;
    }

    public String getgxTv_SdtsdtPromocionCliente_PromoItem_Titulo() {
        return this.f16282i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16281h = "";
        this.f16274a = (byte) 1;
        this.f16282i = "";
        this.f16285l = "";
        this.f16283j = "";
        this.f16284k = "";
        this.f16275b = (byte) 1;
        this.f16278e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16280g = false;
        this.f16278e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16277d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16278e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16276c = (short) 0;
                this.f16279f = false;
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f16281h = jVar.m0();
                    this.f16279f = true;
                    if (t02 > 0) {
                        this.f16276c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f16282i = jVar.m0();
                    this.f16279f = true;
                    if (t02 > 0) {
                        this.f16276c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "image")) {
                    this.f16285l = jVar.m0();
                    this.f16279f = true;
                    if (t02 > 0) {
                        this.f16276c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "image_GXI")) {
                    this.f16283j = jVar.m0();
                    this.f16279f = true;
                    if (t02 > 0) {
                        this.f16276c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f16284k = jVar.m0();
                    this.f16279f = true;
                    if (t02 > 0) {
                        this.f16276c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Suc")) {
                    if (this.f16286m == null) {
                        this.f16286m = new h2.p(SdtsdtPromocionCliente_PromoItem_SucItem.class, "sdtPromocionCliente.PromoItem.SucItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f16286m.T(jVar, "Suc", "SucItem");
                    }
                    this.f16279f = true;
                    if (t02 > 0) {
                        this.f16276c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Suc")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f16279f) {
                    this.f16276c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16277d = (short) (this.f16277d + 1);
                if (this.f16276c == 0 || this.f16280g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16278e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16277d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("id", d0.trim(this.f16281h));
        dVar.b("titulo", d0.trim(this.f16282i));
        String str = this.f16285l;
        dVar.b("image", (str == null || str.length() != 0) ? d0.trim(this.f16285l) : h2.r.b(this.f16283j));
        dVar.b("tipo", d0.trim(this.f16284k));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f16286m != null) {
            for (int i10 = 0; i10 < this.f16286m.size(); i10++) {
                SdtsdtPromocionCliente_PromoItem_SucItem sdtsdtPromocionCliente_PromoItem_SucItem = (SdtsdtPromocionCliente_PromoItem_SucItem) this.f16286m.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPromocionClie.Suc", dVar, f10);
                sdtsdtPromocionCliente_PromoItem_SucItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Suc", f10);
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_Id(String str) {
        this.f16274a = (byte) 0;
        this.f16281h = str;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_Image(String str) {
        this.f16274a = (byte) 0;
        this.f16285l = str;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_Image_gxi(String str) {
        this.f16274a = (byte) 0;
        this.f16283j = str;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_Suc(h2.p pVar) {
        this.f16275b = (byte) 0;
        this.f16274a = (byte) 0;
        this.f16286m = pVar;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_Suc_SetNull() {
        this.f16275b = (byte) 1;
        this.f16286m = null;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_Tipo(String str) {
        this.f16274a = (byte) 0;
        this.f16284k = str;
    }

    public void setgxTv_SdtsdtPromocionCliente_PromoItem_Titulo(String str) {
        this.f16274a = (byte) 0;
        this.f16282i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPromocionCliente.PromoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("id", this.f16281h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titulo", this.f16282i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("image", this.f16285l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("image_GXI", this.f16283j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", this.f16284k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16286m != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f16286m.f0(kVar, "Suc", str3, "SucItem", str3);
        }
        kVar.t();
    }

    public SdtsdtPromocionCliente_PromoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPromocionCliente_PromoItem");
        this.f16286m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPromocionCliente_PromoItem(u0 u0Var) {
        super(u0Var, "SdtsdtPromocionCliente_PromoItem");
        this.f16286m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("id", this.f16281h, false, false);
        AddObjectProperty("titulo", this.f16282i, false, false);
        AddObjectProperty("image", this.f16285l, false, false);
        AddObjectProperty("image_GXI", this.f16283j, false, false);
        AddObjectProperty("tipo", this.f16284k, false, false);
        h2.p pVar = this.f16286m;
        if (pVar != null) {
            AddObjectProperty("Suc", pVar, false, false);
        }
    }
}
