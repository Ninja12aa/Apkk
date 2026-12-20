package com.genexuscore.genexus.sd.media;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtImagesCollection_Items extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8301i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8302a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8303b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8304c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8305d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8306e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8307f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8308g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8309h;

    public SdtImagesCollection_Items() {
        this(new u0(SdtImagesCollection_Items.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8301i.get(str);
    }

    @k0
    public String getgxTv_SdtImagesCollection_Items_Image() {
        return this.f8309h;
    }

    public String getgxTv_SdtImagesCollection_Items_Image_gxi() {
        return this.f8308g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8309h = "";
        this.f8302a = (byte) 1;
        this.f8308g = "";
        this.f8305d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8307f = false;
        this.f8305d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8304c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8305d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8303b = (short) 0;
                this.f8306e = false;
                if (d0.strcmp2(jVar.h0(), "Image")) {
                    this.f8309h = jVar.m0();
                    this.f8306e = true;
                    if (t02 > 0) {
                        this.f8303b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Image_GXI")) {
                    this.f8308g = jVar.m0();
                    this.f8306e = true;
                    if (t02 > 0) {
                        this.f8303b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8306e) {
                    this.f8303b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8304c = (short) (this.f8304c + 1);
                if (this.f8303b == 0 || this.f8307f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8305d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8304c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtImagesCollection_Items_Image(String str) {
        this.f8302a = (byte) 0;
        this.f8309h = str;
    }

    public void setgxTv_SdtImagesCollection_Items_Image_gxi(String str) {
        this.f8302a = (byte) 0;
        this.f8308g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ImagesCollection.Items";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Image", this.f8309h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Image_GXI", this.f8308g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtImagesCollection_Items(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtImagesCollection_Items");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtImagesCollection_Items(u0 u0Var) {
        super(u0Var, "SdtImagesCollection_Items");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Image", this.f8309h, false, false);
        AddObjectProperty("Image_GXI", this.f8308g, false, false);
    }
}
