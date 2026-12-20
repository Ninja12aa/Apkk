package com.genexuscore.genexus.common.notifications;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtConfigurationProperty extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8095i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8096a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8097b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8098c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8099d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8100e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8101f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8102g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8103h;

    public SdtConfigurationProperty() {
        this(new u0(SdtConfigurationProperty.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8095i.get(str);
    }

    public String getgxTv_SdtConfigurationProperty_Propertyname() {
        return this.f8099d;
    }

    public String getgxTv_SdtConfigurationProperty_Propertyvalue() {
        return this.f8100e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8099d = "";
        this.f8096a = (byte) 1;
        this.f8100e = "";
        this.f8101f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8103h = false;
        this.f8101f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8098c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8101f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8097b = (short) 0;
                this.f8102g = false;
                if (d0.strcmp2(jVar.h0(), "PropertyName")) {
                    this.f8099d = jVar.m0();
                    this.f8102g = true;
                    if (t02 > 0) {
                        this.f8097b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PropertyValue")) {
                    this.f8100e = jVar.m0();
                    this.f8102g = true;
                    if (t02 > 0) {
                        this.f8097b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8102g) {
                    this.f8097b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8098c = (short) (this.f8098c + 1);
                if (this.f8097b == 0 || this.f8103h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8101f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8098c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtConfigurationProperty_Propertyname(String str) {
        this.f8096a = (byte) 0;
        this.f8099d = str;
    }

    public void setgxTv_SdtConfigurationProperty_Propertyvalue(String str) {
        this.f8096a = (byte) 0;
        this.f8100e = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ConfigurationProperty";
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
        kVar.s("PropertyName", this.f8099d);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("PropertyValue", this.f8100e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtConfigurationProperty(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtConfigurationProperty");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtConfigurationProperty(u0 u0Var) {
        super(u0Var, "SdtConfigurationProperty");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PropertyName", this.f8099d, false, false);
        AddObjectProperty("PropertyValue", this.f8100e, false, false);
    }
}
