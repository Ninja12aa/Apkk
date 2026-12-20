package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sleepingproc extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f22641i;

    public sleepingproc(int i10) {
        super(i10, new u0(sleepingproc.class), "");
    }

    private void k() {
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j();
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j() {
        k();
    }

    public void l() {
    }

    protected void m() {
        this.f22641i = d0.sleep(1L);
        i();
    }
}
