package j$.time.chrono;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes2.dex */
public final class q extends AbstractC0839d {
    private static final long serialVersionUID = -5207853542612002020L;

    /* renamed from: a, reason: collision with root package name */
    private final transient o f13066a;

    /* renamed from: b, reason: collision with root package name */
    private final transient int f13067b;

    /* renamed from: c, reason: collision with root package name */
    private final transient int f13068c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f13069d;

    static q d0(o oVar, int i9, int i10, int i11) {
        return new q(oVar, i9, i10, i11);
    }

    static q e0(o oVar, long j9) {
        return new q(oVar, j9);
    }

    private q(o oVar, int i9, int i10, int i11) {
        oVar.g0(i9, i10, i11);
        this.f13066a = oVar;
        this.f13067b = i9;
        this.f13068c = i10;
        this.f13069d = i11;
    }

    private q(o oVar, long j9) {
        int[] h02 = oVar.h0((int) j9);
        this.f13066a = oVar;
        this.f13067b = h02[0];
        this.f13068c = h02[1];
        this.f13069d = h02[2];
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final l h() {
        return this.f13066a;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final m v() {
        return r.AH;
    }

    public final int c0() {
        return this.f13066a.j0(this.f13067b);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        if (!f(pVar)) {
            throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i9 = p.f13065a[aVar.ordinal()];
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? this.f13066a.W(aVar) : j$.time.temporal.t.j(1L, 5L) : j$.time.temporal.t.j(1L, c0()) : j$.time.temporal.t.j(1L, r2.i0(this.f13067b, this.f13068c));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.s(this);
        }
        int i9 = p.f13065a[((j$.time.temporal.a) pVar).ordinal()];
        int i10 = this.f13068c;
        int i11 = this.f13069d;
        int i12 = this.f13067b;
        switch (i9) {
            case 1:
                return i11;
            case 2:
                return Y();
            case 3:
                return ((i11 - 1) / 7) + 1;
            case 4:
                return ((int) Math.floorMod(w() + 3, 7)) + 1;
            case 5:
                return ((i11 - 1) % 7) + 1;
            case 6:
                return ((Y() - 1) % 7) + 1;
            case 7:
                return w();
            case 8:
                return ((Y() - 1) / 7) + 1;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return i10;
            case 10:
                return ((i12 * 12) + i10) - 1;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return i12;
            case 12:
                return i12;
            case 13:
                return i12 <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final q b(long j9, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (q) super.b(j9, pVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        o oVar = this.f13066a;
        oVar.W(aVar).b(j9, aVar);
        int i9 = (int) j9;
        int i10 = p.f13065a[aVar.ordinal()];
        int i11 = this.f13069d;
        int i12 = this.f13068c;
        int i13 = this.f13067b;
        switch (i10) {
            case 1:
                return h0(i13, i12, i9);
            case 2:
                return K(Math.min(i9, c0()) - Y());
            case 3:
                return K((j9 - g(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return K(j9 - (((int) Math.floorMod(w() + 3, 7)) + 1));
            case 5:
                return K(j9 - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return K(j9 - g(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new q(oVar, j9);
            case 8:
                return K((j9 - g(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return h0(i13, i9, i11);
            case 10:
                return U(j9 - (((i13 * 12) + i12) - 1));
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (i13 < 1) {
                    i9 = 1 - i9;
                }
                return h0(i9, i12, i11);
            case 12:
                return h0(i9, i12, i11);
            case 13:
                return h0(1 - i13, i12, i11);
            default:
                throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
    }

    private q h0(int i9, int i10, int i11) {
        o oVar = this.f13066a;
        int i02 = oVar.i0(i9, i10);
        if (i11 > i02) {
            i11 = i02;
        }
        return new q(oVar, i9, i10, i11);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(j$.time.h hVar) {
        return (q) super.m(hVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final InterfaceC0837b m(j$.time.temporal.l lVar) {
        return (q) super.m(lVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final InterfaceC0837b O(j$.time.temporal.o oVar) {
        return (q) super.O(oVar);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final long w() {
        return this.f13066a.g0(this.f13067b, this.f13068c, this.f13069d);
    }

    private int Y() {
        return this.f13066a.f0(this.f13067b, this.f13068c) + this.f13069d;
    }

    @Override // j$.time.chrono.AbstractC0839d
    final InterfaceC0837b V(long j9) {
        return j9 == 0 ? this : h0(Math.addExact(this.f13067b, (int) j9), this.f13068c, this.f13069d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0839d
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final q U(long j9) {
        if (j9 == 0) {
            return this;
        }
        long j10 = (this.f13067b * 12) + (this.f13068c - 1) + j9;
        return h0(this.f13066a.d0(Math.floorDiv(j10, 12L)), ((int) Math.floorMod(j10, 12L)) + 1, this.f13069d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0839d
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final q K(long j9) {
        return new q(this.f13066a, w() + j9);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final InterfaceC0837b d(long j9, TemporalUnit temporalUnit) {
        return (q) super.d(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    public final Temporal d(long j9, TemporalUnit temporalUnit) {
        return (q) super.d(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final InterfaceC0837b e(long j9, TemporalUnit temporalUnit) {
        return (q) super.e(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return (q) super.e(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f13067b == qVar.f13067b && this.f13068c == qVar.f13068c && this.f13069d == qVar.f13069d && this.f13066a.equals(qVar.f13066a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final int hashCode() {
        this.f13066a.getClass();
        int i9 = this.f13067b;
        return (((i9 << 11) + (this.f13068c << 6)) + this.f13069d) ^ ((i9 & (-2048)) ^ 2100100019);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final InterfaceC0840e L(j$.time.l lVar) {
        return C0842g.C(this, lVar);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 6, this);
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeObject(this.f13066a);
        objectOutput.writeInt(i(j$.time.temporal.a.YEAR));
        objectOutput.writeByte(i(j$.time.temporal.a.MONTH_OF_YEAR));
        objectOutput.writeByte(i(j$.time.temporal.a.DAY_OF_MONTH));
    }
}
