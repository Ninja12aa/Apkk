package O;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: StateObservable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0<T> implements c0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Object> f5385b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5384a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5386c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5387d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f5388e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet<b<T>> f5389f = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: StateObservable.java */
    public static abstract class a {
        public abstract Throwable a();
    }

    /* JADX INFO: compiled from: StateObservable.java */
    public static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f5390h = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f5391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c0.a<? super T> f5392b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Object> f5394d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicBoolean f5393c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f5395e = f5390h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5396f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f5397g = false;

        public b(AtomicReference<Object> atomicReference, Executor executor, c0.a<? super T> aVar) {
            this.f5394d = atomicReference;
            this.f5391a = executor;
            this.f5392b = aVar;
        }

        public final void a(int i10) {
            synchronized (this) {
                try {
                    if (this.f5393c.get()) {
                        if (i10 <= this.f5396f) {
                            return;
                        }
                        this.f5396f = i10;
                        if (this.f5397g) {
                            return;
                        }
                        this.f5397g = true;
                        try {
                            this.f5391a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f5397g = false;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                try {
                    if (!this.f5393c.get()) {
                        this.f5397g = false;
                        return;
                    }
                    Object obj = this.f5394d.get();
                    int i10 = this.f5396f;
                    while (true) {
                        if (!Objects.equals(this.f5395e, obj)) {
                            this.f5395e = obj;
                            if (obj instanceof a) {
                                this.f5392b.onError(((a) obj).a());
                            } else {
                                this.f5392b.a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f5396f || !this.f5393c.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.f5394d.get();
                                    i10 = this.f5396f;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    this.f5397g = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public m0(Object obj, boolean z10) {
        if (!z10) {
            this.f5385b = new AtomicReference<>(obj);
        } else {
            D0.f.a("Initial errors must be Throwable", obj instanceof Throwable);
            this.f5385b = new AtomicReference<>(new C0959j((Throwable) obj));
        }
    }

    @Override // O.c0
    public final void a(c0.a<? super T> aVar) {
        synchronized (this.f5384a) {
            b bVar = (b) this.f5388e.remove(aVar);
            if (bVar != null) {
                bVar.f5393c.set(false);
                this.f5389f.remove(bVar);
            }
        }
    }

    @Override // O.c0
    public final ListenableFuture<T> b() {
        Object obj = this.f5385b.get();
        if (!(obj instanceof a)) {
            return R.g.c(obj);
        }
        Throwable thA = ((a) obj).a();
        R.g.a aVar = R.g.f6424a;
        return new R.j.a(thA);
    }

    @Override // O.c0
    public final void c(Executor executor, c0.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f5384a) {
            b bVar2 = (b) this.f5388e.remove(aVar);
            if (bVar2 != null) {
                bVar2.f5393c.set(false);
                this.f5389f.remove(bVar2);
            }
            bVar = new b<>(this.f5385b, executor, aVar);
            this.f5388e.put(aVar, bVar);
            this.f5389f.add(bVar);
        }
        bVar.a(0);
    }
}
