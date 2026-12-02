package L5;

import P2.AbstractC0533s;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d implements Iterable, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final int f1943H;

    /* renamed from: L, reason: collision with root package name */
    public final int f1944L;

    /* renamed from: M, reason: collision with root package name */
    public final int f1945M;

    public d(int i6, int i7, int i8) {
        if (i8 != 0) {
            if (i8 != Integer.MIN_VALUE) {
                this.f1943H = i6;
                this.f1944L = AbstractC0533s.a(i6, i7, i8);
                this.f1945M = i8;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.f1943H == dVar.f1943H && this.f1944L == dVar.f1944L && this.f1945M == dVar.f1945M) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f1943H * 31) + this.f1944L) * 31) + this.f1945M;
    }

    public boolean isEmpty() {
        int i6 = this.f1945M;
        int i7 = this.f1944L;
        int i8 = this.f1943H;
        if (i6 > 0) {
            if (i8 <= i7) {
                return false;
            }
            return true;
        }
        if (i8 >= i7) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f1943H, this.f1944L, this.f1945M);
    }

    public String toString() {
        StringBuilder sb;
        int i6 = this.f1944L;
        int i7 = this.f1943H;
        int i8 = this.f1945M;
        if (i8 > 0) {
            sb = new StringBuilder();
            sb.append(i7);
            sb.append("..");
            sb.append(i6);
            sb.append(" step ");
            sb.append(i8);
        } else {
            sb = new StringBuilder();
            sb.append(i7);
            sb.append(" downTo ");
            sb.append(i6);
            sb.append(" step ");
            sb.append(-i8);
        }
        return sb.toString();
    }
}
