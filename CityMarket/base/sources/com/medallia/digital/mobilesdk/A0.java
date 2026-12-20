package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
abstract class A0<T> extends L<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected N f23121f;

    public A0(M m10) {
        super(m10);
        this.f23121f = new N();
    }

    public void a(N n10) {
        this.f23121f = n10;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public void a(boolean z10) {
        super.a(z10);
        if (!z10) {
            m();
        } else {
            k();
            l();
        }
    }

    public T j() {
        return null;
    }

    public void k() {
        if (h()) {
            a(j());
        }
    }

    public void l() {
        if (h()) {
            m();
        }
    }

    public void m() {
    }
}
