package j$.time;

import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, j$.time.temporal.l, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;

    /* renamed from: b, reason: collision with root package name */
    private final int f13021b;

    /* renamed from: c, reason: collision with root package name */
    private final transient String f13022c;

    /* renamed from: d, reason: collision with root package name */
    private static final ConcurrentHashMap f13017d = new ConcurrentHashMap(16, 0.75f, 4);

    /* renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f13018e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = h0(0);

    /* renamed from: f, reason: collision with root package name */
    public static final ZoneOffset f13019f = h0(-64800);

    /* renamed from: g, reason: collision with root package name */
    public static final ZoneOffset f13020g = h0(64800);

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZoneOffset f0(String str) {
        int i02;
        int i9;
        int i10;
        char charAt;
        Objects.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) f13018e.get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length == 2) {
            str = str.charAt(0) + "0" + str.charAt(1);
        } else if (length != 3) {
            if (length == 5) {
                i02 = i0(str, 1, false);
                i9 = i0(str, 3, false);
            } else if (length == 6) {
                i02 = i0(str, 1, false);
                i9 = i0(str, 4, true);
            } else {
                if (length == 7) {
                    i02 = i0(str, 1, false);
                    i9 = i0(str, 3, false);
                    i10 = i0(str, 5, false);
                } else if (length == 9) {
                    i02 = i0(str, 1, false);
                    i9 = i0(str, 4, true);
                    i10 = i0(str, 7, true);
                } else {
                    throw new c("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                }
                charAt = str.charAt(0);
                if (charAt == '+' && charAt != '-') {
                    throw new c("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
                }
                if (charAt == '-') {
                    return g0(-i02, -i9, -i10);
                }
                return g0(i02, i9, i10);
            }
            i10 = 0;
            charAt = str.charAt(0);
            if (charAt == '+') {
            }
            if (charAt == '-') {
            }
        }
        i02 = i0(str, 1, false);
        i9 = 0;
        i10 = 0;
        charAt = str.charAt(0);
        if (charAt == '+') {
        }
        if (charAt == '-') {
        }
    }

    private static int i0(String str, int i9, boolean z8) {
        if (z8 && str.charAt(i9 - 1) != ':') {
            throw new c("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
        }
        char charAt = str.charAt(i9);
        char charAt2 = str.charAt(i9 + 1);
        if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
            return (charAt2 - '0') + ((charAt - '0') * 10);
        }
        throw new c("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str));
    }

    public static ZoneOffset d0(Temporal temporal) {
        Objects.requireNonNull(temporal, "temporal");
        ZoneOffset zoneOffset = (ZoneOffset) temporal.a(j$.time.temporal.q.d());
        if (zoneOffset != null) {
            return zoneOffset;
        }
        throw new c("Unable to obtain ZoneOffset from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName());
    }

    public static ZoneOffset g0(int i9, int i10, int i11) {
        if (i9 < -18 || i9 > 18) {
            throw new c("Zone offset hours not in valid range: value " + i9 + " is not in the range -18 to 18");
        }
        if (i9 > 0) {
            if (i10 < 0 || i11 < 0) {
                throw new c("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i9 < 0) {
            if (i10 > 0 || i11 > 0) {
                throw new c("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i10 > 0 && i11 < 0) || (i10 < 0 && i11 > 0)) {
            throw new c("Zone offset minutes and seconds must have the same sign");
        }
        if (i10 < -59 || i10 > 59) {
            throw new c("Zone offset minutes not in valid range: value " + i10 + " is not in the range -59 to 59");
        }
        if (i11 < -59 || i11 > 59) {
            throw new c("Zone offset seconds not in valid range: value " + i11 + " is not in the range -59 to 59");
        }
        if (Math.abs(i9) == 18 && (i10 | i11) != 0) {
            throw new c("Zone offset not in valid range: -18:00 to +18:00");
        }
        return h0((i10 * 60) + (i9 * 3600) + i11);
    }

    public static ZoneOffset h0(int i9) {
        if (i9 < -64800 || i9 > 64800) {
            throw new c("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i9 % 900 == 0) {
            Integer valueOf = Integer.valueOf(i9);
            ConcurrentHashMap concurrentHashMap = f13017d;
            ZoneOffset zoneOffset = (ZoneOffset) concurrentHashMap.get(valueOf);
            if (zoneOffset != null) {
                return zoneOffset;
            }
            concurrentHashMap.putIfAbsent(valueOf, new ZoneOffset(i9));
            ZoneOffset zoneOffset2 = (ZoneOffset) concurrentHashMap.get(valueOf);
            f13018e.putIfAbsent(zoneOffset2.f13022c, zoneOffset2);
            return zoneOffset2;
        }
        return new ZoneOffset(i9);
    }

    private ZoneOffset(int i9) {
        String sb;
        this.f13021b = i9;
        if (i9 == 0) {
            sb = "Z";
        } else {
            int abs = Math.abs(i9);
            StringBuilder sb2 = new StringBuilder();
            int i10 = abs / 3600;
            int i11 = (abs / 60) % 60;
            sb2.append(i9 < 0 ? "-" : "+");
            sb2.append(i10 < 10 ? "0" : StringUtils.EMPTY);
            sb2.append(i10);
            String str = TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER;
            sb2.append(i11 < 10 ? ":0" : TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
            sb2.append(i11);
            int i12 = abs % 60;
            if (i12 != 0) {
                sb2.append(i12 < 10 ? ":0" : str);
                sb2.append(i12);
            }
            sb = sb2.toString();
        }
        this.f13022c = sb;
    }

    public final int e0() {
        return this.f13021b;
    }

    @Override // j$.time.ZoneId
    public final String t() {
        return this.f13022c;
    }

    @Override // j$.time.ZoneId
    public final j$.time.zone.f C() {
        return j$.time.zone.f.h(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.OFFSET_SECONDS : pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f13021b;
        }
        if (pVar == null) {
            return super.l(pVar).a(g(pVar), pVar);
        }
        throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f13021b;
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
        return pVar.s(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        return (rVar == j$.time.temporal.q.d() || rVar == j$.time.temporal.q.f()) ? this : super.a(rVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        return temporal.b(this.f13021b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // java.lang.Comparable
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.f13021b - this.f13021b;
    }

    @Override // j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneOffset) {
            if (this.f13021b == ((ZoneOffset) obj).f13021b) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.ZoneId
    public final int hashCode() {
        return this.f13021b;
    }

    @Override // j$.time.ZoneId
    public final String toString() {
        return this.f13022c;
    }

    private Object writeReplace() {
        return new u((byte) 8, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.ZoneId
    final void Y(ObjectOutput objectOutput) {
        objectOutput.writeByte(8);
        k0(objectOutput);
    }

    final void k0(DataOutput dataOutput) {
        int i9 = this.f13021b;
        int i10 = i9 % 900 == 0 ? i9 / 900 : 127;
        dataOutput.writeByte(i10);
        if (i10 == 127) {
            dataOutput.writeInt(i9);
        }
    }

    static ZoneOffset j0(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        return readByte == Byte.MAX_VALUE ? h0(objectInput.readInt()) : h0(readByte * 900);
    }
}
