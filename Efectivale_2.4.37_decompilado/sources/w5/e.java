package w5;

import g5.r;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class e extends f implements Iterator, Continuation, KMappedMarker {

    /* renamed from: b, reason: collision with root package name */
    private int f15397b;

    /* renamed from: e, reason: collision with root package name */
    private Object f15398e;

    /* renamed from: f, reason: collision with root package name */
    private Iterator f15399f;

    /* renamed from: g, reason: collision with root package name */
    private Continuation f15400g;

    private final Throwable c() {
        int i6 = this.f15397b;
        if (i6 != 4) {
            if (i6 != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + this.f15397b);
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
        this.f15398e = obj;
        this.f15397b = 3;
        this.f15400g = continuation;
        Object c7 = k5.b.c();
        if (c7 == k5.b.c()) {
            kotlin.coroutines.jvm.internal.e.c(continuation);
        }
        if (c7 == k5.b.c()) {
            return c7;
        }
        return r.f11914a;
    }

    public final void e(Continuation continuation) {
        this.f15400g = continuation;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return kotlin.coroutines.c.f13341b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i6 = this.f15397b;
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
                Iterator it = this.f15399f;
                s5.h.c(it);
                if (it.hasNext()) {
                    this.f15397b = 2;
                    return true;
                }
                this.f15399f = null;
            }
            this.f15397b = 5;
            Continuation continuation = this.f15400g;
            s5.h.c(continuation);
            this.f15400g = null;
            continuation.resumeWith(g5.l.a(r.f11914a));
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        int i6 = this.f15397b;
        if (i6 != 0 && i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    this.f15397b = 0;
                    Object obj = this.f15398e;
                    this.f15398e = null;
                    return obj;
                }
                throw c();
            }
            this.f15397b = 1;
            Iterator it = this.f15399f;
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
        this.f15397b = 4;
    }
}
