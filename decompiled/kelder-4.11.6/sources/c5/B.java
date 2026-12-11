package c5;

import X2.B2;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class B extends h5.r {

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6560W = AtomicIntegerFieldUpdater.newUpdater(B.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // h5.r, c5.c0
    public final void j(Object obj) {
        l(obj);
    }

    @Override // h5.r, c5.c0
    public final void l(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f6560W;
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                h5.b.h(B2.b(this.f9949V), AbstractC0767v.m(obj));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
