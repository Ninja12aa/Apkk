package ga;

import java.util.Iterator;
import java.util.NoSuchElementException;
import n9.n;
import n9.o;
import n9.u;

/* loaded from: classes3.dex */
final class e extends f implements Iterator, r9.d, ba.a {

    /* renamed from: a, reason: collision with root package name */
    private int f28213a;

    /* renamed from: b, reason: collision with root package name */
    private Object f28214b;

    /* renamed from: c, reason: collision with root package name */
    private Iterator f28215c;

    /* renamed from: d, reason: collision with root package name */
    private r9.d f28216d;

    private final Throwable b() {
        int i10 = this.f28213a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f28213a);
    }

    private final Object c() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // ga.f
    public Object a(Object obj, r9.d dVar) {
        Object c10;
        Object c11;
        Object c12;
        this.f28214b = obj;
        this.f28213a = 3;
        this.f28216d = dVar;
        c10 = s9.d.c();
        c11 = s9.d.c();
        if (c10 == c11) {
            t9.h.c(dVar);
        }
        c12 = s9.d.c();
        return c10 == c12 ? c10 : u.f31761a;
    }

    public final void d(r9.d dVar) {
        this.f28216d = dVar;
    }

    @Override // r9.d
    public r9.g getContext() {
        return r9.h.f33484a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i10 = this.f28213a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw b();
                }
                Iterator it = this.f28215c;
                aa.k.c(it);
                if (it.hasNext()) {
                    this.f28213a = 2;
                    return true;
                }
                this.f28215c = null;
            }
            this.f28213a = 5;
            r9.d dVar = this.f28216d;
            aa.k.c(dVar);
            this.f28216d = null;
            n.a aVar = n.f31755a;
            dVar.i(n.a(u.f31761a));
        }
    }

    @Override // r9.d
    public void i(Object obj) {
        o.b(obj);
        this.f28213a = 4;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f28213a;
        if (i10 == 0 || i10 == 1) {
            return c();
        }
        if (i10 == 2) {
            this.f28213a = 1;
            Iterator it = this.f28215c;
            aa.k.c(it);
            return it.next();
        }
        if (i10 != 3) {
            throw b();
        }
        this.f28213a = 0;
        Object obj = this.f28214b;
        this.f28214b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
