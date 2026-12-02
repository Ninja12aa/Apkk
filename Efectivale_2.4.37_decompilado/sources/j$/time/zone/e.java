package j$.time.zone;

import com.onesignal.influence.OSInfluenceConstants;
import j$.time.ZoneOffset;
import j$.time.j;
import j$.time.l;
import j$.util.Objects;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* renamed from: a, reason: collision with root package name */
    public final l f12340a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f12341b;

    /* renamed from: c, reason: collision with root package name */
    public final j$.time.c f12342c;

    /* renamed from: d, reason: collision with root package name */
    public final j f12343d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12344e;

    /* renamed from: f, reason: collision with root package name */
    public final d f12345f;

    /* renamed from: g, reason: collision with root package name */
    public final ZoneOffset f12346g;

    /* renamed from: h, reason: collision with root package name */
    public final ZoneOffset f12347h;

    /* renamed from: i, reason: collision with root package name */
    public final ZoneOffset f12348i;

    public e(l lVar, int i6, j$.time.c cVar, j jVar, boolean z6, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f12340a = lVar;
        this.f12341b = (byte) i6;
        this.f12342c = cVar;
        this.f12343d = jVar;
        this.f12344e = z6;
        this.f12345f = dVar;
        this.f12346g = zoneOffset;
        this.f12347h = zoneOffset2;
        this.f12348i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        int N = this.f12344e ? 86400 : this.f12343d.N();
        int i6 = this.f12346g.f12132b;
        int i7 = this.f12347h.f12132b - i6;
        int i8 = this.f12348i.f12132b - i6;
        byte b7 = N % 3600 == 0 ? this.f12344e ? (byte) 24 : this.f12343d.f12263a : (byte) 31;
        int i9 = i6 % 900 == 0 ? (i6 / 900) + 128 : 255;
        int i10 = (i7 == 0 || i7 == 1800 || i7 == 3600) ? i7 / 1800 : 3;
        int i11 = (i8 == 0 || i8 == 1800 || i8 == 3600) ? i8 / 1800 : 3;
        j$.time.c cVar = this.f12342c;
        dataOutput.writeInt((this.f12340a.getValue() << 28) + ((this.f12341b + 32) << 22) + ((cVar == null ? 0 : cVar.getValue()) << 19) + (b7 << 14) + (this.f12345f.ordinal() << 12) + (i9 << 4) + (i10 << 2) + i11);
        if (b7 == 31) {
            dataOutput.writeInt(N);
        }
        if (i9 == 255) {
            dataOutput.writeInt(i6);
        }
        if (i10 == 3) {
            dataOutput.writeInt(this.f12347h.f12132b);
        }
        if (i11 == 3) {
            dataOutput.writeInt(this.f12348i.f12132b);
        }
    }

    public static e a(DataInput dataInput) {
        d dVar;
        j jVar;
        int i6;
        int i7;
        int readInt = dataInput.readInt();
        l E = l.E(readInt >>> 28);
        int i8 = ((264241152 & readInt) >>> 22) - 32;
        int i9 = (3670016 & readInt) >>> 19;
        j$.time.c B = i9 == 0 ? null : j$.time.c.B(i9);
        int i10 = (507904 & readInt) >>> 14;
        d dVar2 = d.values()[(readInt & 12288) >>> 12];
        int i11 = (readInt & 4080) >>> 4;
        int i12 = (readInt & 12) >>> 2;
        int i13 = readInt & 3;
        if (i10 == 31) {
            long readInt2 = dataInput.readInt();
            j jVar2 = j.f12259e;
            j$.time.temporal.a.SECOND_OF_DAY.r(readInt2);
            int i14 = (int) (readInt2 / 3600);
            long j6 = readInt2 - (i14 * 3600);
            dVar = dVar2;
            jVar = j.C(i14, (int) (j6 / 60), (int) (j6 - (r14 * 60)), 0);
        } else {
            dVar = dVar2;
            int i15 = i10 % 24;
            j jVar3 = j.f12259e;
            j$.time.temporal.a.HOUR_OF_DAY.r(i15);
            jVar = j.f12262h[i15];
        }
        ZoneOffset I = ZoneOffset.I(i11 == 255 ? dataInput.readInt() : (i11 - 128) * 900);
        if (i12 == 3) {
            i6 = dataInput.readInt();
        } else {
            i6 = (i12 * 1800) + I.f12132b;
        }
        ZoneOffset I2 = ZoneOffset.I(i6);
        if (i13 == 3) {
            i7 = dataInput.readInt();
        } else {
            i7 = (i13 * 1800) + I.f12132b;
        }
        ZoneOffset I3 = ZoneOffset.I(i7);
        boolean z6 = i10 == 24;
        Objects.requireNonNull(E, "month");
        Objects.requireNonNull(jVar, OSInfluenceConstants.TIME);
        d dVar3 = dVar;
        Objects.requireNonNull(dVar3, "timeDefnition");
        Objects.requireNonNull(I, "standardOffset");
        Objects.requireNonNull(I2, "offsetBefore");
        Objects.requireNonNull(I3, "offsetAfter");
        if (i8 < -28 || i8 > 31 || i8 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z6 && !jVar.equals(j.f12261g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (jVar.f12266d != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(E, i8, B, jVar, z6, dVar3, I, I2, I3);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f12340a == eVar.f12340a && this.f12341b == eVar.f12341b && this.f12342c == eVar.f12342c && this.f12345f == eVar.f12345f && this.f12343d.equals(eVar.f12343d) && this.f12344e == eVar.f12344e && this.f12346g.equals(eVar.f12346g) && this.f12347h.equals(eVar.f12347h) && this.f12348i.equals(eVar.f12348i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int N = ((this.f12343d.N() + (this.f12344e ? 1 : 0)) << 15) + (this.f12340a.ordinal() << 11) + ((this.f12341b + 32) << 5);
        j$.time.c cVar = this.f12342c;
        return ((this.f12346g.f12132b ^ (this.f12345f.ordinal() + (N + ((cVar == null ? 7 : cVar.ordinal()) << 2)))) ^ this.f12347h.f12132b) ^ this.f12348i.f12132b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        sb.append(this.f12348i.f12132b - this.f12347h.f12132b > 0 ? "Gap " : "Overlap ");
        sb.append(this.f12347h);
        sb.append(" to ");
        sb.append(this.f12348i);
        sb.append(", ");
        j$.time.c cVar = this.f12342c;
        if (cVar != null) {
            byte b7 = this.f12341b;
            if (b7 == -1) {
                sb.append(cVar.name());
                sb.append(" on or before last day of ");
                sb.append(this.f12340a.name());
            } else if (b7 < 0) {
                sb.append(cVar.name());
                sb.append(" on or before last day minus ");
                sb.append((-this.f12341b) - 1);
                sb.append(" of ");
                sb.append(this.f12340a.name());
            } else {
                sb.append(cVar.name());
                sb.append(" on or after ");
                sb.append(this.f12340a.name());
                sb.append(' ');
                sb.append((int) this.f12341b);
            }
        } else {
            sb.append(this.f12340a.name());
            sb.append(' ');
            sb.append((int) this.f12341b);
        }
        sb.append(" at ");
        sb.append(this.f12344e ? "24:00" : this.f12343d.toString());
        sb.append(" ");
        sb.append(this.f12345f);
        sb.append(", standard offset ");
        sb.append(this.f12346g);
        sb.append(']');
        return sb.toString();
    }
}
