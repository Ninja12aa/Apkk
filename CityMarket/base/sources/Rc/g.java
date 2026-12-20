package Rc;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: RxThreadFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6585c;

    /* JADX INFO: compiled from: RxThreadFactory.java */
    public static final class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public g(String str) {
        this(str, 5, false);
    }

    public g(String str, int i10) {
        this(str, i10, false);
    }

    public g(String str, int i10, boolean z10) {
        this.f6583a = str;
        this.f6584b = i10;
        this.f6585c = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f6583a + '-' + incrementAndGet();
        Thread aVar = this.f6585c ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f6584b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return p246p8.a.h(this.f6583a, "]", new StringBuilder("RxThreadFactory["));
    }
}
