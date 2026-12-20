package p080f0;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095g0.a;
import p174kotlin.Metadata;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LongSparseArray.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lf0/e;", "E", "", "", "initialCapacity", "<init>", "(I)V", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class e<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f27201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f27202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f27203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f27204d;

    public e() {
        this(0, 1, null);
    }

    public e(int i10) {
        if (i10 == 0) {
            this.f27202b = a.f27428b;
            this.f27203c = a.f27429c;
            return;
        }
        int i11 = i10 * 8;
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
        }
        int i14 = i11 / 8;
        this.f27202b = new long[i14];
        this.f27203c = new Object[i14];
    }

    public /* synthetic */ e(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    public final void a() {
        int i10 = this.f27204d;
        Object[] objArr = this.f27203c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f27204d = 0;
        this.f27201a = false;
    }

    @Nullable
    public final E c(long j10) {
        E e10;
        int iB = a.b(this.f27202b, this.f27204d, j10);
        if (iB < 0 || (e10 = (E) this.f27203c[iB]) == f.f27205a) {
            return null;
        }
        return e10;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.d(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        e eVar = (e) objClone;
        eVar.f27202b = (long[]) this.f27202b.clone();
        eVar.f27203c = (Object[]) this.f27203c.clone();
        return eVar;
    }

    public final long d(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f27204d)) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f27201a) {
            long[] jArr = this.f27202b;
            Object[] objArr = this.f27203c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f.f27205a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f27201a = false;
            this.f27204d = i12;
        }
        return this.f27202b[i10];
    }

    public final void f(long j10, E e10) {
        int iB = a.b(this.f27202b, this.f27204d, j10);
        if (iB >= 0) {
            this.f27203c[iB] = e10;
            return;
        }
        int i10 = ~iB;
        int i11 = this.f27204d;
        Object obj = f.f27205a;
        if (i10 < i11) {
            Object[] objArr = this.f27203c;
            if (objArr[i10] == obj) {
                this.f27202b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f27201a) {
            long[] jArr = this.f27202b;
            if (i11 >= jArr.length) {
                Object[] objArr2 = this.f27203c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr2[i13];
                    if (obj2 != obj) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr2[i12] = obj2;
                            objArr2[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f27201a = false;
                this.f27204d = i12;
                i10 = ~a.b(this.f27202b, i12, j10);
            }
        }
        int i14 = this.f27204d;
        if (i14 >= this.f27202b.length) {
            int i15 = (i14 + 1) * 8;
            for (int i16 = 4; i16 < 32; i16++) {
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
            }
            int i18 = i15 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f27202b, i18);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.f27202b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f27203c, i18);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f27203c = objArrCopyOf;
        }
        int i19 = this.f27204d - i10;
        if (i19 != 0) {
            long[] destination = this.f27202b;
            int i20 = i10 + 1;
            Intrinsics.checkNotNullParameter(destination, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            System.arraycopy(destination, i10, destination, i20, i19);
            Object[] objArr3 = this.f27203c;
            l.e(objArr3, i20, objArr3, i10, this.f27204d);
        }
        this.f27202b[i10] = j10;
        this.f27203c[i10] = e10;
        this.f27204d++;
    }

    public final int g() {
        if (this.f27201a) {
            int i10 = this.f27204d;
            long[] jArr = this.f27202b;
            Object[] objArr = this.f27203c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != f.f27205a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f27201a = false;
            this.f27204d = i11;
        }
        return this.f27204d;
    }

    public final E h(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f27204d)) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f27201a) {
            long[] jArr = this.f27202b;
            Object[] objArr = this.f27203c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f.f27205a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f27201a = false;
            this.f27204d = i12;
        }
        return (E) this.f27203c[i10];
    }

    @NotNull
    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f27204d * 28);
        sb2.append('{');
        int i10 = this.f27204d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(d(i11));
            sb2.append('=');
            E eH = h(i11);
            if (eH != sb2) {
                sb2.append(eH);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
