package com.genexuscore.genexus.sd.media;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMediaItem extends c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f8310t = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8311a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8312b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8313c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8314d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8315e;

    /* renamed from: f, reason: collision with root package name */
    protected long f8316f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8317g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8318h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8319i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8320j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8321k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8322l;

    /* renamed from: m, reason: collision with root package name */
    protected String f8323m;

    /* renamed from: n, reason: collision with root package name */
    protected String f8324n;

    /* renamed from: o, reason: collision with root package name */
    protected String f8325o;

    /* renamed from: p, reason: collision with root package name */
    protected String f8326p;

    /* renamed from: q, reason: collision with root package name */
    protected String f8327q;

    /* renamed from: r, reason: collision with root package name */
    protected String f8328r;

    /* renamed from: s, reason: collision with root package name */
    protected p f8329s;

    public SdtMediaItem() {
        this(new u0(SdtMediaItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8310t.get(str);
    }

    public String getgxTv_SdtMediaItem_Contenttype() {
        return this.f8323m;
    }

    public String getgxTv_SdtMediaItem_Description() {
        return this.f8326p;
    }

    public long getgxTv_SdtMediaItem_Duration() {
        return this.f8316f;
    }

    public String getgxTv_SdtMediaItem_Id() {
        return this.f8321k;
    }

    @k0
    public String getgxTv_SdtMediaItem_Image() {
        return this.f8328r;
    }

    public String getgxTv_SdtMediaItem_Image_gxi() {
        return this.f8327q;
    }

    public boolean getgxTv_SdtMediaItem_Isfavorite() {
        return this.f8318h;
    }

    public p getgxTv_SdtMediaItem_Metadata() {
        if (this.f8329s == null) {
            this.f8329s = new p(SdtMediaItem_Property.class, "MediaItem.Property", "GeneXus", this.remoteHandle);
        }
        this.f8312b = (byte) 0;
        this.f8311a = (byte) 0;
        return this.f8329s;
    }

    public boolean getgxTv_SdtMediaItem_Metadata_IsNull() {
        return this.f8329s == null;
    }

    public byte getgxTv_SdtMediaItem_Metadata_N() {
        return this.f8312b;
    }

    public short getgxTv_SdtMediaItem_Streamtype() {
        return this.f8313c;
    }

    public String getgxTv_SdtMediaItem_Subtitle() {
        return this.f8325o;
    }

    public String getgxTv_SdtMediaItem_Title() {
        return this.f8324n;
    }

    public String getgxTv_SdtMediaItem_Uri() {
        return this.f8322l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8320j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8321k = "";
        this.f8311a = (byte) 1;
        this.f8322l = "";
        this.f8323m = "";
        this.f8324n = "";
        this.f8325o = "";
        this.f8326p = "";
        this.f8328r = "";
        this.f8327q = "";
        this.f8312b = (byte) 1;
        this.f8317g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8320j = false;
        this.f8317g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8315e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8317g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8314d = (short) 0;
                this.f8319i = false;
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f8321k = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Uri")) {
                    this.f8322l = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ContentType")) {
                    this.f8323m = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StreamType")) {
                    this.f8313c = (short) getnumericvalue(jVar.m0());
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Title")) {
                    this.f8324n = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Subtitle")) {
                    this.f8325o = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Description")) {
                    this.f8326p = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Image")) {
                    this.f8328r = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Image_GXI")) {
                    this.f8327q = jVar.m0();
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Duration")) {
                    this.f8316f = getnumericvalue(jVar.m0());
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsFavorite")) {
                    this.f8318h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Metadata")) {
                    if (this.f8329s == null) {
                        this.f8329s = new p(SdtMediaItem_Property.class, "MediaItem.Property", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8329s.T(jVar, "Metadata", PropertyTypeAPI.TYPE_NAME);
                    }
                    this.f8319i = true;
                    if (t02 > 0) {
                        this.f8314d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Metadata")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8319i) {
                    this.f8314d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8315e = (short) (this.f8315e + 1);
                if (this.f8314d == 0 || this.f8320j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8317g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8315e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMediaItem_Contenttype(String str) {
        this.f8311a = (byte) 0;
        this.f8323m = str;
    }

    public void setgxTv_SdtMediaItem_Description(String str) {
        this.f8311a = (byte) 0;
        this.f8326p = str;
    }

    public void setgxTv_SdtMediaItem_Duration(long j10) {
        this.f8311a = (byte) 0;
        this.f8316f = j10;
    }

    public void setgxTv_SdtMediaItem_Id(String str) {
        this.f8311a = (byte) 0;
        this.f8321k = str;
    }

    public void setgxTv_SdtMediaItem_Image(String str) {
        this.f8311a = (byte) 0;
        this.f8328r = str;
    }

    public void setgxTv_SdtMediaItem_Image_gxi(String str) {
        this.f8311a = (byte) 0;
        this.f8327q = str;
    }

    public void setgxTv_SdtMediaItem_Isfavorite(boolean z10) {
        this.f8311a = (byte) 0;
        this.f8318h = z10;
    }

    public void setgxTv_SdtMediaItem_Metadata(p pVar) {
        this.f8312b = (byte) 0;
        this.f8311a = (byte) 0;
        this.f8329s = pVar;
    }

    public void setgxTv_SdtMediaItem_Metadata_SetNull() {
        this.f8312b = (byte) 1;
        this.f8329s = null;
    }

    public void setgxTv_SdtMediaItem_Streamtype(short s10) {
        this.f8311a = (byte) 0;
        this.f8313c = s10;
    }

    public void setgxTv_SdtMediaItem_Subtitle(String str) {
        this.f8311a = (byte) 0;
        this.f8325o = str;
    }

    public void setgxTv_SdtMediaItem_Title(String str) {
        this.f8311a = (byte) 0;
        this.f8324n = str;
    }

    public void setgxTv_SdtMediaItem_Uri(String str) {
        this.f8311a = (byte) 0;
        this.f8322l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "MediaItem";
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
        kVar.s("Id", this.f8321k);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Uri", this.f8322l);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ContentType", this.f8323m);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("StreamType", d0.trim(d0.str(this.f8313c, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Title", this.f8324n);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Subtitle", this.f8325o);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Description", this.f8326p);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Image", this.f8328r);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Image_GXI", this.f8327q);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Duration", d0.trim(d0.str(this.f8316f, 12, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("IsFavorite", d0.booltostr(this.f8318h));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8329s != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8329s.f0(kVar, "Metadata", str3, PropertyTypeAPI.TYPE_NAME, str3);
        }
        kVar.t();
    }

    public SdtMediaItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMediaItem");
        this.f8329s = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMediaItem(u0 u0Var) {
        super(u0Var, "SdtMediaItem");
        this.f8329s = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Id", this.f8321k, false, false);
        AddObjectProperty("Uri", this.f8322l, false, false);
        AddObjectProperty("ContentType", this.f8323m, false, false);
        AddObjectProperty("StreamType", Short.valueOf(this.f8313c), false, false);
        AddObjectProperty("Title", this.f8324n, false, false);
        AddObjectProperty("Subtitle", this.f8325o, false, false);
        AddObjectProperty("Description", this.f8326p, false, false);
        AddObjectProperty("Image", this.f8328r, false, false);
        AddObjectProperty("Image_GXI", this.f8327q, false, false);
        AddObjectProperty("Duration", Long.valueOf(this.f8316f), false, false);
        AddObjectProperty("IsFavorite", Boolean.valueOf(this.f8318h), false, false);
        p pVar = this.f8329s;
        if (pVar != null) {
            AddObjectProperty("Metadata", pVar, false, false);
        }
    }
}
