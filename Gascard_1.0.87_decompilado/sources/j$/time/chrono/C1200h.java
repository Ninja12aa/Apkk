package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* renamed from: j$.time.chrono.h, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1200h implements j$.time.temporal.p, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f10536e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* renamed from: a, reason: collision with root package name */
    public final l f10537a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10538b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10539c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10540d;

    static {
        j$.com.android.tools.r8.a.m(new Object[]{j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS});
    }

    public C1200h(l lVar, int i6, int i7, int i8) {
        this.f10537a = lVar;
        this.f10538b = i6;
        this.f10539c = i7;
        this.f10540d = i8;
    }

    public final String toString() {
        if (this.f10538b == 0 && this.f10539c == 0 && this.f10540d == 0) {
            return this.f10537a.toString() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10537a.toString());
        sb.append(" P");
        int i6 = this.f10538b;
        if (i6 != 0) {
            sb.append(i6);
            sb.append('Y');
        }
        int i7 = this.f10539c;
        if (i7 != 0) {
            sb.append(i7);
            sb.append('M');
        }
        int i8 = this.f10540d;
        if (i8 != 0) {
            sb.append(i8);
            sb.append('D');
        }
        return sb.toString();
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.m s(j$.time.temporal.m mVar) {
        l lVar = (l) mVar.b(j$.time.temporal.r.f10710b);
        if (lVar == null || this.f10537a.equals(lVar)) {
            if (this.f10539c != 0) {
                j$.time.temporal.u y2 = this.f10537a.y(j$.time.temporal.a.MONTH_OF_YEAR);
                long j = (y2.f10716a == y2.f10717b && y2.f10718c == y2.f10719d && y2.d()) ? (y2.f10719d - y2.f10716a) + 1 : -1L;
                if (j > 0) {
                    mVar = mVar.d((this.f10538b * j) + this.f10539c, j$.time.temporal.b.MONTHS);
                } else {
                    int i6 = this.f10538b;
                    if (i6 != 0) {
                        mVar = mVar.d(i6, j$.time.temporal.b.YEARS);
                    }
                    mVar = mVar.d(this.f10539c, j$.time.temporal.b.MONTHS);
                }
            } else {
                int i7 = this.f10538b;
                if (i7 != 0) {
                    mVar = mVar.d(i7, j$.time.temporal.b.YEARS);
                }
            }
            int i8 = this.f10540d;
            return i8 != 0 ? mVar.d(i8, j$.time.temporal.b.DAYS) : mVar;
        }
        throw new RuntimeException("Chronology mismatch, expected: " + this.f10537a.q() + ", actual: " + lVar.q());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1200h) {
            C1200h c1200h = (C1200h) obj;
            if (this.f10538b == c1200h.f10538b && this.f10539c == c1200h.f10539c && this.f10540d == c1200h.f10540d && this.f10537a.equals(c1200h.f10537a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Integer.rotateLeft(this.f10540d, 16) + (Integer.rotateLeft(this.f10539c, 8) + this.f10538b)) ^ this.f10537a.hashCode();
    }

    public Object writeReplace() {
        return new E((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
