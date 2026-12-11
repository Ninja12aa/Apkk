package X4;

import X2.G2;
import java.util.Iterator;

/* loaded from: classes.dex */
public class a implements Iterable, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final int f4042S;

    /* renamed from: T, reason: collision with root package name */
    public final int f4043T;

    /* renamed from: U, reason: collision with root package name */
    public final int f4044U;

    public a(int i5, int i6, int i7) {
        if (i7 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i7 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f4042S = i5;
        this.f4043T = G2.a(i5, i6, i7);
        this.f4044U = i7;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (isEmpty() && ((a) obj).isEmpty()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f4042S == aVar.f4042S && this.f4043T == aVar.f4043T && this.f4044U == aVar.f4044U;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f4042S * 31) + this.f4043T) * 31) + this.f4044U;
    }

    public boolean isEmpty() {
        int i5 = this.f4044U;
        int i6 = this.f4043T;
        int i7 = this.f4042S;
        return i5 > 0 ? i7 > i6 : i7 < i6;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f4042S, this.f4043T, this.f4044U);
    }

    public String toString() {
        StringBuilder sb;
        int i5 = this.f4043T;
        int i6 = this.f4042S;
        int i7 = this.f4044U;
        if (i7 > 0) {
            sb = new StringBuilder();
            sb.append(i6);
            sb.append("..");
            sb.append(i5);
            sb.append(" step ");
            sb.append(i7);
        } else {
            sb = new StringBuilder();
            sb.append(i6);
            sb.append(" downTo ");
            sb.append(i5);
            sb.append(" step ");
            sb.append(-i7);
        }
        return sb.toString();
    }
}
