package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevicetoken extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18521i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18522j;

    /* renamed from: k, reason: collision with root package name */
    private String f18523k;

    /* renamed from: l, reason: collision with root package name */
    private String f18524l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18525m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18526n;

    public ldevicetoken(int i10) {
        super(i10, new u0(ldevicetoken.class), "");
    }

    private void k(String[] strArr, String[] strArr2) {
        this.f18525m = strArr;
        this.f18526n = strArr2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        j(strArr, strArr2);
        hVar.b("AutBinW", d0.trim(strArr[0]));
        hVar.b("TokenRestric", d0.trim(strArr2[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18525m[0] = this.f18523k;
        this.f18526n[0] = this.f18524l;
        h();
        g();
    }

    public void j(String[] strArr, String[] strArr2) {
        k(strArr, strArr2);
    }

    public void l() {
        this.f18523k = "";
        this.f18524l = "";
        this.f18521i = "";
        this.f18522j = new String[1];
    }

    protected void m() {
        String str = this.f18523k;
        this.f18521i = str;
        this.f18522j[0] = str;
        new ldevice_001tokendevice(this.f28598a, this.f28599b).j(this.f18522j);
        String[] strArr = this.f18522j;
        this.f18523k = strArr[0];
        String str2 = this.f18524l;
        this.f18521i = str2;
        strArr[0] = str2;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f18522j);
        String str3 = this.f18522j[0];
        this.f18521i = str3;
        this.f18524l = str3;
        i();
    }
}
