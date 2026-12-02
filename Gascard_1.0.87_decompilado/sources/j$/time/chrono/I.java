package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class I extends AbstractC1196d {
    private static final long serialVersionUID = -8722293800195731463L;

    /* renamed from: a, reason: collision with root package name */
    public final transient j$.time.g f10528a;

    @Override // j$.time.chrono.InterfaceC1194b
    public final InterfaceC1197e L(j$.time.k kVar) {
        return new C1199g(this, kVar);
    }

    public I(j$.time.g gVar) {
        Objects.requireNonNull(gVar, "isoDate");
        this.f10528a = gVar;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final l f() {
        return G.f10526c;
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final int hashCode() {
        G.f10526c.getClass();
        return this.f10528a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final m N() {
        return P() >= 1 ? J.BE : J.BEFORE_BE;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        long j;
        if (qVar instanceof j$.time.temporal.a) {
            if (h(qVar)) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
                int i6 = H.f10527a[aVar.ordinal()];
                if (i6 == 1 || i6 == 2 || i6 == 3) {
                    return this.f10528a.l(qVar);
                }
                if (i6 != 4) {
                    return G.f10526c.y(aVar);
                }
                j$.time.temporal.u uVar = j$.time.temporal.a.YEAR.f10691b;
                if (P() <= 0) {
                    j = (-(uVar.f10716a + 543)) + 1;
                } else {
                    j = 543 + uVar.f10719d;
                }
                return j$.time.temporal.u.f(1L, j);
            }
            throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = H.f10527a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 4) {
                int P6 = P();
                if (P6 < 1) {
                    P6 = 1 - P6;
                }
                return P6;
            }
            if (i6 == 5) {
                return ((P() * 12) + this.f10528a.f10656b) - 1;
            }
            if (i6 == 6) {
                return P();
            }
            if (i6 != 7) {
                return this.f10528a.i(qVar);
            }
            return P() < 1 ? 0 : 1;
        }
        return qVar.P(this);
    }

    public final int P() {
        return this.f10528a.f10655a + 543;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r2 != 7) goto L20;
     */
    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final I c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (i(aVar) == j) {
                return this;
            }
            int[] iArr = H.f10527a;
            int i6 = iArr[aVar.ordinal()];
            if (i6 != 4) {
                if (i6 == 5) {
                    G.f10526c.y(aVar).b(j, aVar);
                    long P6 = P() * 12;
                    return X(this.f10528a.g0(j - ((P6 + r10.f10656b) - 1)));
                }
                if (i6 != 6) {
                }
            }
            int a6 = G.f10526c.y(aVar).a(j, aVar);
            int i7 = iArr[aVar.ordinal()];
            if (i7 == 4) {
                j$.time.g gVar = this.f10528a;
                if (P() < 1) {
                    a6 = 1 - a6;
                }
                return X(gVar.m0(a6 - 543));
            }
            if (i7 == 6) {
                return X(this.f10528a.m0(a6 - 543));
            }
            if (i7 == 7) {
                return X(this.f10528a.m0((-542) - P()));
            }
            return X(this.f10528a.c(j, qVar));
        }
        return (I) super.c(j, qVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(j$.time.g gVar) {
        return (I) super.m(gVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final InterfaceC1194b m(j$.time.temporal.n nVar) {
        return (I) super.m(nVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final InterfaceC1194b R(j$.time.temporal.p pVar) {
        return (I) super.R(pVar);
    }

    @Override // j$.time.chrono.AbstractC1196d
    public final InterfaceC1194b I(long j) {
        return X(this.f10528a.i0(j));
    }

    @Override // j$.time.chrono.AbstractC1196d
    public final InterfaceC1194b F(long j) {
        return X(this.f10528a.g0(j));
    }

    @Override // j$.time.chrono.AbstractC1196d
    public final InterfaceC1194b A(long j) {
        return X(this.f10528a.f0(j));
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final InterfaceC1194b d(long j, j$.time.temporal.s sVar) {
        return (I) super.d(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    public final j$.time.temporal.m d(long j, j$.time.temporal.s sVar) {
        return (I) super.d(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final InterfaceC1194b a(long j, j$.time.temporal.s sVar) {
        return (I) super.a(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return (I) super.a(j, sVar);
    }

    public final I X(j$.time.g gVar) {
        return gVar.equals(this.f10528a) ? this : new I(gVar);
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final long K() {
        return this.f10528a.K();
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I) {
            return this.f10528a.equals(((I) obj).f10528a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 8, this);
    }
}
