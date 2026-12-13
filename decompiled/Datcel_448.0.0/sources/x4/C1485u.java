package x4;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: x4.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1485u implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public int f17600a;

    /* renamed from: b, reason: collision with root package name */
    public int f17601b;

    /* renamed from: c, reason: collision with root package name */
    public int f17602c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1488x f17603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1488x f17605f;

    public C1485u(C1488x c1488x, int i9) {
        this.f17604e = i9;
        this.f17605f = c1488x;
        this.f17603d = c1488x;
        this.f17600a = c1488x.f17618e;
        this.f17601b = c1488x.isEmpty() ? -1 : 0;
        this.f17602c = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17601b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        C1488x c1488x = this.f17603d;
        if (c1488x.f17618e != this.f17600a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f17601b;
        this.f17602c = i9;
        switch (this.f17604e) {
            case 0:
                obj = this.f17605f.m()[i9];
                break;
            case 1:
                obj = new C1487w(this.f17605f, i9);
                break;
            default:
                obj = this.f17605f.n()[i9];
                break;
        }
        int i10 = this.f17601b + 1;
        if (i10 >= c1488x.f17619f) {
            i10 = -1;
        }
        this.f17601b = i10;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C1488x c1488x = this.f17603d;
        int i9 = c1488x.f17618e;
        int i10 = this.f17600a;
        if (i9 != i10) {
            throw new ConcurrentModificationException();
        }
        int i11 = this.f17602c;
        if (i11 < 0) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f17600a = i10 + 32;
        c1488x.remove(c1488x.m()[i11]);
        this.f17601b--;
        this.f17602c = -1;
    }
}
