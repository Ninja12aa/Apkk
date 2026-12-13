package Q7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class U implements Runnable, Comparable, O {
    private volatile Object _heap;

    /* renamed from: a, reason: collision with root package name */
    public long f5538a;

    /* renamed from: b, reason: collision with root package name */
    public int f5539b = -1;

    public U(long j9) {
        this.f5538a = j9;
    }

    @Override // Q7.O
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                V7.v vVar = E.f5511b;
                if (obj == vVar) {
                    return;
                }
                V v9 = obj instanceof V ? (V) obj : null;
                if (v9 != null) {
                    synchronized (v9) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof V7.y ? (V7.y) obj2 : null) != null) {
                            v9.b(this.f5539b);
                        }
                    }
                }
                this._heap = vVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j9, V v9, W w9) {
        synchronized (this) {
            if (this._heap == E.f5511b) {
                return 2;
            }
            synchronized (v9) {
                try {
                    U[] uArr = v9.f7162a;
                    U u6 = uArr != null ? uArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W.f5541t;
                    w9.getClass();
                    if (W.f5543v.get(w9) != 0) {
                        return 1;
                    }
                    if (u6 == null) {
                        v9.f5540c = j9;
                    } else {
                        long j10 = u6.f5538a;
                        if (j10 - j9 < 0) {
                            j9 = j10;
                        }
                        if (j9 - v9.f5540c > 0) {
                            v9.f5540c = j9;
                        }
                    }
                    long j11 = this.f5538a;
                    long j12 = v9.f5540c;
                    if (j11 - j12 < 0) {
                        this.f5538a = j12;
                    }
                    v9.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j9 = this.f5538a - ((U) obj).f5538a;
        if (j9 > 0) {
            return 1;
        }
        return j9 < 0 ? -1 : 0;
    }

    public final void d(V v9) {
        if (this._heap == E.f5511b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = v9;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f5538a + ']';
    }
}
