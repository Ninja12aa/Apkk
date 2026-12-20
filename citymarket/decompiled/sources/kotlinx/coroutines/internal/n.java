package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.apache.commons.io.FileUtils;

/* loaded from: classes3.dex */
public final class n {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* renamed from: a, reason: collision with root package name */
    private final int f30367a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f30368b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30369c;

    /* renamed from: d, reason: collision with root package name */
    private /* synthetic */ AtomicReferenceArray f30370d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f30363e = new a(null);

    /* renamed from: h, reason: collision with root package name */
    public static final w f30366h = new w("REMOVE_FROZEN");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30364f = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f30365g = AtomicLongFieldUpdater.newUpdater(n.class, "_state");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final int a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j10, int i10) {
            return d(j10, 1073741823L) | i10;
        }

        public final long c(long j10, int i10) {
            return d(j10, 1152921503533105152L) | (i10 << 30);
        }

        public final long d(long j10, long j11) {
            return j10 & (~j11);
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f30371a;

        public b(int i10) {
            this.f30371a = i10;
        }
    }

    public n(int i10, boolean z10) {
        this.f30367a = i10;
        this.f30368b = z10;
        int i11 = i10 - 1;
        this.f30369c = i11;
        this.f30370d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    private final n b(long j10) {
        n nVar = new n(this.f30367a * 2, this.f30368b);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f30369c;
            if ((i10 & i12) == (i11 & i12)) {
                nVar._state = f30363e.d(j10, FileUtils.ONE_EB);
                return nVar;
            }
            Object obj = this.f30370d.get(i12 & i10);
            if (obj == null) {
                obj = new b(i10);
            }
            nVar.f30370d.set(nVar.f30369c & i10, obj);
            i10++;
        }
    }

    private final n c(long j10) {
        while (true) {
            n nVar = (n) this._next;
            if (nVar != null) {
                return nVar;
            }
            androidx.work.impl.utils.futures.b.a(f30364f, this, null, b(j10));
        }
    }

    private final n e(int i10, Object obj) {
        Object obj2 = this.f30370d.get(this.f30369c & i10);
        if (!(obj2 instanceof b) || ((b) obj2).f30371a != i10) {
            return null;
        }
        this.f30370d.set(i10 & this.f30369c, obj);
        return this;
    }

    private final long h() {
        long j10;
        long j11;
        do {
            j10 = this._state;
            if ((j10 & FileUtils.ONE_EB) != 0) {
                return j10;
            }
            j11 = j10 | FileUtils.ONE_EB;
        } while (!f30365g.compareAndSet(this, j10, j11));
        return j11;
    }

    private final n k(int i10, int i11) {
        long j10;
        int i12;
        do {
            j10 = this._state;
            i12 = (int) (1073741823 & j10);
            if ((FileUtils.ONE_EB & j10) != 0) {
                return i();
            }
        } while (!f30365g.compareAndSet(this, j10, f30363e.b(j10, i11)));
        this.f30370d.set(i12 & this.f30369c, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Object obj) {
        while (true) {
            long j10 = this._state;
            if ((3458764513820540928L & j10) != 0) {
                return f30363e.a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f30369c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f30368b && this.f30370d.get(i11 & i12) != null) {
                int i13 = this.f30367a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    break;
                }
            } else if (f30365g.compareAndSet(this, j10, f30363e.c(j10, (i11 + 1) & 1073741823))) {
                this.f30370d.set(i11 & i12, obj);
                n nVar = this;
                while ((nVar._state & FileUtils.ONE_EB) != 0 && (nVar = nVar.i().e(i11, obj)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j10;
        do {
            j10 = this._state;
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((FileUtils.ONE_EB & j10) != 0) {
                return false;
            }
        } while (!f30365g.compareAndSet(this, j10, j10 | 2305843009213693952L));
        return true;
    }

    public final int f() {
        long j10 = this._state;
        return 1073741823 & (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10)));
    }

    public final boolean g() {
        long j10 = this._state;
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    public final n i() {
        return c(h());
    }

    public final Object j() {
        while (true) {
            long j10 = this._state;
            if ((FileUtils.ONE_EB & j10) != 0) {
                return f30366h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f30369c;
            if ((i11 & i12) == (i10 & i12)) {
                return null;
            }
            Object obj = this.f30370d.get(i12 & i10);
            if (obj == null) {
                if (this.f30368b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i13 = (i10 + 1) & 1073741823;
                if (f30365g.compareAndSet(this, j10, f30363e.b(j10, i13))) {
                    this.f30370d.set(this.f30369c & i10, null);
                    return obj;
                }
                if (this.f30368b) {
                    n nVar = this;
                    do {
                        nVar = nVar.k(i10, i13);
                    } while (nVar != null);
                    return obj;
                }
            }
        }
    }
}
