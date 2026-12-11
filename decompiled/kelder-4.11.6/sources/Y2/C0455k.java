package Y2;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: Y2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0455k implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public int f4764S;

    /* renamed from: T, reason: collision with root package name */
    public int f4765T;

    /* renamed from: U, reason: collision with root package name */
    public int f4766U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C0491o f4767V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f4768W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C0491o f4769X;

    public C0455k(C0491o c0491o, int i5) {
        this.f4768W = i5;
        this.f4769X = c0491o;
        this.f4767V = c0491o;
        this.f4764S = c0491o.f4827W;
        this.f4765T = c0491o.isEmpty() ? -1 : 0;
        this.f4766U = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4765T >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        C0491o c0491o = this.f4769X;
        C0491o c0491o2 = this.f4767V;
        if (c0491o2.f4827W != this.f4764S) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f4765T;
        this.f4766U = i5;
        switch (this.f4768W) {
            case 0:
                Object obj2 = C0491o.f4822b0;
                obj = c0491o.b()[i5];
                break;
            case 1:
                obj = new C0473m(c0491o, i5);
                break;
            default:
                Object obj3 = C0491o.f4822b0;
                obj = c0491o.c()[i5];
                break;
        }
        int i6 = this.f4765T + 1;
        if (i6 >= c0491o2.f4828X) {
            i6 = -1;
        }
        this.f4765T = i6;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C0491o c0491o = this.f4767V;
        int i5 = c0491o.f4827W;
        int i6 = this.f4764S;
        if (i5 != i6) {
            throw new ConcurrentModificationException();
        }
        int i7 = this.f4766U;
        if (!(i7 >= 0)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f4764S = i6 + 32;
        c0491o.remove(c0491o.b()[i7]);
        this.f4765T--;
        this.f4766U = -1;
    }
}
