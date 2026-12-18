package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class x3 extends z2 {

    /* renamed from: b, reason: collision with root package name */
    private boolean f8821b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x3(v4 v4Var) {
        super(v4Var);
        this.f8546a.i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void i() {
        if (m()) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (!this.f8821b) {
            if (!n()) {
                this.f8546a.g();
                this.f8821b = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public final void k() {
        if (!this.f8821b) {
            l();
            this.f8546a.g();
            this.f8821b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean m() {
        if (this.f8821b) {
            return true;
        }
        return false;
    }

    protected abstract boolean n();

    protected void l() {
    }
}
