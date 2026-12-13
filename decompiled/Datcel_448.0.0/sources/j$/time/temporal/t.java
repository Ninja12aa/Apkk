package j$.time.temporal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class t implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* renamed from: a, reason: collision with root package name */
    private final long f13224a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13225b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13226c;

    /* renamed from: d, reason: collision with root package name */
    private final long f13227d;

    public static t j(long j9, long j10) {
        if (j9 > j10) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new t(j9, j9, j10, j10);
    }

    public static t k(long j9, long j10) {
        if (j9 > j10) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j10) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new t(1L, 1L, j9, j10);
    }

    private t(long j9, long j10, long j11, long j12) {
        this.f13224a = j9;
        this.f13225b = j10;
        this.f13226c = j11;
        this.f13227d = j12;
    }

    public final boolean g() {
        return this.f13224a == this.f13225b && this.f13226c == this.f13227d;
    }

    public final long e() {
        return this.f13224a;
    }

    public final long f() {
        return this.f13226c;
    }

    public final long d() {
        return this.f13227d;
    }

    public final boolean h() {
        return this.f13224a >= -2147483648L && this.f13227d <= 2147483647L;
    }

    public final boolean i(long j9) {
        return j9 >= this.f13224a && j9 <= this.f13227d;
    }

    public final int a(long j9, p pVar) {
        if (h() && i(j9)) {
            return (int) j9;
        }
        throw new j$.time.c(c(j9, pVar));
    }

    public final void b(long j9, p pVar) {
        if (!i(j9)) {
            throw new j$.time.c(c(j9, pVar));
        }
    }

    private String c(long j9, p pVar) {
        if (pVar != null) {
            return "Invalid value for " + pVar + " (valid values " + this + "): " + j9;
        }
        return "Invalid value (valid values " + this + "): " + j9;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        long j9 = this.f13224a;
        long j10 = this.f13225b;
        if (j9 > j10) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j11 = this.f13226c;
        long j12 = this.f13227d;
        if (j11 > j12) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j10 > j12) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f13224a == tVar.f13224a && this.f13225b == tVar.f13225b && this.f13226c == tVar.f13226c && this.f13227d == tVar.f13227d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f13225b;
        long j10 = this.f13224a + (j9 << 16) + (j9 >> 48);
        long j11 = this.f13226c;
        long j12 = j10 + (j11 << 32) + (j11 >> 32);
        long j13 = this.f13227d;
        long j14 = j12 + (j13 << 48) + (j13 >> 16);
        return (int) ((j14 >>> 32) ^ j14);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        long j9 = this.f13224a;
        sb.append(j9);
        long j10 = this.f13225b;
        if (j9 != j10) {
            sb.append('/');
            sb.append(j10);
        }
        sb.append(" - ");
        long j11 = this.f13226c;
        sb.append(j11);
        long j12 = this.f13227d;
        if (j11 != j12) {
            sb.append('/');
            sb.append(j12);
        }
        return sb.toString();
    }
}
