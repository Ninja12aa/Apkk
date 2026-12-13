package O7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class f implements Iterator, InterfaceC1572f, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public int f5198a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5199b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1572f f5200c;

    public final RuntimeException a() {
        int i9 = this.f5198a;
        if (i9 == 4) {
            return new NoSuchElementException();
        }
        if (i9 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f5198a);
    }

    public final void b(Object obj, B7.h hVar) {
        this.f5199b = obj;
        this.f5198a = 3;
        this.f5200c = hVar;
        A7.a aVar = A7.a.f168a;
    }

    @Override // z7.InterfaceC1572f
    public final z7.k getContext() {
        return z7.l.f18074a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9;
        while (true) {
            i9 = this.f5198a;
            if (i9 != 0) {
                break;
            }
            this.f5198a = 5;
            InterfaceC1572f interfaceC1572f = this.f5200c;
            kotlin.jvm.internal.k.c(interfaceC1572f);
            this.f5200c = null;
            interfaceC1572f.resumeWith(C1502k.f17666a);
        }
        if (i9 == 1) {
            kotlin.jvm.internal.k.c(null);
            throw null;
        }
        if (i9 == 2 || i9 == 3) {
            return true;
        }
        if (i9 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f5198a;
        if (i9 == 0 || i9 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i9 == 2) {
            this.f5198a = 1;
            kotlin.jvm.internal.k.c(null);
            throw null;
        }
        if (i9 != 3) {
            throw a();
        }
        this.f5198a = 0;
        Object obj = this.f5199b;
        this.f5199b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        p8.a.B(obj);
        this.f5198a = 4;
    }
}
