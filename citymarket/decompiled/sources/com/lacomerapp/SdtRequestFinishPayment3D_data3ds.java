package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRequestFinishPayment3D_data3ds extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f10137h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10138a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10139b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10140c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10141d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10142e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10143f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10144g;

    public SdtRequestFinishPayment3D_data3ds() {
        this(new u0(SdtRequestFinishPayment3D_data3ds.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10137h.get(str);
    }

    public String getgxTv_SdtRequestFinishPayment3D_data3ds_Secureid3d() {
        return this.f10144g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10144g = "";
        this.f10138a = (byte) 1;
        this.f10141d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10143f = false;
        this.f10141d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10140c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10141d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10139b = (short) 0;
                this.f10142e = false;
                if (d0.strcmp2(jVar.h0(), "secureId3D")) {
                    this.f10144g = jVar.m0();
                    this.f10142e = true;
                    if (t02 > 0) {
                        this.f10139b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10142e) {
                    this.f10139b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10140c = (short) (this.f10140c + 1);
                if (this.f10139b == 0 || this.f10143f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10141d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10140c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRequestFinishPayment3D_data3ds_Secureid3d(String str) {
        this.f10138a = (byte) 0;
        this.f10144g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtRequestFinishPayment3D_data3ds(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRequestFinishPayment3D_data3ds");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RequestFinishPayment3D.data3ds";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("secureId3D", this.f10144g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRequestFinishPayment3D_data3ds(u0 u0Var) {
        super(u0Var, "SdtRequestFinishPayment3D_data3ds");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("secureId3D", this.f10144g, false, false);
    }
}
