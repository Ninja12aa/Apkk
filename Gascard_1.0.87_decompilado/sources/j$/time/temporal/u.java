package j$.time.temporal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class u implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* renamed from: a, reason: collision with root package name */
    public final long f10716a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10717b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10718c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10719d;

    public static u f(long j, long j6) {
        if (j > j6) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new u(j, j, j6, j6);
    }

    public static u g(long j, long j6) {
        if (j > j6) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j6) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new u(1L, 1L, j, j6);
    }

    public u(long j, long j6, long j7, long j8) {
        this.f10716a = j;
        this.f10717b = j6;
        this.f10718c = j7;
        this.f10719d = j8;
    }

    public final boolean d() {
        return this.f10716a >= -2147483648L && this.f10719d <= 2147483647L;
    }

    public final boolean e(long j) {
        return j >= this.f10716a && j <= this.f10719d;
    }

    public final int a(long j, q qVar) {
        if (d() && e(j)) {
            return (int) j;
        }
        throw new RuntimeException(c(j, qVar));
    }

    public final void b(long j, q qVar) {
        if (!e(j)) {
            throw new RuntimeException(c(j, qVar));
        }
    }

    public final String c(long j, q qVar) {
        if (qVar != null) {
            return "Invalid value for " + qVar + " (valid values " + this + "): " + j;
        }
        return "Invalid value (valid values " + this + "): " + j;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        long j = this.f10716a;
        long j6 = this.f10717b;
        if (j > j6) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j7 = this.f10718c;
        long j8 = this.f10719d;
        if (j7 > j8) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j6 > j8) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f10716a == uVar.f10716a && this.f10717b == uVar.f10717b && this.f10718c == uVar.f10718c && this.f10719d == uVar.f10719d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f10716a;
        long j6 = this.f10717b;
        long j7 = j + (j6 << 16) + (j6 >> 48);
        long j8 = this.f10718c;
        long j9 = j7 + (j8 << 32) + (j8 >> 32);
        long j10 = this.f10719d;
        long j11 = j9 + (j10 << 48) + (j10 >> 16);
        return (int) (j11 ^ (j11 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10716a);
        if (this.f10716a != this.f10717b) {
            sb.append('/');
            sb.append(this.f10717b);
        }
        sb.append(" - ");
        sb.append(this.f10718c);
        if (this.f10718c != this.f10719d) {
            sb.append('/');
            sb.append(this.f10719d);
        }
        return sb.toString();
    }
}
