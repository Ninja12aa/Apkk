package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class e implements j$.time.temporal.o, Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final e f13086c = new e(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* renamed from: a, reason: collision with root package name */
    private final long f13087a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13088b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        e eVar = (e) obj;
        int compare = Long.compare(this.f13087a, eVar.f13087a);
        return compare != 0 ? compare : this.f13088b - eVar.f13088b;
    }

    static {
        BigInteger.valueOf(1000000000L);
    }

    public static e U(long j9) {
        return s(j9, 0);
    }

    public static e V(long j9, long j10) {
        return s(Math.addExact(j9, Math.floorDiv(j10, 1000000000L)), (int) Math.floorMod(j10, 1000000000L));
    }

    public static e K(long j9) {
        long j10 = j9 / 1000000000;
        int i9 = (int) (j9 % 1000000000);
        if (i9 < 0) {
            i9 = (int) (i9 + 1000000000);
            j10--;
        }
        return s(j10, i9);
    }

    private static e s(long j9, int i9) {
        if ((i9 | j9) == 0) {
            return f13086c;
        }
        return new e(j9, i9);
    }

    private e(long j9, int i9) {
        this.f13087a = j9;
        this.f13088b = i9;
    }

    public final long C() {
        return this.f13087a;
    }

    @Override // j$.time.temporal.o
    public final Temporal q(Temporal temporal) {
        long j9 = this.f13087a;
        if (j9 != 0) {
            temporal = temporal.d(j9, ChronoUnit.SECONDS);
        }
        int i9 = this.f13088b;
        return i9 != 0 ? temporal.d(i9, ChronoUnit.NANOS) : temporal;
    }

    public final long Y() {
        long j9 = this.f13088b;
        long j10 = this.f13087a;
        if (j10 < 0) {
            j10++;
            j9 -= 1000000000;
        }
        return Math.addExact(Math.multiplyExact(j10, 1000000000L), j9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f13087a == eVar.f13087a && this.f13088b == eVar.f13088b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f13087a;
        return (this.f13088b * 51) + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        if (this == f13086c) {
            return "PT0S";
        }
        long j9 = this.f13087a;
        int i9 = this.f13088b;
        long j10 = (j9 >= 0 || i9 <= 0) ? j9 : 1 + j9;
        long j11 = j10 / 3600;
        int i10 = (int) ((j10 % 3600) / 60);
        int i11 = (int) (j10 % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j11 != 0) {
            sb.append(j11);
            sb.append('H');
        }
        if (i10 != 0) {
            sb.append(i10);
            sb.append('M');
        }
        if (i11 == 0 && i9 == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (j9 >= 0 || i9 <= 0) {
            sb.append(i11);
        } else if (i11 == 0) {
            sb.append("-0");
        } else {
            sb.append(i11);
        }
        if (i9 > 0) {
            int length = sb.length();
            if (j9 < 0) {
                sb.append(2000000000 - i9);
            } else {
                sb.append(i9 + 1000000000);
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
        return new u((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeLong(this.f13087a);
        objectOutput.writeInt(this.f13088b);
    }
}
