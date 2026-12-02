package j$.time;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class w implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10724c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    /* renamed from: a, reason: collision with root package name */
    public final int f10725a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10726b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        w wVar = (w) obj;
        int i6 = this.f10725a - wVar.f10725a;
        return i6 == 0 ? this.f10726b - wVar.f10726b : i6;
    }

    static {
        j$.time.format.o oVar = new j$.time.format.o();
        oVar.h(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.y.EXCEEDS_PAD);
        oVar.c('-');
        oVar.g(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        oVar.l(Locale.getDefault(), j$.time.format.x.SMART, null);
    }

    public w(int i6, int i7) {
        this.f10725a = i6;
        this.f10726b = i7;
    }

    public final w P(int i6, int i7) {
        return (this.f10725a == i6 && this.f10726b == i7) ? this : new w(i6, i7);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.MONTH_OF_YEAR || qVar == j$.time.temporal.a.PROLEPTIC_MONTH || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA : qVar != null && qVar.s(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.f(1L, this.f10725a <= 0 ? 1000000000L : 999999999L);
        }
        return super.l(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        return l(qVar).a(i(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        int i6;
        if (qVar instanceof j$.time.temporal.a) {
            int i7 = v.f10722a[((j$.time.temporal.a) qVar).ordinal()];
            if (i7 == 1) {
                i6 = this.f10726b;
            } else {
                if (i7 == 2) {
                    return s();
                }
                if (i7 == 3) {
                    int i8 = this.f10725a;
                    if (i8 < 1) {
                        i8 = 1 - i8;
                    }
                    return i8;
                }
                if (i7 != 4) {
                    if (i7 == 5) {
                        return this.f10725a < 1 ? 0 : 1;
                    }
                    throw new RuntimeException(c.a("Unsupported field: ", qVar));
                }
                i6 = this.f10725a;
            }
            return i6;
        }
        return qVar.P(this);
    }

    public final long s() {
        return ((this.f10725a * 12) + this.f10726b) - 1;
    }

    @Override // j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(g gVar) {
        return (w) gVar.e(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final w c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.X(j);
            int i6 = v.f10722a[aVar.ordinal()];
            if (i6 == 1) {
                int i7 = (int) j;
                j$.time.temporal.a.MONTH_OF_YEAR.X(i7);
                return P(this.f10725a, i7);
            }
            if (i6 == 2) {
                return F(j - s());
            }
            if (i6 == 3) {
                if (this.f10725a < 1) {
                    j = 1 - j;
                }
                int i8 = (int) j;
                j$.time.temporal.a.YEAR.X(i8);
                return P(i8, this.f10726b);
            }
            if (i6 == 4) {
                int i9 = (int) j;
                j$.time.temporal.a.YEAR.X(i9);
                return P(i9, this.f10726b);
            }
            if (i6 != 5) {
                throw new RuntimeException(c.a("Unsupported field: ", qVar));
            }
            if (i(j$.time.temporal.a.ERA) == j) {
                return this;
            }
            int i10 = 1 - this.f10725a;
            j$.time.temporal.a.YEAR.X(i10);
            return P(i10, this.f10726b);
        }
        return (w) qVar.V(this, j);
    }

    @Override // j$.time.temporal.m
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final w d(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            switch (v.f10723b[((j$.time.temporal.b) sVar).ordinal()]) {
                case 1:
                    return F(j);
                case 2:
                    return I(j);
                case 3:
                    return I(Math.multiplyExact(j, 10));
                case 4:
                    return I(Math.multiplyExact(j, 100));
                case 5:
                    return I(Math.multiplyExact(j, 1000));
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return c(j$.com.android.tools.r8.a.a(i(aVar), j), aVar);
                default:
                    throw new RuntimeException("Unsupported unit: " + sVar);
            }
        }
        return (w) sVar.s(this, j);
    }

    public final w I(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return P(aVar.f10691b.a(this.f10725a + j, aVar), this.f10726b);
    }

    public final w F(long j) {
        if (j == 0) {
            return this;
        }
        long j6 = (this.f10725a * 12) + (this.f10726b - 1) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j7 = 12;
        return P(aVar.f10691b.a(Math.floorDiv(j6, j7), aVar), ((int) Math.floorMod(j6, j7)) + 1);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        if (hVar == j$.time.temporal.r.f10710b) {
            return j$.time.chrono.s.f10562c;
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.MONTHS;
        }
        return super.b(hVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m e(j$.time.temporal.m mVar) {
        if (!j$.time.chrono.l.r(mVar).equals(j$.time.chrono.s.f10562c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return mVar.c(s(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f10725a == wVar.f10725a && this.f10726b == wVar.f10726b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10725a ^ (this.f10726b << 27);
    }

    public final String toString() {
        int abs = Math.abs(this.f10725a);
        StringBuilder sb = new StringBuilder(9);
        if (abs < 1000) {
            int i6 = this.f10725a;
            if (i6 < 0) {
                sb.append(i6 - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i6 + ModuleDescriptor.MODULE_VERSION);
                sb.deleteCharAt(0);
            }
        } else {
            sb.append(this.f10725a);
        }
        sb.append(this.f10726b < 10 ? "-0" : "-");
        sb.append(this.f10726b);
        return sb.toString();
    }

    private Object writeReplace() {
        return new s((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
