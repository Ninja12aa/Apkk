package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SingleCloseImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f13965d;

    public u0(InterfaceC1414b0 interfaceC1414b0) {
        super(interfaceC1414b0);
        this.f13965d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.J, java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.f13965d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
