package Rc;

import Fc.r;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f6579c = new g("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f6580b;

    public e() {
        this(f6579c);
    }

    public e(ThreadFactory threadFactory) {
        this.f6580b = threadFactory;
    }

    @Override // Fc.r
    public final r.c a() {
        return new f(this.f6580b);
    }
}
