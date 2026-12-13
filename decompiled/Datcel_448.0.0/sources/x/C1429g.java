package x;

import java.util.Arrays;
import y.AbstractC1503a;

/* renamed from: x.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1429g implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f17356a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f17357b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f17358c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f17359d;

    public C1429g() {
        int i9;
        int i10 = 4;
        while (true) {
            i9 = 80;
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (80 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 8;
        this.f17357b = new long[i12];
        this.f17358c = new Object[i12];
    }

    public final void a() {
        int i9 = this.f17359d;
        Object[] objArr = this.f17358c;
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = null;
        }
        this.f17359d = 0;
        this.f17356a = false;
    }

    public final Object b(long j9) {
        Object obj;
        int b9 = AbstractC1503a.b(this.f17357b, this.f17359d, j9);
        if (b9 < 0 || (obj = this.f17358c[b9]) == AbstractC1430h.f17360a) {
            return null;
        }
        return obj;
    }

    public final long c(int i9) {
        int i10;
        if (i9 < 0 || i9 >= (i10 = this.f17359d)) {
            throw new IllegalArgumentException(h.e.i(i9, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f17356a) {
            long[] jArr = this.f17357b;
            Object[] objArr = this.f17358c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC1430h.f17360a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f17356a = false;
            this.f17359d = i11;
        }
        return this.f17357b[i9];
    }

    public final Object clone() {
        Object clone = super.clone();
        kotlin.jvm.internal.k.d(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1429g c1429g = (C1429g) clone;
        c1429g.f17357b = (long[]) this.f17357b.clone();
        c1429g.f17358c = (Object[]) this.f17358c.clone();
        return c1429g;
    }

    public final void d(Object obj, long j9) {
        int b9 = AbstractC1503a.b(this.f17357b, this.f17359d, j9);
        if (b9 >= 0) {
            this.f17358c[b9] = obj;
            return;
        }
        int i9 = ~b9;
        int i10 = this.f17359d;
        Object obj2 = AbstractC1430h.f17360a;
        if (i9 < i10) {
            Object[] objArr = this.f17358c;
            if (objArr[i9] == obj2) {
                this.f17357b[i9] = j9;
                objArr[i9] = obj;
                return;
            }
        }
        if (this.f17356a) {
            long[] jArr = this.f17357b;
            if (i10 >= jArr.length) {
                Object[] objArr2 = this.f17358c;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj3 = objArr2[i12];
                    if (obj3 != obj2) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr2[i11] = obj3;
                            objArr2[i12] = null;
                        }
                        i11++;
                    }
                }
                this.f17356a = false;
                this.f17359d = i11;
                i9 = ~AbstractC1503a.b(this.f17357b, i11, j9);
            }
        }
        int i13 = this.f17359d;
        if (i13 >= this.f17357b.length) {
            int i14 = (i13 + 1) * 8;
            int i15 = 4;
            while (true) {
                if (i15 >= 32) {
                    break;
                }
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
                i15++;
            }
            int i17 = i14 / 8;
            long[] copyOf = Arrays.copyOf(this.f17357b, i17);
            kotlin.jvm.internal.k.e(copyOf, "copyOf(this, newSize)");
            this.f17357b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17358c, i17);
            kotlin.jvm.internal.k.e(copyOf2, "copyOf(this, newSize)");
            this.f17358c = copyOf2;
        }
        int i18 = this.f17359d - i9;
        if (i18 != 0) {
            long[] jArr2 = this.f17357b;
            int i19 = i9 + 1;
            kotlin.jvm.internal.k.f(jArr2, "<this>");
            System.arraycopy(jArr2, i9, jArr2, i19, i18);
            Object[] objArr3 = this.f17358c;
            y7.f.B(objArr3, i19, objArr3, i9, this.f17359d);
        }
        this.f17357b[i9] = j9;
        this.f17358c[i9] = obj;
        this.f17359d++;
    }

    public final int e() {
        if (this.f17356a) {
            int i9 = this.f17359d;
            long[] jArr = this.f17357b;
            Object[] objArr = this.f17358c;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                Object obj = objArr[i11];
                if (obj != AbstractC1430h.f17360a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f17356a = false;
            this.f17359d = i10;
        }
        return this.f17359d;
    }

    public final Object f(int i9) {
        int i10;
        if (i9 < 0 || i9 >= (i10 = this.f17359d)) {
            throw new IllegalArgumentException(h.e.i(i9, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f17356a) {
            long[] jArr = this.f17357b;
            Object[] objArr = this.f17358c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC1430h.f17360a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f17356a = false;
            this.f17359d = i11;
        }
        return this.f17358c[i9];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f17359d * 28);
        sb.append('{');
        int i9 = this.f17359d;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(c(i10));
            sb.append('=');
            Object f9 = f(i10);
            if (f9 != sb) {
                sb.append(f9);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }
}
