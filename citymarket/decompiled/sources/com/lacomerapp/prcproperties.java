package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.x0;
import h2.y;

/* loaded from: classes3.dex */
public final class prcproperties extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19639i;

    /* renamed from: j, reason: collision with root package name */
    private short f19640j;

    /* renamed from: k, reason: collision with root package name */
    private short[] f19641k;

    /* renamed from: l, reason: collision with root package name */
    private String f19642l;

    /* renamed from: m, reason: collision with root package name */
    private String f19643m;

    /* renamed from: n, reason: collision with root package name */
    private String f19644n;

    /* renamed from: o, reason: collision with root package name */
    private String f19645o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f19646p;

    public prcproperties(int i10) {
        super(i10, new u0(prcproperties.class), "");
    }

    private void k(String[] strArr) {
        this.f19646p = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(strArr);
        hVar.b("Texto", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19646p[0] = this.f19642l;
        h();
        g();
    }

    public void j(String[] strArr) {
        k(strArr);
    }

    public void l() {
        this.f19642l = "";
        this.f19641k = new short[1];
        this.f19643m = "";
        this.f19644n = "";
        this.f19645o = "";
    }

    protected void m() {
        String str;
        short s10 = this.f19639i;
        this.f19640j = s10;
        this.f19641k[0] = s10;
        new lentorno_001(this.f28598a, this.f28599b).j(this.f19641k);
        short s11 = this.f19641k[0];
        this.f19640j = s11;
        this.f19639i = s11;
        if (s11 != 4) {
            str = "interoperabilidad";
        } else {
            if (d0.strcmp(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) != 0) {
                this.f19643m = "Interoperabilidad";
                this.f19644n = "m0b1le4L@c0M+";
                this.f19645o = x0.toBase64(d0.trim(this.f19643m) + ":" + d0.trim(this.f19644n));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Basic ");
                sb2.append(this.f19645o);
                this.f19642l = sb2.toString();
                i();
            }
            str = "INTEROPERABILIDAD";
        }
        this.f19643m = str;
        this.f19644n = "12345678";
        this.f19645o = x0.toBase64(d0.trim(this.f19643m) + ":" + d0.trim(this.f19644n));
        StringBuilder sb22 = new StringBuilder();
        sb22.append("Basic ");
        sb22.append(this.f19645o);
        this.f19642l = sb22.toString();
        i();
    }

    public prcproperties(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
