package j$.time;

import com.onesignal.OneSignalRemoteParams;
import j$.util.Objects;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import okhttp3.internal.http2.Http2Connection;

/* loaded from: classes2.dex */
public final class j implements j$.time.temporal.m, j$.time.temporal.o, Comparable, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final j f12259e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f12260f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f12261g;

    /* renamed from: h, reason: collision with root package name */
    public static final j[] f12262h = new j[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* renamed from: a, reason: collision with root package name */
    public final byte f12263a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f12264b;

    /* renamed from: c, reason: collision with root package name */
    public final byte f12265c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12266d;

    static {
        int i6 = 0;
        while (true) {
            j[] jVarArr = f12262h;
            if (i6 < jVarArr.length) {
                jVarArr[i6] = new j(i6, 0, 0, 0);
                i6++;
            } else {
                j jVar = jVarArr[0];
                f12261g = jVar;
                j jVar2 = jVarArr[12];
                f12259e = jVar;
                f12260f = new j(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static j F(long j6) {
        j$.time.temporal.a.NANO_OF_DAY.r(j6);
        int i6 = (int) (j6 / 3600000000000L);
        long j7 = j6 - (i6 * 3600000000000L);
        int i7 = (int) (j7 / 60000000000L);
        long j8 = j7 - (i7 * 60000000000L);
        int i8 = (int) (j8 / 1000000000);
        return C(i6, i7, i8, (int) (j8 - (i8 * 1000000000)));
    }

    public static j D(j$.time.temporal.n nVar) {
        Objects.requireNonNull(nVar, "temporal");
        j jVar = (j) nVar.k(j$.time.temporal.r.f12314g);
        if (jVar != null) {
            return jVar;
        }
        throw new RuntimeException("Unable to obtain LocalTime from TemporalAccessor: " + nVar + " of type " + nVar.getClass().getName());
    }

    public static j C(int i6, int i7, int i8, int i9) {
        if ((i7 | i8 | i9) == 0) {
            return f12262h[i6];
        }
        return new j(i6, i7, i8, i9);
    }

    public j(int i6, int i7, int i8, int i9) {
        this.f12263a = (byte) i6;
        this.f12264b = (byte) i7;
        this.f12265c = (byte) i8;
        this.f12266d = i9;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).v();
        }
        return qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return E(qVar);
        }
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.NANO_OF_DAY) {
                return M();
            }
            if (qVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return M() / 1000;
            }
            return E(qVar);
        }
        return qVar.k(this);
    }

    public final int E(j$.time.temporal.q qVar) {
        switch (i.f12257a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.f12266d;
            case 2:
                throw new RuntimeException("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.f12266d / 1000;
            case 4:
                throw new RuntimeException("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.f12266d / 1000000;
            case 6:
                return (int) (M() / 1000000);
            case 7:
                return this.f12265c;
            case 8:
                return N();
            case 9:
                return this.f12264b;
            case 10:
                return (this.f12263a * 60) + this.f12264b;
            case 11:
                return this.f12263a % 12;
            case 12:
                int i6 = this.f12263a % 12;
                if (i6 % 12 == 0) {
                    return 12;
                }
                return i6;
            case 13:
                return this.f12263a;
            case 14:
                byte b7 = this.f12263a;
                if (b7 == 0) {
                    return 24;
                }
                return b7;
            case 15:
                return this.f12263a / 12;
            default:
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.temporal.m
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public final j c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.r(j6);
            switch (i.f12257a[aVar.ordinal()]) {
                case 1:
                    return P((int) j6);
                case 2:
                    return F(j6);
                case 3:
                    return P(((int) j6) * 1000);
                case 4:
                    return F(j6 * 1000);
                case 5:
                    return P(((int) j6) * 1000000);
                case 6:
                    return F(j6 * 1000000);
                case 7:
                    int i6 = (int) j6;
                    if (this.f12265c != i6) {
                        j$.time.temporal.a.SECOND_OF_MINUTE.r(i6);
                        return C(this.f12263a, this.f12264b, i6, this.f12266d);
                    }
                    return this;
                case 8:
                    return K(j6 - N());
                case 9:
                    int i7 = (int) j6;
                    if (this.f12264b != i7) {
                        j$.time.temporal.a.MINUTE_OF_HOUR.r(i7);
                        return C(this.f12263a, i7, this.f12265c, this.f12266d);
                    }
                    return this;
                case 10:
                    return I(j6 - ((this.f12263a * 60) + this.f12264b));
                case 11:
                    return H(j6 - (this.f12263a % 12));
                case 12:
                    if (j6 == 12) {
                        j6 = 0;
                    }
                    return H(j6 - (this.f12263a % 12));
                case 13:
                    int i8 = (int) j6;
                    if (this.f12263a != i8) {
                        j$.time.temporal.a.HOUR_OF_DAY.r(i8);
                        return C(i8, this.f12264b, this.f12265c, this.f12266d);
                    }
                    return this;
                case 14:
                    if (j6 == 24) {
                        j6 = 0;
                    }
                    int i9 = (int) j6;
                    if (this.f12263a != i9) {
                        j$.time.temporal.a.HOUR_OF_DAY.r(i9);
                        return C(i9, this.f12264b, this.f12265c, this.f12266d);
                    }
                    return this;
                case 15:
                    return H((j6 - (this.f12263a / 12)) * 12);
                default:
                    throw new RuntimeException(b.a("Unsupported field: ", qVar));
            }
        }
        return (j) qVar.n(this, j6);
    }

    public final j P(int i6) {
        if (this.f12266d == i6) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.r(i6);
        return C(this.f12263a, this.f12264b, this.f12265c, i6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final j d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            switch (i.f12258b[((j$.time.temporal.b) sVar).ordinal()]) {
                case 1:
                    return J(j6);
                case 2:
                    return J((j6 % 86400000000L) * 1000);
                case 3:
                    return J((j6 % 86400000) * 1000000);
                case 4:
                    return K(j6);
                case 5:
                    return I(j6);
                case 6:
                    return H(j6);
                case 7:
                    return H((j6 % 2) * 12);
                default:
                    throw new RuntimeException("Unsupported unit: " + sVar);
            }
        }
        return (j) sVar.h(this, j6);
    }

    public final j H(long j6) {
        return j6 == 0 ? this : C(((((int) (j6 % 24)) + this.f12263a) + 24) % 24, this.f12264b, this.f12265c, this.f12266d);
    }

    public final j I(long j6) {
        if (j6 != 0) {
            int i6 = (this.f12263a * 60) + this.f12264b;
            int i7 = ((((int) (j6 % 1440)) + i6) + OneSignalRemoteParams.DEFAULT_INDIRECT_ATTRIBUTION_WINDOW) % OneSignalRemoteParams.DEFAULT_INDIRECT_ATTRIBUTION_WINDOW;
            if (i6 != i7) {
                return C(i7 / 60, i7 % 60, this.f12265c, this.f12266d);
            }
        }
        return this;
    }

    public final j K(long j6) {
        if (j6 != 0) {
            int i6 = (this.f12264b * 60) + (this.f12263a * 3600) + this.f12265c;
            int i7 = ((((int) (j6 % 86400)) + i6) + 86400) % 86400;
            if (i6 != i7) {
                return C(i7 / 3600, (i7 / 60) % 60, i7 % 60, this.f12266d);
            }
        }
        return this;
    }

    public final j J(long j6) {
        if (j6 != 0) {
            long M = M();
            long j7 = (((j6 % 86400000000000L) + M) + 86400000000000L) % 86400000000000L;
            if (M != j7) {
                return C((int) (j7 / 3600000000000L), (int) ((j7 / 60000000000L) % 60), (int) ((j7 / 1000000000) % 60), (int) (j7 % 1000000000));
            }
        }
        return this;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12309b || aVar == j$.time.temporal.r.f12308a || aVar == j$.time.temporal.r.f12312e || aVar == j$.time.temporal.r.f12311d) {
            return null;
        }
        if (aVar == j$.time.temporal.r.f12314g) {
            return this;
        }
        if (aVar == j$.time.temporal.r.f12313f) {
            return null;
        }
        if (aVar == j$.time.temporal.r.f12310c) {
            return j$.time.temporal.b.NANOS;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(M(), j$.time.temporal.a.NANO_OF_DAY);
    }

    public final int N() {
        return (this.f12264b * 60) + (this.f12263a * 3600) + this.f12265c;
    }

    public final long M() {
        return (this.f12265c * 1000000000) + (this.f12264b * 60000000000L) + (this.f12263a * 3600000000000L) + this.f12266d;
    }

    @Override // java.lang.Comparable
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j jVar) {
        int compare = Integer.compare(this.f12263a, jVar.f12263a);
        return (compare == 0 && (compare = Integer.compare(this.f12264b, jVar.f12264b)) == 0 && (compare = Integer.compare(this.f12265c, jVar.f12265c)) == 0) ? Integer.compare(this.f12266d, jVar.f12266d) : compare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f12263a == jVar.f12263a && this.f12264b == jVar.f12264b && this.f12265c == jVar.f12265c && this.f12266d == jVar.f12266d) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        return (j) j$.com.android.tools.r8.a.a(gVar, this);
    }

    public final int hashCode() {
        long M = M();
        return (int) (M ^ (M >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b7 = this.f12263a;
        byte b8 = this.f12264b;
        byte b9 = this.f12265c;
        int i6 = this.f12266d;
        sb.append(b7 < 10 ? "0" : "");
        sb.append((int) b7);
        sb.append(b8 < 10 ? ":0" : ":");
        sb.append((int) b8);
        if (b9 > 0 || i6 > 0) {
            sb.append(b9 < 10 ? ":0" : ":");
            sb.append((int) b9);
            if (i6 > 0) {
                sb.append('.');
                if (i6 % 1000000 == 0) {
                    sb.append(Integer.toString((i6 / 1000000) + 1000).substring(1));
                } else if (i6 % 1000 == 0) {
                    sb.append(Integer.toString((i6 / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i6 + Http2Connection.DEGRADED_PONG_TIMEOUT_NS).substring(1));
                }
            }
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new r((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final void Q(DataOutput dataOutput) {
        if (this.f12266d == 0) {
            if (this.f12265c == 0) {
                if (this.f12264b == 0) {
                    dataOutput.writeByte(~this.f12263a);
                    return;
                } else {
                    dataOutput.writeByte(this.f12263a);
                    dataOutput.writeByte(~this.f12264b);
                    return;
                }
            }
            dataOutput.writeByte(this.f12263a);
            dataOutput.writeByte(this.f12264b);
            dataOutput.writeByte(~this.f12265c);
            return;
        }
        dataOutput.writeByte(this.f12263a);
        dataOutput.writeByte(this.f12264b);
        dataOutput.writeByte(this.f12265c);
        dataOutput.writeInt(this.f12266d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    public static j L(DataInput dataInput) {
        int readInt;
        int i6;
        int readByte = dataInput.readByte();
        byte b7 = 0;
        if (readByte < 0) {
            readByte = ~readByte;
            i6 = 0;
            readInt = 0;
        } else {
            byte readByte2 = dataInput.readByte();
            if (readByte2 < 0) {
                ?? r7 = ~readByte2;
                readInt = 0;
                b7 = r7;
                i6 = 0;
            } else {
                byte readByte3 = dataInput.readByte();
                if (readByte3 < 0) {
                    i6 = ~readByte3;
                    readInt = 0;
                    b7 = readByte2;
                } else {
                    readInt = dataInput.readInt();
                    b7 = readByte2;
                    i6 = readByte3;
                }
            }
        }
        j$.time.temporal.a.HOUR_OF_DAY.r(readByte);
        j$.time.temporal.a.MINUTE_OF_HOUR.r(b7);
        j$.time.temporal.a.SECOND_OF_MINUTE.r(i6);
        j$.time.temporal.a.NANO_OF_SECOND.r(readInt);
        return C(readByte, b7, i6, readInt);
    }
}
