package com.genexuscore.genexus.sd;

import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLoginExternalAdditionalParameters extends c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f8224m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8225a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8226b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8227c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8228d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8229e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8230f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8231g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8232h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8233i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8234j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f8235k;

    /* renamed from: l, reason: collision with root package name */
    protected p f8236l;

    public SdtLoginExternalAdditionalParameters() {
        this(new u0(SdtLoginExternalAdditionalParameters.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8224m.get(str);
    }

    public String getgxTv_SdtLoginExternalAdditionalParameters_Authenticationtypename() {
        return this.f8231g;
    }

    public byte getgxTv_SdtLoginExternalAdditionalParameters_Otpstep() {
        return this.f8226b;
    }

    public p getgxTv_SdtLoginExternalAdditionalParameters_Properties() {
        if (this.f8236l == null) {
            this.f8236l = new p(SdtLoginExternalAdditionalParameters_Property.class, "LoginExternalAdditionalParameters.Property", "GeneXus", this.remoteHandle);
        }
        this.f8227c = (byte) 0;
        this.f8225a = (byte) 0;
        return this.f8236l;
    }

    public boolean getgxTv_SdtLoginExternalAdditionalParameters_Properties_IsNull() {
        return this.f8236l == null;
    }

    public byte getgxTv_SdtLoginExternalAdditionalParameters_Properties_N() {
        return this.f8227c;
    }

    public String getgxTv_SdtLoginExternalAdditionalParameters_Repository() {
        return this.f8230f;
    }

    public boolean getgxTv_SdtLoginExternalAdditionalParameters_Usetwofactorauthentication() {
        return this.f8233i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8235k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8230f = "";
        this.f8225a = (byte) 1;
        this.f8231g = "";
        this.f8227c = (byte) 1;
        this.f8232h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8235k = false;
        this.f8232h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8229e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8232h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8228d = (short) 0;
                this.f8234j = false;
                if (d0.strcmp2(jVar.h0(), "Repository")) {
                    this.f8230f = jVar.m0();
                    this.f8234j = true;
                    if (t02 > 0) {
                        this.f8228d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AuthenticationTypeName")) {
                    this.f8231g = jVar.m0();
                    this.f8234j = true;
                    if (t02 > 0) {
                        this.f8228d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UseTwoFactorAuthentication")) {
                    this.f8233i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8234j = true;
                    if (t02 > 0) {
                        this.f8228d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OTPStep")) {
                    this.f8226b = (byte) getnumericvalue(jVar.m0());
                    this.f8234j = true;
                    if (t02 > 0) {
                        this.f8228d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), PropertiesTypeAPI.TYPE_NAME)) {
                    if (this.f8236l == null) {
                        this.f8236l = new p(SdtLoginExternalAdditionalParameters_Property.class, "LoginExternalAdditionalParameters.Property", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8236l.T(jVar, PropertiesTypeAPI.TYPE_NAME, PropertyTypeAPI.TYPE_NAME);
                    }
                    this.f8234j = true;
                    if (t02 > 0) {
                        this.f8228d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), PropertiesTypeAPI.TYPE_NAME)) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8234j) {
                    this.f8228d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8229e = (short) (this.f8229e + 1);
                if (this.f8228d == 0 || this.f8235k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8232h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8229e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Authenticationtypename(String str) {
        this.f8225a = (byte) 0;
        this.f8231g = str;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Otpstep(byte b10) {
        this.f8225a = (byte) 0;
        this.f8226b = b10;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Properties(p pVar) {
        this.f8227c = (byte) 0;
        this.f8225a = (byte) 0;
        this.f8236l = pVar;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Properties_SetNull() {
        this.f8227c = (byte) 1;
        this.f8236l = null;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Repository(String str) {
        this.f8225a = (byte) 0;
        this.f8230f = str;
    }

    public void setgxTv_SdtLoginExternalAdditionalParameters_Usetwofactorauthentication(boolean z10) {
        this.f8225a = (byte) 0;
        this.f8233i = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LoginExternalAdditionalParameters";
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
        kVar.s("Repository", this.f8230f);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("AuthenticationTypeName", this.f8231g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("UseTwoFactorAuthentication", d0.booltostr(this.f8233i));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("OTPStep", d0.trim(d0.str(this.f8226b, 1, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8236l != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8236l.f0(kVar, PropertiesTypeAPI.TYPE_NAME, str3, PropertyTypeAPI.TYPE_NAME, str3);
        }
        kVar.t();
    }

    public SdtLoginExternalAdditionalParameters(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLoginExternalAdditionalParameters");
        this.f8236l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLoginExternalAdditionalParameters(u0 u0Var) {
        super(u0Var, "SdtLoginExternalAdditionalParameters");
        this.f8236l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Repository", this.f8230f, false, false);
        AddObjectProperty("AuthenticationTypeName", this.f8231g, false, false);
        AddObjectProperty("UseTwoFactorAuthentication", Boolean.valueOf(this.f8233i), false, false);
        AddObjectProperty("OTPStep", Byte.valueOf(this.f8226b), false, false);
        p pVar = this.f8236l;
        if (pVar != null) {
            AddObjectProperty(PropertiesTypeAPI.TYPE_NAME, pVar, false, false);
        }
    }
}
