package j$.time;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
public final class l implements Temporal, j$.time.temporal.l, Comparable, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final l f13172e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f13173f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f13174g;

    /* renamed from: h, reason: collision with root package name */
    private static final l[] f13175h = new l[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* renamed from: a, reason: collision with root package name */
    private final byte f13176a;

    /* renamed from: b, reason: collision with root package name */
    private final byte f13177b;

    /* renamed from: c, reason: collision with root package name */
    private final byte f13178c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13179d;

    static {
        int i9 = 0;
        while (true) {
            l[] lVarArr = f13175h;
            if (i9 < lVarArr.length) {
                lVarArr[i9] = new l(i9, 0, 0, 0);
                i9++;
            } else {
                l lVar = lVarArr[0];
                f13174g = lVar;
                l lVar2 = lVarArr[12];
                f13172e = lVar;
                f13173f = new l(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static l e0(int i9) {
        j$.time.temporal.a.HOUR_OF_DAY.d0(i9);
        return f13175h[i9];
    }

    public static l f0(int i9, int i10, int i11, int i12) {
        j$.time.temporal.a.HOUR_OF_DAY.d0(i9);
        j$.time.temporal.a.MINUTE_OF_HOUR.d0(i10);
        j$.time.temporal.a.SECOND_OF_MINUTE.d0(i11);
        j$.time.temporal.a.NANO_OF_SECOND.d0(i12);
        return C(i9, i10, i11, i12);
    }

    public static l h0(long j9) {
        j$.time.temporal.a.SECOND_OF_DAY.d0(j9);
        int i9 = (int) (j9 / 3600);
        long j10 = j9 - (i9 * 3600);
        return C(i9, (int) (j10 / 60), (int) (j10 - (r1 * 60)), 0);
    }

    public static l g0(long j9) {
        j$.time.temporal.a.NANO_OF_DAY.d0(j9);
        int i9 = (int) (j9 / 3600000000000L);
        long j10 = j9 - (i9 * 3600000000000L);
        int i10 = (int) (j10 / 60000000000L);
        long j11 = j10 - (i10 * 60000000000L);
        int i11 = (int) (j11 / 1000000000);
        return C(i9, i10, i11, (int) (j11 - (i11 * 1000000000)));
    }

    public static l K(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        l lVar = (l) temporalAccessor.a(j$.time.temporal.q.c());
        if (lVar != null) {
            return lVar;
        }
        throw new c("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private static l C(int i9, int i10, int i11, int i12) {
        if ((i10 | i11 | i12) == 0) {
            return f13175h[i9];
        }
        return new l(i9, i10, i11, i12);
    }

    private l(int i9, int i10, int i11, int i12) {
        this.f13176a = (byte) i9;
        this.f13177b = (byte) i10;
        this.f13178c = (byte) i11;
        this.f13179d = i12;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).e0();
        }
        return pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return U(pVar);
        }
        return super.i(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.NANO_OF_DAY) {
                return o0();
            }
            if (pVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return o0() / 1000;
            }
            return U(pVar);
        }
        return pVar.s(this);
    }

    private int U(j$.time.temporal.p pVar) {
        int i9 = k.f13170a[((j$.time.temporal.a) pVar).ordinal()];
        byte b9 = this.f13177b;
        int i10 = this.f13179d;
        byte b10 = this.f13176a;
        switch (i9) {
            case 1:
                return i10;
            case 2:
                throw new j$.time.temporal.s("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return i10 / PipesIterator.DEFAULT_QUEUE_SIZE;
            case 4:
                throw new j$.time.temporal.s("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return i10 / 1000000;
            case 6:
                return (int) (o0() / 1000000);
            case 7:
                return this.f13178c;
            case 8:
                return p0();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return b9;
            case 10:
                return (b10 * 60) + b9;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return b10 % 12;
            case 12:
                int i11 = b10 % 12;
                if (i11 % 12 == 0) {
                    return 12;
                }
                return i11;
            case 14:
                if (b10 == 0) {
                    return 24;
                }
            case 13:
                return b10;
            case 15:
                return b10 / 12;
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
    }

    public final int V() {
        return this.f13176a;
    }

    public final int Y() {
        return this.f13177b;
    }

    public final int d0() {
        return this.f13178c;
    }

    public final int c0() {
        return this.f13179d;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(h hVar) {
        return (l) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final l b(long j9, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (l) pVar.q(this, j9);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.d0(j9);
        int i9 = k.f13170a[aVar.ordinal()];
        byte b9 = this.f13177b;
        byte b10 = this.f13178c;
        int i10 = this.f13179d;
        byte b11 = this.f13176a;
        switch (i9) {
            case 1:
                return r0((int) j9);
            case 2:
                return g0(j9);
            case 3:
                return r0(((int) j9) * PipesIterator.DEFAULT_QUEUE_SIZE);
            case 4:
                return g0(j9 * 1000);
            case 5:
                return r0(((int) j9) * 1000000);
            case 6:
                return g0(j9 * 1000000);
            case 7:
                int i11 = (int) j9;
                if (b10 != i11) {
                    j$.time.temporal.a.SECOND_OF_MINUTE.d0(i11);
                    return C(b11, b9, i11, i10);
                }
                return this;
            case 8:
                return m0(j9 - p0());
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                int i12 = (int) j9;
                if (b9 != i12) {
                    j$.time.temporal.a.MINUTE_OF_HOUR.d0(i12);
                    return C(b11, i12, b10, i10);
                }
                return this;
            case 10:
                return k0(j9 - ((b11 * 60) + b9));
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return j0(j9 - (b11 % 12));
            case 12:
                if (j9 == 12) {
                    j9 = 0;
                }
                return j0(j9 - (b11 % 12));
            case 13:
                int i13 = (int) j9;
                if (b11 != i13) {
                    j$.time.temporal.a.HOUR_OF_DAY.d0(i13);
                    return C(i13, b9, b10, i10);
                }
                return this;
            case 14:
                if (j9 == 24) {
                    j9 = 0;
                }
                int i14 = (int) j9;
                if (b11 != i14) {
                    j$.time.temporal.a.HOUR_OF_DAY.d0(i14);
                    return C(i14, b9, b10, i10);
                }
                return this;
            case 15:
                return j0((j9 - (b11 / 12)) * 12);
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
    }

    public final l r0(int i9) {
        if (this.f13179d == i9) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.d0(i9);
        return C(this.f13176a, this.f13177b, this.f13178c, i9);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final l d(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (k.f13171b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return l0(j9);
                case 2:
                    return l0((j9 % 86400000000L) * 1000);
                case 3:
                    return l0((j9 % 86400000) * 1000000);
                case 4:
                    return m0(j9);
                case 5:
                    return k0(j9);
                case 6:
                    return j0(j9);
                case 7:
                    return j0((j9 % 2) * 12);
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
            }
        }
        return (l) temporalUnit.q(this, j9);
    }

    public final l j0(long j9) {
        if (j9 == 0) {
            return this;
        }
        return C(((((int) (j9 % 24)) + this.f13176a) + 24) % 24, this.f13177b, this.f13178c, this.f13179d);
    }

    public final l k0(long j9) {
        if (j9 != 0) {
            int i9 = (this.f13176a * 60) + this.f13177b;
            int i10 = ((((int) (j9 % 1440)) + i9) + 1440) % 1440;
            if (i9 != i10) {
                return C(i10 / 60, i10 % 60, this.f13178c, this.f13179d);
            }
        }
        return this;
    }

    public final l m0(long j9) {
        if (j9 != 0) {
            int i9 = (this.f13177b * 60) + (this.f13176a * 3600) + this.f13178c;
            int i10 = ((((int) (j9 % 86400)) + i9) + 86400) % 86400;
            if (i9 != i10) {
                return C(i10 / 3600, (i10 / 60) % 60, i10 % 60, this.f13179d);
            }
        }
        return this;
    }

    public final l l0(long j9) {
        if (j9 != 0) {
            long o02 = o0();
            long j10 = (((j9 % 86400000000000L) + o02) + 86400000000000L) % 86400000000000L;
            if (o02 != j10) {
                return C((int) (j10 / 3600000000000L), (int) ((j10 / 60000000000L) % 60), (int) ((j10 / 1000000000) % 60), (int) (j10 % 1000000000));
            }
        }
        return this;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, temporalUnit).d(1L, temporalUnit) : d(-j9, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.a() || rVar == j$.time.temporal.q.g() || rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.d()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.c()) {
            return this;
        }
        if (rVar == j$.time.temporal.q.b()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        return rVar.j(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        return temporal.b(o0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        l K8 = K(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            long o02 = K8.o0() - o0();
            switch (k.f13171b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return o02;
                case 2:
                    return o02 / 1000;
                case 3:
                    return o02 / 1000000;
                case 4:
                    return o02 / 1000000000;
                case 5:
                    return o02 / 60000000000L;
                case 6:
                    return o02 / 3600000000000L;
                case 7:
                    return o02 / 43200000000000L;
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, K8);
    }

    public final int p0() {
        return (this.f13177b * 60) + (this.f13176a * 3600) + this.f13178c;
    }

    public final long o0() {
        return (this.f13178c * 1000000000) + (this.f13177b * 60000000000L) + (this.f13176a * 3600000000000L) + this.f13179d;
    }

    @Override // java.lang.Comparable
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        int compare = Integer.compare(this.f13176a, lVar.f13176a);
        return (compare == 0 && (compare = Integer.compare(this.f13177b, lVar.f13177b)) == 0 && (compare = Integer.compare(this.f13178c, lVar.f13178c)) == 0) ? Integer.compare(this.f13179d, lVar.f13179d) : compare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f13176a == lVar.f13176a && this.f13177b == lVar.f13177b && this.f13178c == lVar.f13178c && this.f13179d == lVar.f13179d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long o02 = o0();
        return (int) (o02 ^ (o02 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b9 = this.f13176a;
        sb.append(b9 < 10 ? "0" : StringUtils.EMPTY);
        sb.append((int) b9);
        String str = TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER;
        byte b10 = this.f13177b;
        sb.append(b10 < 10 ? ":0" : TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
        sb.append((int) b10);
        byte b11 = this.f13178c;
        int i9 = this.f13179d;
        if (b11 > 0 || i9 > 0) {
            if (b11 < 10) {
                str = ":0";
            }
            sb.append(str);
            sb.append((int) b11);
            if (i9 > 0) {
                sb.append('.');
                if (i9 % 1000000 == 0) {
                    sb.append(Integer.toString((i9 / 1000000) + PipesIterator.DEFAULT_QUEUE_SIZE).substring(1));
                } else if (i9 % PipesIterator.DEFAULT_QUEUE_SIZE == 0) {
                    sb.append(Integer.toString((i9 / PipesIterator.DEFAULT_QUEUE_SIZE) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i9 + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new u((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void s0(DataOutput dataOutput) {
        byte b9 = this.f13178c;
        byte b10 = this.f13176a;
        byte b11 = this.f13177b;
        int i9 = this.f13179d;
        if (i9 != 0) {
            dataOutput.writeByte(b10);
            dataOutput.writeByte(b11);
            dataOutput.writeByte(b9);
            dataOutput.writeInt(i9);
            return;
        }
        if (b9 != 0) {
            dataOutput.writeByte(b10);
            dataOutput.writeByte(b11);
            dataOutput.writeByte(~b9);
        } else if (b11 == 0) {
            dataOutput.writeByte(~b10);
        } else {
            dataOutput.writeByte(b10);
            dataOutput.writeByte(~b11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    static l n0(ObjectInput objectInput) {
        int readInt;
        int i9;
        int readByte = objectInput.readByte();
        byte b9 = 0;
        if (readByte < 0) {
            readByte = ~readByte;
            i9 = 0;
            readInt = 0;
        } else {
            byte readByte2 = objectInput.readByte();
            if (readByte2 < 0) {
                ?? r52 = ~readByte2;
                readInt = 0;
                b9 = r52;
                i9 = 0;
            } else {
                byte readByte3 = objectInput.readByte();
                if (readByte3 < 0) {
                    i9 = ~readByte3;
                    readInt = 0;
                    b9 = readByte2;
                } else {
                    readInt = objectInput.readInt();
                    b9 = readByte2;
                    i9 = readByte3;
                }
            }
        }
        return f0(readByte, b9, i9, readInt);
    }
}
