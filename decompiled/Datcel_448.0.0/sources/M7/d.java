package M7;

import java.util.Iterator;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public class d implements Iterable, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f4411a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4412b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4413c;

    public d(int i9, int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i11 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f4411a = i9;
        this.f4412b = AbstractC1192f.i(i9, i10, i11);
        this.f4413c = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f4411a == dVar.f4411a && this.f4412b == dVar.f4412b && this.f4413c == dVar.f4413c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f4411a * 31) + this.f4412b) * 31) + this.f4413c;
    }

    public boolean isEmpty() {
        int i9 = this.f4413c;
        int i10 = this.f4412b;
        int i11 = this.f4411a;
        return i9 > 0 ? i11 > i10 : i11 < i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this.f4411a, this.f4412b, this.f4413c);
    }

    public String toString() {
        StringBuilder sb;
        int i9 = this.f4412b;
        int i10 = this.f4411a;
        int i11 = this.f4413c;
        if (i11 > 0) {
            sb = new StringBuilder();
            sb.append(i10);
            sb.append("..");
            sb.append(i9);
            sb.append(" step ");
            sb.append(i11);
        } else {
            sb = new StringBuilder();
            sb.append(i10);
            sb.append(" downTo ");
            sb.append(i9);
            sb.append(" step ");
            sb.append(-i11);
        }
        return sb.toString();
    }
}
