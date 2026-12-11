package h5;

import c5.I;
import c5.J;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public class v {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f9954b = AtomicIntegerFieldUpdater.newUpdater(v.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    public I[] f9955a;

    public final void a(I i5) {
        i5.c((J) this);
        I[] iArr = this.f9955a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9954b;
        if (iArr == null) {
            iArr = new I[4];
            this.f9955a = iArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= iArr.length) {
            Object[] copyOf = Arrays.copyOf(iArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.l.e(copyOf, "copyOf(...)");
            iArr = (I[]) copyOf;
            this.f9955a = iArr;
        }
        int i6 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i6 + 1);
        iArr[i6] = i5;
        i5.f6568T = i6;
        c(i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final c5.I b(int r9) {
        /*
            r8 = this;
            c5.I[] r0 = r8.f9955a
            kotlin.jvm.internal.l.c(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = h5.v.f9954b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            kotlin.jvm.internal.l.c(r4)
            r5 = r0[r2]
            kotlin.jvm.internal.l.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.d(r9, r2)
            r8.c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            c5.I[] r5 = r8.f9955a
            kotlin.jvm.internal.l.c(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            kotlin.jvm.internal.l.c(r6)
            r7 = r5[r4]
            kotlin.jvm.internal.l.c(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            kotlin.jvm.internal.l.c(r4)
            r5 = r5[r2]
            kotlin.jvm.internal.l.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            kotlin.jvm.internal.l.c(r9)
            r2 = 0
            r9.c(r2)
            r9.f6568T = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.v.b(int):c5.I");
    }

    public final void c(int i5) {
        while (i5 > 0) {
            I[] iArr = this.f9955a;
            kotlin.jvm.internal.l.c(iArr);
            int i6 = (i5 - 1) / 2;
            I i7 = iArr[i6];
            kotlin.jvm.internal.l.c(i7);
            I i8 = iArr[i5];
            kotlin.jvm.internal.l.c(i8);
            if (i7.compareTo(i8) <= 0) {
                return;
            }
            d(i5, i6);
            i5 = i6;
        }
    }

    public final void d(int i5, int i6) {
        I[] iArr = this.f9955a;
        kotlin.jvm.internal.l.c(iArr);
        I i7 = iArr[i6];
        kotlin.jvm.internal.l.c(i7);
        I i8 = iArr[i5];
        kotlin.jvm.internal.l.c(i8);
        iArr[i5] = i7;
        iArr[i6] = i8;
        i7.f6568T = i5;
        i8.f6568T = i6;
    }
}
