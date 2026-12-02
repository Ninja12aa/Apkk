package j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class r implements j$.time.temporal.p, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final r f10681d = new r(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* renamed from: a, reason: collision with root package name */
    public final int f10682a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10683b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10684c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        j$.com.android.tools.r8.a.m(new Object[]{j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS});
    }

    public static r a(int i6, int i7, int i8) {
        if ((i6 | i7 | i8) == 0) {
            return f10681d;
        }
        return new r(i6, i7, i8);
    }

    public r(int i6, int i7, int i8) {
        this.f10682a = i6;
        this.f10683b = i7;
        this.f10684c = i8;
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.m s(j$.time.temporal.m mVar) {
        j$.time.chrono.l lVar = (j$.time.chrono.l) mVar.b(j$.time.temporal.r.f10710b);
        if (lVar == null || j$.time.chrono.s.f10562c.equals(lVar)) {
            int i6 = this.f10683b;
            if (i6 != 0) {
                long j = (this.f10682a * 12) + i6;
                if (j != 0) {
                    mVar = mVar.d(j, j$.time.temporal.b.MONTHS);
                }
            } else {
                int i7 = this.f10682a;
                if (i7 != 0) {
                    mVar = mVar.d(i7, j$.time.temporal.b.YEARS);
                }
            }
            int i8 = this.f10684c;
            return i8 != 0 ? mVar.d(i8, j$.time.temporal.b.DAYS) : mVar;
        }
        throw new RuntimeException("Chronology mismatch, expected: ISO, actual: " + lVar.q());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f10682a == rVar.f10682a && this.f10683b == rVar.f10683b && this.f10684c == rVar.f10684c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f10684c, 16) + Integer.rotateLeft(this.f10683b, 8) + this.f10682a;
    }

    public final String toString() {
        if (this == f10681d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i6 = this.f10682a;
        if (i6 != 0) {
            sb.append(i6);
            sb.append('Y');
        }
        int i7 = this.f10683b;
        if (i7 != 0) {
            sb.append(i7);
            sb.append('M');
        }
        int i8 = this.f10684c;
        if (i8 != 0) {
            sb.append(i8);
            sb.append('D');
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new s((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
