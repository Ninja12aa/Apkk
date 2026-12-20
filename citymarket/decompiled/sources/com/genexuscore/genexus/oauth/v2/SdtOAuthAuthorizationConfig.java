package com.genexuscore.genexus.oauth.v2;

import b2.d;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtOAuthAuthorizationConfig extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8105j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8106a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8107b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8108c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8109d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8110e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8111f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8112g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8113h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8114i;

    public SdtOAuthAuthorizationConfig() {
        this(new u0(SdtOAuthAuthorizationConfig.class));
    }

    public void entitytosdt(d dVar) {
        setgxTv_SdtOAuthAuthorizationConfig_Accesstokenurl(dVar.k("AccessTokenUrl"));
        setgxTv_SdtOAuthAuthorizationConfig_Clientid(dVar.k("ClientId"));
        setgxTv_SdtOAuthAuthorizationConfig_Clientsecret(dVar.k("ClientSecret"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8105j.get(str);
    }

    public String getgxTv_SdtOAuthAuthorizationConfig_Accesstokenurl() {
        return this.f8114i;
    }

    public String getgxTv_SdtOAuthAuthorizationConfig_Clientid() {
        return this.f8112g;
    }

    public String getgxTv_SdtOAuthAuthorizationConfig_Clientsecret() {
        return this.f8113h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8114i = "";
        this.f8106a = (byte) 1;
        this.f8112g = "";
        this.f8113h = "";
        this.f8109d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8111f = false;
        this.f8109d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8108c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8109d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8107b = (short) 0;
                this.f8110e = false;
                if (d0.strcmp2(jVar.h0(), "AccessTokenUrl")) {
                    this.f8114i = jVar.m0();
                    this.f8110e = true;
                    if (t02 > 0) {
                        this.f8107b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClientId")) {
                    this.f8112g = jVar.m0();
                    this.f8110e = true;
                    if (t02 > 0) {
                        this.f8107b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClientSecret")) {
                    this.f8113h = jVar.m0();
                    this.f8110e = true;
                    if (t02 > 0) {
                        this.f8107b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8110e) {
                    this.f8107b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8108c = (short) (this.f8108c + 1);
                if (this.f8107b == 0 || this.f8111f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8109d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8108c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtOAuthAuthorizationConfig_Accesstokenurl(String str) {
        this.f8106a = (byte) 0;
        this.f8114i = str;
    }

    public void setgxTv_SdtOAuthAuthorizationConfig_Clientid(String str) {
        this.f8106a = (byte) 0;
        this.f8112g = str;
    }

    public void setgxTv_SdtOAuthAuthorizationConfig_Clientsecret(String str) {
        this.f8106a = (byte) 0;
        this.f8113h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "OAuthAuthorizationConfig";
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
        kVar.s("AccessTokenUrl", this.f8114i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ClientId", this.f8112g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ClientSecret", this.f8113h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtOAuthAuthorizationConfig(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtOAuthAuthorizationConfig");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtOAuthAuthorizationConfig(u0 u0Var) {
        super(u0Var, "SdtOAuthAuthorizationConfig");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("AccessTokenUrl", this.f8114i, false, false);
        AddObjectProperty("ClientId", this.f8112g, false, false);
        AddObjectProperty("ClientSecret", this.f8113h, false, false);
    }
}
