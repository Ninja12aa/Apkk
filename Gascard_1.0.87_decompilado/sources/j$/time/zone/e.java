package j$.time.zone;

import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.time.DayOfWeek;
import j$.time.ZoneOffset;
import j$.time.k;
import j$.time.m;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* renamed from: a, reason: collision with root package name */
    public final m f10740a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f10741b;

    /* renamed from: c, reason: collision with root package name */
    public final DayOfWeek f10742c;

    /* renamed from: d, reason: collision with root package name */
    public final k f10743d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f10744e;

    /* renamed from: f, reason: collision with root package name */
    public final d f10745f;

    /* renamed from: g, reason: collision with root package name */
    public final ZoneOffset f10746g;

    /* renamed from: h, reason: collision with root package name */
    public final ZoneOffset f10747h;

    /* renamed from: i, reason: collision with root package name */
    public final ZoneOffset f10748i;

    public e(m mVar, int i6, DayOfWeek dayOfWeek, k kVar, boolean z3, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f10740a = mVar;
        this.f10741b = (byte) i6;
        this.f10742c = dayOfWeek;
        this.f10743d = kVar;
        this.f10744e = z3;
        this.f10745f = dVar;
        this.f10746g = zoneOffset;
        this.f10747h = zoneOffset2;
        this.f10748i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        int e02 = this.f10744e ? 86400 : this.f10743d.e0();
        int i6 = this.f10746g.f10512b;
        int i7 = this.f10747h.f10512b - i6;
        int i8 = this.f10748i.f10512b - i6;
        byte b6 = e02 % 3600 == 0 ? this.f10744e ? (byte) 24 : this.f10743d.f10666a : (byte) 31;
        int i9 = i6 % 900 == 0 ? (i6 / 900) + RecognitionOptions.ITF : 255;
        int i10 = (i7 == 0 || i7 == 1800 || i7 == 3600) ? i7 / 1800 : 3;
        int i11 = (i8 == 0 || i8 == 1800 || i8 == 3600) ? i8 / 1800 : 3;
        DayOfWeek dayOfWeek = this.f10742c;
        dataOutput.writeInt((this.f10740a.getValue() << 28) + ((this.f10741b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.getValue()) << 19) + (b6 << 14) + (this.f10745f.ordinal() << 12) + (i9 << 4) + (i10 << 2) + i11);
        if (b6 == 31) {
            dataOutput.writeInt(e02);
        }
        if (i9 == 255) {
            dataOutput.writeInt(i6);
        }
        if (i10 == 3) {
            dataOutput.writeInt(this.f10747h.f10512b);
        }
        if (i11 == 3) {
            dataOutput.writeInt(this.f10748i.f10512b);
        }
    }

    public static e a(DataInput dataInput) {
        d dVar;
        k kVar;
        int i6;
        int i7;
        int readInt = dataInput.readInt();
        m I4 = m.I(readInt >>> 28);
        int i8 = ((264241152 & readInt) >>> 22) - 32;
        int i9 = (3670016 & readInt) >>> 19;
        DayOfWeek s6 = i9 == 0 ? null : DayOfWeek.s(i9);
        int i10 = (507904 & readInt) >>> 14;
        d dVar2 = d.values()[(readInt & 12288) >>> 12];
        int i11 = (readInt & 4080) >>> 4;
        int i12 = (readInt & 12) >>> 2;
        int i13 = readInt & 3;
        if (i10 == 31) {
            long readInt2 = dataInput.readInt();
            k kVar2 = k.f10662e;
            j$.time.temporal.a.SECOND_OF_DAY.X(readInt2);
            int i14 = (int) (readInt2 / 3600);
            long j = readInt2 - (i14 * 3600);
            dVar = dVar2;
            kVar = k.A(i14, (int) (j / 60), (int) (j - (r14 * 60)), 0);
        } else {
            dVar = dVar2;
            int i15 = i10 % 24;
            k kVar3 = k.f10662e;
            j$.time.temporal.a.HOUR_OF_DAY.X(i15);
            kVar = k.f10665h[i15];
        }
        ZoneOffset Y6 = ZoneOffset.Y(i11 == 255 ? dataInput.readInt() : (i11 - 128) * 900);
        if (i12 == 3) {
            i6 = dataInput.readInt();
        } else {
            i6 = (i12 * 1800) + Y6.f10512b;
        }
        ZoneOffset Y7 = ZoneOffset.Y(i6);
        if (i13 == 3) {
            i7 = dataInput.readInt();
        } else {
            i7 = (i13 * 1800) + Y6.f10512b;
        }
        ZoneOffset Y8 = ZoneOffset.Y(i7);
        boolean z3 = i10 == 24;
        Objects.requireNonNull(I4, "month");
        Objects.requireNonNull(kVar, "time");
        d dVar3 = dVar;
        Objects.requireNonNull(dVar3, "timeDefnition");
        if (i8 < -28 || i8 > 31 || i8 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z3 && !kVar.equals(k.f10664g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (kVar.f10669d != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(I4, i8, s6, kVar, z3, dVar3, Y6, Y7, Y8);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f10740a == eVar.f10740a && this.f10741b == eVar.f10741b && this.f10742c == eVar.f10742c && this.f10745f == eVar.f10745f && this.f10743d.equals(eVar.f10743d) && this.f10744e == eVar.f10744e && this.f10746g.equals(eVar.f10746g) && this.f10747h.equals(eVar.f10747h) && this.f10748i.equals(eVar.f10748i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int e02 = ((this.f10743d.e0() + (this.f10744e ? 1 : 0)) << 15) + (this.f10740a.ordinal() << 11) + ((this.f10741b + 32) << 5);
        DayOfWeek dayOfWeek = this.f10742c;
        return ((this.f10746g.f10512b ^ (this.f10745f.ordinal() + (e02 + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.f10747h.f10512b) ^ this.f10748i.f10512b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        sb.append(this.f10748i.f10512b - this.f10747h.f10512b > 0 ? "Gap " : "Overlap ");
        sb.append(this.f10747h);
        sb.append(" to ");
        sb.append(this.f10748i);
        sb.append(", ");
        DayOfWeek dayOfWeek = this.f10742c;
        if (dayOfWeek != null) {
            byte b6 = this.f10741b;
            if (b6 == -1) {
                sb.append(dayOfWeek.name());
                sb.append(" on or before last day of ");
                sb.append(this.f10740a.name());
            } else if (b6 < 0) {
                sb.append(dayOfWeek.name());
                sb.append(" on or before last day minus ");
                sb.append((-this.f10741b) - 1);
                sb.append(" of ");
                sb.append(this.f10740a.name());
            } else {
                sb.append(dayOfWeek.name());
                sb.append(" on or after ");
                sb.append(this.f10740a.name());
                sb.append(' ');
                sb.append((int) this.f10741b);
            }
        } else {
            sb.append(this.f10740a.name());
            sb.append(' ');
            sb.append((int) this.f10741b);
        }
        sb.append(" at ");
        sb.append(this.f10744e ? "24:00" : this.f10743d.toString());
        sb.append(" ");
        sb.append(this.f10745f);
        sb.append(", standard offset ");
        sb.append(this.f10746g);
        sb.append(']');
        return sb.toString();
    }
}
