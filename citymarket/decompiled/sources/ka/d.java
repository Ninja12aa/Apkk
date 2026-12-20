package ka;

import aa.g;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.w;
import n9.u;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30202b;

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30203c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30204d;

    /* renamed from: f, reason: collision with root package name */
    private static final w f30206f;

    /* renamed from: g, reason: collision with root package name */
    private static final c f30207g;
    private volatile /* synthetic */ Object _state = f30207g;
    private volatile /* synthetic */ int _updating = 0;
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* renamed from: a, reason: collision with root package name */
    private static final b f30201a = new b(null);

    /* renamed from: e, reason: collision with root package name */
    private static final a f30205e = new a(null);

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f30208a;

        public a(Throwable th) {
            this.f30208a = th;
        }

        public final Throwable a() {
            Throwable th = this.f30208a;
            return th == null ? new ka.c("Channel was closed") : th;
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final Object f30209a;

        /* renamed from: b, reason: collision with root package name */
        public final C0246d[] f30210b;

        public c(Object obj, C0246d[] c0246dArr) {
            this.f30209a = obj;
            this.f30210b = c0246dArr;
        }
    }

    /* renamed from: ka.d$d, reason: collision with other inner class name */
    private static final class C0246d extends e {
    }

    static {
        w wVar = new w("UNDEFINED");
        f30206f = wVar;
        f30207g = new c(wVar, null);
        f30202b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_state");
        f30203c = AtomicIntegerFieldUpdater.newUpdater(d.class, "_updating");
        f30204d = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "onCloseHandler");
    }

    private final a a(Object obj) {
        Object obj2;
        if (!f30203c.compareAndSet(this, 0, 1)) {
            return null;
        }
        do {
            try {
                obj2 = this._state;
                if (obj2 instanceof a) {
                    return (a) obj2;
                }
                if (!(obj2 instanceof c)) {
                    throw new IllegalStateException(("Invalid state " + obj2).toString());
                }
            } finally {
                this._updating = 0;
            }
        } while (!androidx.work.impl.utils.futures.b.a(f30202b, this, obj2, new c(obj, ((c) obj2).f30210b)));
        C0246d[] c0246dArr = ((c) obj2).f30210b;
        if (c0246dArr != null && c0246dArr.length > 0) {
            C0246d c0246d = c0246dArr[0];
            throw null;
        }
        return null;
    }

    public Object b(Object obj, r9.d dVar) {
        Object c10;
        a a10 = a(obj);
        if (a10 != null) {
            throw a10.a();
        }
        c10 = s9.d.c();
        if (c10 == null) {
            return null;
        }
        return u.f31761a;
    }
}
