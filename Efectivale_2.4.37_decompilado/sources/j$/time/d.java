package j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class d implements Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final d f12195c = new d(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* renamed from: a, reason: collision with root package name */
    public final long f12196a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12197b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        int compare = Long.compare(this.f12196a, dVar.f12196a);
        return compare != 0 ? compare : this.f12197b - dVar.f12197b;
    }

    static {
        BigInteger.valueOf(1000000000L);
    }

    public static d i(long j6) {
        long j7 = j6 / 1000000000;
        int i6 = (int) (j6 % 1000000000);
        if (i6 < 0) {
            i6 = (int) (i6 + 1000000000);
            j7--;
        }
        return h(j7, i6);
    }

    public static d h(long j6, int i6) {
        if ((i6 | j6) == 0) {
            return f12195c;
        }
        return new d(j6, i6);
    }

    public d(long j6, int i6) {
        this.f12196a = j6;
        this.f12197b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f12196a == dVar.f12196a && this.f12197b == dVar.f12197b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f12196a;
        return (this.f12197b * 51) + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        if (this == f12195c) {
            return "PT0S";
        }
        long j6 = this.f12196a;
        if (j6 < 0 && this.f12197b > 0) {
            j6++;
        }
        long j7 = j6 / 3600;
        int i6 = (int) ((j6 % 3600) / 60);
        int i7 = (int) (j6 % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j7 != 0) {
            sb.append(j7);
            sb.append('H');
        }
        if (i6 != 0) {
            sb.append(i6);
            sb.append('M');
        }
        if (i7 == 0 && this.f12197b == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (this.f12196a >= 0 || this.f12197b <= 0) {
            sb.append(i7);
        } else if (i7 == 0) {
            sb.append("-0");
        } else {
            sb.append(i7);
        }
        if (this.f12197b > 0) {
            int length = sb.length();
            if (this.f12196a < 0) {
                sb.append(2000000000 - this.f12197b);
            } else {
                sb.append(this.f12197b + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }

    private Object writeReplace() {
        return new r((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
