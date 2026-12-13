package P7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import r2.AbstractC1192f;
import x7.C1496e;

/* loaded from: classes.dex */
public final class b implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public int f5350a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f5351b;

    /* renamed from: c, reason: collision with root package name */
    public int f5352c;

    /* renamed from: d, reason: collision with root package name */
    public M7.f f5353d;

    /* renamed from: e, reason: collision with root package name */
    public int f5354e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f5355f;

    public b(c cVar) {
        this.f5355f = cVar;
        cVar.getClass();
        int length = cVar.f5356a.length();
        if (length < 0) {
            throw new IllegalArgumentException(U4.e.g("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
        }
        length = length >= 0 ? 0 : length;
        this.f5351b = length;
        this.f5352c = length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r6 < r3) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i9 = this.f5352c;
        if (i9 < 0) {
            this.f5350a = 0;
            this.f5353d = null;
            return;
        }
        c cVar = this.f5355f;
        int i10 = cVar.f5357b;
        if (i10 > 0) {
            int i11 = this.f5354e + 1;
            this.f5354e = i11;
        }
        if (i9 <= cVar.f5356a.length()) {
            C1496e c1496e = (C1496e) cVar.f5358c.invoke(cVar.f5356a, Integer.valueOf(this.f5352c));
            if (c1496e == null) {
                this.f5353d = new M7.f(this.f5351b, h.G(cVar.f5356a), 1);
                this.f5352c = -1;
            } else {
                int intValue = ((Number) c1496e.f17658a).intValue();
                int intValue2 = ((Number) c1496e.f17659b).intValue();
                this.f5353d = AbstractC1192f.u(this.f5351b, intValue);
                int i12 = intValue + intValue2;
                this.f5351b = i12;
                this.f5352c = i12 + (intValue2 == 0 ? 1 : 0);
            }
            this.f5350a = 1;
        }
        this.f5353d = new M7.f(this.f5351b, h.G(cVar.f5356a), 1);
        this.f5352c = -1;
        this.f5350a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5350a == -1) {
            a();
        }
        return this.f5350a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5350a == -1) {
            a();
        }
        if (this.f5350a == 0) {
            throw new NoSuchElementException();
        }
        M7.f fVar = this.f5353d;
        kotlin.jvm.internal.k.d(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f5353d = null;
        this.f5350a = -1;
        return fVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
