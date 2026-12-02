package O5;

import B.AbstractC0025m0;
import O2.X0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public int f3303H = -1;

    /* renamed from: L, reason: collision with root package name */
    public int f3304L;

    /* renamed from: M, reason: collision with root package name */
    public int f3305M;

    /* renamed from: Q, reason: collision with root package name */
    public L5.e f3306Q;

    /* renamed from: X, reason: collision with root package name */
    public int f3307X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ c f3308Y;

    public b(c cVar) {
        this.f3308Y = cVar;
        int length = cVar.f3309a.length();
        if (length >= 0) {
            length = length >= 0 ? 0 : length;
            this.f3304L = length;
            this.f3305M = length;
            return;
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r7 < r4) goto L10;
     */
    /* JADX WARN: Type inference failed for: r0v7, types: [L5.e, L5.d] */
    /* JADX WARN: Type inference failed for: r0v8, types: [L5.e, L5.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        c cVar = this.f3308Y;
        CharSequence charSequence = cVar.f3309a;
        int i6 = this.f3305M;
        int i7 = 0;
        if (i6 < 0) {
            this.f3303H = 0;
            this.f3306Q = null;
            return;
        }
        int i8 = cVar.f3310b;
        if (i8 > 0) {
            int i9 = this.f3307X + 1;
            this.f3307X = i9;
        }
        if (i6 <= charSequence.length()) {
            C1678f c1678f = (C1678f) cVar.f3311c.invoke(charSequence, Integer.valueOf(this.f3305M));
            if (c1678f == null) {
                this.f3306Q = new L5.d(this.f3304L, h.i(charSequence), 1);
                this.f3305M = -1;
            } else {
                int intValue = ((Number) c1678f.f12839H).intValue();
                int intValue2 = ((Number) c1678f.f12840L).intValue();
                this.f3306Q = X0.a(this.f3304L, intValue);
                int i10 = intValue + intValue2;
                this.f3304L = i10;
                if (intValue2 == 0) {
                    i7 = 1;
                }
                this.f3305M = i10 + i7;
            }
            this.f3303H = 1;
        }
        this.f3306Q = new L5.d(this.f3304L, h.i(charSequence), 1);
        this.f3305M = -1;
        this.f3303H = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3303H == -1) {
            a();
        }
        if (this.f3303H == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3303H == -1) {
            a();
        }
        if (this.f3303H != 0) {
            L5.e eVar = this.f3306Q;
            G5.i.d("null cannot be cast to non-null type kotlin.ranges.IntRange", eVar);
            this.f3306Q = null;
            this.f3303H = -1;
            return eVar;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
