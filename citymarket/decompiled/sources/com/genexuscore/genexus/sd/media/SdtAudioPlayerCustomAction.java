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
public final class SdtAudioPlayerCustomAction extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8276k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8277a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8278b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8279c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8280d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8281e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8282f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8283g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8284h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8285i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8286j;

    public SdtAudioPlayerCustomAction() {
        this(new u0(SdtAudioPlayerCustomAction.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8276k.get(str);
    }

    public String getgxTv_SdtAudioPlayerCustomAction_Id() {
        return this.f8283g;
    }

    @k0
    public String getgxTv_SdtAudioPlayerCustomAction_Image() {
        return this.f8286j;
    }

    public String getgxTv_SdtAudioPlayerCustomAction_Image_gxi() {
        return this.f8285i;
    }

    public String getgxTv_SdtAudioPlayerCustomAction_Title() {
        return this.f8284h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8283g = "";
        this.f8277a = (byte) 1;
        this.f8284h = "";
        this.f8286j = "";
        this.f8285i = "";
        this.f8280d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8282f = false;
        this.f8280d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8279c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8280d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8278b = (short) 0;
                this.f8281e = false;
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f8283g = jVar.m0();
                    this.f8281e = true;
                    if (t02 > 0) {
                        this.f8278b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Title")) {
                    this.f8284h = jVar.m0();
                    this.f8281e = true;
                    if (t02 > 0) {
                        this.f8278b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Image")) {
                    this.f8286j = jVar.m0();
                    this.f8281e = true;
                    if (t02 > 0) {
                        this.f8278b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Image_GXI")) {
                    this.f8285i = jVar.m0();
                    this.f8281e = true;
                    if (t02 > 0) {
                        this.f8278b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8281e) {
                    this.f8278b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8279c = (short) (this.f8279c + 1);
                if (this.f8278b == 0 || this.f8282f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8280d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8279c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAudioPlayerCustomAction_Id(String str) {
        this.f8277a = (byte) 0;
        this.f8283g = str;
    }

    public void setgxTv_SdtAudioPlayerCustomAction_Image(String str) {
        this.f8277a = (byte) 0;
        this.f8286j = str;
    }

    public void setgxTv_SdtAudioPlayerCustomAction_Image_gxi(String str) {
        this.f8277a = (byte) 0;
        this.f8285i = str;
    }

    public void setgxTv_SdtAudioPlayerCustomAction_Title(String str) {
        this.f8277a = (byte) 0;
        this.f8284h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "AudioPlayerCustomAction";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "GeneXus";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Id", this.f8283g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Title", this.f8284h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Image", this.f8286j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Image_GXI", this.f8285i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtAudioPlayerCustomAction(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAudioPlayerCustomAction");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAudioPlayerCustomAction(u0 u0Var) {
        super(u0Var, "SdtAudioPlayerCustomAction");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Id", this.f8283g, false, false);
        AddObjectProperty("Title", this.f8284h, false, false);
        AddObjectProperty("Image", this.f8286j, false, false);
        AddObjectProperty("Image_GXI", this.f8285i, false, false);
    }
}
