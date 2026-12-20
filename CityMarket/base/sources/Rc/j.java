package Rc;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: ScheduledRunnable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Gc.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f6586b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f6587c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f6588d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f6589e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f6590a;

    public j(Runnable runnable, Jc.b bVar) {
        super(3);
        this.f6590a = runnable;
        lazySet(0, bVar);
    }

    public final void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f6589e) {
                return;
            }
            if (obj == f6587c) {
                future.cancel(false);
                return;
            } else if (obj == f6588d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // Gc.b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f6589e;
            if (obj6 == obj || obj6 == (obj4 = f6587c) || obj6 == (obj5 = f6588d)) {
                break;
            }
            boolean z10 = get(2) != Thread.currentThread();
            if (z10) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 == null) {
                    break;
                }
                ((Future) obj6).cancel(z10);
                break;
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f6586b) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((Jc.b) obj2).c(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2 = f6588d;
        Object obj3 = f6587c;
        Object obj4 = f6586b;
        Object obj5 = f6589e;
        lazySet(2, Thread.currentThread());
        try {
            this.f6590a.run();
        } catch (Throwable th) {
            try {
                Vc.a.b(th);
            } finally {
                lazySet(2, null);
                Object obj6 = get(0);
                if (obj6 != obj4 && compareAndSet(0, obj6, obj5) && obj6 != null) {
                    ((Jc.b) obj6).c(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj3 || obj == obj2) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj5));
            }
        }
        lazySet(2, null);
        Object obj7 = get(0);
        if (obj7 != obj4 && compareAndSet(0, obj7, obj5) && obj7 != null) {
            ((Jc.b) obj7).c(this);
        }
        while (r2 != obj3 && r2 != obj2 && !compareAndSet(1, get(i), obj5)) {
        }
    }
}
