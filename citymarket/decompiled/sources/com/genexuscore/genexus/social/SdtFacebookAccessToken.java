package com.genexuscore.genexus.social;

import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.b0;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtFacebookAccessToken extends c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f8603u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8604a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8605b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8606c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f8607d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f8608e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8609f;

    /* renamed from: g, reason: collision with root package name */
    protected short f8610g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8611h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8612i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8613j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8614k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8615l;

    /* renamed from: m, reason: collision with root package name */
    protected String f8616m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f8617n;

    /* renamed from: o, reason: collision with root package name */
    protected Date f8618o;

    /* renamed from: p, reason: collision with root package name */
    protected Date f8619p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f8620q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f8621r;

    /* renamed from: s, reason: collision with root package name */
    protected b0 f8622s;

    /* renamed from: t, reason: collision with root package name */
    protected b0 f8623t;

    public SdtFacebookAccessToken() {
        this(new u0(SdtFacebookAccessToken.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8603u.get(str);
    }

    public String getgxTv_SdtFacebookAccessToken_Accesstoken() {
        return this.f8611h;
    }

    public String getgxTv_SdtFacebookAccessToken_Applicationid() {
        return this.f8612i;
    }

    public b0 getgxTv_SdtFacebookAccessToken_Declinedpermissions() {
        if (this.f8623t == null) {
            this.f8623t = new b0(String.class, "internal", "");
        }
        this.f8606c = (byte) 0;
        this.f8604a = (byte) 0;
        return this.f8623t;
    }

    public boolean getgxTv_SdtFacebookAccessToken_Declinedpermissions_IsNull() {
        return this.f8623t == null;
    }

    public byte getgxTv_SdtFacebookAccessToken_Declinedpermissions_N() {
        return this.f8606c;
    }

    public Date getgxTv_SdtFacebookAccessToken_Expirationdate() {
        return this.f8617n;
    }

    public Date getgxTv_SdtFacebookAccessToken_Lastrefreshdate() {
        return this.f8618o;
    }

    public b0 getgxTv_SdtFacebookAccessToken_Permissions() {
        if (this.f8622s == null) {
            this.f8622s = new b0(String.class, "internal", "");
        }
        this.f8605b = (byte) 0;
        this.f8604a = (byte) 0;
        return this.f8622s;
    }

    public boolean getgxTv_SdtFacebookAccessToken_Permissions_IsNull() {
        return this.f8622s == null;
    }

    public byte getgxTv_SdtFacebookAccessToken_Permissions_N() {
        return this.f8605b;
    }

    public String getgxTv_SdtFacebookAccessToken_Userid() {
        return this.f8613j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8611h = "";
        this.f8604a = (byte) 1;
        this.f8612i = "";
        this.f8613j = "";
        this.f8605b = (byte) 1;
        this.f8606c = (byte) 1;
        this.f8617n = d0.resetTime(d0.nullDate());
        this.f8607d = (byte) 1;
        this.f8618o = d0.resetTime(d0.nullDate());
        this.f8608e = (byte) 1;
        this.f8614k = "";
        this.f8615l = "";
        this.f8616m = "";
        this.f8619p = d0.resetTime(d0.nullDate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, short] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        String str2;
        String str3;
        boolean z10;
        short s10;
        ?? r22 = 0;
        this.f8621r = false;
        this.f8614k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8610g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8614k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8609f = r22;
                this.f8620q = r22;
                if (d0.strcmp2(jVar.h0(), "AccessToken")) {
                    this.f8611h = jVar.m0();
                    this.f8620q = true;
                    if (t02 > 0) {
                        this.f8609f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ApplicationId")) {
                    this.f8612i = jVar.m0();
                    this.f8620q = true;
                    if (t02 > 0) {
                        this.f8609f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UserId")) {
                    this.f8613j = jVar.m0();
                    this.f8620q = true;
                    if (t02 > 0) {
                        this.f8609f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Permissions")) {
                    if (this.f8622s == null) {
                        this.f8622s = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8622s.T(jVar, "Permissions", "Item");
                    }
                    this.f8620q = true;
                    if (t02 > 0) {
                        this.f8609f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Permissions")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "DeclinedPermissions")) {
                    if (this.f8623t == null) {
                        this.f8623t = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8623t.T(jVar, "DeclinedPermissions", "Item");
                    }
                    this.f8620q = true;
                    if (t02 > 0) {
                        this.f8609f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "DeclinedPermissions")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "ExpirationDate")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        s10 = t02;
                        str2 = "";
                        str3 = "xsi:nil";
                        this.f8617n = d0.resetTime(d0.nullDate());
                        this.f8607d = (byte) 1;
                    } else {
                        this.f8607d = r22;
                        str3 = "xsi:nil";
                        str2 = "";
                        s10 = t02;
                        this.f8617n = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8620q = true;
                    if (s10 > 0) {
                        this.f8609f = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    str2 = "";
                    str3 = "xsi:nil";
                }
                if (d0.strcmp2(jVar.h0(), "LastRefreshDate")) {
                    if (d0.strcmp(jVar.m0(), str2) == 0 || jVar.J(str3) == 1) {
                        z10 = false;
                        this.f8618o = d0.resetTime(d0.nullDate());
                        this.f8608e = (byte) 1;
                    } else {
                        z10 = false;
                        this.f8608e = (byte) 0;
                        this.f8618o = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8620q = true;
                    if (t02 > 0) {
                        this.f8609f = (short) 1;
                    }
                    t02 = jVar.t0();
                    r22 = z10;
                } else {
                    r22 = 0;
                }
                if (!this.f8620q) {
                    this.f8609f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8610g = (short) (this.f8610g + 1);
                if (this.f8609f == 0 || this.f8621r) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8614k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8610g * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtFacebookAccessToken_Accesstoken(String str) {
        this.f8604a = (byte) 0;
        this.f8611h = str;
    }

    public void setgxTv_SdtFacebookAccessToken_Applicationid(String str) {
        this.f8604a = (byte) 0;
        this.f8612i = str;
    }

    public void setgxTv_SdtFacebookAccessToken_Declinedpermissions(b0 b0Var) {
        this.f8606c = (byte) 0;
        this.f8604a = (byte) 0;
        this.f8623t = b0Var;
    }

    public void setgxTv_SdtFacebookAccessToken_Declinedpermissions_SetNull() {
        this.f8606c = (byte) 1;
        this.f8623t = null;
    }

    public void setgxTv_SdtFacebookAccessToken_Expirationdate(Date date) {
        this.f8607d = (byte) 0;
        this.f8604a = (byte) 0;
        this.f8617n = date;
    }

    public void setgxTv_SdtFacebookAccessToken_Lastrefreshdate(Date date) {
        this.f8608e = (byte) 0;
        this.f8604a = (byte) 0;
        this.f8618o = date;
    }

    public void setgxTv_SdtFacebookAccessToken_Permissions(b0 b0Var) {
        this.f8605b = (byte) 0;
        this.f8604a = (byte) 0;
        this.f8622s = b0Var;
    }

    public void setgxTv_SdtFacebookAccessToken_Permissions_SetNull() {
        this.f8605b = (byte) 1;
        this.f8622s = null;
    }

    public void setgxTv_SdtFacebookAccessToken_Userid(String str) {
        this.f8604a = (byte) 0;
        this.f8613j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3;
        String str4;
        String str5 = str;
        if (d0.strcmp("", str5) == 0) {
            str5 = "FacebookAccessToken";
        }
        String str6 = str2;
        if (d0.strcmp("", str6) == 0) {
            str6 = "GeneXus";
        }
        kVar.y(str5);
        if (d0.strcmp(d0.left(str6, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str6);
        } else {
            str6 = d0.right(str6, d0.len(str6) - 10);
        }
        String str7 = str6;
        kVar.s("AccessToken", this.f8611h);
        if (d0.strcmp(str7, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ApplicationId", this.f8612i);
        if (d0.strcmp(str7, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("UserId", this.f8613j);
        if (d0.strcmp(str7, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8622s != null) {
            String str8 = d0.strcmp(str7, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8622s.f0(kVar, "Permissions", str8, "Item", str8);
        }
        if (this.f8623t != null) {
            String str9 = d0.strcmp(str7, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8623t.f0(kVar, "DeclinedPermissions", str9, "Item", str9);
        }
        if (d0.dateCompare(d0.nullDate(), this.f8617n) && this.f8607d == 1) {
            kVar.s("ExpirationDate", "");
            if (d0.strcmp(str7, "GeneXus") != 0) {
                kVar.p("xmlns", "GeneXus");
            }
            str3 = "";
            str4 = "GeneXus";
        } else {
            this.f8615l = "";
            str3 = "";
            this.f8616m = d0.trim(d0.str(d0.year(this.f8617n), 10, 0));
            this.f8615l += d0.substring("0000", 1, 4 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += "-";
            this.f8616m = d0.trim(d0.str(d0.month(this.f8617n), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += "-";
            this.f8616m = d0.trim(d0.str(d0.day(this.f8617n), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += "T";
            this.f8616m = d0.trim(d0.str(d0.hour(this.f8617n), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += ":";
            this.f8616m = d0.trim(d0.str(d0.minute(this.f8617n), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += ":";
            this.f8616m = d0.trim(d0.str(d0.second(this.f8617n), 10, 0));
            String str10 = this.f8615l + d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l = str10;
            kVar.s("ExpirationDate", str10);
            str4 = "GeneXus";
            if (d0.strcmp(str7, str4) != 0) {
                kVar.p("xmlns", str4);
            }
        }
        if (d0.dateCompare(d0.nullDate(), this.f8618o) && this.f8608e == 1) {
            kVar.s("LastRefreshDate", str3);
            if (d0.strcmp(str7, str4) != 0) {
                kVar.p("xmlns", str4);
            }
        } else {
            this.f8615l = str3;
            this.f8616m = d0.trim(d0.str(d0.year(this.f8618o), 10, 0));
            this.f8615l += d0.substring("0000", 1, 4 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += "-";
            this.f8616m = d0.trim(d0.str(d0.month(this.f8618o), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += "-";
            this.f8616m = d0.trim(d0.str(d0.day(this.f8618o), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += "T";
            this.f8616m = d0.trim(d0.str(d0.hour(this.f8618o), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += ":";
            this.f8616m = d0.trim(d0.str(d0.minute(this.f8618o), 10, 0));
            this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l += ":";
            this.f8616m = d0.trim(d0.str(d0.second(this.f8618o), 10, 0));
            String str11 = this.f8615l + d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
            this.f8615l = str11;
            kVar.s("LastRefreshDate", str11);
            if (d0.strcmp(str7, str4) != 0) {
                kVar.p("xmlns", str4);
            }
        }
        kVar.t();
    }

    public SdtFacebookAccessToken(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtFacebookAccessToken");
        this.f8622s = null;
        this.f8623t = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtFacebookAccessToken(u0 u0Var) {
        super(u0Var, "SdtFacebookAccessToken");
        this.f8622s = null;
        this.f8623t = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("AccessToken", this.f8611h, false, false);
        AddObjectProperty("ApplicationId", this.f8612i, false, false);
        AddObjectProperty("UserId", this.f8613j, false, false);
        Object obj = this.f8622s;
        if (obj != null) {
            AddObjectProperty("Permissions", obj, false, false);
        }
        Object obj2 = this.f8623t;
        if (obj2 != null) {
            AddObjectProperty("DeclinedPermissions", obj2, false, false);
        }
        this.f8619p = this.f8617n;
        this.f8615l = "";
        this.f8616m = d0.trim(d0.str(d0.year(r11), 10, 0));
        this.f8615l += d0.substring("0000", 1, 4 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += "-";
        this.f8616m = d0.trim(d0.str(d0.month(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += "-";
        this.f8616m = d0.trim(d0.str(d0.day(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += "T";
        this.f8616m = d0.trim(d0.str(d0.hour(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += ":";
        this.f8616m = d0.trim(d0.str(d0.minute(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += ":";
        this.f8616m = d0.trim(d0.str(d0.second(this.f8619p), 10, 0));
        String str = this.f8615l + d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l = str;
        AddObjectProperty("ExpirationDate", str, false, false);
        this.f8619p = this.f8618o;
        this.f8615l = "";
        this.f8616m = d0.trim(d0.str(d0.year(r1), 10, 0));
        this.f8615l += d0.substring("0000", 1, 4 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += "-";
        this.f8616m = d0.trim(d0.str(d0.month(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += "-";
        this.f8616m = d0.trim(d0.str(d0.day(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += "T";
        this.f8616m = d0.trim(d0.str(d0.hour(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += ":";
        this.f8616m = d0.trim(d0.str(d0.minute(this.f8619p), 10, 0));
        this.f8615l += d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l += ":";
        this.f8616m = d0.trim(d0.str(d0.second(this.f8619p), 10, 0));
        String str2 = this.f8615l + d0.substring("00", 1, 2 - d0.len(this.f8616m)) + this.f8616m;
        this.f8615l = str2;
        AddObjectProperty("LastRefreshDate", str2, false, false);
    }
}
