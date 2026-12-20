package com.genexuscore.genexus.sd;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.s;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMapRegion extends c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f8246m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8247a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8248b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8249c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8250d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8251e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8252f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8253g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8254h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8255i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8256j;

    /* renamed from: k, reason: collision with root package name */
    protected s f8257k;

    /* renamed from: l, reason: collision with root package name */
    protected s f8258l;

    public SdtMapRegion() {
        this(new u0(SdtMapRegion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8246m.get(str);
    }

    public byte getgxTv_SdtMapRegion_Maxzoom() {
        return this.f8249c;
    }

    public byte getgxTv_SdtMapRegion_Minzoom() {
        return this.f8248b;
    }

    public String getgxTv_SdtMapRegion_Name() {
        return this.f8256j;
    }

    public s getgxTv_SdtMapRegion_Northeast() {
        return this.f8257k;
    }

    public s getgxTv_SdtMapRegion_Southwest() {
        return this.f8258l;
    }

    public short getgxTv_SdtMapRegion_Status() {
        return this.f8250d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8255i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8256j = "";
        this.f8247a = (byte) 1;
        this.f8257k = new s();
        this.f8258l = new s();
        this.f8253g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8255i = false;
        this.f8253g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8252f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8253g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8251e = (short) 0;
                this.f8254h = false;
                if (d0.strcmp2(jVar.h0(), "Name")) {
                    this.f8256j = jVar.m0();
                    this.f8254h = true;
                    if (t02 > 0) {
                        this.f8251e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NorthEast")) {
                    this.f8257k = new s(jVar.m0());
                    this.f8254h = true;
                    if (t02 > 0) {
                        this.f8251e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SouthWest")) {
                    this.f8258l = new s(jVar.m0());
                    this.f8254h = true;
                    if (t02 > 0) {
                        this.f8251e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MinZoom")) {
                    this.f8248b = (byte) getnumericvalue(jVar.m0());
                    this.f8254h = true;
                    if (t02 > 0) {
                        this.f8251e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MaxZoom")) {
                    this.f8249c = (byte) getnumericvalue(jVar.m0());
                    this.f8254h = true;
                    if (t02 > 0) {
                        this.f8251e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Status")) {
                    this.f8250d = (short) getnumericvalue(jVar.m0());
                    this.f8254h = true;
                    if (t02 > 0) {
                        this.f8251e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8254h) {
                    this.f8251e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8252f = (short) (this.f8252f + 1);
                if (this.f8251e == 0 || this.f8255i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8253g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8252f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMapRegion_Maxzoom(byte b10) {
        this.f8247a = (byte) 0;
        this.f8249c = b10;
    }

    public void setgxTv_SdtMapRegion_Minzoom(byte b10) {
        this.f8247a = (byte) 0;
        this.f8248b = b10;
    }

    public void setgxTv_SdtMapRegion_Name(String str) {
        this.f8247a = (byte) 0;
        this.f8256j = str;
    }

    public void setgxTv_SdtMapRegion_Northeast(s sVar) {
        this.f8247a = (byte) 0;
        this.f8257k = sVar;
    }

    public void setgxTv_SdtMapRegion_Southwest(s sVar) {
        this.f8247a = (byte) 0;
        this.f8258l = sVar;
    }

    public void setgxTv_SdtMapRegion_Status(short s10) {
        this.f8247a = (byte) 0;
        this.f8250d = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "MapRegion";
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
        kVar.s("Name", this.f8256j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("NorthEast", this.f8257k.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("SouthWest", this.f8258l.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("MinZoom", d0.trim(d0.str(this.f8248b, 2, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("MaxZoom", d0.trim(d0.str(this.f8249c, 2, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Status", d0.trim(d0.str(this.f8250d, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtMapRegion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMapRegion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMapRegion(u0 u0Var) {
        super(u0Var, "SdtMapRegion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Name", this.f8256j, false, false);
        AddObjectProperty("NorthEast", this.f8257k, false, false);
        AddObjectProperty("SouthWest", this.f8258l, false, false);
        AddObjectProperty("MinZoom", Byte.valueOf(this.f8248b), false, false);
        AddObjectProperty("MaxZoom", Byte.valueOf(this.f8249c), false, false);
        AddObjectProperty("Status", Short.valueOf(this.f8250d), false, false);
    }
}
