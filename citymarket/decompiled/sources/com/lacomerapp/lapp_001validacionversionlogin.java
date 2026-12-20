package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lapp_001validacionversionlogin extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private long f18271i;

    /* renamed from: j, reason: collision with root package name */
    private String f18272j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18273k;

    /* renamed from: l, reason: collision with root package name */
    private String f18274l;

    /* renamed from: m, reason: collision with root package name */
    private String f18275m;

    /* renamed from: n, reason: collision with root package name */
    private boolean[] f18276n;

    public lapp_001validacionversionlogin(int i10) {
        super(i10, new u0(lapp_001validacionversionlogin.class), "");
    }

    private void k(boolean[] zArr) {
        this.f18276n = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        j(zArr);
        hVar.b("IsNewLogin", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18276n[0] = this.f18273k;
        h();
        g();
    }

    public void j(boolean[] zArr) {
        k(zArr);
    }

    public void l() {
        this.f18272j = "";
        this.f18274l = "";
        this.f18275m = "";
    }

    protected void m() {
        long lval = d0.lval(new SdtClientStorage(this.f28598a, this.f28599b).k("clieId"));
        this.f18271i = lval;
        if (lval > 0) {
            this.f18272j = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
            if (d0.strcmp(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0) {
                this.f18274l = "15.40_15.4.0";
                String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("@@APP_VERSION_LOGIN");
                this.f18275m = k10;
                if (d0.strcmp(this.f18274l, k10) != 0) {
                    this.f18273k = true;
                }
            }
        }
        i();
    }
}
