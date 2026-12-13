package x;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: x.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1423a implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public int f17339a;

    /* renamed from: b, reason: collision with root package name */
    public int f17340b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17341c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f17342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17343e;

    public C1423a(int i9) {
        this.f17339a = i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17340b < this.f17339a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object f9;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f17340b;
        switch (this.f17342d) {
            case 0:
                f9 = ((C1427e) this.f17343e).f(i9);
                break;
            case 1:
                f9 = ((C1427e) this.f17343e).j(i9);
                break;
            default:
                f9 = ((C1428f) this.f17343e).f17354b[i9];
                break;
        }
        this.f17340b++;
        this.f17341c = true;
        return f9;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f17341c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i9 = this.f17340b - 1;
        this.f17340b = i9;
        switch (this.f17342d) {
            case 0:
                ((C1427e) this.f17343e).g(i9);
                break;
            case 1:
                ((C1427e) this.f17343e).g(i9);
                break;
            default:
                ((C1428f) this.f17343e).k(i9);
                break;
        }
        this.f17339a--;
        this.f17341c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1423a(C1428f c1428f) {
        this(c1428f.f17355c);
        this.f17342d = 2;
        this.f17343e = c1428f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1423a(C1427e c1427e, int i9) {
        this(c1427e.f17364c);
        this.f17342d = i9;
        switch (i9) {
            case 1:
                this.f17343e = c1427e;
                this(c1427e.f17364c);
                break;
            default:
                this.f17343e = c1427e;
                break;
        }
    }
}
