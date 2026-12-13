package x;

import java.util.Arrays;
import y.AbstractC1503a;

/* renamed from: x.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1433k implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ int[] f17365a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object[] f17366b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f17367c;

    public C1433k() {
        int i9;
        int i10 = 4;
        while (true) {
            i9 = 40;
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (40 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 4;
        this.f17365a = new int[i12];
        this.f17366b = new Object[i12];
    }

    public final void a(int i9, Object obj) {
        int i10 = this.f17367c;
        if (i10 != 0 && i9 <= this.f17365a[i10 - 1]) {
            c(i9, obj);
            return;
        }
        if (i10 >= this.f17365a.length) {
            int i11 = (i10 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            int[] copyOf = Arrays.copyOf(this.f17365a, i14);
            kotlin.jvm.internal.k.e(copyOf, "copyOf(this, newSize)");
            this.f17365a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17366b, i14);
            kotlin.jvm.internal.k.e(copyOf2, "copyOf(this, newSize)");
            this.f17366b = copyOf2;
        }
        this.f17365a[i10] = i9;
        this.f17366b[i10] = obj;
        this.f17367c = i10 + 1;
    }

    public final Object b(int i9) {
        Object obj;
        int a2 = AbstractC1503a.a(this.f17367c, i9, this.f17365a);
        if (a2 < 0 || (obj = this.f17366b[a2]) == AbstractC1430h.f17361b) {
            return null;
        }
        return obj;
    }

    public final void c(int i9, Object obj) {
        int a2 = AbstractC1503a.a(this.f17367c, i9, this.f17365a);
        if (a2 >= 0) {
            this.f17366b[a2] = obj;
            return;
        }
        int i10 = ~a2;
        int i11 = this.f17367c;
        if (i10 < i11) {
            Object[] objArr = this.f17366b;
            if (objArr[i10] == AbstractC1430h.f17361b) {
                this.f17365a[i10] = i9;
                objArr[i10] = obj;
                return;
            }
        }
        if (i11 >= this.f17365a.length) {
            int i12 = (i11 + 1) * 4;
            int i13 = 4;
            while (true) {
                if (i13 >= 32) {
                    break;
                }
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
                i13++;
            }
            int i15 = i12 / 4;
            int[] copyOf = Arrays.copyOf(this.f17365a, i15);
            kotlin.jvm.internal.k.e(copyOf, "copyOf(this, newSize)");
            this.f17365a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17366b, i15);
            kotlin.jvm.internal.k.e(copyOf2, "copyOf(this, newSize)");
            this.f17366b = copyOf2;
        }
        int i16 = this.f17367c;
        if (i16 - i10 != 0) {
            int[] iArr = this.f17365a;
            int i17 = i10 + 1;
            y7.f.A(i17, i10, i16, iArr, iArr);
            Object[] objArr2 = this.f17366b;
            y7.f.B(objArr2, i17, objArr2, i10, this.f17367c);
        }
        this.f17365a[i10] = i9;
        this.f17366b[i10] = obj;
        this.f17367c++;
    }

    public final Object clone() {
        Object clone = super.clone();
        kotlin.jvm.internal.k.d(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C1433k c1433k = (C1433k) clone;
        c1433k.f17365a = (int[]) this.f17365a.clone();
        c1433k.f17366b = (Object[]) this.f17366b.clone();
        return c1433k;
    }

    public final String toString() {
        int i9 = this.f17367c;
        if (i9 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i9 * 28);
        sb.append('{');
        int i10 = this.f17367c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            sb.append(this.f17365a[i11]);
            sb.append('=');
            Object obj = this.f17366b[i11];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "buffer.toString()");
        return sb2;
    }
}
