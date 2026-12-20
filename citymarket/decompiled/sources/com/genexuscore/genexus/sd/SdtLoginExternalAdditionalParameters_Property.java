package com.genexuscore.genexus.sd;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLoginExternalAdditionalParameters_Property extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8237i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8238a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8239b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8240c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8241d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8242e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8243f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8244g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8245h;

    public SdtLoginExternalAdditionalParameters_Property() {
        this(new u0(SdtLoginExternalAdditionalParameters_Property.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8237i.get(str);
    }

    public String getgxTv_SdtLoginExternalAdditionalParameters_Property_Id() {
        return this.f8241d;
    }

    public String getgxTv_SdtLoginExternalAdditionalParameters_Property_Value() {
        return this.f8242e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8241d = "";
        this.f8238a = (byte) 1;
        this.f8242e = "";
        this.f8243f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8245h = false;
        this.f8243f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8240c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8243f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8239b = (short) 0;
                this.f8244g = false;
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f8241d = jVar.m0();
                    this.f8244g = true;
                    if (t02 > 0) {
                        this.f8239b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_VALUE)) {
                    this.f8242e = jVar.m0();
                    this.f8244g = true;
                    if (t02 > 0) {
                        this.f8239b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8244g) {
                    this.f8239b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8240c = (short) (this.f8240c + 1);
                if (this.f8239b == 0 || this.f8245h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8243f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8240c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Property_Id(String str) {
        this.f8238a = (byte) 0;
        this.f8241d = str;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Property_Value(String str) {
        this.f8238a = (byte) 0;
        this.f8242e = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LoginExternalAdditionalParameters.Property";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Id", this.f8241d);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s(PropertyTypeAPI.PROPERTY_VALUE, this.f8242e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtLoginExternalAdditionalParameters_Property(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLoginExternalAdditionalParameters_Property");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLoginExternalAdditionalParameters_Property(u0 u0Var) {
        super(u0Var, "SdtLoginExternalAdditionalParameters_Property");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Id", this.f8241d, false, false);
        AddObjectProperty(PropertyTypeAPI.PROPERTY_VALUE, this.f8242e, false, false);
    }
}
