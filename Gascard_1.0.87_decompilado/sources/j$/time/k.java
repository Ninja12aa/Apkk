package j$.time;

import j$.time.temporal.TemporalAccessor;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class k implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final k f10662e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f10663f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f10664g;

    /* renamed from: h, reason: collision with root package name */
    public static final k[] f10665h = new k[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* renamed from: a, reason: collision with root package name */
    public final byte f10666a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f10667b;

    /* renamed from: c, reason: collision with root package name */
    public final byte f10668c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10669d;

    static {
        int i6 = 0;
        while (true) {
            k[] kVarArr = f10665h;
            if (i6 < kVarArr.length) {
                kVarArr[i6] = new k(i6, 0, 0, 0);
                i6++;
            } else {
                k kVar = kVarArr[0];
                f10664g = kVar;
                k kVar2 = kVarArr[12];
                f10662e = kVar;
                f10663f = new k(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static k P(int i6, int i7, int i8, int i9) {
        j$.time.temporal.a.HOUR_OF_DAY.X(i6);
        j$.time.temporal.a.MINUTE_OF_HOUR.X(i7);
        j$.time.temporal.a.SECOND_OF_MINUTE.X(i8);
        j$.time.temporal.a.NANO_OF_SECOND.X(i9);
        return A(i6, i7, i8, i9);
    }

    public static k V(long j) {
        j$.time.temporal.a.NANO_OF_DAY.X(j);
        int i6 = (int) (j / 3600000000000L);
        long j6 = j - (i6 * 3600000000000L);
        int i7 = (int) (j6 / 60000000000L);
        long j7 = j6 - (i7 * 60000000000L);
        int i8 = (int) (j7 / 1000000000);
        return A(i6, i7, i8, (int) (j7 - (i8 * 1000000000)));
    }

    public static k F(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        k kVar = (k) temporalAccessor.b(j$.time.temporal.r.f10715g);
        if (kVar != null) {
            return kVar;
        }
        throw new RuntimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static k A(int i6, int i7, int i8, int i9) {
        if ((i7 | i8 | i9) == 0) {
            return f10665h[i6];
        }
        return new k(i6, i7, i8, i9);
    }

    public k(int i6, int i7, int i8, int i9) {
        this.f10666a = (byte) i6;
        this.f10667b = (byte) i7;
        this.f10668c = (byte) i8;
        this.f10669d = i9;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Y();
        }
        return qVar != null && qVar.s(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return I(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.NANO_OF_DAY) {
                return d0();
            }
            if (qVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return d0() / 1000;
            }
            return I(qVar);
        }
        return qVar.P(this);
    }

    public final int I(j$.time.temporal.q qVar) {
        switch (j.f10660a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.f10669d;
            case 2:
                throw new RuntimeException("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.f10669d / 1000;
            case 4:
                throw new RuntimeException("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.f10669d / 1000000;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return (int) (d0() / 1000000);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return this.f10668c;
            case 8:
                return e0();
            case 9:
                return this.f10667b;
            case 10:
                return (this.f10666a * 60) + this.f10667b;
            case 11:
                return this.f10666a % 12;
            case 12:
                int i6 = this.f10666a % 12;
                if (i6 % 12 == 0) {
                    return 12;
                }
                return i6;
            case 13:
                return this.f10666a;
            case 14:
                byte b6 = this.f10666a;
                if (b6 == 0) {
                    return 24;
                }
                return b6;
            case 15:
                return this.f10666a / 12;
            default:
                throw new RuntimeException(c.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(g gVar) {
        return (k) gVar.e(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final k c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.X(j);
            switch (j.f10660a[aVar.ordinal()]) {
                case 1:
                    return g0((int) j);
                case 2:
                    return V(j);
                case 3:
                    return g0(((int) j) * 1000);
                case 4:
                    return V(j * 1000);
                case 5:
                    return g0(((int) j) * 1000000);
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    return V(j * 1000000);
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    int i6 = (int) j;
                    if (this.f10668c != i6) {
                        j$.time.temporal.a.SECOND_OF_MINUTE.X(i6);
                        return A(this.f10666a, this.f10667b, i6, this.f10669d);
                    }
                    return this;
                case 8:
                    return b0(j - e0());
                case 9:
                    int i7 = (int) j;
                    if (this.f10667b != i7) {
                        j$.time.temporal.a.MINUTE_OF_HOUR.X(i7);
                        return A(this.f10666a, i7, this.f10668c, this.f10669d);
                    }
                    return this;
                case 10:
                    return Z(j - ((this.f10666a * 60) + this.f10667b));
                case 11:
                    return Y(j - (this.f10666a % 12));
                case 12:
                    if (j == 12) {
                        j = 0;
                    }
                    return Y(j - (this.f10666a % 12));
                case 13:
                    int i8 = (int) j;
                    if (this.f10666a != i8) {
                        j$.time.temporal.a.HOUR_OF_DAY.X(i8);
                        return A(i8, this.f10667b, this.f10668c, this.f10669d);
                    }
                    return this;
                case 14:
                    if (j == 24) {
                        j = 0;
                    }
                    int i9 = (int) j;
                    if (this.f10666a != i9) {
                        j$.time.temporal.a.HOUR_OF_DAY.X(i9);
                        return A(i9, this.f10667b, this.f10668c, this.f10669d);
                    }
                    return this;
                case 15:
                    return Y((j - (this.f10666a / 12)) * 12);
                default:
                    throw new RuntimeException(c.a("Unsupported field: ", qVar));
            }
        }
        return (k) qVar.V(this, j);
    }

    public final k g0(int i6) {
        if (this.f10669d == i6) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.X(i6);
        return A(this.f10666a, this.f10667b, this.f10668c, i6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public final k d(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            switch (j.f10661b[((j$.time.temporal.b) sVar).ordinal()]) {
                case 1:
                    return a0(j);
                case 2:
                    return a0((j % 86400000000L) * 1000);
                case 3:
                    return a0((j % 86400000) * 1000000);
                case 4:
                    return b0(j);
                case 5:
                    return Z(j);
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    return Y(j);
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return Y((j % 2) * 12);
                default:
                    throw new RuntimeException("Unsupported unit: " + sVar);
            }
        }
        return (k) sVar.s(this, j);
    }

    public final k Y(long j) {
        return j == 0 ? this : A(((((int) (j % 24)) + this.f10666a) + 24) % 24, this.f10667b, this.f10668c, this.f10669d);
    }

    public final k Z(long j) {
        if (j != 0) {
            int i6 = (this.f10666a * 60) + this.f10667b;
            int i7 = ((((int) (j % 1440)) + i6) + 1440) % 1440;
            if (i6 != i7) {
                return A(i7 / 60, i7 % 60, this.f10668c, this.f10669d);
            }
        }
        return this;
    }

    public final k b0(long j) {
        if (j != 0) {
            int i6 = (this.f10667b * 60) + (this.f10666a * 3600) + this.f10668c;
            int i7 = ((((int) (j % 86400)) + i6) + 86400) % 86400;
            if (i6 != i7) {
                return A(i7 / 3600, (i7 / 60) % 60, i7 % 60, this.f10669d);
            }
        }
        return this;
    }

    public final k a0(long j) {
        if (j != 0) {
            long d02 = d0();
            long j6 = (((j % 86400000000000L) + d02) + 86400000000000L) % 86400000000000L;
            if (d02 != j6) {
                return A((int) (j6 / 3600000000000L), (int) ((j6 / 60000000000L) % 60), (int) ((j6 / 1000000000) % 60), (int) (j6 % 1000000000));
            }
        }
        return this;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        if (hVar == j$.time.temporal.r.f10710b || hVar == j$.time.temporal.r.f10709a || hVar == j$.time.temporal.r.f10713e || hVar == j$.time.temporal.r.f10712d) {
            return null;
        }
        if (hVar == j$.time.temporal.r.f10715g) {
            return this;
        }
        if (hVar == j$.time.temporal.r.f10714f) {
            return null;
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.NANOS;
        }
        return hVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m e(j$.time.temporal.m mVar) {
        return mVar.c(d0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    public final int e0() {
        return (this.f10667b * 60) + (this.f10666a * 3600) + this.f10668c;
    }

    public final long d0() {
        return (this.f10668c * 1000000000) + (this.f10667b * 60000000000L) + (this.f10666a * 3600000000000L) + this.f10669d;
    }

    @Override // java.lang.Comparable
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(k kVar) {
        byte b6 = this.f10666a;
        byte b7 = kVar.f10666a;
        int i6 = b6 < b7 ? -1 : b6 == b7 ? 0 : 1;
        if (i6 == 0) {
            byte b8 = this.f10667b;
            byte b9 = kVar.f10667b;
            i6 = b8 < b9 ? -1 : b8 == b9 ? 0 : 1;
            if (i6 == 0) {
                byte b10 = this.f10668c;
                byte b11 = kVar.f10668c;
                i6 = b10 < b11 ? -1 : b10 == b11 ? 0 : 1;
                if (i6 == 0) {
                    int i7 = this.f10669d;
                    int i8 = kVar.f10669d;
                    if (i7 < i8) {
                        return -1;
                    }
                    return i7 == i8 ? 0 : 1;
                }
            }
        }
        return i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f10666a == kVar.f10666a && this.f10667b == kVar.f10667b && this.f10668c == kVar.f10668c && this.f10669d == kVar.f10669d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long d02 = d0();
        return (int) (d02 ^ (d02 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b6 = this.f10666a;
        byte b7 = this.f10667b;
        byte b8 = this.f10668c;
        int i6 = this.f10669d;
        sb.append(b6 < 10 ? "0" : "");
        sb.append((int) b6);
        sb.append(b7 < 10 ? ":0" : ":");
        sb.append((int) b7);
        if (b8 > 0 || i6 > 0) {
            sb.append(b8 < 10 ? ":0" : ":");
            sb.append((int) b8);
            if (i6 > 0) {
                sb.append('.');
                if (i6 % 1000000 == 0) {
                    sb.append(Integer.toString((i6 / 1000000) + 1000).substring(1));
                } else if (i6 % 1000 == 0) {
                    sb.append(Integer.toString((i6 / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i6 + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new s((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final void h0(DataOutput dataOutput) {
        if (this.f10669d == 0) {
            if (this.f10668c == 0) {
                if (this.f10667b == 0) {
                    dataOutput.writeByte(~this.f10666a);
                    return;
                } else {
                    dataOutput.writeByte(this.f10666a);
                    dataOutput.writeByte(~this.f10667b);
                    return;
                }
            }
            dataOutput.writeByte(this.f10666a);
            dataOutput.writeByte(this.f10667b);
            dataOutput.writeByte(~this.f10668c);
            return;
        }
        dataOutput.writeByte(this.f10666a);
        dataOutput.writeByte(this.f10667b);
        dataOutput.writeByte(this.f10668c);
        dataOutput.writeInt(this.f10669d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    public static k c0(DataInput dataInput) {
        int readInt;
        int i6;
        int readByte = dataInput.readByte();
        byte b6 = 0;
        if (readByte < 0) {
            readByte = ~readByte;
            i6 = 0;
            readInt = 0;
        } else {
            byte readByte2 = dataInput.readByte();
            if (readByte2 < 0) {
                ?? r52 = ~readByte2;
                readInt = 0;
                b6 = r52;
                i6 = 0;
            } else {
                byte readByte3 = dataInput.readByte();
                if (readByte3 < 0) {
                    i6 = ~readByte3;
                    readInt = 0;
                    b6 = readByte2;
                } else {
                    readInt = dataInput.readInt();
                    b6 = readByte2;
                    i6 = readByte3;
                }
            }
        }
        return P(readByte, b6, i6, readInt);
    }
}
