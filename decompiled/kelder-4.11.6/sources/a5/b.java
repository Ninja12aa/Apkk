package a5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class b implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public int f5266S = -1;

    /* renamed from: T, reason: collision with root package name */
    public int f5267T;

    /* renamed from: U, reason: collision with root package name */
    public int f5268U;

    /* renamed from: V, reason: collision with root package name */
    public X4.c f5269V;

    /* renamed from: W, reason: collision with root package name */
    public int f5270W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ c f5271X;

    public b(c cVar) {
        this.f5271X = cVar;
        cVar.getClass();
        int length = cVar.f5272a.length();
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC1781v.c(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
        }
        length = length >= 0 ? 0 : length;
        this.f5267T = length;
        this.f5268U = length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r7 < r3) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r8 = this;
            int r0 = r8.f5268U
            r1 = 0
            if (r0 >= 0) goto Lb
            r8.f5266S = r1
            r0 = 0
            r8.f5269V = r0
            return
        Lb:
            a5.c r2 = r8.f5271X
            int r3 = r2.f5273b
            java.lang.CharSequence r4 = r2.f5272a
            r5 = -1
            r6 = 1
            if (r3 <= 0) goto L1c
            int r7 = r8.f5270W
            int r7 = r7 + r6
            r8.f5270W = r7
            if (r7 >= r3) goto L22
        L1c:
            int r3 = r4.length()
            if (r0 <= r3) goto L32
        L22:
            X4.c r0 = new X4.c
            int r1 = r8.f5267T
            int r2 = a5.o.d(r4)
            r0.<init>(r1, r2, r6)
            r8.f5269V = r0
            r8.f5268U = r5
            goto L73
        L32:
            a5.n r0 = r2.f5274c
            int r2 = r8.f5268U
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.invoke(r4, r2)
            F4.h r0 = (F4.h) r0
            if (r0 != 0) goto L52
            X4.c r0 = new X4.c
            int r1 = r8.f5267T
            int r2 = a5.o.d(r4)
            r0.<init>(r1, r2, r6)
            r8.f5269V = r0
            r8.f5268U = r5
            goto L73
        L52:
            java.lang.Object r2 = r0.f1646S
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f1647T
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r8.f5267T
            X4.c r3 = X2.AbstractC0333u3.a(r3, r2)
            r8.f5269V = r3
            int r2 = r2 + r0
            r8.f5267T = r2
            if (r0 != 0) goto L70
            r1 = r6
        L70:
            int r2 = r2 + r1
            r8.f5268U = r2
        L73:
            r8.f5266S = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.b.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5266S == -1) {
            a();
        }
        return this.f5266S == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5266S == -1) {
            a();
        }
        if (this.f5266S == 0) {
            throw new NoSuchElementException();
        }
        X4.c cVar = this.f5269V;
        kotlin.jvm.internal.l.d(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f5269V = null;
        this.f5266S = -1;
        return cVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
