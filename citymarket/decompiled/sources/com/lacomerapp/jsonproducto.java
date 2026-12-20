package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class jsonproducto extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18265i;

    /* renamed from: j, reason: collision with root package name */
    private String f18266j;

    /* renamed from: k, reason: collision with root package name */
    private b2.h f18267k;

    /* renamed from: l, reason: collision with root package name */
    private b2.h f18268l;

    /* renamed from: m, reason: collision with root package name */
    private SdtSDTProducto[] f18269m;

    /* renamed from: n, reason: collision with root package name */
    private SdtSDTProducto f18270n;

    public jsonproducto(int i10) {
        super(i10, new u0(jsonproducto.class), "");
    }

    private void k(String str, SdtSDTProducto[] sdtSDTProductoArr) {
        this.f18266j = str;
        this.f18269m = sdtSDTProductoArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTProducto[] sdtSDTProductoArr = {new SdtSDTProducto()};
        j(hVar.k("ProductoVC"), sdtSDTProductoArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTProducto", null);
        SdtSDTProducto sdtSDTProducto = sdtSDTProductoArr[0];
        if (sdtSDTProducto != null) {
            sdtSDTProducto.sdttoentity(j10);
        }
        hVar.b("SDTProducto", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18269m[0] = this.f18270n;
        h();
        g();
    }

    public void j(String str, SdtSDTProducto[] sdtSDTProductoArr) {
        k(str, sdtSDTProductoArr);
    }

    public void l() {
        this.f18270n = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.f18265i = "JSONProducto";
    }

    protected void m() {
        this.f18270n.fromJSonString(this.f18266j, null);
        b2.h m10 = b2.a.f5233a.m();
        this.f18267k = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18265i));
        this.f18267k.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18270n.toJSonString(false, true)));
        this.f18268l = b2.a.f5233a.c("log_guarda", this.f18267k);
        i();
    }

    public jsonproducto(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
