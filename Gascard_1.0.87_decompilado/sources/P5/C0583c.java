package P5;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0583c extends AbstractC0581a {

    /* renamed from: Q, reason: collision with root package name */
    public final Thread f3784Q;

    /* renamed from: X, reason: collision with root package name */
    public final K f3785X;

    public C0583c(v5.j jVar, Thread thread, K k6) {
        super(jVar, true);
        this.f3784Q = thread;
        this.f3785X = k6;
    }

    @Override // P5.a0
    public final void j(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f3784Q;
        if (!G5.i.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
