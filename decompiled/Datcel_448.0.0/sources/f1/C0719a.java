package f1;

import a1.AbstractC0350b;
import a1.C0358j;
import a1.InterfaceC0359k;
import a1.n;
import a1.u;
import a1.w;
import org.apache.tika.fork.ForkServer;
import y0.C1521p;

/* renamed from: f1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0719a implements InterfaceC0359k {

    /* renamed from: a, reason: collision with root package name */
    public final w f11927a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11928b;

    /* renamed from: c, reason: collision with root package name */
    public final u f11929c = new u();

    public C0719a(w wVar, int i9) {
        this.f11927a = wVar;
        this.f11928b = i9;
    }

    public final long a(n nVar) {
        long j9;
        u uVar;
        w wVar;
        long j10;
        boolean d4;
        int e9;
        while (true) {
            long u6 = nVar.u();
            j9 = nVar.f8367c;
            long j11 = j9 - 6;
            uVar = this.f11929c;
            wVar = this.f11927a;
            if (u6 >= j11) {
                j10 = 6;
                break;
            }
            long u9 = nVar.u();
            byte[] bArr = new byte[2];
            nVar.t(bArr, 0, 2, false);
            int i9 = ((bArr[0] & ForkServer.ERROR) << 8) | (bArr[1] & ForkServer.ERROR);
            int i10 = this.f11928b;
            if (i9 != i10) {
                nVar.f8370f = 0;
                nVar.b((int) (u9 - nVar.f8368d), false);
                j10 = 6;
                d4 = false;
            } else {
                j10 = 6;
                C1521p c1521p = new C1521p(16);
                System.arraycopy(bArr, 0, c1521p.f17717a, 0, 2);
                byte[] bArr2 = c1521p.f17717a;
                int i11 = 0;
                for (int i12 = 2; i11 < 14 && (e9 = nVar.e(bArr2, i12 + i11, 14 - i11)) != -1; i12 = 2) {
                    i11 += e9;
                }
                c1521p.I(i11);
                nVar.f8370f = 0;
                nVar.b((int) (u9 - nVar.f8368d), false);
                d4 = AbstractC0350b.d(c1521p, wVar, i10, uVar);
            }
            if (d4) {
                break;
            }
            nVar.b(1, false);
        }
        if (nVar.u() < j9 - j10) {
            return uVar.f8384a;
        }
        nVar.b((int) (j9 - nVar.u()), false);
        return wVar.f8397j;
    }

    @Override // a1.InterfaceC0359k
    public final C0358j u(n nVar, long j9) {
        long j10 = nVar.f8368d;
        long a2 = a(nVar);
        long u6 = nVar.u();
        nVar.b(Math.max(6, this.f11927a.f8390c), false);
        long a4 = a(nVar);
        return (a2 > j9 || a4 <= j9) ? a4 <= j9 ? new C0358j(-2, a4, nVar.u()) : new C0358j(-1, a2, j10) : new C0358j(0, -9223372036854775807L, u6);
    }
}
