package t1;

import L0.w;
import a1.B;
import a1.C0348A;
import java.math.RoundingMode;
import y0.AbstractC1527v;

/* renamed from: t1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1261b implements InterfaceC1265f {

    /* renamed from: a, reason: collision with root package name */
    public final long f16136a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16137b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16138c;

    /* renamed from: d, reason: collision with root package name */
    public final C0348A f16139d;

    public C1261b(long j9, long j10, long j11) {
        this.f16139d = new C0348A(new long[]{j10}, new long[]{0}, j9);
        this.f16136a = j10;
        this.f16137b = j11;
        int i9 = -2147483647;
        if (j9 == -9223372036854775807L) {
            this.f16138c = -2147483647;
            return;
        }
        long U8 = AbstractC1527v.U(j10 - j11, 8L, j9, RoundingMode.HALF_UP);
        if (U8 > 0 && U8 <= 2147483647L) {
            i9 = (int) U8;
        }
        this.f16138c = i9;
    }

    @Override // t1.InterfaceC1265f
    public final long b(long j9) {
        C0348A c0348a = this.f16139d;
        w wVar = c0348a.f8253b;
        if (wVar.f4273a == 0) {
            return -9223372036854775807L;
        }
        return wVar.i(AbstractC1527v.b(c0348a.f8252a, j9));
    }

    @Override // t1.InterfaceC1265f
    public final long c() {
        return this.f16137b;
    }

    @Override // t1.InterfaceC1265f
    public final long f() {
        return this.f16136a;
    }

    @Override // a1.C
    public final boolean g() {
        return this.f16139d.g();
    }

    @Override // a1.C
    public final B h(long j9) {
        return this.f16139d.h(j9);
    }

    @Override // t1.InterfaceC1265f
    public final int j() {
        return this.f16138c;
    }

    @Override // a1.C
    public final long k() {
        return this.f16139d.f8254c;
    }
}
