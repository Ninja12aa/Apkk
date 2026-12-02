package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i9 extends h9 {

    /* renamed from: c, reason: collision with root package name */
    private boolean f8339c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i9(u9 u9Var) {
        super(u9Var);
        this.f8317b.r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void i() {
        if (k()) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (!this.f8339c) {
            l();
            this.f8317b.m();
            this.f8339c = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean k() {
        if (this.f8339c) {
            return true;
        }
        return false;
    }

    protected abstract boolean l();
}
