package c5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class I implements Runnable, Comparable, F {

    /* renamed from: S, reason: collision with root package name */
    public long f6567S;

    /* renamed from: T, reason: collision with root package name */
    public int f6568T;
    private volatile Object _heap;

    public final int a(long j, J j6, K k6) {
        synchronized (this) {
            if (this._heap == AbstractC0767v.f6641b) {
                return 2;
            }
            synchronized (j6) {
                try {
                    I[] iArr = j6.f9955a;
                    I i5 = iArr != null ? iArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K.f6570Y;
                    k6.getClass();
                    if (K.f6572a0.get(k6) == 1) {
                        return 1;
                    }
                    if (i5 == null) {
                        j6.f6569c = j;
                    } else {
                        long j7 = i5.f6567S;
                        if (j7 - j < 0) {
                            j = j7;
                        }
                        if (j - j6.f6569c > 0) {
                            j6.f6569c = j;
                        }
                    }
                    long j8 = this.f6567S;
                    long j9 = j6.f6569c;
                    if (j8 - j9 < 0) {
                        this.f6567S = j9;
                    }
                    j6.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(J j) {
        if (this._heap == AbstractC0767v.f6641b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f6567S - ((I) obj).f6567S;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // c5.F
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                H0.o oVar = AbstractC0767v.f6641b;
                if (obj == oVar) {
                    return;
                }
                J j = obj instanceof J ? (J) obj : null;
                if (j != null) {
                    synchronized (j) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof h5.v ? (h5.v) obj2 : null) != null) {
                            j.b(this.f6568T);
                        }
                    }
                }
                this._heap = oVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f6567S + ']';
    }
}
