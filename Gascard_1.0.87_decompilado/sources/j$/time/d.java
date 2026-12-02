package j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class d implements j$.time.temporal.p, Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final d f10577c = new d(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* renamed from: a, reason: collision with root package name */
    public final long f10578a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10579b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        int b6 = j$.com.android.tools.r8.a.b(this.f10578a, dVar.f10578a);
        return b6 != 0 ? b6 : this.f10579b - dVar.f10579b;
    }

    static {
        BigInteger.valueOf(1000000000L);
    }

    public static d F(long j) {
        long j6 = j / 1000000000;
        int i6 = (int) (j % 1000000000);
        if (i6 < 0) {
            i6 = (int) (i6 + 1000000000);
            j6--;
        }
        return A(j6, i6);
    }

    public static d A(long j, int i6) {
        if ((i6 | j) == 0) {
            return f10577c;
        }
        return new d(j, i6);
    }

    public d(long j, int i6) {
        this.f10578a = j;
        this.f10579b = i6;
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.m s(j$.time.temporal.m mVar) {
        long j = this.f10578a;
        if (j != 0) {
            mVar = mVar.d(j, j$.time.temporal.b.SECONDS);
        }
        int i6 = this.f10579b;
        return i6 != 0 ? mVar.d(i6, j$.time.temporal.b.NANOS) : mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f10578a == dVar.f10578a && this.f10579b == dVar.f10579b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f10578a;
        return (this.f10579b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        if (this == f10577c) {
            return "PT0S";
        }
        long j = this.f10578a;
        if (j < 0 && this.f10579b > 0) {
            j++;
        }
        long j6 = j / 3600;
        int i6 = (int) ((j % 3600) / 60);
        int i7 = (int) (j % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j6 != 0) {
            sb.append(j6);
            sb.append('H');
        }
        if (i6 != 0) {
            sb.append(i6);
            sb.append('M');
        }
        if (i7 == 0 && this.f10579b == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (this.f10578a >= 0 || this.f10579b <= 0) {
            sb.append(i7);
        } else if (i7 == 0) {
            sb.append("-0");
        } else {
            sb.append(i7);
        }
        if (this.f10579b > 0) {
            int length = sb.length();
            if (this.f10578a < 0) {
                sb.append(2000000000 - this.f10579b);
            } else {
                sb.append(this.f10579b + 1000000000);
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
        return new s((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
