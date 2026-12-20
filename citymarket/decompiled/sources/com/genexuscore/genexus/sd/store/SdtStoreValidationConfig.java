package com.genexuscore.genexus.sd.store;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtStoreValidationConfig extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8525k;

    /* renamed from: a, reason: collision with root package name */
    protected byte f8526a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8527b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8528c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8529d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8530e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8531f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8532g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8533h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8534i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8535j;

    static {
        HashMap hashMap = new HashMap();
        f8525k = hashMap;
        hashMap.put("googleServiceAccount", "Googleplayserviceaccount");
        f8525k.put("googleCertificate", "Googleplaycertificatepath");
        f8525k.put("googleCertificatePassword", "Googleplaycertificatepassword");
        f8525k.put("appleKey", "Applestoresecretkey");
    }

    public SdtStoreValidationConfig() {
        this(new u0(SdtStoreValidationConfig.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8525k.get(str);
    }

    public String getgxTv_SdtStoreValidationConfig_Applestoresecretkey() {
        return this.f8532g;
    }

    public String getgxTv_SdtStoreValidationConfig_Googleplaycertificatepassword() {
        return this.f8531f;
    }

    public String getgxTv_SdtStoreValidationConfig_Googleplaycertificatepath() {
        return this.f8530e;
    }

    public String getgxTv_SdtStoreValidationConfig_Googleplayserviceaccount() {
        return this.f8529d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8529d = "";
        this.f8526a = (byte) 1;
        this.f8530e = "";
        this.f8531f = "";
        this.f8532g = "";
        this.f8533h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8535j = false;
        this.f8533h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8528c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8533h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8527b = (short) 0;
                this.f8534i = false;
                if (d0.strcmp2(jVar.h0(), "GooglePlayServiceAccount")) {
                    this.f8529d = jVar.m0();
                    this.f8534i = true;
                    if (t02 > 0) {
                        this.f8527b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "GooglePlayCertificatePath")) {
                    this.f8530e = jVar.m0();
                    this.f8534i = true;
                    if (t02 > 0) {
                        this.f8527b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "GooglePlayCertificatePassword")) {
                    this.f8531f = jVar.m0();
                    this.f8534i = true;
                    if (t02 > 0) {
                        this.f8527b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppleStoreSecretKey")) {
                    this.f8532g = jVar.m0();
                    this.f8534i = true;
                    if (t02 > 0) {
                        this.f8527b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8534i) {
                    this.f8527b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8528c = (short) (this.f8528c + 1);
                if (this.f8527b == 0 || this.f8535j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8533h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8528c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtStoreValidationConfig_Applestoresecretkey(String str) {
        this.f8526a = (byte) 0;
        this.f8532g = str;
    }

    public void setgxTv_SdtStoreValidationConfig_Googleplaycertificatepassword(String str) {
        this.f8526a = (byte) 0;
        this.f8531f = str;
    }

    public void setgxTv_SdtStoreValidationConfig_Googleplaycertificatepath(String str) {
        this.f8526a = (byte) 0;
        this.f8530e = str;
    }

    public void setgxTv_SdtStoreValidationConfig_Googleplayserviceaccount(String str) {
        this.f8526a = (byte) 0;
        this.f8529d = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "StoreValidationConfig";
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
        kVar.s("GooglePlayServiceAccount", this.f8529d);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("GooglePlayCertificatePath", this.f8530e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("GooglePlayCertificatePassword", this.f8531f);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("AppleStoreSecretKey", this.f8532g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtStoreValidationConfig(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtStoreValidationConfig");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtStoreValidationConfig(u0 u0Var) {
        super(u0Var, "SdtStoreValidationConfig");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("googleServiceAccount", this.f8529d, false, false);
        AddObjectProperty("googleCertificate", this.f8530e, false, false);
        AddObjectProperty("googleCertificatePassword", this.f8531f, false, false);
        AddObjectProperty("appleKey", this.f8532g, false, false);
    }
}
