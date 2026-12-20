package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prrecuperaartseleccionado extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String[] f19714i;

    /* renamed from: j, reason: collision with root package name */
    private String f19715j;

    /* renamed from: k, reason: collision with root package name */
    private String f19716k;

    /* renamed from: l, reason: collision with root package name */
    private b2.h f19717l;

    /* renamed from: m, reason: collision with root package name */
    private b2.h f19718m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f19719n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTProducto f19720o;

    public prrecuperaartseleccionado(int i10) {
        super(i10, new u0(prrecuperaartseleccionado.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f19715j = str;
        this.f19719n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("auxProductoVC"), strArr);
        hVar.b("ProductoVC", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19719n[0] = this.f19716k;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f19716k = "";
        this.f19720o = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.f19714i = new String[1];
    }

    protected void m() {
        this.f19720o.fromJSonString(this.f19715j, null);
        b2.h m10 = b2.a.f5233a.m();
        this.f19717l = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19715j));
        this.f19714i[0] = this.f19716k;
        b2.h c10 = b2.a.f5233a.c("productojson", this.f19717l);
        this.f19718m = c10;
        if (c10 != null) {
            this.f19716k = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        i();
    }
}
