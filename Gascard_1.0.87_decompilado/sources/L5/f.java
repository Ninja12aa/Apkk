package L5;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class f implements Iterable, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final long f1947H;

    /* renamed from: L, reason: collision with root package name */
    public final long f1948L;

    /* renamed from: M, reason: collision with root package name */
    public final long f1949M;

    public f(long j, long j6, long j7) {
        if (j7 != 0) {
            if (j7 != Long.MIN_VALUE) {
                this.f1947H = j;
                if (j7 > 0) {
                    if (j < j6) {
                        long j8 = j6 % j7;
                        long j9 = j % j7;
                        long j10 = ((j8 < 0 ? j8 + j7 : j8) - (j9 < 0 ? j9 + j7 : j9)) % j7;
                        j6 -= j10 < 0 ? j10 + j7 : j10;
                    }
                } else if (j7 < 0) {
                    if (j > j6) {
                        long j11 = -j7;
                        long j12 = j % j11;
                        long j13 = j6 % j11;
                        long j14 = ((j12 < 0 ? j12 + j11 : j12) - (j13 < 0 ? j13 + j11 : j13)) % j11;
                        j6 += j14 < 0 ? j14 + j11 : j14;
                    }
                } else {
                    throw new IllegalArgumentException("Step is zero.");
                }
                this.f1948L = j6;
                this.f1949M = j7;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            if (!isEmpty() || !((f) obj).isEmpty()) {
                f fVar = (f) obj;
                if (this.f1947H == fVar.f1947H && this.f1948L == fVar.f1948L && this.f1949M == fVar.f1949M) {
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
        long j = 31;
        long j6 = this.f1947H;
        long j7 = this.f1948L;
        long j8 = (((j6 ^ (j6 >>> 32)) * j) + (j7 ^ (j7 >>> 32))) * j;
        long j9 = this.f1949M;
        return (int) (j8 + (j9 ^ (j9 >>> 32)));
    }

    public boolean isEmpty() {
        long j = this.f1949M;
        long j6 = this.f1948L;
        long j7 = this.f1947H;
        if (j > 0) {
            if (j7 <= j6) {
                return false;
            }
            return true;
        }
        if (j7 >= j6) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this.f1947H, this.f1948L, this.f1949M);
    }

    public String toString() {
        StringBuilder sb;
        long j = this.f1949M;
        long j6 = this.f1948L;
        long j7 = this.f1947H;
        if (j > 0) {
            sb = new StringBuilder();
            sb.append(j7);
            sb.append("..");
            sb.append(j6);
            sb.append(" step ");
            sb.append(j);
        } else {
            sb = new StringBuilder();
            sb.append(j7);
            sb.append(" downTo ");
            sb.append(j6);
            sb.append(" step ");
            sb.append(-j);
        }
        return sb.toString();
    }
}
