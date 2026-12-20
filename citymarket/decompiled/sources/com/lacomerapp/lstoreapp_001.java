package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lstoreapp_001 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18817i;

    /* renamed from: j, reason: collision with root package name */
    private short[] f18818j;

    public lstoreapp_001(int i10) {
        super(i10, new u0(lstoreapp_001.class), "");
    }

    private void k(short[] sArr) {
        this.f18818j = sArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(new short[]{0});
        hVar.b("StoreApp", d0.trim(d0.str(r1[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18818j[0] = this.f18817i;
        h();
        g();
    }

    public void j(short[] sArr) {
        k(sArr);
    }

    public void l() {
    }

    protected void m() {
        this.f18817i = (short) 2;
        i();
    }

    public lstoreapp_001(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
