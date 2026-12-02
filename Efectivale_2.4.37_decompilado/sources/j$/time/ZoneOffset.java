package j$.time;

import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements j$.time.temporal.n, j$.time.temporal.o, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;

    /* renamed from: b, reason: collision with root package name */
    public final int f12132b;

    /* renamed from: c, reason: collision with root package name */
    public final transient String f12133c;

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f12128d = new ConcurrentHashMap(16, 0.75f, 4);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f12129e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = I(0);

    /* renamed from: f, reason: collision with root package name */
    public static final ZoneOffset f12130f = I(-64800);

    /* renamed from: g, reason: collision with root package name */
    public static final ZoneOffset f12131g = I(64800);

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.f12132b - this.f12132b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZoneOffset G(String str) {
        int J;
        int i6;
        int i7;
        char charAt;
        Objects.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) f12129e.get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length == 2) {
            str = str.charAt(0) + "0" + str.charAt(1);
        } else if (length != 3) {
            if (length == 5) {
                J = J(str, 1, false);
                i6 = J(str, 3, false);
            } else if (length == 6) {
                J = J(str, 1, false);
                i6 = J(str, 4, true);
            } else {
                if (length == 7) {
                    J = J(str, 1, false);
                    i6 = J(str, 3, false);
                    i7 = J(str, 5, false);
                } else if (length == 9) {
                    J = J(str, 1, false);
                    i6 = J(str, 4, true);
                    i7 = J(str, 7, true);
                } else {
                    throw new RuntimeException("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                }
                charAt = str.charAt(0);
                if (charAt == '+' && charAt != '-') {
                    throw new RuntimeException("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
                }
                if (charAt == '-') {
                    return H(-J, -i6, -i7);
                }
                return H(J, i6, i7);
            }
            i7 = 0;
            charAt = str.charAt(0);
            if (charAt == '+') {
            }
            if (charAt == '-') {
            }
        }
        J = J(str, 1, false);
        i6 = 0;
        i7 = 0;
        charAt = str.charAt(0);
        if (charAt == '+') {
        }
        if (charAt == '-') {
        }
    }

    @Override // j$.time.ZoneId
    public final j$.time.zone.f B() {
        Objects.requireNonNull(this, "offset");
        return new j$.time.zone.f(this);
    }

    public static int J(CharSequence charSequence, int i6, boolean z6) {
        if (z6) {
            String str = (String) charSequence;
            if (str.charAt(i6 - 1) != ':') {
                throw new RuntimeException("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
            }
        }
        String str2 = (String) charSequence;
        char charAt = str2.charAt(i6);
        char charAt2 = str2.charAt(i6 + 1);
        if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
            return (charAt2 - '0') + ((charAt - '0') * 10);
        }
        throw new RuntimeException("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str2));
    }

    public static ZoneOffset H(int i6, int i7, int i8) {
        if (i6 < -18 || i6 > 18) {
            throw new RuntimeException("Zone offset hours not in valid range: value " + i6 + " is not in the range -18 to 18");
        }
        if (i6 > 0) {
            if (i7 < 0 || i8 < 0) {
                throw new RuntimeException("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i6 < 0) {
            if (i7 > 0 || i8 > 0) {
                throw new RuntimeException("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i7 > 0 && i8 < 0) || (i7 < 0 && i8 > 0)) {
            throw new RuntimeException("Zone offset minutes and seconds must have the same sign");
        }
        if (i7 < -59 || i7 > 59) {
            throw new RuntimeException("Zone offset minutes not in valid range: value " + i7 + " is not in the range -59 to 59");
        }
        if (i8 < -59 || i8 > 59) {
            throw new RuntimeException("Zone offset seconds not in valid range: value " + i8 + " is not in the range -59 to 59");
        }
        if (Math.abs(i6) == 18 && (i7 | i8) != 0) {
            throw new RuntimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        return I((i7 * 60) + (i6 * 3600) + i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ZoneOffset I(int i6) {
        if (i6 < -64800 || i6 > 64800) {
            throw new RuntimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i6 % 900 == 0) {
            Integer valueOf = Integer.valueOf(i6);
            ConcurrentHashMap concurrentHashMap = f12128d;
            ZoneOffset zoneOffset = (ZoneOffset) concurrentHashMap.get(valueOf);
            if (zoneOffset != null) {
                return zoneOffset;
            }
            concurrentHashMap.putIfAbsent(valueOf, new ZoneOffset(i6));
            ZoneOffset zoneOffset2 = (ZoneOffset) concurrentHashMap.get(valueOf);
            f12129e.putIfAbsent(zoneOffset2.f12133c, zoneOffset2);
            return zoneOffset2;
        }
        return new ZoneOffset(i6);
    }

    public ZoneOffset(int i6) {
        String sb;
        this.f12132b = i6;
        if (i6 == 0) {
            sb = "Z";
        } else {
            int abs = Math.abs(i6);
            StringBuilder sb2 = new StringBuilder();
            int i7 = abs / 3600;
            int i8 = (abs / 60) % 60;
            sb2.append(i6 < 0 ? "-" : "+");
            sb2.append(i7 < 10 ? "0" : "");
            sb2.append(i7);
            sb2.append(i8 < 10 ? ":0" : ":");
            sb2.append(i8);
            int i9 = abs % 60;
            if (i9 != 0) {
                sb2.append(i9 < 10 ? ":0" : ":");
                sb2.append(i9);
            }
            sb = sb2.toString();
        }
        this.f12133c = sb;
    }

    @Override // j$.time.ZoneId
    public final String getId() {
        return this.f12133c;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.OFFSET_SECONDS : qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f12132b;
        }
        if (b.b(qVar)) {
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return j$.time.temporal.r.d(this, qVar).a(v(qVar), qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f12132b;
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return qVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        return (aVar == j$.time.temporal.r.f12311d || aVar == j$.time.temporal.r.f12312e) ? this : j$.time.temporal.r.c(this, aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(this.f12132b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.f12132b == ((ZoneOffset) obj).f12132b;
    }

    @Override // j$.time.ZoneId
    public final int hashCode() {
        return this.f12132b;
    }

    @Override // j$.time.ZoneId
    public final String toString() {
        return this.f12133c;
    }

    private Object writeReplace() {
        return new r((byte) 8, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.ZoneId
    public final void F(DataOutput dataOutput) {
        dataOutput.writeByte(8);
        L(dataOutput);
    }

    public final void L(DataOutput dataOutput) {
        int i6 = this.f12132b;
        int i7 = i6 % 900 == 0 ? i6 / 900 : 127;
        dataOutput.writeByte(i7);
        if (i7 == 127) {
            dataOutput.writeInt(i6);
        }
    }

    public static ZoneOffset K(DataInput dataInput) {
        byte readByte = dataInput.readByte();
        return readByte == Byte.MAX_VALUE ? I(dataInput.readInt()) : I(readByte * 900);
    }
}
