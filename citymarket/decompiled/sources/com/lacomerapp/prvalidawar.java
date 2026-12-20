package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prvalidawar extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f19792i;

    /* renamed from: j, reason: collision with root package name */
    private long f19793j;

    /* renamed from: k, reason: collision with root package name */
    private long[] f19794k;

    /* renamed from: l, reason: collision with root package name */
    private String f19795l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f19796m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f19797n;

    /* renamed from: o, reason: collision with root package name */
    private String f19798o;

    /* renamed from: p, reason: collision with root package name */
    private String f19799p;

    /* renamed from: q, reason: collision with root package name */
    private String f19800q;

    /* renamed from: r, reason: collision with root package name */
    private String f19801r;

    /* renamed from: s, reason: collision with root package name */
    private String f19802s;

    /* renamed from: t, reason: collision with root package name */
    private String f19803t;

    /* renamed from: u, reason: collision with root package name */
    private String f19804u;

    /* renamed from: v, reason: collision with root package name */
    private String f19805v;

    /* renamed from: w, reason: collision with root package name */
    private b2.h f19806w;

    /* renamed from: x, reason: collision with root package name */
    private b2.h f19807x;

    /* renamed from: y, reason: collision with root package name */
    private s6.c f19808y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f19809z;

    public prvalidawar(int i10) {
        super(i10, new u0(prvalidawar.class), "");
    }

    private void k(String str, byte b10, String str2, boolean[] zArr) {
        this.f19799p = str;
        this.f19792i = b10;
        this.f19800q = str2;
        this.f19809z = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        j(hVar.k("AppBase"), (byte) d0.lval(hVar.k("deviceType")), hVar.k("ApplicationServerURL"), zArr);
        hVar.b("ExisteWAR", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19809z[0] = this.f19797n;
        h();
        g();
    }

    public void j(String str, byte b10, String str2, boolean[] zArr) {
        k(str, b10, str2, zArr);
    }

    public void l() {
        this.f19801r = "";
        this.f19802s = "";
        this.f19803t = "";
        this.f19808y = new s6.c();
        this.f19798o = "";
        this.f19804u = "";
        this.f19795l = "";
        this.f19794k = new long[1];
        this.f19805v = "";
        this.f19796m = new String[1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x01f9, code lost:
    
        if (r3 == 0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        String str;
        this.f19801r = this.f19800q;
        this.f19800q += "gxmetadata/";
        this.f19802s = this.f19792i == 1 ? "android" : "ios";
        if (d0.strcmp(this.f19799p, "FRESKO") == 0) {
            sb2 = new StringBuilder();
            sb2.append(d0.trim(this.f19800q));
            str = "sdplantillahomefresko.";
        } else if (d0.strcmp(this.f19799p, "CITY") == 0) {
            sb2 = new StringBuilder();
            sb2.append(d0.trim(this.f19800q));
            str = "sdplantillahomecity.";
        } else {
            sb2 = new StringBuilder();
            sb2.append(d0.trim(this.f19800q));
            str = "sdplantillahome.";
        }
        sb2.append(str);
        sb2.append(d0.trim(this.f19802s));
        sb2.append(".json");
        this.f19803t = sb2.toString();
        if (d0.strSearch(d0.lower(this.f19803t), "https:", 1) == 1) {
            this.f19808y.v(1);
        }
        this.f19808y.w(5);
        this.f19808y.f(HttpMethods.GET, this.f19803t);
        this.f19797n = false;
        if (this.f19808y.h() != 0 || this.f19808y.n() != 200) {
            if (this.f19808y.h() != 0 || this.f19808y.n() != 404) {
                this.f19798o = "******************** ERROR VALIDACION WAR ********************" + d0.newLine() + "GET " + d0.trim(this.f19803t) + d0.trim(d0.str(this.f19808y.h(), 10, 2)) + " - " + d0.trim(this.f19808y.i()) + d0.newLine() + d0.trim(d0.str(this.f19808y.n(), 10, 2)) + "  " + d0.trim(this.f19808y.m()) + d0.newLine() + "--> " + this.f19808y.o();
                String str2 = this.f19804u;
                this.f19795l = str2;
                this.f19796m[0] = str2;
                new ldevice_001tokendevice(this.f28598a, this.f28599b).j(this.f19796m);
                String str3 = this.f19796m[0];
                this.f19795l = str3;
                this.f19804u = str3;
                b2.h m10 = b2.a.f5233a.m();
                this.f19806w = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19804u));
                this.f19806w.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("TA"));
                this.f19806w.b("2", d0.trim(this.f19798o));
                this.f19806w.b("3", d0.trim(""));
                this.f19807x = b2.a.f5233a.c("servicebitacorav3", this.f19806w);
                this.f19794k[0] = this.f19793j;
                this.f19796m[0] = this.f19805v;
                new prc_validasiexistewar(this.f28598a, this.f28599b).j(this.f19804u, "", this.f19799p, this.f19792i, this.f19801r, this.f19794k, this.f19796m);
                long j10 = this.f19794k[0];
                this.f19793j = j10;
                this.f19805v = this.f19796m[0];
            }
            i();
        }
        this.f19797n = true;
        i();
    }
}
