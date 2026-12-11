package h0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1430a implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public int f9868S;

    /* renamed from: T, reason: collision with root package name */
    public int f9869T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f9870U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ int f9871V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f9872W;

    public C1430a(int i5) {
        this.f9868S = i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9869T < this.f9868S;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object f6;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f9869T;
        switch (this.f9871V) {
            case 0:
                f6 = ((C1434e) this.f9872W).f(i5);
                break;
            case 1:
                f6 = ((C1434e) this.f9872W).i(i5);
                break;
            default:
                f6 = ((C1435f) this.f9872W).f9883T[i5];
                break;
        }
        this.f9869T++;
        this.f9870U = true;
        return f6;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f9870U) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i5 = this.f9869T - 1;
        this.f9869T = i5;
        switch (this.f9871V) {
            case 0:
                ((C1434e) this.f9872W).g(i5);
                break;
            case 1:
                ((C1434e) this.f9872W).g(i5);
                break;
            default:
                ((C1435f) this.f9872W).a(i5);
                break;
        }
        this.f9868S--;
        this.f9870U = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1430a(C1435f c1435f) {
        this(c1435f.f9884U);
        this.f9871V = 2;
        this.f9872W = c1435f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1430a(C1434e c1434e, int i5) {
        this(c1434e.f9899U);
        this.f9871V = i5;
        switch (i5) {
            case 1:
                this.f9872W = c1434e;
                this(c1434e.f9899U);
                break;
            default:
                this.f9872W = c1434e;
                break;
        }
    }
}
