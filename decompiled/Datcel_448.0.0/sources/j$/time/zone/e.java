package j$.time.zone;

import j$.time.DayOfWeek;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.s;
import j$.time.l;
import j$.time.n;
import j$.time.temporal.m;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* renamed from: a, reason: collision with root package name */
    private final n f13250a;

    /* renamed from: b, reason: collision with root package name */
    private final byte f13251b;

    /* renamed from: c, reason: collision with root package name */
    private final DayOfWeek f13252c;

    /* renamed from: d, reason: collision with root package name */
    private final l f13253d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13254e;

    /* renamed from: f, reason: collision with root package name */
    private final d f13255f;

    /* renamed from: g, reason: collision with root package name */
    private final ZoneOffset f13256g;

    /* renamed from: h, reason: collision with root package name */
    private final ZoneOffset f13257h;

    /* renamed from: i, reason: collision with root package name */
    private final ZoneOffset f13258i;

    e(n nVar, int i9, DayOfWeek dayOfWeek, l lVar, boolean z8, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f13250a = nVar;
        this.f13251b = (byte) i9;
        this.f13252c = dayOfWeek;
        this.f13253d = lVar;
        this.f13254e = z8;
        this.f13255f = dVar;
        this.f13256g = zoneOffset;
        this.f13257h = zoneOffset2;
        this.f13258i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    final void writeExternal(ObjectOutput objectOutput) {
        l lVar = this.f13253d;
        boolean z8 = this.f13254e;
        int p02 = z8 ? 86400 : lVar.p0();
        int e02 = this.f13256g.e0();
        ZoneOffset zoneOffset = this.f13257h;
        int e03 = zoneOffset.e0() - e02;
        ZoneOffset zoneOffset2 = this.f13258i;
        int e04 = zoneOffset2.e0() - e02;
        int V4 = p02 % 3600 == 0 ? z8 ? 24 : lVar.V() : 31;
        int i9 = e02 % 900 == 0 ? (e02 / 900) + 128 : 255;
        int i10 = (e03 == 0 || e03 == 1800 || e03 == 3600) ? e03 / 1800 : 3;
        int i11 = (e04 == 0 || e04 == 1800 || e04 == 3600) ? e04 / 1800 : 3;
        DayOfWeek dayOfWeek = this.f13252c;
        objectOutput.writeInt((this.f13250a.q() << 28) + ((this.f13251b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.q()) << 19) + (V4 << 14) + (this.f13255f.ordinal() << 12) + (i9 << 4) + (i10 << 2) + i11);
        if (V4 == 31) {
            objectOutput.writeInt(p02);
        }
        if (i9 == 255) {
            objectOutput.writeInt(e02);
        }
        if (i10 == 3) {
            objectOutput.writeInt(zoneOffset.e0());
        }
        if (i11 == 3) {
            objectOutput.writeInt(zoneOffset2.e0());
        }
    }

    static e b(ObjectInput objectInput) {
        int readInt = objectInput.readInt();
        n U8 = n.U(readInt >>> 28);
        int i9 = ((264241152 & readInt) >>> 22) - 32;
        int i10 = (3670016 & readInt) >>> 19;
        DayOfWeek s5 = i10 == 0 ? null : DayOfWeek.s(i10);
        int i11 = (507904 & readInt) >>> 14;
        d dVar = d.values()[(readInt & 12288) >>> 12];
        int i12 = (readInt & 4080) >>> 4;
        int i13 = (readInt & 12) >>> 2;
        int i14 = readInt & 3;
        l h02 = i11 == 31 ? l.h0(objectInput.readInt()) : l.e0(i11 % 24);
        ZoneOffset h03 = ZoneOffset.h0(i12 == 255 ? objectInput.readInt() : (i12 - 128) * 900);
        ZoneOffset h04 = ZoneOffset.h0(i13 == 3 ? objectInput.readInt() : (i13 * 1800) + h03.e0());
        ZoneOffset h05 = i14 == 3 ? ZoneOffset.h0(objectInput.readInt()) : ZoneOffset.h0((i14 * 1800) + h03.e0());
        boolean z8 = i11 == 24;
        Objects.requireNonNull(U8, "month");
        Objects.requireNonNull(h02, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        if (i9 < -28 || i9 > 31 || i9 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z8 && !h02.equals(l.f13174g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (h02.c0() != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(U8, i9, s5, h02, z8, dVar, h03, h04, h05);
    }

    public final b a(int i9) {
        j$.time.h m02;
        n nVar = this.f13250a;
        DayOfWeek dayOfWeek = this.f13252c;
        byte b9 = this.f13251b;
        if (b9 < 0) {
            s.f13071d.getClass();
            m02 = j$.time.h.m0(i9, nVar, nVar.C(s.c0(i9)) + 1 + b9);
            if (dayOfWeek != null) {
                m02 = m02.j(new m(dayOfWeek.q(), 1));
            }
        } else {
            m02 = j$.time.h.m0(i9, nVar, b9);
            if (dayOfWeek != null) {
                m02 = m02.j(new m(dayOfWeek.q(), 0));
            }
        }
        if (this.f13254e) {
            m02 = m02.q0(1L);
        }
        LocalDateTime k02 = LocalDateTime.k0(m02, this.f13253d);
        int i10 = c.f13248a[this.f13255f.ordinal()];
        ZoneOffset zoneOffset = this.f13257h;
        if (i10 == 1) {
            k02 = k02.n0(zoneOffset.e0() - ZoneOffset.UTC.e0());
        } else if (i10 == 2) {
            k02 = k02.n0(zoneOffset.e0() - this.f13256g.e0());
        }
        return new b(k02, zoneOffset, this.f13258i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f13250a == eVar.f13250a && this.f13251b == eVar.f13251b && this.f13252c == eVar.f13252c && this.f13255f == eVar.f13255f && this.f13253d.equals(eVar.f13253d) && this.f13254e == eVar.f13254e && this.f13256g.equals(eVar.f13256g) && this.f13257h.equals(eVar.f13257h) && this.f13258i.equals(eVar.f13258i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int p02 = ((this.f13253d.p0() + (this.f13254e ? 1 : 0)) << 15) + (this.f13250a.ordinal() << 11) + ((this.f13251b + 32) << 5);
        DayOfWeek dayOfWeek = this.f13252c;
        return ((this.f13256g.hashCode() ^ (this.f13255f.ordinal() + (p02 + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.f13257h.hashCode()) ^ this.f13258i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        ZoneOffset zoneOffset = this.f13257h;
        ZoneOffset zoneOffset2 = this.f13258i;
        sb.append(zoneOffset.compareTo(zoneOffset2) > 0 ? "Gap " : "Overlap ");
        sb.append(zoneOffset);
        sb.append(" to ");
        sb.append(zoneOffset2);
        sb.append(", ");
        n nVar = this.f13250a;
        byte b9 = this.f13251b;
        DayOfWeek dayOfWeek = this.f13252c;
        if (dayOfWeek == null) {
            sb.append(nVar.name());
            sb.append(' ');
            sb.append((int) b9);
        } else if (b9 == -1) {
            sb.append(dayOfWeek.name());
            sb.append(" on or before last day of ");
            sb.append(nVar.name());
        } else if (b9 < 0) {
            sb.append(dayOfWeek.name());
            sb.append(" on or before last day minus ");
            sb.append((-b9) - 1);
            sb.append(" of ");
            sb.append(nVar.name());
        } else {
            sb.append(dayOfWeek.name());
            sb.append(" on or after ");
            sb.append(nVar.name());
            sb.append(' ');
            sb.append((int) b9);
        }
        sb.append(" at ");
        sb.append(this.f13254e ? "24:00" : this.f13253d.toString());
        sb.append(StringUtils.SPACE);
        sb.append(this.f13255f);
        sb.append(", standard offset ");
        sb.append(this.f13256g);
        sb.append(']');
        return sb.toString();
    }
}
