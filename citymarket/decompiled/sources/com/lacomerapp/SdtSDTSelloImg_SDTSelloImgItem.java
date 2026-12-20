package com.lacomerapp;

import com.google.android.gms.common.internal.ImagesContract;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSelloImg_SDTSelloImgItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13902j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13903a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13904b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13905c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13906d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13907e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13908f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13909g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13910h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13911i;

    public SdtSDTSelloImg_SDTSelloImgItem() {
        this(new u0(SdtSDTSelloImg_SDTSelloImgItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTSelloImg_SDTSelloImgItem_Sello(dVar.k("sello"));
        setgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url(dVar.k(ImagesContract.URL));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13902j.get(str);
    }

    @k0
    public String getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Sello() {
        return this.f13911i;
    }

    public String getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Sello_gxi() {
        return this.f13909g;
    }

    public String getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url() {
        return this.f13910h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13911i = "";
        this.f13903a = (byte) 1;
        this.f13909g = "";
        this.f13910h = "";
        this.f13906d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13908f = false;
        this.f13906d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13905c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13906d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13904b = (short) 0;
                this.f13907e = false;
                if (d0.strcmp2(jVar.h0(), "sello")) {
                    this.f13911i = jVar.m0();
                    this.f13907e = true;
                    if (t02 > 0) {
                        this.f13904b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sello_GXI")) {
                    this.f13909g = jVar.m0();
                    this.f13907e = true;
                    if (t02 > 0) {
                        this.f13904b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), ImagesContract.URL)) {
                    this.f13910h = jVar.m0();
                    this.f13907e = true;
                    if (t02 > 0) {
                        this.f13904b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13907e) {
                    this.f13904b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13905c = (short) (this.f13905c + 1);
                if (this.f13904b == 0 || this.f13908f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13906d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13905c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f13911i;
        dVar.b("sello", (str == null || str.length() != 0) ? d0.trim(this.f13911i) : h2.r.b(this.f13909g));
        dVar.b(ImagesContract.URL, d0.trim(this.f13910h));
    }

    public void setgxTv_SdtSDTSelloImg_SDTSelloImgItem_Sello(String str) {
        this.f13903a = (byte) 0;
        this.f13911i = str;
    }

    public void setgxTv_SdtSDTSelloImg_SDTSelloImgItem_Sello_gxi(String str) {
        this.f13903a = (byte) 0;
        this.f13909g = str;
    }

    public void setgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url(String str) {
        this.f13903a = (byte) 0;
        this.f13910h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTSelloImg.SDTSelloImgItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("sello", this.f13911i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sello_GXI", this.f13909g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(ImagesContract.URL, this.f13910h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSelloImg_SDTSelloImgItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSelloImg_SDTSelloImgItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSelloImg_SDTSelloImgItem(u0 u0Var) {
        super(u0Var, "SdtSDTSelloImg_SDTSelloImgItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("sello", this.f13911i, false, false);
        AddObjectProperty("sello_GXI", this.f13909g, false, false);
        AddObjectProperty(ImagesContract.URL, this.f13910h, false, false);
    }
}
