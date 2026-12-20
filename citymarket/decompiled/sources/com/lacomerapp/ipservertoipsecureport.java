package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ipservertoipsecureport extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f18246i;

    /* renamed from: j, reason: collision with root package name */
    private short f18247j;

    /* renamed from: k, reason: collision with root package name */
    private int f18248k;

    /* renamed from: l, reason: collision with root package name */
    private String f18249l;

    /* renamed from: m, reason: collision with root package name */
    private String f18250m;

    /* renamed from: n, reason: collision with root package name */
    private String f18251n;

    /* renamed from: o, reason: collision with root package name */
    private String f18252o;

    /* renamed from: p, reason: collision with root package name */
    private String f18253p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f18254q;

    /* renamed from: r, reason: collision with root package name */
    private int[] f18255r;

    /* renamed from: s, reason: collision with root package name */
    private byte[] f18256s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f18257t;

    public ipservertoipsecureport(int i10) {
        super(i10, new u0(ipservertoipsecureport.class), "");
    }

    private void k(String str, String[] strArr, int[] iArr, byte[] bArr, String[] strArr2) {
        this.f18249l = str;
        this.f18254q = strArr;
        this.f18255r = iArr;
        this.f18256s = bArr;
        this.f18257t = strArr2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        j(hVar.k("IpServer"), strArr, new int[]{0}, new byte[]{0}, strArr2);
        hVar.b(HttpHeaders.HOST, d0.trim(strArr[0]));
        hVar.b("Port", d0.trim(d0.str(r9[0], 5, 0)));
        hVar.b("Secure", d0.trim(d0.str(r11[0], 1, 0)));
        hVar.b("cIpServer", d0.trim(strArr2[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18254q[0] = this.f18250m;
        this.f18255r[0] = this.f18248k;
        this.f18256s[0] = this.f18246i;
        this.f18257t[0] = this.f18251n;
        h();
        g();
    }

    public void j(String str, String[] strArr, int[] iArr, byte[] bArr, String[] strArr2) {
        k(str, strArr, iArr, bArr, strArr2);
    }

    public void l() {
        this.f18250m = "";
        this.f18251n = "";
        this.f18252o = "";
        this.f18253p = "";
    }

    protected void m() {
        String str = this.f18249l;
        this.f18251n = str;
        int i10 = 1;
        short strSearch = (short) d0.strSearch(str, "|", 1);
        this.f18247j = strSearch;
        this.f18250m = d0.substring(this.f18251n, 1, strSearch - 1);
        String str2 = this.f18251n;
        String substring = d0.substring(str2, this.f18247j + 1, d0.len(str2));
        this.f18251n = substring;
        short strSearch2 = (short) d0.strSearch(substring, "|", 1);
        this.f18247j = strSearch2;
        this.f18252o = d0.substring(this.f18251n, 1, strSearch2 - 1);
        String str3 = this.f18251n;
        String substring2 = d0.substring(str3, this.f18247j + 1, d0.len(str3));
        this.f18251n = substring2;
        short strSearch3 = (short) d0.strSearch(substring2, "|", 1);
        this.f18247j = strSearch3;
        this.f18253p = d0.substring(this.f18251n, 1, strSearch3 - 1);
        this.f18248k = (int) (d0.strcmp("", this.f18252o) == 0 ? 80L : (long) h2.k.b(h2.g.a0(this.f18252o, ".")));
        if (d0.strcmp(d0.trim(this.f18253p), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) != 0 && d0.strcmp(d0.trim(d0.upper(this.f18253p)), "TRUE") != 0) {
            i10 = 0;
        }
        this.f18246i = (byte) i10;
        i();
    }

    public ipservertoipsecureport(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
