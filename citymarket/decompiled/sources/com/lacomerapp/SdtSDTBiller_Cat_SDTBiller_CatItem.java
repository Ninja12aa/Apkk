package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTBiller_Cat_SDTBiller_CatItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f12354k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12355a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12356b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12357c;

    /* renamed from: d, reason: collision with root package name */
    protected long f12358d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12359e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12360f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12361g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12362h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12363i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12364j;

    public SdtSDTBiller_Cat_SDTBiller_CatItem() {
        this(new u0(SdtSDTBiller_Cat_SDTBiller_CatItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12354k.get(str);
    }

    public long getgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_id() {
        return this.f12358d;
    }

    @k0
    public String getgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen() {
        return this.f12364j;
    }

    public String getgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen_gxi() {
        return this.f12362h;
    }

    public String getgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_nombre() {
        return this.f12363i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12361g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12355a = (byte) 1;
        this.f12364j = "";
        this.f12362h = "";
        this.f12363i = "";
        this.f12359e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12361g = false;
        this.f12359e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12357c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12359e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12356b = (short) 0;
                this.f12360f = false;
                if (d0.strcmp2(jVar.h0(), "BILLER_CAT_ID")) {
                    this.f12358d = getnumericvalue(jVar.m0());
                    this.f12360f = true;
                    if (t02 > 0) {
                        this.f12356b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "BILLER_CAT_Imagen")) {
                    this.f12364j = jVar.m0();
                    this.f12360f = true;
                    if (t02 > 0) {
                        this.f12356b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "BILLER_CAT_Imagen_GXI")) {
                    this.f12362h = jVar.m0();
                    this.f12360f = true;
                    if (t02 > 0) {
                        this.f12356b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "BILLER_CAT_Nombre")) {
                    this.f12363i = jVar.m0();
                    this.f12360f = true;
                    if (t02 > 0) {
                        this.f12356b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12360f) {
                    this.f12356b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12357c = (short) (this.f12357c + 1);
                if (this.f12356b == 0 || this.f12361g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12359e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12357c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("BILLER_CAT_ID", d0.trim(d0.str(this.f12358d, 12, 0)));
        String str = this.f12364j;
        dVar.b("BILLER_CAT_Imagen", (str == null || str.length() != 0) ? d0.trim(this.f12364j) : h2.r.b(this.f12362h));
        dVar.b("BILLER_CAT_Nombre", d0.trim(this.f12363i));
    }

    public void setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_id(long j10) {
        this.f12355a = (byte) 0;
        this.f12358d = j10;
    }

    public void setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen(String str) {
        this.f12355a = (byte) 0;
        this.f12364j = str;
    }

    public void setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen_gxi(String str) {
        this.f12355a = (byte) 0;
        this.f12362h = str;
    }

    public void setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_nombre(String str) {
        this.f12355a = (byte) 0;
        this.f12363i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTBiller_Cat.SDTBiller_CatItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("BILLER_CAT_ID", d0.trim(d0.str(this.f12358d, 12, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("BILLER_CAT_Imagen", this.f12364j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("BILLER_CAT_Imagen_GXI", this.f12362h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("BILLER_CAT_Nombre", this.f12363i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTBiller_Cat_SDTBiller_CatItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTBiller_Cat_SDTBiller_CatItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTBiller_Cat_SDTBiller_CatItem(u0 u0Var) {
        super(u0Var, "SdtSDTBiller_Cat_SDTBiller_CatItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("BILLER_CAT_ID", Long.valueOf(this.f12358d), false, false);
        AddObjectProperty("BILLER_CAT_Imagen", this.f12364j, false, false);
        AddObjectProperty("BILLER_CAT_Imagen_GXI", this.f12362h, false, false);
        AddObjectProperty("BILLER_CAT_Nombre", this.f12363i, false, false);
    }
}
