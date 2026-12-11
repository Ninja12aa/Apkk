package D4;

import B4.c;
import R.e;
import Y2.T4;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import y4.EnumC1896a;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: g, reason: collision with root package name */
    public static final a[] f1221g = new a[0];

    /* renamed from: h, reason: collision with root package name */
    public static final a[] f1222h = new a[0];

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f1223a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f1224b;

    /* renamed from: c, reason: collision with root package name */
    public final Lock f1225c;

    /* renamed from: d, reason: collision with root package name */
    public final Lock f1226d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReference f1227e;

    /* renamed from: f, reason: collision with root package name */
    public long f1228f;

    public b() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1225c = reentrantReadWriteLock.readLock();
        this.f1226d = reentrantReadWriteLock.writeLock();
        this.f1224b = new AtomicReference(f1221g);
        this.f1223a = new AtomicReference(null);
        this.f1227e = new AtomicReference();
    }

    public final void a(Object obj) {
        B4.b bVar = c.f391a;
        if (this.f1227e.get() != null) {
            return;
        }
        Lock lock = this.f1226d;
        lock.lock();
        this.f1228f++;
        this.f1223a.lazySet(obj);
        lock.unlock();
        for (a aVar : (a[]) this.f1224b.get()) {
            long j = this.f1228f;
            if (!aVar.f1219Y) {
                if (!aVar.f1218X) {
                    synchronized (aVar) {
                        try {
                            if (!aVar.f1219Y) {
                                if (aVar.f1220Z != j) {
                                    if (aVar.f1216V) {
                                        B4.a aVar2 = aVar.f1217W;
                                        if (aVar2 == null) {
                                            aVar2 = new B4.a(0, (byte) 0);
                                            aVar.f1217W = aVar2;
                                        }
                                        int i5 = aVar2.f388b;
                                        if (i5 == 4) {
                                            Object[] objArr = new Object[5];
                                            ((Object[]) aVar2.f390d)[4] = objArr;
                                            aVar2.f390d = objArr;
                                            i5 = 0;
                                        }
                                        ((Object[]) aVar2.f390d)[i5] = obj;
                                        aVar2.f388b = i5 + 1;
                                    } else {
                                        aVar.f1215U = true;
                                        aVar.f1218X = true;
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                }
                aVar.a(obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(a aVar) {
        a[] aVarArr;
        while (true) {
            AtomicReference atomicReference = this.f1224b;
            a[] aVarArr2 = (a[]) atomicReference.get();
            int length = aVarArr2.length;
            if (length == 0) {
                return;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    i5 = -1;
                    break;
                } else if (aVarArr2[i5] == aVar) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr = f1221g;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr2, 0, aVarArr3, 0, i5);
                System.arraycopy(aVarArr2, i5 + 1, aVarArr3, i5, (length - i5) - 1);
                aVarArr = aVarArr3;
            }
            while (!atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                if (atomicReference.get() != aVarArr2) {
                    break;
                }
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(A4.a aVar) {
        B4.a aVar2;
        Object obj;
        a aVar3 = new a(aVar, this);
        while (true) {
            if (aVar.compareAndSet(null, aVar3)) {
                try {
                    aVar.f44V.getClass();
                    break;
                } catch (Throwable th) {
                    T4.a(th);
                    aVar3.dispose();
                    aVar.b(th);
                }
            } else if (aVar.get() != null) {
                aVar3.dispose();
                if (aVar.get() != EnumC1896a.f12669S) {
                    e.c(new x4.e("Disposable already set!"));
                }
            }
        }
        while (true) {
            AtomicReference atomicReference = this.f1224b;
            a[] aVarArr = (a[]) atomicReference.get();
            if (aVarArr == f1222h) {
                Throwable th2 = (Throwable) this.f1227e.get();
                if (th2 == c.f391a) {
                    aVar.a();
                    return;
                } else {
                    aVar.b(th2);
                    return;
                }
            }
            int length = aVarArr.length;
            a[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar3;
            while (!atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                if (atomicReference.get() != aVarArr) {
                    break;
                }
            }
            if (aVar3.f1219Y) {
                b(aVar3);
                return;
            }
            if (aVar3.f1219Y) {
                return;
            }
            synchronized (aVar3) {
                try {
                    if (aVar3.f1219Y) {
                        return;
                    }
                    if (aVar3.f1215U) {
                        return;
                    }
                    b bVar = aVar3.f1214T;
                    Lock lock = bVar.f1225c;
                    lock.lock();
                    aVar3.f1220Z = bVar.f1228f;
                    Object obj2 = bVar.f1223a.get();
                    lock.unlock();
                    aVar3.f1216V = obj2 != null;
                    aVar3.f1215U = true;
                    if (obj2 == null || aVar3.a(obj2)) {
                        return;
                    }
                    while (!aVar3.f1219Y) {
                        synchronized (aVar3) {
                            try {
                                aVar2 = aVar3.f1217W;
                                if (aVar2 == null) {
                                    aVar3.f1216V = false;
                                    return;
                                }
                                aVar3.f1217W = null;
                            } finally {
                            }
                        }
                        for (Object[] objArr = (Object[]) aVar2.f389c; objArr != null; objArr = objArr[4]) {
                            for (int i5 = 0; i5 < 4 && (obj = objArr[i5]) != null; i5++) {
                                if (aVar3.a(obj)) {
                                    break;
                                }
                            }
                        }
                    }
                    return;
                } finally {
                }
            }
        }
    }
}
