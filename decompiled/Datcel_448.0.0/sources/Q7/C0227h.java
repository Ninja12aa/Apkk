package Q7;

import java.util.concurrent.locks.LockSupport;

/* renamed from: Q7.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0227h extends AbstractC0213a {

    /* renamed from: d, reason: collision with root package name */
    public final Thread f5571d;

    /* renamed from: e, reason: collision with root package name */
    public final X f5572e;

    public C0227h(z7.k kVar, Thread thread, X x8) {
        super(kVar, true);
        this.f5571d = thread;
        this.f5572e = x8;
    }

    @Override // Q7.u0
    public final void g(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f5571d;
        if (kotlin.jvm.internal.k.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
