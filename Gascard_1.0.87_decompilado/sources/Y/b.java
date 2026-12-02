package Y;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public int f5228H;

    /* renamed from: L, reason: collision with root package name */
    public int f5229L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5230M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ int f5231Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f5232X;

    public b(int i6) {
        this.f5228H = i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5229L < this.f5228H) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object e5;
        if (hasNext()) {
            int i6 = this.f5229L;
            switch (this.f5231Q) {
                case 0:
                    e5 = ((f) this.f5232X).e(i6);
                    break;
                case 1:
                    e5 = ((f) this.f5232X).h(i6);
                    break;
                default:
                    e5 = ((g) this.f5232X).f5243L[i6];
                    break;
            }
            this.f5229L++;
            this.f5230M = true;
            return e5;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f5230M) {
            int i6 = this.f5229L - 1;
            this.f5229L = i6;
            switch (this.f5231Q) {
                case 0:
                    ((f) this.f5232X).f(i6);
                    break;
                case 1:
                    ((f) this.f5232X).f(i6);
                    break;
                default:
                    ((g) this.f5232X).d(i6);
                    break;
            }
            this.f5228H--;
            this.f5230M = false;
            return;
        }
        throw new IllegalStateException("Call next() before removing an element.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        this(gVar.f5244M);
        this.f5231Q = 2;
        this.f5232X = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(f fVar, int i6) {
        this(fVar.f5259M);
        this.f5231Q = i6;
        switch (i6) {
            case 1:
                this.f5232X = fVar;
                this(fVar.f5259M);
                return;
            default:
                this.f5232X = fVar;
                return;
        }
    }
}
