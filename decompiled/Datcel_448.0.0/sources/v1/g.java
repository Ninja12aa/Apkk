package v1;

import a1.AbstractC0350b;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.tika.fork.ForkServer;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f17066o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f17067p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n, reason: collision with root package name */
    public boolean f17068n;

    public static boolean e(C1521p c1521p, byte[] bArr) {
        if (c1521p.a() < bArr.length) {
            return false;
        }
        int i9 = c1521p.f17718b;
        byte[] bArr2 = new byte[bArr.length];
        c1521p.i(bArr2, 0, bArr.length);
        c1521p.J(i9);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // v1.h
    public final long b(C1521p c1521p) {
        byte[] bArr = c1521p.f17717a;
        return (this.f17077i * AbstractC0350b.m(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // v1.h
    public final boolean c(C1521p c1521p, long j9, l5.g gVar) {
        if (e(c1521p, f17066o)) {
            byte[] copyOf = Arrays.copyOf(c1521p.f17717a, c1521p.f17719c);
            int i9 = copyOf[9] & ForkServer.ERROR;
            ArrayList c3 = AbstractC0350b.c(copyOf);
            if (((C1372o) gVar.f14178b) == null) {
                C1371n c1371n = new C1371n();
                c1371n.l = AbstractC1341D.n("audio/ogg");
                c1371n.m = AbstractC1341D.n("audio/opus");
                c1371n.f16910E = i9;
                c1371n.f16911F = 48000;
                c1371n.f16933p = c3;
                gVar.f14178b = new C1372o(c1371n);
                return true;
            }
        } else {
            if (!e(c1521p, f17067p)) {
                AbstractC1506a.j((C1372o) gVar.f14178b);
                return false;
            }
            AbstractC1506a.j((C1372o) gVar.f14178b);
            if (!this.f17068n) {
                this.f17068n = true;
                c1521p.K(8);
                C1340C v9 = AbstractC0350b.v(AbstractC1451L.E((String[]) AbstractC0350b.y(c1521p, false, false).f17500a));
                if (v9 != null) {
                    C1371n a2 = ((C1372o) gVar.f14178b).a();
                    a2.f16930k = v9.b(((C1372o) gVar.f14178b).l);
                    gVar.f14178b = new C1372o(a2);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // v1.h
    public final void d(boolean z8) {
        super.d(z8);
        if (z8) {
            this.f17068n = false;
        }
    }
}
