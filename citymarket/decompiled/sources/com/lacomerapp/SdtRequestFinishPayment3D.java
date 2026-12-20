package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRequestFinishPayment3D extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f10109m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10110a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10111b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f10112c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f10113d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10114e;

    /* renamed from: f, reason: collision with root package name */
    protected short f10115f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10116g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10117h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f10118i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtRequestFinishPayment3D_orderData f10119j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtRequestFinishPayment3D_cardData f10120k;

    /* renamed from: l, reason: collision with root package name */
    protected SdtRequestFinishPayment3D_data3ds f10121l;

    public SdtRequestFinishPayment3D() {
        this(new u0(SdtRequestFinishPayment3D.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10109m.get(str);
    }

    public SdtRequestFinishPayment3D_cardData getgxTv_SdtRequestFinishPayment3D_Carddata() {
        if (this.f10120k == null) {
            this.f10120k = new SdtRequestFinishPayment3D_cardData(this.remoteHandle, this.context);
        }
        this.f10112c = (byte) 0;
        this.f10111b = (byte) 0;
        return this.f10120k;
    }

    public boolean getgxTv_SdtRequestFinishPayment3D_Carddata_IsNull() {
        return this.f10120k == null;
    }

    public byte getgxTv_SdtRequestFinishPayment3D_Carddata_N() {
        return this.f10112c;
    }

    public SdtRequestFinishPayment3D_data3ds getgxTv_SdtRequestFinishPayment3D_Data3ds() {
        if (this.f10121l == null) {
            this.f10121l = new SdtRequestFinishPayment3D_data3ds(this.remoteHandle, this.context);
        }
        this.f10113d = (byte) 0;
        this.f10111b = (byte) 0;
        return this.f10121l;
    }

    public boolean getgxTv_SdtRequestFinishPayment3D_Data3ds_IsNull() {
        return this.f10121l == null;
    }

    public byte getgxTv_SdtRequestFinishPayment3D_Data3ds_N() {
        return this.f10113d;
    }

    public SdtRequestFinishPayment3D_orderData getgxTv_SdtRequestFinishPayment3D_Orderdata() {
        if (this.f10119j == null) {
            this.f10119j = new SdtRequestFinishPayment3D_orderData(this.remoteHandle, this.context);
        }
        this.f10110a = (byte) 0;
        this.f10111b = (byte) 0;
        return this.f10119j;
    }

    public boolean getgxTv_SdtRequestFinishPayment3D_Orderdata_IsNull() {
        return this.f10119j == null;
    }

    public byte getgxTv_SdtRequestFinishPayment3D_Orderdata_N() {
        return this.f10110a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10110a = (byte) 1;
        this.f10111b = (byte) 1;
        this.f10112c = (byte) 1;
        this.f10113d = (byte) 1;
        this.f10116g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10118i = false;
        this.f10116g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10115f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10116g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10114e = (short) 0;
                this.f10117h = false;
                if (d0.strcmp2(jVar.h0(), "orderData")) {
                    if (this.f10119j == null) {
                        this.f10119j = new SdtRequestFinishPayment3D_orderData(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10119j.readxml(jVar, "orderData");
                    this.f10117h = true;
                    if (readxml > 0) {
                        this.f10114e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cardData")) {
                    if (this.f10120k == null) {
                        this.f10120k = new SdtRequestFinishPayment3D_cardData(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f10120k.readxml(jVar, "cardData");
                    this.f10117h = true;
                    if (readxml2 > 0) {
                        this.f10114e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "data3ds")) {
                    if (this.f10121l == null) {
                        this.f10121l = new SdtRequestFinishPayment3D_data3ds(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f10121l.readxml(jVar, "data3ds");
                    this.f10117h = true;
                    if (readxml3 > 0) {
                        this.f10114e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10117h) {
                    this.f10114e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10115f = (short) (this.f10115f + 1);
                if (this.f10114e == 0 || this.f10118i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10116g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10115f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRequestFinishPayment3D_Carddata(SdtRequestFinishPayment3D_cardData sdtRequestFinishPayment3D_cardData) {
        this.f10112c = (byte) 0;
        this.f10111b = (byte) 0;
        this.f10120k = sdtRequestFinishPayment3D_cardData;
    }

    public void setgxTv_SdtRequestFinishPayment3D_Carddata_SetNull() {
        this.f10112c = (byte) 1;
        this.f10120k = null;
    }

    public void setgxTv_SdtRequestFinishPayment3D_Data3ds(SdtRequestFinishPayment3D_data3ds sdtRequestFinishPayment3D_data3ds) {
        this.f10113d = (byte) 0;
        this.f10111b = (byte) 0;
        this.f10121l = sdtRequestFinishPayment3D_data3ds;
    }

    public void setgxTv_SdtRequestFinishPayment3D_Data3ds_SetNull() {
        this.f10113d = (byte) 1;
        this.f10121l = null;
    }

    public void setgxTv_SdtRequestFinishPayment3D_Orderdata(SdtRequestFinishPayment3D_orderData sdtRequestFinishPayment3D_orderData) {
        this.f10110a = (byte) 0;
        this.f10111b = (byte) 0;
        this.f10119j = sdtRequestFinishPayment3D_orderData;
    }

    public void setgxTv_SdtRequestFinishPayment3D_Orderdata_SetNull() {
        this.f10110a = (byte) 1;
        this.f10119j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RequestFinishPayment3D";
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
        if (this.f10119j != null) {
            this.f10119j.writexml(kVar, "orderData", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f10120k != null) {
            this.f10120k.writexml(kVar, "cardData", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f10121l != null) {
            this.f10121l.writexml(kVar, "data3ds", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRequestFinishPayment3D(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRequestFinishPayment3D");
        this.f10119j = null;
        this.f10120k = null;
        this.f10121l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRequestFinishPayment3D(u0 u0Var) {
        super(u0Var, "SdtRequestFinishPayment3D");
        this.f10119j = null;
        this.f10120k = null;
        this.f10121l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtRequestFinishPayment3D_orderData sdtRequestFinishPayment3D_orderData = this.f10119j;
        if (sdtRequestFinishPayment3D_orderData != null) {
            AddObjectProperty("orderData", sdtRequestFinishPayment3D_orderData, false, false);
        }
        SdtRequestFinishPayment3D_cardData sdtRequestFinishPayment3D_cardData = this.f10120k;
        if (sdtRequestFinishPayment3D_cardData != null) {
            AddObjectProperty("cardData", sdtRequestFinishPayment3D_cardData, false, false);
        }
        SdtRequestFinishPayment3D_data3ds sdtRequestFinishPayment3D_data3ds = this.f10121l;
        if (sdtRequestFinishPayment3D_data3ds != null) {
            AddObjectProperty("data3ds", sdtRequestFinishPayment3D_data3ds, false, false);
        }
    }
}
