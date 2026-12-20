package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevice_001tokendevice extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18288i;

    /* renamed from: j, reason: collision with root package name */
    private String f18289j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f18290k;

    /* renamed from: l, reason: collision with root package name */
    private String f18291l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18292m;

    public ldevice_001tokendevice(int i10) {
        super(i10, new u0(ldevice_001tokendevice.class), "");
    }

    private void k(String[] strArr) {
        this.f18292m = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(strArr);
        hVar.b("AutBinW", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18292m[0] = this.f18291l;
        h();
        g();
    }

    public void j(String[] strArr) {
        k(strArr);
    }

    public void l() {
        this.f18291l = "";
        this.f18288i = "";
        this.f18290k = new String[1];
        this.f18289j = "lDevice_001TokenDevice";
    }

    protected void m() {
        String str = this.f18291l;
        this.f18288i = str;
        this.f18290k[0] = str;
        new autbinwtoken(this.f28598a, this.f28599b).j(this.f18289j, "", this.f18290k);
        String str2 = this.f18290k[0];
        this.f18288i = str2;
        this.f18291l = str2;
        i();
    }

    public ldevice_001tokendevice(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
