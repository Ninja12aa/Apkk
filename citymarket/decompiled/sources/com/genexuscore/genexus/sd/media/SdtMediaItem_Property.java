package com.genexuscore.genexus.sd.media;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMediaItem_Property extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8341i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8342a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8343b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8344c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8345d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8346e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8347f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8348g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8349h;

    public SdtMediaItem_Property() {
        this(new u0(SdtMediaItem_Property.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8341i.get(str);
    }

    public String getgxTv_SdtMediaItem_Property_Key() {
        return this.f8348g;
    }

    public String getgxTv_SdtMediaItem_Property_Value() {
        return this.f8349h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8348g = "";
        this.f8342a = (byte) 1;
        this.f8349h = "";
        this.f8345d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8347f = false;
        this.f8345d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8344c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8345d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8343b = (short) 0;
                this.f8346e = false;
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_KEY)) {
                    this.f8348g = jVar.m0();
                    this.f8346e = true;
                    if (t02 > 0) {
                        this.f8343b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_VALUE)) {
                    this.f8349h = jVar.m0();
                    this.f8346e = true;
                    if (t02 > 0) {
                        this.f8343b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8346e) {
                    this.f8343b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8344c = (short) (this.f8344c + 1);
                if (this.f8343b == 0 || this.f8347f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8345d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8344c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMediaItem_Property_Key(String str) {
        this.f8342a = (byte) 0;
        this.f8348g = str;
    }

    public void setgxTv_SdtMediaItem_Property_Value(String str) {
        this.f8342a = (byte) 0;
        this.f8349h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "MediaItem.Property";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s(PropertyTypeAPI.PROPERTY_KEY, this.f8348g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s(PropertyTypeAPI.PROPERTY_VALUE, this.f8349h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtMediaItem_Property(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMediaItem_Property");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMediaItem_Property(u0 u0Var) {
        super(u0Var, "SdtMediaItem_Property");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(PropertyTypeAPI.PROPERTY_KEY, this.f8348g, false, false);
        AddObjectProperty(PropertyTypeAPI.PROPERTY_VALUE, this.f8349h, false, false);
    }
}
