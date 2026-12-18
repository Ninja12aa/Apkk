package j$.time.temporal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class u implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* renamed from: a, reason: collision with root package name */
    public final long f12312a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12313b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12314c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12315d;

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
        this.f12312a = j6;
        this.f12313b = j7;
        this.f12314c = j8;
        this.f12315d = j9;
    }

    public final int a(long j6, q qVar) {
        if (this.f12312a < -2147483648L || this.f12315d > 2147483647L || !d(j6)) {
            throw new RuntimeException(c(j6, qVar));
        }
        return (int) j6;
    }

    public final boolean d(long j6) {
        return j6 >= this.f12312a && j6 <= this.f12315d;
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
        long j6 = this.f12312a;
        long j7 = this.f12313b;
        if (j6 > j7) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j8 = this.f12314c;
        long j9 = this.f12315d;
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
            if (this.f12312a == uVar.f12312a && this.f12313b == uVar.f12313b && this.f12314c == uVar.f12314c && this.f12315d == uVar.f12315d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f12312a;
        long j7 = this.f12313b;
        long j8 = j6 + (j7 << 16) + (j7 >> 48);
        long j9 = this.f12314c;
        long j10 = j8 + (j9 << 32) + (j9 >> 32);
        long j11 = this.f12315d;
        long j12 = j10 + (j11 << 48) + (j11 >> 16);
        return (int) (j12 ^ (j12 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12312a);
        if (this.f12312a != this.f12313b) {
            sb.append('/');
            sb.append(this.f12313b);
        }
        sb.append(" - ");
        sb.append(this.f12314c);
        if (this.f12314c != this.f12315d) {
            sb.append('/');
            sb.append(this.f12315d);
        }
        return sb.toString();
    }
}
