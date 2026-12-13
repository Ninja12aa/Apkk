package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class t implements j$.time.temporal.o, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final t f13190d = new t(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* renamed from: a, reason: collision with root package name */
    private final int f13191a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13192b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13193c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        b.b(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public static t b(int i9) {
        if (i9 == 0) {
            return f13190d;
        }
        return new t(0, 0, i9);
    }

    private t(int i9, int i10, int i11) {
        this.f13191a = i9;
        this.f13192b = i10;
        this.f13193c = i11;
    }

    public final int a() {
        return this.f13193c;
    }

    public final long d() {
        return (this.f13191a * 12) + this.f13192b;
    }

    @Override // j$.time.temporal.o
    public final Temporal q(Temporal temporal) {
        j$.time.chrono.l lVar = (j$.time.chrono.l) temporal.a(j$.time.temporal.q.a());
        if (lVar == null || j$.time.chrono.s.f13071d.equals(lVar)) {
            if (this.f13192b == 0) {
                int i9 = this.f13191a;
                if (i9 != 0) {
                    temporal = temporal.d(i9, ChronoUnit.YEARS);
                }
            } else {
                long d4 = d();
                if (d4 != 0) {
                    temporal = temporal.d(d4, ChronoUnit.MONTHS);
                }
            }
            int i10 = this.f13193c;
            return i10 != 0 ? temporal.d(i10, ChronoUnit.DAYS) : temporal;
        }
        throw new c("Chronology mismatch, expected: ISO, actual: " + lVar.t());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f13191a == tVar.f13191a && this.f13192b == tVar.f13192b && this.f13193c == tVar.f13193c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f13193c, 16) + Integer.rotateLeft(this.f13192b, 8) + this.f13191a;
    }

    public final String toString() {
        if (this == f13190d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i9 = this.f13191a;
        if (i9 != 0) {
            sb.append(i9);
            sb.append('Y');
        }
        int i10 = this.f13192b;
        if (i10 != 0) {
            sb.append(i10);
            sb.append('M');
        }
        int i11 = this.f13193c;
        if (i11 != 0) {
            sb.append(i11);
            sb.append('D');
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new u((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeInt(this.f13191a);
        objectOutput.writeInt(this.f13192b);
        objectOutput.writeInt(this.f13193c);
    }

    static t c(ObjectInput objectInput) {
        int readInt = objectInput.readInt();
        int readInt2 = objectInput.readInt();
        int readInt3 = objectInput.readInt();
        if ((readInt | readInt2 | readInt3) == 0) {
            return f13190d;
        }
        return new t(readInt, readInt2, readInt3);
    }
}
