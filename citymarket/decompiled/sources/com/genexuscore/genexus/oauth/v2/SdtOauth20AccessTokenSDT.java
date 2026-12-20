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
public final class SdtOauth20AccessTokenSDT extends c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f8115m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8116a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8117b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8118c;

    /* renamed from: d, reason: collision with root package name */
    protected int f8119d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8120e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8121f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8122g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8123h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8124i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8125j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8126k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8127l;

    public SdtOauth20AccessTokenSDT() {
        this(new u0(SdtOauth20AccessTokenSDT.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8115m.get(str);
    }

    public String getgxTv_SdtOauth20AccessTokenSDT_Access_token() {
        return this.f8124i;
    }

    public int getgxTv_SdtOauth20AccessTokenSDT_Expires_in() {
        return this.f8119d;
    }

    public String getgxTv_SdtOauth20AccessTokenSDT_Refresh_token() {
        return this.f8126k;
    }

    public String getgxTv_SdtOauth20AccessTokenSDT_Scope() {
        return this.f8127l;
    }

    public String getgxTv_SdtOauth20AccessTokenSDT_Token_type() {
        return this.f8125j;
    }

    public String getgxTv_SdtOauth20AccessTokenSDT_User_guid() {
        return this.f8120e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8123h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8124i = "";
        this.f8116a = (byte) 1;
        this.f8125j = "";
        this.f8126k = "";
        this.f8127l = "";
        this.f8120e = "";
        this.f8121f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8123h = false;
        this.f8121f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8118c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8121f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8117b = (short) 0;
                this.f8122g = false;
                if (d0.strcmp2(jVar.h0(), "access_token")) {
                    this.f8124i = jVar.m0();
                    this.f8122g = true;
                    if (t02 > 0) {
                        this.f8117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token_type")) {
                    this.f8125j = jVar.m0();
                    this.f8122g = true;
                    if (t02 > 0) {
                        this.f8117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expires_in")) {
                    this.f8119d = (int) getnumericvalue(jVar.m0());
                    this.f8122g = true;
                    if (t02 > 0) {
                        this.f8117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "refresh_token")) {
                    this.f8126k = jVar.m0();
                    this.f8122g = true;
                    if (t02 > 0) {
                        this.f8117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "scope")) {
                    this.f8127l = jVar.m0();
                    this.f8122g = true;
                    if (t02 > 0) {
                        this.f8117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "user_guid")) {
                    this.f8120e = jVar.m0();
                    this.f8122g = true;
                    if (t02 > 0) {
                        this.f8117b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8122g) {
                    this.f8117b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8118c = (short) (this.f8118c + 1);
                if (this.f8117b == 0 || this.f8123h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8121f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8118c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        dVar.b("access_token", d0.trim(this.f8124i));
        dVar.b("token_type", d0.trim(this.f8125j));
        dVar.b("expires_in", d0.trim(d0.str(this.f8119d, 9, 0)));
        dVar.b("refresh_token", d0.trim(this.f8126k));
        dVar.b("scope", d0.trim(this.f8127l));
        dVar.b("user_guid", d0.trim(this.f8120e));
    }

    public void setgxTv_SdtOauth20AccessTokenSDT_Access_token(String str) {
        this.f8116a = (byte) 0;
        this.f8124i = str;
    }

    public void setgxTv_SdtOauth20AccessTokenSDT_Expires_in(int i10) {
        this.f8116a = (byte) 0;
        this.f8119d = i10;
    }

    public void setgxTv_SdtOauth20AccessTokenSDT_Refresh_token(String str) {
        this.f8116a = (byte) 0;
        this.f8126k = str;
    }

    public void setgxTv_SdtOauth20AccessTokenSDT_Scope(String str) {
        this.f8116a = (byte) 0;
        this.f8127l = str;
    }

    public void setgxTv_SdtOauth20AccessTokenSDT_Token_type(String str) {
        this.f8116a = (byte) 0;
        this.f8125j = str;
    }

    public void setgxTv_SdtOauth20AccessTokenSDT_User_guid(String str) {
        this.f8116a = (byte) 0;
        this.f8120e = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Oauth20AccessTokenSDT";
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
        kVar.s("access_token", this.f8124i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("token_type", this.f8125j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("expires_in", d0.trim(d0.str(this.f8119d, 9, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("refresh_token", this.f8126k);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("scope", this.f8127l);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("user_guid", this.f8120e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtOauth20AccessTokenSDT(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtOauth20AccessTokenSDT");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtOauth20AccessTokenSDT(u0 u0Var) {
        super(u0Var, "SdtOauth20AccessTokenSDT");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("access_token", this.f8124i, false, false);
        AddObjectProperty("token_type", this.f8125j, false, false);
        AddObjectProperty("expires_in", Integer.valueOf(this.f8119d), false, false);
        AddObjectProperty("refresh_token", this.f8126k, false, false);
        AddObjectProperty("scope", this.f8127l, false, false);
        AddObjectProperty("user_guid", this.f8120e, false, false);
    }
}
