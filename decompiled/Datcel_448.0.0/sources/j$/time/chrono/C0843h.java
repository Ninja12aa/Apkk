package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

/* renamed from: j$.time.chrono.h, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0843h implements j$.time.temporal.o, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f13046e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* renamed from: a, reason: collision with root package name */
    private final l f13047a;

    /* renamed from: b, reason: collision with root package name */
    final int f13048b;

    /* renamed from: c, reason: collision with root package name */
    final int f13049c;

    /* renamed from: d, reason: collision with root package name */
    final int f13050d;

    static {
        j$.time.b.b(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    C0843h(l lVar, int i9, int i10, int i11) {
        this.f13047a = lVar;
        this.f13048b = i9;
        this.f13049c = i10;
        this.f13050d = i11;
    }

    public final String toString() {
        l lVar = this.f13047a;
        int i9 = this.f13050d;
        int i10 = this.f13049c;
        int i11 = this.f13048b;
        if (i11 == 0 && i10 == 0 && i9 == 0) {
            return lVar.toString() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lVar.toString());
        sb.append(" P");
        if (i11 != 0) {
            sb.append(i11);
            sb.append('Y');
        }
        if (i10 != 0) {
            sb.append(i10);
            sb.append('M');
        }
        if (i9 != 0) {
            sb.append(i9);
            sb.append('D');
        }
        return sb.toString();
    }

    @Override // j$.time.temporal.o
    public final Temporal q(Temporal temporal) {
        l lVar = (l) temporal.a(j$.time.temporal.q.a());
        l lVar2 = this.f13047a;
        if (lVar == null || lVar2.equals(lVar)) {
            int i9 = this.f13048b;
            int i10 = this.f13049c;
            if (i10 != 0) {
                j$.time.temporal.t W7 = lVar2.W(j$.time.temporal.a.MONTH_OF_YEAR);
                long d4 = (W7.g() && W7.h()) ? (W7.d() - W7.e()) + 1 : -1L;
                if (d4 > 0) {
                    temporal = temporal.d((i9 * d4) + i10, ChronoUnit.MONTHS);
                } else {
                    if (i9 != 0) {
                        temporal = temporal.d(i9, ChronoUnit.YEARS);
                    }
                    temporal = temporal.d(i10, ChronoUnit.MONTHS);
                }
            } else if (i9 != 0) {
                temporal = temporal.d(i9, ChronoUnit.YEARS);
            }
            int i11 = this.f13050d;
            return i11 != 0 ? temporal.d(i11, ChronoUnit.DAYS) : temporal;
        }
        throw new j$.time.c("Chronology mismatch, expected: " + lVar2.t() + ", actual: " + lVar.t());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0843h) {
            C0843h c0843h = (C0843h) obj;
            if (this.f13048b == c0843h.f13048b && this.f13049c == c0843h.f13049c && this.f13050d == c0843h.f13050d && this.f13047a.equals(c0843h.f13047a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13047a.hashCode() ^ (Integer.rotateLeft(this.f13050d, 16) + (Integer.rotateLeft(this.f13049c, 8) + this.f13048b));
    }

    protected Object writeReplace() {
        return new E((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeUTF(this.f13047a.t());
        objectOutput.writeInt(this.f13048b);
        objectOutput.writeInt(this.f13049c);
        objectOutput.writeInt(this.f13050d);
    }
}
