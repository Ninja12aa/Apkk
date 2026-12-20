package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class devicelog extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f17982i;

    /* renamed from: j, reason: collision with root package name */
    private String f17983j;

    /* renamed from: k, reason: collision with root package name */
    private String f17984k;

    /* renamed from: l, reason: collision with root package name */
    private String f17985l;

    /* renamed from: m, reason: collision with root package name */
    private b2.h f17986m;

    /* renamed from: n, reason: collision with root package name */
    private b2.h f17987n;

    public devicelog(int i10) {
        super(i10, new u0(devicelog.class), "");
    }

    private void k(String str, String str2, short s10, String str3) {
        this.f17984k = str;
        this.f17985l = str2;
        this.f17982i = s10;
        this.f17983j = str3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("FileName"), hVar.k("cObjectName"), (short) d0.lval(hVar.k("LogLevel")), hVar.k("LogTexto"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2, short s10, String str3) {
        k(str, str2, s10, str3);
    }

    public void l() {
    }

    protected void m() {
        b2.h m10 = b2.a.f5233a.m();
        this.f17986m = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17984k));
        this.f17986m.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17985l));
        this.f17986m.b("2", d0.trim(d0.str(this.f17982i, 4, 0)));
        this.f17986m.b("3", d0.trim(this.f17983j));
        this.f17987n = b2.a.f5233a.c("gxlog", this.f17986m);
        i();
    }
}
