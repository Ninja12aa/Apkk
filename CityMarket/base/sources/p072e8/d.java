package p072e8;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p056d8.b;
import p080f0.g;

/* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
/* JADX INFO: loaded from: classes.dex */
public class d<T extends b> extends p072e8.a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b<T> f26822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g<Integer, Set<? extends p056d8.a<T>>> f26823c = new g<>(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReentrantReadWriteLock f26824d = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f26825e = Executors.newCachedThreadPool();

    /* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26826a;

        public a(int i10) {
            this.f26826a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
            } catch (InterruptedException unused) {
            }
            d.this.j(this.f26826a);
        }
    }

    public d(b<T> bVar) {
        this.f26822b = bVar;
    }

    @Override // p072e8.b
    public final boolean a(T t10) {
        boolean zA = this.f26822b.a(t10);
        if (zA) {
            this.f26823c.e(-1);
        }
        return zA;
    }

    @Override // p072e8.b
    public final Set<? extends p056d8.a<T>> b(float f10) {
        int i10 = (int) f10;
        Set<? extends p056d8.a<T>> setJ = j(i10);
        g<Integer, Set<? extends p056d8.a<T>>> gVar = this.f26823c;
        int i11 = i10 + 1;
        Set<? extends p056d8.a<T>> setB = gVar.b(Integer.valueOf(i11));
        ExecutorService executorService = this.f26825e;
        if (setB == null) {
            executorService.execute(new a(i11));
        }
        int i12 = i10 - 1;
        if (gVar.b(Integer.valueOf(i12)) == null) {
            executorService.execute(new a(i12));
        }
        return setJ;
    }

    @Override // p072e8.b
    public final boolean c(List list) {
        boolean zC = this.f26822b.c(list);
        if (zC) {
            this.f26823c.e(-1);
        }
        return zC;
    }

    @Override // p072e8.b
    public final boolean d(T t10) {
        boolean zD = this.f26822b.d(t10);
        if (zD) {
            this.f26823c.e(-1);
        }
        return zD;
    }

    @Override // p072e8.b
    public final void e() {
        this.f26822b.e();
        this.f26823c.e(-1);
    }

    @Override // p072e8.b
    public final boolean f(List list) {
        boolean zF = this.f26822b.f(list);
        if (zF) {
            this.f26823c.e(-1);
        }
        return zF;
    }

    @Override // p072e8.b
    public final int g() {
        return this.f26822b.g();
    }

    public final Set<? extends p056d8.a<T>> j(int i10) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f26824d;
        reentrantReadWriteLock.readLock().lock();
        g<Integer, Set<? extends p056d8.a<T>>> gVar = this.f26823c;
        Set<? extends p056d8.a<T>> setB = gVar.b(Integer.valueOf(i10));
        reentrantReadWriteLock.readLock().unlock();
        if (setB == null) {
            reentrantReadWriteLock.writeLock().lock();
            setB = gVar.b(Integer.valueOf(i10));
            if (setB == null) {
                setB = this.f26822b.b(i10);
                gVar.c(Integer.valueOf(i10), setB);
            }
            reentrantReadWriteLock.writeLock().unlock();
        }
        return setB;
    }
}
