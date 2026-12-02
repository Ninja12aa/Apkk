package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h {

    @NotNull
    private volatile /* synthetic */ Object _next = null;

    @NotNull
    private volatile /* synthetic */ long _state = 0;

    /* renamed from: a, reason: collision with root package name */
    private final int f13433a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13434b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13435c;

    /* renamed from: d, reason: collision with root package name */
    private /* synthetic */ AtomicReferenceArray f13436d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f13429e = new a(null);

    /* renamed from: h, reason: collision with root package name */
    public static final n f13432h = new n("REMOVE_FROZEN");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13430f = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_next");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f13431g = AtomicLongFieldUpdater.newUpdater(h.class, "_state");

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final int a(long j6) {
            if ((j6 & 2305843009213693952L) != 0) {
                return 2;
            }
            return 1;
        }

        public final long b(long j6, int i6) {
            return d(j6, 1073741823L) | i6;
        }

        public final long c(long j6, int i6) {
            return d(j6, 1152921503533105152L) | (i6 << 30);
        }

        public final long d(long j6, long j7) {
            return j6 & (~j7);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f13437a;

        public b(int i6) {
            this.f13437a = i6;
        }
    }

    public h(int i6, boolean z6) {
        this.f13433a = i6;
        this.f13434b = z6;
        int i7 = i6 - 1;
        this.f13435c = i7;
        this.f13436d = new AtomicReferenceArray(i6);
        if (i7 <= 1073741823) {
            if ((i6 & i7) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    private final h b(long j6) {
        h hVar = new h(this.f13433a * 2, this.f13434b);
        int i6 = (int) (1073741823 & j6);
        int i7 = (int) ((1152921503533105152L & j6) >> 30);
        while (true) {
            int i8 = this.f13435c;
            if ((i6 & i8) != (i7 & i8)) {
                Object obj = this.f13436d.get(i8 & i6);
                if (obj == null) {
                    obj = new b(i6);
                }
                hVar.f13436d.set(hVar.f13435c & i6, obj);
                i6++;
            } else {
                hVar._state = f13429e.d(j6, 1152921504606846976L);
                return hVar;
            }
        }
    }

    private final h c(long j6) {
        while (true) {
            h hVar = (h) this._next;
            if (hVar != null) {
                return hVar;
            }
            androidx.concurrent.futures.b.a(f13430f, this, null, b(j6));
        }
    }

    private final h e(int i6, Object obj) {
        Object obj2 = this.f13436d.get(this.f13435c & i6);
        if ((obj2 instanceof b) && ((b) obj2).f13437a == i6) {
            this.f13436d.set(i6 & this.f13435c, obj);
            return this;
        }
        return null;
    }

    private final long h() {
        long j6;
        long j7;
        do {
            j6 = this._state;
            if ((j6 & 1152921504606846976L) != 0) {
                return j6;
            }
            j7 = j6 | 1152921504606846976L;
        } while (!f13431g.compareAndSet(this, j6, j7));
        return j7;
    }

    private final h k(int i6, int i7) {
        long j6;
        int i8;
        do {
            j6 = this._state;
            i8 = (int) (1073741823 & j6);
            if ((1152921504606846976L & j6) != 0) {
                return i();
            }
        } while (!f13431g.compareAndSet(this, j6, f13429e.b(j6, i7)));
        this.f13436d.set(i8 & this.f13435c, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004d, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Object obj) {
        while (true) {
            long j6 = this._state;
            if ((3458764513820540928L & j6) != 0) {
                return f13429e.a(j6);
            }
            int i6 = (int) (1073741823 & j6);
            int i7 = (int) ((1152921503533105152L & j6) >> 30);
            int i8 = this.f13435c;
            if (((i7 + 2) & i8) == (i6 & i8)) {
                return 1;
            }
            if (!this.f13434b && this.f13436d.get(i7 & i8) != null) {
                int i9 = this.f13433a;
                if (i9 < 1024 || ((i7 - i6) & 1073741823) > (i9 >> 1)) {
                    break;
                }
            } else if (f13431g.compareAndSet(this, j6, f13429e.c(j6, (i7 + 1) & 1073741823))) {
                this.f13436d.set(i7 & i8, obj);
                h hVar = this;
                while ((hVar._state & 1152921504606846976L) != 0 && (hVar = hVar.i().e(i7, obj)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j6;
        do {
            j6 = this._state;
            if ((j6 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j6) != 0) {
                return false;
            }
        } while (!f13431g.compareAndSet(this, j6, j6 | 2305843009213693952L));
        return true;
    }

    public final int f() {
        long j6 = this._state;
        return (((int) ((j6 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j6))) & 1073741823;
    }

    public final boolean g() {
        long j6 = this._state;
        if (((int) (1073741823 & j6)) == ((int) ((j6 & 1152921503533105152L) >> 30))) {
            return true;
        }
        return false;
    }

    public final h i() {
        return c(h());
    }

    public final Object j() {
        while (true) {
            long j6 = this._state;
            if ((1152921504606846976L & j6) != 0) {
                return f13432h;
            }
            int i6 = (int) (1073741823 & j6);
            int i7 = this.f13435c;
            if ((((int) ((1152921503533105152L & j6) >> 30)) & i7) == (i6 & i7)) {
                return null;
            }
            Object obj = this.f13436d.get(i7 & i6);
            if (obj == null) {
                if (this.f13434b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i8 = (i6 + 1) & 1073741823;
                if (f13431g.compareAndSet(this, j6, f13429e.b(j6, i8))) {
                    this.f13436d.set(this.f13435c & i6, null);
                    return obj;
                }
                if (this.f13434b) {
                    h hVar = this;
                    do {
                        hVar = hVar.k(i6, i8);
                    } while (hVar != null);
                    return obj;
                }
            }
        }
    }
}
