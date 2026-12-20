package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class logrecord001 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18666i;

    /* renamed from: j, reason: collision with root package name */
    private String f18667j;

    /* renamed from: k, reason: collision with root package name */
    private String f18668k;

    /* renamed from: l, reason: collision with root package name */
    private b2.h f18669l;

    /* renamed from: m, reason: collision with root package name */
    private b2.h f18670m;

    public logrecord001(int i10) {
        super(i10, new u0(logrecord001.class), "");
    }

    private void k(String str, String str2) {
        this.f18668k = str;
        this.f18667j = str2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("LogAgrupador"), hVar.k("LogTexto"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2) {
        k(str, str2);
    }

    public void l() {
        this.f18666i = "LogRecord001";
    }

    protected void m() {
        b2.h m10 = b2.a.f5233a.m();
        this.f18669l = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("REC_" + this.f18668k));
        this.f18669l.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18666i));
        this.f18669l.b("2", d0.trim(d0.str(10L, 4, 0)));
        this.f18669l.b("3", d0.trim(this.f18667j));
        this.f18670m = b2.a.f5233a.c("gxlog", this.f18669l);
        i();
    }
}
