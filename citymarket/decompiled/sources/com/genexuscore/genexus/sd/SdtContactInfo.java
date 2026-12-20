package com.genexuscore.genexus.sd;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtContactInfo extends c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f8208p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8209a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8210b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8211c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8212d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8213e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8214f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8215g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8216h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8217i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8218j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f8219k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8220l;

    /* renamed from: m, reason: collision with root package name */
    protected String f8221m;

    /* renamed from: n, reason: collision with root package name */
    protected String f8222n;

    /* renamed from: o, reason: collision with root package name */
    protected String f8223o;

    public SdtContactInfo() {
        this(new u0(SdtContactInfo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8208p.get(str);
    }

    public String getgxTv_SdtContactInfo_Companyname() {
        return this.f8216h;
    }

    public String getgxTv_SdtContactInfo_Displayname() {
        return this.f8212d;
    }

    public String getgxTv_SdtContactInfo_Email() {
        return this.f8220l;
    }

    public String getgxTv_SdtContactInfo_Firstname() {
        return this.f8213e;
    }

    public String getgxTv_SdtContactInfo_Lastname() {
        return this.f8214f;
    }

    public String getgxTv_SdtContactInfo_Notes() {
        return this.f8222n;
    }

    public String getgxTv_SdtContactInfo_Phone() {
        return this.f8215g;
    }

    @k0
    public String getgxTv_SdtContactInfo_Photo() {
        return this.f8223o;
    }

    public String getgxTv_SdtContactInfo_Photo_gxi() {
        return this.f8221m;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8212d = "";
        this.f8209a = (byte) 1;
        this.f8213e = "";
        this.f8214f = "";
        this.f8220l = "";
        this.f8215g = "";
        this.f8216h = "";
        this.f8223o = "";
        this.f8221m = "";
        this.f8222n = "";
        this.f8217i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8219k = false;
        this.f8217i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8211c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8217i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8210b = (short) 0;
                this.f8218j = false;
                if (d0.strcmp2(jVar.h0(), "DisplayName")) {
                    this.f8212d = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FirstName")) {
                    this.f8213e = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LastName")) {
                    this.f8214f = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EMail")) {
                    this.f8220l = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Phone")) {
                    this.f8215g = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CompanyName")) {
                    this.f8216h = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Photo")) {
                    this.f8223o = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Photo_GXI")) {
                    this.f8221m = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Notes")) {
                    this.f8222n = jVar.m0();
                    this.f8218j = true;
                    if (t02 > 0) {
                        this.f8210b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8218j) {
                    this.f8210b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8211c = (short) (this.f8211c + 1);
                if (this.f8210b == 0 || this.f8219k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8217i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8211c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtContactInfo_Companyname(String str) {
        this.f8209a = (byte) 0;
        this.f8216h = str;
    }

    public void setgxTv_SdtContactInfo_Displayname(String str) {
        this.f8209a = (byte) 0;
        this.f8212d = str;
    }

    public void setgxTv_SdtContactInfo_Email(String str) {
        this.f8209a = (byte) 0;
        this.f8220l = str;
    }

    public void setgxTv_SdtContactInfo_Firstname(String str) {
        this.f8209a = (byte) 0;
        this.f8213e = str;
    }

    public void setgxTv_SdtContactInfo_Lastname(String str) {
        this.f8209a = (byte) 0;
        this.f8214f = str;
    }

    public void setgxTv_SdtContactInfo_Notes(String str) {
        this.f8209a = (byte) 0;
        this.f8222n = str;
    }

    public void setgxTv_SdtContactInfo_Phone(String str) {
        this.f8209a = (byte) 0;
        this.f8215g = str;
    }

    public void setgxTv_SdtContactInfo_Photo(String str) {
        this.f8209a = (byte) 0;
        this.f8223o = str;
    }

    public void setgxTv_SdtContactInfo_Photo_gxi(String str) {
        this.f8209a = (byte) 0;
        this.f8221m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ContactInfo";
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
        kVar.s("DisplayName", this.f8212d);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("FirstName", this.f8213e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("LastName", this.f8214f);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("EMail", this.f8220l);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Phone", this.f8215g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CompanyName", this.f8216h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Photo", this.f8223o);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Photo_GXI", this.f8221m);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Notes", this.f8222n);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtContactInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtContactInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtContactInfo(u0 u0Var) {
        super(u0Var, "SdtContactInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("DisplayName", this.f8212d, false, false);
        AddObjectProperty("FirstName", this.f8213e, false, false);
        AddObjectProperty("LastName", this.f8214f, false, false);
        AddObjectProperty("EMail", this.f8220l, false, false);
        AddObjectProperty("Phone", this.f8215g, false, false);
        AddObjectProperty("CompanyName", this.f8216h, false, false);
        AddObjectProperty("Photo", this.f8223o, false, false);
        AddObjectProperty("Photo_GXI", this.f8221m, false, false);
        AddObjectProperty("Notes", this.f8222n, false, false);
    }
}
