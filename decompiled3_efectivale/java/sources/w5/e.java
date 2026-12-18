package w5;

import g5.r;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class e extends f implements Iterator, Continuation, KMappedMarker {

    /* renamed from: b, reason: collision with root package name */
    private int f15383b;

    /* renamed from: e, reason: collision with root package name */
    private Object f15384e;

    /* renamed from: f, reason: collision with root package name */
    private Iterator f15385f;

    /* renamed from: g, reason: collision with root package name */
    private Continuation f15386g;

    private final Throwable c() {
        int i6 = this.f15383b;
        if (i6 != 4) {
            if (i6 != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + this.f15383b);
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    private final Object d() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // w5.f
    public Object b(Object obj, Continuation continuation) {
        this.f15384e = obj;
        this.f15383b = 3;
        this.f15386g = continuation;
        Object c7 = k5.b.c();
        if (c7 == k5.b.c()) {
            kotlin.coroutines.jvm.internal.e.c(continuation);
        }
        if (c7 == k5.b.c()) {
            return c7;
        }
        return r.f11911a;
    }

    public final void e(Continuation continuation) {
        this.f15386g = continuation;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return kotlin.coroutines.c.f13338b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i6 = this.f15383b;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2 || i6 == 3) {
                        return true;
                    }
                    if (i6 == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator it = this.f15385f;
                s5.h.c(it);
                if (it.hasNext()) {
                    this.f15383b = 2;
                    return true;
                }
                this.f15385f = null;
            }
            this.f15383b = 5;
            Continuation continuation = this.f15386g;
            s5.h.c(continuation);
            this.f15386g = null;
            continuation.resumeWith(g5.l.a(r.f11911a));
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        int i6 = this.f15383b;
        if (i6 != 0 && i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    this.f15383b = 0;
                    Object obj = this.f15384e;
                    this.f15384e = null;
                    return obj;
                }
                throw c();
            }
            this.f15383b = 1;
            Iterator it = this.f15385f;
            s5.h.c(it);
            return it.next();
        }
        return d();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        g5.m.b(obj);
        this.f15383b = 4;
    }
}
