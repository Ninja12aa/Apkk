package p080f0;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095g0.a;
import p174kotlin.Metadata;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleArrayMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"Lf0/h;", "K", "V", "", "", "capacity", "<init>", "(I)V", "map", "(Lf0/h;)V", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class h<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public int[] f27212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public Object[] f27213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27214c;

    public h() {
        this(0, 1, null);
    }

    public h(int i10) {
        this.f27212a = i10 == 0 ? a.f27427a : new int[i10];
        this.f27213b = i10 == 0 ? a.f27429c : new Object[i10 << 1];
    }

    public /* synthetic */ h(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(@Nullable h<? extends K, ? extends V> map) {
        int i10 = 0;
        this(i10, 1, null);
        if (map != null) {
            Intrinsics.checkNotNullParameter(map, "map");
            int i11 = map.f27214c;
            b(this.f27214c + i11);
            if (this.f27214c != 0) {
                while (i10 < i11) {
                    put(map.g(i10), map.j(i10));
                    i10++;
                }
            } else if (i11 > 0) {
                l.c(0, 0, i11, map.f27212a, this.f27212a);
                l.e(map.f27213b, 0, this.f27213b, 0, i11 << 1);
                this.f27214c = i11;
            }
        }
    }

    public final int a(V v10) {
        int i10 = this.f27214c * 2;
        Object[] objArr = this.f27213b;
        if (v10 == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (v10.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i10) {
        int i11 = this.f27214c;
        int[] iArr = this.f27212a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f27212a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f27213b, i10 * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f27213b = objArrCopyOf;
        }
        if (this.f27214c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i10, Object obj) {
        int i11 = this.f27214c;
        if (i11 == 0) {
            return -1;
        }
        int iA = a.a(i11, i10, this.f27212a);
        if (iA < 0 || Intrinsics.a(obj, this.f27213b[iA << 1])) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f27212a[i12] == i10) {
            if (Intrinsics.a(obj, this.f27213b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f27212a[i13] == i10; i13--) {
            if (Intrinsics.a(obj, this.f27213b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public final void clear() {
        if (this.f27214c > 0) {
            this.f27212a = a.f27427a;
            this.f27213b = a.f27429c;
            this.f27214c = 0;
        }
        if (this.f27214c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K k10) {
        return d(k10) >= 0;
    }

    public boolean containsValue(V v10) {
        return a(v10) >= 0;
    }

    public final int d(K k10) {
        return k10 == null ? e() : c(k10.hashCode(), k10);
    }

    public final int e() {
        int i10 = this.f27214c;
        if (i10 == 0) {
            return -1;
        }
        int iA = a.a(i10, 0, this.f27212a);
        if (iA < 0 || this.f27213b[iA << 1] == null) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f27212a[i11] == 0) {
            if (this.f27213b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f27212a[i12] == 0; i12--) {
            if (this.f27213b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof h) {
                int i10 = this.f27214c;
                if (i10 != ((h) obj).f27214c) {
                    return false;
                }
                h hVar = (h) obj;
                for (int i11 = 0; i11 < i10; i11++) {
                    K kG = g(i11);
                    V vJ = j(i11);
                    Object obj2 = hVar.get(kG);
                    if (vJ == null) {
                        if (obj2 != null || !hVar.containsKey(kG)) {
                            return false;
                        }
                    } else if (!vJ.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f27214c != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f27214c;
            for (int i13 = 0; i13 < i12; i13++) {
                K kG2 = g(i13);
                V vJ2 = j(i13);
                Object obj3 = ((Map) obj).get(kG2);
                if (vJ2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(kG2)) {
                        return false;
                    }
                } else if (!vJ2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final K g(int i10) {
        if (i10 < 0 || i10 >= this.f27214c) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return (K) this.f27213b[i10 << 1];
    }

    @Nullable
    public V get(K k10) {
        int iD = d(k10);
        if (iD >= 0) {
            return (V) this.f27213b[(iD << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V getOrDefault(@Nullable Object obj, V v10) {
        int iD = d(obj);
        return iD >= 0 ? (V) this.f27213b[(iD << 1) + 1] : v10;
    }

    public final V h(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f27214c)) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f27213b;
        int i12 = i10 << 1;
        V v10 = (V) objArr[i12 + 1];
        if (i11 <= 1) {
            clear();
        } else {
            int i13 = i11 - 1;
            int[] iArr = this.f27212a;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                if (i10 < i13) {
                    int i14 = i10 + 1;
                    l.c(i10, i14, i11, iArr, iArr);
                    Object[] objArr2 = this.f27213b;
                    l.e(objArr2, i12, objArr2, i14 << 1, i11 << 1);
                }
                Object[] objArr3 = this.f27213b;
                int i15 = i13 << 1;
                objArr3[i15] = null;
                objArr3[i15 + 1] = null;
            } else {
                int i16 = i11 > 8 ? i11 + (i11 >> 1) : 8;
                int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                this.f27212a = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.f27213b, i16 << 1);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                this.f27213b = objArrCopyOf;
                if (i11 != this.f27214c) {
                    throw new ConcurrentModificationException();
                }
                if (i10 > 0) {
                    l.c(0, 0, i10, iArr, this.f27212a);
                    l.e(objArr, 0, this.f27213b, 0, i12);
                }
                if (i10 < i13) {
                    int i17 = i10 + 1;
                    l.c(i10, i17, i11, iArr, this.f27212a);
                    l.e(objArr, i12, this.f27213b, i17 << 1, i11 << 1);
                }
            }
            if (i11 != this.f27214c) {
                throw new ConcurrentModificationException();
            }
            this.f27214c = i13;
        }
        return v10;
    }

    public final int hashCode() {
        int[] iArr = this.f27212a;
        Object[] objArr = this.f27213b;
        int i10 = this.f27214c;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public final V i(int i10, V v10) {
        if (i10 < 0 || i10 >= this.f27214c) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f27213b;
        V v11 = (V) objArr[i11];
        objArr[i11] = v10;
        return v11;
    }

    public final boolean isEmpty() {
        return this.f27214c <= 0;
    }

    public final V j(int i10) {
        if (i10 < 0 || i10 >= this.f27214c) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return (V) this.f27213b[(i10 << 1) + 1];
    }

    @Nullable
    public final V put(K k10, V v10) {
        int i10 = this.f27214c;
        int iHashCode = k10 != null ? k10.hashCode() : 0;
        int iC = k10 != null ? c(iHashCode, k10) : e();
        if (iC >= 0) {
            int i11 = (iC << 1) + 1;
            Object[] objArr = this.f27213b;
            V v11 = (V) objArr[i11];
            objArr[i11] = v10;
            return v11;
        }
        int i12 = ~iC;
        int[] iArr = this.f27212a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f27212a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f27213b, i13 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f27213b = objArrCopyOf;
            if (i10 != this.f27214c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f27212a;
            int i14 = i12 + 1;
            l.c(i14, i12, i10, iArr2, iArr2);
            Object[] objArr2 = this.f27213b;
            l.e(objArr2, i14 << 1, objArr2, i12 << 1, this.f27214c << 1);
        }
        int i15 = this.f27214c;
        if (i10 == i15) {
            int[] iArr3 = this.f27212a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f27213b;
                int i16 = i12 << 1;
                objArr3[i16] = k10;
                objArr3[i16 + 1] = v10;
                this.f27214c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public final V putIfAbsent(K k10, V v10) {
        V v11 = get(k10);
        return v11 == null ? put(k10, v10) : v11;
    }

    @Nullable
    public V remove(K k10) {
        int iD = d(k10);
        if (iD >= 0) {
            return h(iD);
        }
        return null;
    }

    public final boolean remove(K k10, V v10) {
        int iD = d(k10);
        if (iD < 0 || !Intrinsics.a(v10, j(iD))) {
            return false;
        }
        h(iD);
        return true;
    }

    @Nullable
    public final V replace(K k10, V v10) {
        int iD = d(k10);
        if (iD >= 0) {
            return i(iD, v10);
        }
        return null;
    }

    public final boolean replace(K k10, V v10, V v11) {
        int iD = d(k10);
        if (iD < 0 || !Intrinsics.a(v10, j(iD))) {
            return false;
        }
        i(iD, v11);
        return true;
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public final int getF27214c() {
        return this.f27214c;
    }

    @NotNull
    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f27214c * 28);
        sb2.append('{');
        int i10 = this.f27214c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            K kG = g(i11);
            if (kG != sb2) {
                sb2.append(kG);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vJ = j(i11);
            if (vJ != sb2) {
                sb2.append(vJ);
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
