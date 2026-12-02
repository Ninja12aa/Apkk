package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class q5 extends p5 {

    /* renamed from: b, reason: collision with root package name */
    private boolean f8579b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q5(v4 v4Var) {
        super(v4Var);
        this.f8546a.i();
    }

    protected abstract boolean j();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void k() {
        if (n()) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void l() {
        if (!this.f8579b) {
            if (!j()) {
                this.f8546a.g();
                this.f8579b = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public final void m() {
        if (!this.f8579b) {
            i();
            this.f8546a.g();
            this.f8579b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean n() {
        if (this.f8579b) {
            return true;
        }
        return false;
    }

    protected void i() {
    }
}
