package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class llog001debug extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18626i;

    /* renamed from: j, reason: collision with root package name */
    private short f18627j;

    /* renamed from: k, reason: collision with root package name */
    private short[] f18628k;

    /* renamed from: l, reason: collision with root package name */
    private String f18629l;

    /* renamed from: m, reason: collision with root package name */
    private String f18630m;

    /* renamed from: n, reason: collision with root package name */
    private String f18631n;

    /* renamed from: o, reason: collision with root package name */
    private b2.h f18632o;

    /* renamed from: p, reason: collision with root package name */
    private b2.h f18633p;

    public llog001debug(int i10) {
        super(i10, new u0(llog001debug.class), "");
    }

    private void k(String str, String str2, String str3) {
        this.f18630m = str;
        this.f18631n = str2;
        this.f18629l = str3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("cFileName"), hVar.k("cObjectName"), hVar.k("Parm"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2, String str3) {
        k(str, str2, str3);
    }

    public void l() {
        this.f18628k = new short[1];
    }

    protected void m() {
        short s10 = this.f18626i;
        this.f18627j = s10;
        this.f18628k[0] = s10;
        new lentorno_001(this.f28598a, this.f28599b).j(this.f18628k);
        short s11 = this.f18628k[0];
        this.f18627j = s11;
        this.f18626i = s11;
        if (s11 != 4) {
            b2.h m10 = b2.a.f5233a.m();
            this.f18632o = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18630m));
            this.f18632o.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18631n));
            this.f18632o.b("2", d0.trim(d0.str(5L, 4, 0)));
            this.f18632o.b("3", d0.trim(this.f18629l));
            this.f18633p = b2.a.f5233a.c("gxlog", this.f18632o);
        }
        i();
    }
}
