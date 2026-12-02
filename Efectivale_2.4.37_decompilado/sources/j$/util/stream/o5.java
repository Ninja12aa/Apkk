package j$.util.stream;

import java.util.function.IntFunction;
import okhttp3.internal.http2.Http2;

/* loaded from: classes2.dex */
public final class o5 extends x0 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f12751s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f12752t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(z0 z0Var, int i6, long j6, long j7) {
        super(z0Var, i6);
        this.f12751s = j6;
        this.f12752t = j7;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [j$.util.stream.b8, j$.util.i1] */
    @Override // j$.util.stream.a
    public final j$.util.i1 N0(a aVar, j$.util.i1 i1Var) {
        long l02 = aVar.l0(i1Var);
        if (l02 > 0 && i1Var.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            j$.util.z0 z0Var = (j$.util.z0) aVar.G0(i1Var);
            long j6 = this.f12751s;
            return new s7(z0Var, j6, u3.a0(j6, this.f12752t));
        }
        if (!z6.ORDERED.k(aVar.f12535m)) {
            j$.util.z0 z0Var2 = (j$.util.z0) aVar.G0(i1Var);
            long j7 = this.f12751s;
            long j8 = this.f12752t;
            if (j7 <= l02) {
                long j9 = l02 - j7;
                if (j8 >= 0) {
                    j9 = Math.min(j8, j9);
                }
                j8 = j9;
                j7 = 0;
            }
            return new b8(z0Var2, j7, j8);
        }
        return ((e2) new u5(this, aVar, i1Var, new f2(9), this.f12751s, this.f12752t).invoke()).spliterator();
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [j$.util.stream.b8, j$.util.i1] */
    @Override // j$.util.stream.a
    public final e2 M0(u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        long j6;
        long j7;
        long l02 = u3Var.l0(i1Var);
        if (l02 > 0 && i1Var.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            a aVar = (a) u3Var;
            while (aVar.f12534l > 0) {
                aVar = aVar.f12531i;
            }
            return u3.d0(u3Var, u3.Y(aVar.L0(), i1Var, this.f12751s, this.f12752t), true);
        }
        if (!z6.ORDERED.k(((a) u3Var).f12535m)) {
            j$.util.z0 z0Var = (j$.util.z0) u3Var.G0(i1Var);
            long j8 = this.f12751s;
            long j9 = this.f12752t;
            if (j8 <= l02) {
                long j10 = l02 - j8;
                j6 = j9 >= 0 ? Math.min(j9, j10) : j10;
                j7 = 0;
            } else {
                j6 = j9;
                j7 = j8;
            }
            return u3.d0(this, new b8(z0Var, j7, j6), true);
        }
        return (e2) new u5(this, u3Var, i1Var, intFunction, this.f12751s, this.f12752t).invoke();
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        return new n5(this, k5Var);
    }
}
