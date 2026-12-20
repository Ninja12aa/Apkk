package com.genexuscore.genexus.oauth.v2;

import b2.a;
import b2.d;
import b2.e;
import b2.g;
import b2.h;
import com.genexus.SdtMessages_Message;
import com.genexuscore.genexus.common.SdtLog;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.UrlEncodedParser;
import h2.d0;
import h2.p;
import h2.u0;
import h2.y;
import java.util.Date;
import java.util.UUID;
import s6.c;

/* loaded from: classes.dex */
public final class refreshtoken extends y implements g {
    private p A;
    private SdtOauth20AccessTokenSDT B;
    private SdtOAuthAuthorizationConfig C;

    /* renamed from: i, reason: collision with root package name */
    private String f8128i;

    /* renamed from: j, reason: collision with root package name */
    private Date f8129j;

    /* renamed from: k, reason: collision with root package name */
    private Date f8130k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f8131l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f8132m;

    /* renamed from: n, reason: collision with root package name */
    private String f8133n;

    /* renamed from: o, reason: collision with root package name */
    private String f8134o;

    /* renamed from: p, reason: collision with root package name */
    private String f8135p;

    /* renamed from: q, reason: collision with root package name */
    private String f8136q;

    /* renamed from: r, reason: collision with root package name */
    private String f8137r;

    /* renamed from: s, reason: collision with root package name */
    private String f8138s;

    /* renamed from: t, reason: collision with root package name */
    private UUID f8139t;

    /* renamed from: u, reason: collision with root package name */
    private SdtMessages_Message f8140u;

    /* renamed from: v, reason: collision with root package name */
    private SdtOauth20AccessTokenSDT[] f8141v;

    /* renamed from: w, reason: collision with root package name */
    private Date[] f8142w;

    /* renamed from: x, reason: collision with root package name */
    private p[] f8143x;

    /* renamed from: y, reason: collision with root package name */
    private boolean[] f8144y;

    /* renamed from: z, reason: collision with root package name */
    private c f8145z;

    public refreshtoken(int i10) {
        super(i10, new u0(refreshtoken.class), "");
    }

    private void n(SdtOAuthAuthorizationConfig sdtOAuthAuthorizationConfig, String str, SdtOauth20AccessTokenSDT[] sdtOauth20AccessTokenSDTArr, Date[] dateArr, p[] pVarArr, boolean[] zArr) {
        this.C = sdtOAuthAuthorizationConfig;
        this.f8133n = str;
        this.f8141v = sdtOauth20AccessTokenSDTArr;
        this.f8142w = dateArr;
        this.f8143x = pVarArr;
        this.f8144y = zArr;
        o();
        p();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtOAuthAuthorizationConfig sdtOAuthAuthorizationConfig = new SdtOAuthAuthorizationConfig();
        SdtOauth20AccessTokenSDT[] sdtOauth20AccessTokenSDTArr = {new SdtOauth20AccessTokenSDT()};
        Date[] dateArr = {d0.nullDate()};
        p[] pVarArr = {new p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a)};
        boolean[] zArr = {false};
        d dVar = (d) hVar.a("OAuthAuthorizationConfig");
        if (dVar != null) {
            sdtOAuthAuthorizationConfig.entitytosdt(dVar);
        }
        m(sdtOAuthAuthorizationConfig, hVar.k("RefreshToken"), sdtOauth20AccessTokenSDTArr, dateArr, pVarArr, zArr);
        d j10 = a.f5233a.j("genexus.oauth.v2", "Oauth20AccessTokenSDT", null);
        SdtOauth20AccessTokenSDT sdtOauth20AccessTokenSDT = sdtOauth20AccessTokenSDTArr[0];
        if (sdtOauth20AccessTokenSDT != null) {
            sdtOauth20AccessTokenSDT.sdttoentity(j10);
        }
        hVar.b("OAuthAccessToken", j10);
        hVar.b("DateTimeTokenExpire", d0.timeToCharREST(dateArr[0]));
        e f10 = a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtMessages_Message sdtMessages_Message = (SdtMessages_Message) pVarArr[0].elementAt(i10);
                d b10 = a.f5233a.b("genexus.common", "Messages.Message", null, f10);
                sdtMessages_Message.k(b10);
                f10.l(b10);
            }
        }
        hVar.b("OutMessages", f10);
        hVar.b("Success", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f8132m = false;
        j();
        if (this.f8132m) {
            return;
        }
        k();
    }

    public void j() {
        this.f8132m = false;
        new SdtLog(this.f28598a, this.f28599b).l(d0.format("%1 %2", this.f8128i, d0.trim(this.f8134o), "", "", "", "", "", "", ""), this.f8136q);
    }

    public void k() {
        this.f8132m = false;
        this.f8140u.setgxTv_SdtMessages_Message_Type((byte) 1);
        this.f8140u.setgxTv_SdtMessages_Message_Description(this.f8135p);
        this.A.l(this.f8140u, 0);
        this.f8131l = false;
    }

    protected void l() {
        this.f8141v[0] = this.B;
        this.f8142w[0] = this.f8129j;
        this.f8143x[0] = this.A;
        this.f8144y[0] = this.f8131l;
        h();
        g();
    }

    public void m(SdtOAuthAuthorizationConfig sdtOAuthAuthorizationConfig, String str, SdtOauth20AccessTokenSDT[] sdtOauth20AccessTokenSDTArr, Date[] dateArr, p[] pVarArr, boolean[] zArr) {
        n(sdtOAuthAuthorizationConfig, str, sdtOauth20AccessTokenSDTArr, dateArr, pVarArr, zArr);
    }

    public void o() {
        this.B = new SdtOauth20AccessTokenSDT(this.f28598a, this.f28599b);
        this.f8129j = d0.resetTime(d0.nullDate());
        this.A = new p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
        this.f8136q = "";
        this.f8137r = "";
        this.f8138s = "";
        this.f8134o = "";
        this.f8135p = "";
        this.f8145z = new c();
        this.f8130k = d0.resetTime(d0.nullDate());
        this.f8139t = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f8128i = "";
        this.f8140u = new SdtMessages_Message(this.f28598a, this.f28599b);
        this.f8128i = "GeneXus.OAuth.v2.RefreshToken";
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0138, code lost:
    
        if (r6.f8132m != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x013a, code lost:
    
        r6.f8132m = true;
        l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x013f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0195, code lost:
    
        if (r6.f8132m != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01bd, code lost:
    
        if (r6.f8132m != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void p() {
        this.f8136q = "RefreshAccessToken";
        new SdtLog(this.f28598a, this.f28599b).n("Starting access token refresh", this.f8136q);
        this.f8137r = "OAuthAuthorizationConfig";
        this.f8138s = "refresh_token";
        if (d0.strcmp("", this.C.getgxTv_SdtOAuthAuthorizationConfig_Accesstokenurl()) == 0 || d0.strcmp("", this.C.getgxTv_SdtOAuthAuthorizationConfig_Clientid()) == 0 || d0.strcmp("", this.f8133n) == 0) {
            String str = "Neither the " + d0.trim(this.f8137r) + " parameter nor the refresh token parameter can have empty elements.";
            this.f8134o = str;
            this.f8135p = str;
            i();
        } else {
            this.f8145z.b("Content-type", UrlEncodedParser.CONTENT_TYPE);
            this.f8145z.e("client_id", d0.trim(this.C.getgxTv_SdtOAuthAuthorizationConfig_Clientid()));
            if (d0.strcmp("", this.C.getgxTv_SdtOAuthAuthorizationConfig_Clientsecret()) != 0) {
                this.f8145z.e("client_secret", d0.trim(this.C.getgxTv_SdtOAuthAuthorizationConfig_Clientsecret()));
            }
            this.f8145z.e(d0.trim(this.f8138s), d0.trim(this.f8133n));
            this.f8145z.e("grant_type", d0.trim(this.f8138s));
            this.f8145z.f(HttpMethods.POST, d0.trim(this.C.getgxTv_SdtOAuthAuthorizationConfig_Accesstokenurl()));
            if (this.f8145z.n() >= 200 && this.f8145z.n() < 300) {
                if (this.B.fromJSonString(d0.trim(this.f8145z.o()), null)) {
                    Date now = d0.now();
                    this.f8130k = now;
                    this.f8129j = d0.dtadd(now, this.B.getgxTv_SdtOauth20AccessTokenSDT_Expires_in());
                    this.f8131l = true;
                } else {
                    this.f8139t = UUID.randomUUID();
                    this.f8134o = "ID: " + this.f8139t.toString() + ". Error parsing access token response. Response received: " + d0.trim(this.f8145z.o());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Error parsing access token response. Look for ID = ");
                    sb2.append(this.f8139t.toString());
                    sb2.append("in log at Error user log level to see the complete response received");
                    this.f8135p = sb2.toString();
                    i();
                }
                l();
                return;
            }
            this.f8134o = "Oauth20 Refresh Token Error: " + d0.trim(this.f8145z.o());
            this.f8135p = "Server returned with Status Code " + d0.trim(d0.str((long) this.f8145z.n(), 10, 2)) + ". Complete response: " + this.f8145z.o();
            i();
        }
    }
}
