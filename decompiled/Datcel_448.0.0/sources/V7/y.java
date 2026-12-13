package V7;

import Q7.U;
import Q7.V;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public class y {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7161b = AtomicIntegerFieldUpdater.newUpdater(y.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    public U[] f7162a;

    public final void a(U u6) {
        u6.d((V) this);
        U[] uArr = this.f7162a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7161b;
        if (uArr == null) {
            uArr = new U[4];
            this.f7162a = uArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= uArr.length) {
            Object[] copyOf = Arrays.copyOf(uArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.k.e(copyOf, "copyOf(...)");
            uArr = (U[]) copyOf;
            this.f7162a = uArr;
        }
        int i9 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i9 + 1);
        uArr[i9] = u6;
        u6.f5539b = i9;
        c(i9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final U b(int i9) {
        Object[] objArr = this.f7162a;
        kotlin.jvm.internal.k.c(objArr);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7161b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i9 < atomicIntegerFieldUpdater.get(this)) {
            d(i9, atomicIntegerFieldUpdater.get(this));
            int i10 = (i9 - 1) / 2;
            if (i9 > 0) {
                U u6 = objArr[i9];
                kotlin.jvm.internal.k.c(u6);
                Object obj = objArr[i10];
                kotlin.jvm.internal.k.c(obj);
                if (u6.compareTo(obj) < 0) {
                    d(i9, i10);
                    c(i10);
                }
            }
            while (true) {
                int i11 = i9 * 2;
                int i12 = i11 + 1;
                if (i12 >= atomicIntegerFieldUpdater.get(this)) {
                    break;
                }
                Object[] objArr2 = this.f7162a;
                kotlin.jvm.internal.k.c(objArr2);
                int i13 = i11 + 2;
                if (i13 < atomicIntegerFieldUpdater.get(this)) {
                    Comparable comparable = objArr2[i13];
                    kotlin.jvm.internal.k.c(comparable);
                    Object obj2 = objArr2[i12];
                    kotlin.jvm.internal.k.c(obj2);
                }
                i13 = i12;
                Comparable comparable2 = objArr2[i9];
                kotlin.jvm.internal.k.c(comparable2);
                Comparable comparable3 = objArr2[i13];
                kotlin.jvm.internal.k.c(comparable3);
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                d(i9, i13);
                i9 = i13;
            }
        }
        U u9 = objArr[atomicIntegerFieldUpdater.get(this)];
        kotlin.jvm.internal.k.c(u9);
        u9.d(null);
        u9.f5539b = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return u9;
    }

    public final void c(int i9) {
        while (i9 > 0) {
            U[] uArr = this.f7162a;
            kotlin.jvm.internal.k.c(uArr);
            int i10 = (i9 - 1) / 2;
            U u6 = uArr[i10];
            kotlin.jvm.internal.k.c(u6);
            U u9 = uArr[i9];
            kotlin.jvm.internal.k.c(u9);
            if (u6.compareTo(u9) <= 0) {
                return;
            }
            d(i9, i10);
            i9 = i10;
        }
    }

    public final void d(int i9, int i10) {
        U[] uArr = this.f7162a;
        kotlin.jvm.internal.k.c(uArr);
        U u6 = uArr[i10];
        kotlin.jvm.internal.k.c(u6);
        U u9 = uArr[i9];
        kotlin.jvm.internal.k.c(u9);
        uArr[i9] = u6;
        uArr[i10] = u9;
        u6.f5539b = i9;
        u9.f5539b = i10;
    }
}
