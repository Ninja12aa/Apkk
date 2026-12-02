package j$.time.temporal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class u implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* renamed from: a, reason: collision with root package name */
    public final long f12315a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12316b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12317c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12318d;

    public static u e(long j6, long j7) {
        if (j6 > j7) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new u(j6, j6, j7, j7);
    }

    public static u f(long j6, long j7) {
        if (j6 > j7) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j7) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new u(1L, 1L, j6, j7);
    }

    public u(long j6, long j7, long j8, long j9) {
        this.f12315a = j6;
        this.f12316b = j7;
        this.f12317c = j8;
        this.f12318d = j9;
    }

    public final int a(long j6, q qVar) {
        if (this.f12315a < -2147483648L || this.f12318d > 2147483647L || !d(j6)) {
            throw new RuntimeException(c(j6, qVar));
        }
        return (int) j6;
    }

    public final boolean d(long j6) {
        return j6 >= this.f12315a && j6 <= this.f12318d;
    }

    public final void b(long j6, q qVar) {
        if (!d(j6)) {
            throw new RuntimeException(c(j6, qVar));
        }
    }

    public final String c(long j6, q qVar) {
        if (qVar != null) {
            return "Invalid value for " + qVar + " (valid values " + this + "): " + j6;
        }
        return "Invalid value (valid values " + this + "): " + j6;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        long j6 = this.f12315a;
        long j7 = this.f12316b;
        if (j6 > j7) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j8 = this.f12317c;
        long j9 = this.f12318d;
        if (j8 > j9) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j7 > j9) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f12315a == uVar.f12315a && this.f12316b == uVar.f12316b && this.f12317c == uVar.f12317c && this.f12318d == uVar.f12318d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f12315a;
        long j7 = this.f12316b;
        long j8 = j6 + (j7 << 16) + (j7 >> 48);
        long j9 = this.f12317c;
        long j10 = j8 + (j9 << 32) + (j9 >> 32);
        long j11 = this.f12318d;
        long j12 = j10 + (j11 << 48) + (j11 >> 16);
        return (int) (j12 ^ (j12 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12315a);
        if (this.f12315a != this.f12316b) {
            sb.append('/');
            sb.append(this.f12316b);
        }
        sb.append(" - ");
        sb.append(this.f12317c);
        if (this.f12317c != this.f12318d) {
            sb.append('/');
            sb.append(this.f12318d);
        }
        return sb.toString();
    }
}
