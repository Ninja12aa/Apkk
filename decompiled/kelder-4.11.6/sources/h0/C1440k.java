package h0;

import i0.AbstractC1450a;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* renamed from: h0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1440k implements Cloneable {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ int[] f9900S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object[] f9901T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ int f9902U;

    public C1440k() {
        int i5;
        int i6 = 4;
        while (true) {
            i5 = 40;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (40 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 4;
        this.f9900S = new int[i8];
        this.f9901T = new Object[i8];
    }

    public final void b(int i5, Object obj) {
        int i6 = this.f9902U;
        if (i6 == 0 || i5 > this.f9900S[i6 - 1]) {
            if (i6 >= this.f9900S.length) {
                int i7 = (i6 + 1) * 4;
                int i8 = 4;
                while (true) {
                    if (i8 >= 32) {
                        break;
                    }
                    int i9 = (1 << i8) - 12;
                    if (i7 <= i9) {
                        i7 = i9;
                        break;
                    }
                    i8++;
                }
                int i10 = i7 / 4;
                int[] copyOf = Arrays.copyOf(this.f9900S, i10);
                l.e(copyOf, "copyOf(this, newSize)");
                this.f9900S = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f9901T, i10);
                l.e(copyOf2, "copyOf(this, newSize)");
                this.f9901T = copyOf2;
            }
            this.f9900S[i6] = i5;
            this.f9901T[i6] = obj;
            this.f9902U = i6 + 1;
            return;
        }
        int a3 = AbstractC1450a.a(this.f9902U, i5, this.f9900S);
        if (a3 >= 0) {
            this.f9901T[a3] = obj;
            return;
        }
        int i11 = ~a3;
        int i12 = this.f9902U;
        if (i11 < i12) {
            Object[] objArr = this.f9901T;
            if (objArr[i11] == AbstractC1437h.f9890b) {
                this.f9900S[i11] = i5;
                objArr[i11] = obj;
                return;
            }
        }
        if (i12 >= this.f9900S.length) {
            int i13 = (i12 + 1) * 4;
            int i14 = 4;
            while (true) {
                if (i14 >= 32) {
                    break;
                }
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
                i14++;
            }
            int i16 = i13 / 4;
            int[] copyOf3 = Arrays.copyOf(this.f9900S, i16);
            l.e(copyOf3, "copyOf(this, newSize)");
            this.f9900S = copyOf3;
            Object[] copyOf4 = Arrays.copyOf(this.f9901T, i16);
            l.e(copyOf4, "copyOf(this, newSize)");
            this.f9901T = copyOf4;
        }
        int i17 = this.f9902U;
        if (i17 - i11 != 0) {
            int[] iArr = this.f9900S;
            int i18 = i11 + 1;
            G4.j.e(i18, i11, i17, iArr, iArr);
            Object[] objArr2 = this.f9901T;
            G4.j.f(i18, i11, this.f9902U, objArr2, objArr2);
        }
        this.f9900S[i11] = i5;
        this.f9901T[i11] = obj;
        this.f9902U++;
    }

    public final Object clone() {
        Object clone = super.clone();
        l.d(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C1440k c1440k = (C1440k) clone;
        c1440k.f9900S = (int[]) this.f9900S.clone();
        c1440k.f9901T = (Object[]) this.f9901T.clone();
        return c1440k;
    }

    public final String toString() {
        int i5 = this.f9902U;
        if (i5 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i5 * 28);
        sb.append('{');
        int i6 = this.f9902U;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            sb.append(this.f9900S[i7]);
            sb.append('=');
            Object obj = this.f9901T[i7];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        l.e(sb2, "buffer.toString()");
        return sb2;
    }
}
