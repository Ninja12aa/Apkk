package r9;

import aa.k;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n9.n;

/* loaded from: classes3.dex */
public final class i implements d, t9.e {

    /* renamed from: b, reason: collision with root package name */
    private static final a f33485b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f33486c = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "result");

    /* renamed from: a, reason: collision with root package name */
    private final d f33487a;
    private volatile Object result;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(d dVar) {
        this(dVar, s9.a.UNDECIDED);
        k.f(dVar, "delegate");
    }

    public final Object a() {
        Object c10;
        Object c11;
        Object c12;
        Object obj = this.result;
        s9.a aVar = s9.a.UNDECIDED;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33486c;
            c11 = s9.d.c();
            if (androidx.work.impl.utils.futures.b.a(atomicReferenceFieldUpdater, this, aVar, c11)) {
                c12 = s9.d.c();
                return c12;
            }
            obj = this.result;
        }
        if (obj == s9.a.RESUMED) {
            c10 = s9.d.c();
            return c10;
        }
        if (obj instanceof n.b) {
            throw ((n.b) obj).f31756a;
        }
        return obj;
    }

    @Override // t9.e
    public t9.e g() {
        d dVar = this.f33487a;
        if (dVar instanceof t9.e) {
            return (t9.e) dVar;
        }
        return null;
    }

    @Override // r9.d
    public g getContext() {
        return this.f33487a.getContext();
    }

    @Override // r9.d
    public void i(Object obj) {
        Object c10;
        Object c11;
        while (true) {
            Object obj2 = this.result;
            s9.a aVar = s9.a.UNDECIDED;
            if (obj2 != aVar) {
                c10 = s9.d.c();
                if (obj2 != c10) {
                    throw new IllegalStateException("Already resumed");
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33486c;
                c11 = s9.d.c();
                if (androidx.work.impl.utils.futures.b.a(atomicReferenceFieldUpdater, this, c11, s9.a.RESUMED)) {
                    this.f33487a.i(obj);
                    return;
                }
            } else if (androidx.work.impl.utils.futures.b.a(f33486c, this, aVar, obj)) {
                return;
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.f33487a;
    }

    public i(d dVar, Object obj) {
        k.f(dVar, "delegate");
        this.f33487a = dVar;
        this.result = obj;
    }
}
