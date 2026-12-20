package p080f0;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095g0.a;
import p174kotlin.Metadata;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SparseArrayCompat.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lf0/i;", "E", "", "", "initialCapacity", "<init>", "(I)V", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class i<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int[] f27215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object[] f27216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f27217c;

    public i() {
        this(0, 1, null);
    }

    public i(int i10) {
        if (i10 == 0) {
            this.f27215a = a.f27427a;
            this.f27216b = a.f27429c;
            return;
        }
        int i11 = i10 * 4;
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
        }
        int i14 = i11 / 4;
        this.f27215a = new int[i14];
        this.f27216b = new Object[i14];
    }

    public /* synthetic */ i(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    public final void a(int i10, E e10) {
        int i11 = this.f27217c;
        if (i11 != 0 && i10 <= this.f27215a[i11 - 1]) {
            d(i10, e10);
            return;
        }
        if (i11 >= this.f27215a.length) {
            int i12 = (i11 + 1) * 4;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f27215a, i15);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f27215a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f27216b, i15);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f27216b = objArrCopyOf;
        }
        this.f27215a[i11] = i10;
        this.f27216b[i11] = e10;
        this.f27217c = i11 + 1;
    }

    @Nullable
    public final E c(int i10) {
        E e10;
        Intrinsics.checkNotNullParameter(this, "<this>");
        int iA = a.a(this.f27217c, i10, this.f27215a);
        if (iA < 0 || (e10 = (E) this.f27216b[iA]) == j.f27218a) {
            return null;
        }
        return e10;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        i iVar = (i) objClone;
        iVar.f27215a = (int[]) this.f27215a.clone();
        iVar.f27216b = (Object[]) this.f27216b.clone();
        return iVar;
    }

    public final void d(int i10, E e10) {
        int iA = a.a(this.f27217c, i10, this.f27215a);
        if (iA >= 0) {
            this.f27216b[iA] = e10;
            return;
        }
        int i11 = ~iA;
        int i12 = this.f27217c;
        if (i11 < i12) {
            Object[] objArr = this.f27216b;
            if (objArr[i11] == j.f27218a) {
                this.f27215a[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (i12 >= this.f27215a.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f27215a, i16);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f27215a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f27216b, i16);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f27216b = objArrCopyOf;
        }
        int i17 = this.f27217c;
        if (i17 - i11 != 0) {
            int[] iArr = this.f27215a;
            int i18 = i11 + 1;
            l.c(i18, i11, i17, iArr, iArr);
            Object[] objArr2 = this.f27216b;
            l.e(objArr2, i18, objArr2, i11, this.f27217c);
        }
        this.f27215a[i11] = i10;
        this.f27216b[i11] = e10;
        this.f27217c++;
    }

    @NotNull
    public final String toString() {
        int i10 = this.f27217c;
        if (i10 <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i10 * 28);
        sb2.append('{');
        int i11 = this.f27217c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(this.f27215a[i12]);
            sb2.append('=');
            Object obj = this.f27216b[i12];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }
}
