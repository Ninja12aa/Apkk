package c5;

import java.util.concurrent.locks.LockSupport;

/* renamed from: c5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0749c extends AbstractC0747a {

    /* renamed from: V, reason: collision with root package name */
    public final Thread f6598V;

    /* renamed from: W, reason: collision with root package name */
    public final L f6599W;

    public C0749c(I4.k kVar, Thread thread, L l6) {
        super(kVar, true);
        this.f6598V = thread;
        this.f6599W = l6;
    }

    @Override // c5.c0
    public final void j(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f6598V;
        if (kotlin.jvm.internal.l.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
