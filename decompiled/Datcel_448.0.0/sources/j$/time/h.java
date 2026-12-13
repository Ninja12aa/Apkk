package j$.time;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import j$.time.chrono.InterfaceC0837b;
import j$.time.chrono.InterfaceC0840e;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
public final class h implements Temporal, j$.time.temporal.l, InterfaceC0837b, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final h f13164d = l0(-999999999, 1, 1);

    /* renamed from: e, reason: collision with root package name */
    public static final h f13165e = l0(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* renamed from: a, reason: collision with root package name */
    private final int f13166a;

    /* renamed from: b, reason: collision with root package name */
    private final short f13167b;

    /* renamed from: c, reason: collision with root package name */
    private final short f13168c;

    @Override // j$.time.temporal.Temporal
    public final InterfaceC0837b e(long j9, TemporalUnit temporalUnit) {
        return d(-1L, (ChronoUnit) temporalUnit);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, chronoUnit).d(1L, chronoUnit) : d(-j9, chronoUnit);
    }

    static {
        l0(1970, 1, 1);
    }

    public static h m0(int i9, n nVar, int i10) {
        j$.time.temporal.a.YEAR.d0(i9);
        j$.time.temporal.a.DAY_OF_MONTH.d0(i10);
        return C(i9, nVar.q(), i10);
    }

    public static h l0(int i9, int i10, int i11) {
        j$.time.temporal.a.YEAR.d0(i9);
        j$.time.temporal.a.MONTH_OF_YEAR.d0(i10);
        j$.time.temporal.a.DAY_OF_MONTH.d0(i11);
        return C(i9, i10, i11);
    }

    public static h o0(int i9, int i10) {
        long j9 = i9;
        j$.time.temporal.a.YEAR.d0(j9);
        j$.time.temporal.a.DAY_OF_YEAR.d0(i10);
        j$.time.chrono.s.f13071d.getClass();
        boolean c02 = j$.time.chrono.s.c0(j9);
        if (i10 == 366 && !c02) {
            throw new c("Invalid date 'DayOfYear 366' as '" + i9 + "' is not a leap year");
        }
        n U8 = n.U(((i10 - 1) / 31) + 1);
        if (i10 > (U8.C(c02) + U8.s(c02)) - 1) {
            U8 = U8.V();
        }
        return new h(i9, U8.q(), (i10 - U8.s(c02)) + 1);
    }

    public static h n0(long j9) {
        long j10;
        j$.time.temporal.a.EPOCH_DAY.d0(j9);
        long j11 = 719468 + j9;
        if (j11 < 0) {
            long j12 = ((j9 + 719469) / 146097) - 1;
            j10 = j12 * 400;
            j11 += (-j12) * 146097;
        } else {
            j10 = 0;
        }
        long j13 = ((j11 * 400) + 591) / 146097;
        long j14 = j11 - ((j13 / 400) + (((j13 / 4) + (j13 * 365)) - (j13 / 100)));
        if (j14 < 0) {
            j13--;
            j14 = j11 - ((j13 / 400) + (((j13 / 4) + (365 * j13)) - (j13 / 100)));
        }
        int i9 = (int) j14;
        int i10 = ((i9 * 5) + 2) / 153;
        return new h(j$.time.temporal.a.YEAR.c0(j13 + j10 + (i10 / 10)), ((i10 + 2) % 12) + 1, (i9 - (((i10 * 306) + 5) / 10)) + 1);
    }

    public static h K(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        h hVar = (h) temporalAccessor.a(j$.time.temporal.q.b());
        if (hVar != null) {
            return hVar;
        }
        throw new c("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private static h C(int i9, int i10, int i11) {
        int i12 = 28;
        if (i11 > 28) {
            if (i10 != 2) {
                i12 = (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) ? 30 : 31;
            } else {
                j$.time.chrono.s.f13071d.getClass();
                if (j$.time.chrono.s.c0(i9)) {
                    i12 = 29;
                }
            }
            if (i11 > i12) {
                if (i11 == 29) {
                    throw new c("Invalid date 'February 29' as '" + i9 + "' is not a leap year");
                }
                throw new c("Invalid date '" + n.U(i10).name() + StringUtils.SPACE + i11 + "'");
            }
        }
        return new h(i9, i10, i11);
    }

    private static h u0(int i9, int i10, int i11) {
        if (i10 == 2) {
            j$.time.chrono.s.f13071d.getClass();
            i11 = Math.min(i11, j$.time.chrono.s.c0((long) i9) ? 29 : 28);
        } else if (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) {
            i11 = Math.min(i11, 30);
        }
        return new h(i9, i10, i11);
    }

    private h(int i9, int i10, int i11) {
        this.f13166a = i9;
        this.f13167b = (short) i10;
        this.f13168c = (short) i11;
    }

    public static h k0(b bVar) {
        Instant V4 = Instant.V(System.currentTimeMillis());
        ZoneId a2 = bVar.a();
        Objects.requireNonNull(V4, "instant");
        Objects.requireNonNull(a2, "zone");
        return n0(Math.floorDiv(V4.K() + a2.C().d(V4).e0(), 86400));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        if (!aVar.V()) {
            throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
        int i9 = g.f13162a[aVar.ordinal()];
        if (i9 == 1) {
            return j$.time.temporal.t.j(1L, i0());
        }
        if (i9 == 2) {
            return j$.time.temporal.t.j(1L, h0() ? 366 : 365);
        }
        if (i9 != 3) {
            return i9 != 4 ? ((j$.time.temporal.a) pVar).C() : this.f13166a <= 0 ? j$.time.temporal.t.j(1L, 1000000000L) : j$.time.temporal.t.j(1L, 999999999L);
        }
        return j$.time.temporal.t.j(1L, (n.U(this.f13167b) != n.FEBRUARY || h0()) ? 5L : 4L);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return U(pVar);
        }
        return super.i(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.EPOCH_DAY) {
                return w();
            }
            if (pVar == j$.time.temporal.a.PROLEPTIC_MONTH) {
                return e0();
            }
            return U(pVar);
        }
        return pVar.s(this);
    }

    private int U(j$.time.temporal.p pVar) {
        int i9;
        int i10 = g.f13162a[((j$.time.temporal.a) pVar).ordinal()];
        short s5 = this.f13168c;
        int i11 = this.f13166a;
        switch (i10) {
            case 1:
                return s5;
            case 2:
                return c0();
            case 3:
                i9 = (s5 - 1) / 7;
                break;
            case 4:
                return i11 >= 1 ? i11 : 1 - i11;
            case 5:
                return Y().q();
            case 6:
                i9 = (s5 - 1) % 7;
                break;
            case 7:
                return ((c0() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.s("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return ((c0() - 1) / 7) + 1;
            case 10:
                return this.f13167b;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                throw new j$.time.temporal.s("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return i11;
            case 13:
                return i11 >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
        return i9 + 1;
    }

    private long e0() {
        return ((this.f13166a * 12) + this.f13167b) - 1;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final j$.time.chrono.l h() {
        return j$.time.chrono.s.f13071d;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final j$.time.chrono.m v() {
        return this.f13166a >= 1 ? j$.time.chrono.t.CE : j$.time.chrono.t.BCE;
    }

    public final int f0() {
        return this.f13166a;
    }

    public final int d0() {
        return this.f13167b;
    }

    public final int c0() {
        return (n.U(this.f13167b).s(h0()) + this.f13168c) - 1;
    }

    public final int V() {
        return this.f13168c;
    }

    public final DayOfWeek Y() {
        return DayOfWeek.s(((int) Math.floorMod(w() + 3, 7)) + 1);
    }

    public final boolean h0() {
        j$.time.chrono.s sVar = j$.time.chrono.s.f13071d;
        long j9 = this.f13166a;
        sVar.getClass();
        return j$.time.chrono.s.c0(j9);
    }

    public final int i0() {
        short s5 = this.f13167b;
        return s5 != 2 ? (s5 == 4 || s5 == 6 || s5 == 9 || s5 == 11) ? 30 : 31 : h0() ? 29 : 28;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    /* renamed from: w0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final h m(j$.time.temporal.l lVar) {
        if (lVar instanceof h) {
            return (h) lVar;
        }
        return (h) lVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final h b(long j9, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (h) pVar.q(this, j9);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.d0(j9);
        int i9 = g.f13162a[aVar.ordinal()];
        short s5 = this.f13168c;
        short s9 = this.f13167b;
        int i10 = this.f13166a;
        switch (i9) {
            case 1:
                int i11 = (int) j9;
                if (s5 != i11) {
                    return l0(i10, s9, i11);
                }
                return this;
            case 2:
                return x0((int) j9);
            case 3:
                return s0(j9 - g(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (i10 < 1) {
                    j9 = 1 - j9;
                }
                return y0((int) j9);
            case 5:
                return q0(j9 - Y().q());
            case 6:
                return q0(j9 - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return q0(j9 - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return n0(j9);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return s0(j9 - g(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i12 = (int) j9;
                if (s9 != i12) {
                    j$.time.temporal.a.MONTH_OF_YEAR.d0(i12);
                    return u0(i10, i12, s5);
                }
                return this;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return r0(j9 - e0());
            case 12:
                return y0((int) j9);
            case 13:
                if (g(j$.time.temporal.a.ERA) != j9) {
                    return y0(1 - i10);
                }
                return this;
            default:
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
    }

    public final h y0(int i9) {
        if (this.f13166a == i9) {
            return this;
        }
        j$.time.temporal.a.YEAR.d0(i9);
        return u0(i9, this.f13167b, this.f13168c);
    }

    public final h x0(int i9) {
        return c0() == i9 ? this : o0(this.f13166a, i9);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final InterfaceC0837b O(j$.time.temporal.o oVar) {
        if (oVar instanceof t) {
            return r0(((t) oVar).d()).q0(r4.a());
        }
        Objects.requireNonNull(oVar, "amountToAdd");
        return (h) oVar.q(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public final h d(long j9, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (h) temporalUnit.q(this, j9);
        }
        switch (g.f13163b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return q0(j9);
            case 2:
                return s0(j9);
            case 3:
                return r0(j9);
            case 4:
                return t0(j9);
            case 5:
                return t0(Math.multiplyExact(j9, 10));
            case 6:
                return t0(Math.multiplyExact(j9, 100));
            case 7:
                return t0(Math.multiplyExact(j9, PipesIterator.DEFAULT_QUEUE_SIZE));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return b(Math.addExact(g(aVar), j9), aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    public final h t0(long j9) {
        return j9 == 0 ? this : u0(j$.time.temporal.a.YEAR.c0(this.f13166a + j9), this.f13167b, this.f13168c);
    }

    public final h r0(long j9) {
        if (j9 == 0) {
            return this;
        }
        long j10 = (this.f13166a * 12) + (this.f13167b - 1) + j9;
        long j11 = 12;
        return u0(j$.time.temporal.a.YEAR.c0(Math.floorDiv(j10, j11)), ((int) Math.floorMod(j10, j11)) + 1, this.f13168c);
    }

    public final h s0(long j9) {
        return q0(Math.multiplyExact(j9, 7));
    }

    public final h q0(long j9) {
        if (j9 == 0) {
            return this;
        }
        long j10 = this.f13168c + j9;
        if (j10 > 0) {
            short s5 = this.f13167b;
            int i9 = this.f13166a;
            if (j10 <= 28) {
                return new h(i9, s5, (int) j10);
            }
            if (j10 <= 59) {
                long i02 = i0();
                if (j10 <= i02) {
                    return new h(i9, s5, (int) j10);
                }
                if (s5 < 12) {
                    return new h(i9, s5 + 1, (int) (j10 - i02));
                }
                int i10 = i9 + 1;
                j$.time.temporal.a.YEAR.d0(i10);
                return new h(i10, 1, (int) (j10 - i02));
            }
        }
        return n0(Math.addExact(w(), j9));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        return rVar == j$.time.temporal.q.b() ? this : super.a(rVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        h K8 = K(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, K8);
        }
        switch (g.f13163b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return K8.w() - w();
            case 2:
                return (K8.w() - w()) / 7;
            case 3:
                return j0(K8);
            case 4:
                return j0(K8) / 12;
            case 5:
                return j0(K8) / 120;
            case 6:
                return j0(K8) / 1200;
            case 7:
                return j0(K8) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return K8.g(aVar) - g(aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    private long j0(h hVar) {
        return (((hVar.e0() * 32) + hVar.f13168c) - ((e0() * 32) + this.f13168c)) / 32;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final InterfaceC0840e L(l lVar) {
        return LocalDateTime.k0(this, lVar);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final long w() {
        long j9 = this.f13166a;
        long j10 = this.f13167b;
        long j11 = 365 * j9;
        long j12 = (((367 * j10) - 362) / 12) + (j9 >= 0 ? ((j9 + 399) / 400) + (((3 + j9) / 4) - ((99 + j9) / 100)) + j11 : j11 - ((j9 / (-400)) + ((j9 / (-4)) - (j9 / (-100))))) + (this.f13168c - 1);
        if (j10 > 2) {
            j12 = !h0() ? j12 - 2 : j12 - 1;
        }
        return j12 - 719528;
    }

    @Override // j$.time.chrono.InterfaceC0837b, java.lang.Comparable
    /* renamed from: X */
    public final int compareTo(InterfaceC0837b interfaceC0837b) {
        if (interfaceC0837b instanceof h) {
            return s((h) interfaceC0837b);
        }
        return super.compareTo(interfaceC0837b);
    }

    final int s(h hVar) {
        int i9 = this.f13166a - hVar.f13166a;
        if (i9 != 0) {
            return i9;
        }
        int i10 = this.f13167b - hVar.f13167b;
        return i10 == 0 ? this.f13168c - hVar.f13168c : i10;
    }

    public final boolean g0(InterfaceC0837b interfaceC0837b) {
        return interfaceC0837b instanceof h ? s((h) interfaceC0837b) < 0 : w() < interfaceC0837b.w();
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && s((h) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final int hashCode() {
        int i9 = this.f13166a;
        return (((i9 << 11) + (this.f13167b << 6)) + this.f13168c) ^ (i9 & (-2048));
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final String toString() {
        int i9 = this.f13166a;
        int abs = Math.abs(i9);
        StringBuilder sb = new StringBuilder(10);
        if (abs >= 1000) {
            if (i9 > 9999) {
                sb.append('+');
            }
            sb.append(i9);
        } else if (i9 < 0) {
            sb.append(i9 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i9 + PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
            sb.deleteCharAt(0);
        }
        short s5 = this.f13167b;
        sb.append(s5 < 10 ? "-0" : "-");
        sb.append((int) s5);
        short s9 = this.f13168c;
        sb.append(s9 < 10 ? "-0" : "-");
        sb.append((int) s9);
        return sb.toString();
    }

    private Object writeReplace() {
        return new u((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void z0(DataOutput dataOutput) {
        dataOutput.writeInt(this.f13166a);
        dataOutput.writeByte(this.f13167b);
        dataOutput.writeByte(this.f13168c);
    }
}
