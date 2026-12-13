package q1;

import a1.K;
import androidx.lifecycle.G;
import j1.C0856a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p7.C1073K;
import q.C1124m;
import v0.C1340C;
import v0.InterfaceC1339B;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class c extends android.support.v4.media.session.b {

    /* renamed from: e, reason: collision with root package name */
    public final C1521p f15428e = new C1521p();

    /* renamed from: f, reason: collision with root package name */
    public final K f15429f = new K();

    /* renamed from: g, reason: collision with root package name */
    public C1526u f15430g;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r6 != r8) goto L14;
     */
    @Override // android.support.v4.media.session.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1340C j(C0856a c0856a, ByteBuffer byteBuffer) {
        int i9;
        InterfaceC1339B eVar;
        long j9;
        int i10 = 1;
        C1526u c1526u = this.f15430g;
        if (c1526u != null) {
            long j10 = c0856a.f13376w;
            synchronized (c1526u) {
                long j11 = c1526u.f17728b;
            }
        }
        C1526u c1526u2 = new C1526u(c0856a.f255t);
        this.f15430g = c1526u2;
        c1526u2.a(c0856a.f255t - c0856a.f13376w);
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C1521p c1521p = this.f15428e;
        c1521p.H(array, limit);
        K k2 = this.f15429f;
        k2.p(array, limit);
        k2.t(39);
        long i11 = (k2.i(1) << 32) | k2.i(32);
        k2.t(20);
        int i12 = k2.i(12);
        int i13 = k2.i(8);
        c1521p.K(14);
        if (i13 == 0) {
            i9 = 1;
            eVar = new e();
        } else if (i13 == 255) {
            i9 = 1;
            long z8 = c1521p.z();
            int i14 = i12 - 4;
            c1521p.i(new byte[i14], 0, i14);
            eVar = new C1153a(0, z8, i11);
        } else if (i13 == 4) {
            i9 = 1;
            int x8 = c1521p.x();
            ArrayList arrayList = new ArrayList(x8);
            for (int i15 = 0; i15 < x8; i15++) {
                c1521p.z();
                boolean z9 = (c1521p.x() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z9) {
                    int x9 = c1521p.x();
                    boolean z10 = (x9 & 64) != 0;
                    boolean z11 = (x9 & 32) != 0;
                    if (z10) {
                        c1521p.z();
                    }
                    if (!z10) {
                        int x10 = c1521p.x();
                        ArrayList arrayList3 = new ArrayList(x10);
                        for (int i16 = 0; i16 < x10; i16++) {
                            c1521p.x();
                            c1521p.z();
                            arrayList3.add(new C1124m());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z11) {
                        c1521p.x();
                        c1521p.z();
                    }
                    c1521p.D();
                    c1521p.x();
                    c1521p.x();
                }
                arrayList.add(new G(arrayList2));
            }
            eVar = new f(arrayList);
        } else if (i13 == 5) {
            C1526u c1526u3 = this.f15430g;
            c1521p.z();
            boolean z12 = (c1521p.x() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z12) {
                i9 = 1;
                j9 = -9223372036854775807L;
            } else {
                int x11 = c1521p.x();
                boolean z13 = (x11 & 64) != 0;
                boolean z14 = (32 & x11) != 0;
                boolean z15 = (x11 & 16) != 0;
                long d4 = (!z13 || z15) ? -9223372036854775807L : C1153a.d(i11, c1521p);
                if (!z13) {
                    int x12 = c1521p.x();
                    ArrayList arrayList4 = new ArrayList(x12);
                    int i17 = 0;
                    while (i17 < x12) {
                        c1521p.x();
                        int i18 = i10;
                        c1526u3.b(!z15 ? C1153a.d(i11, c1521p) : -9223372036854775807L);
                        arrayList4.add(new C1073K());
                        i17++;
                        i10 = i18;
                    }
                    list = arrayList4;
                }
                i9 = i10;
                if (z14) {
                    c1521p.x();
                    c1521p.z();
                }
                c1521p.D();
                c1521p.x();
                c1521p.x();
                j9 = d4;
            }
            eVar = new d(j9, c1526u3.b(j9), list);
        } else if (i13 != 6) {
            eVar = null;
            i9 = 1;
        } else {
            C1526u c1526u4 = this.f15430g;
            long d7 = C1153a.d(i11, c1521p);
            i9 = 1;
            eVar = new C1153a(1, d7, c1526u4.b(d7));
        }
        if (eVar == null) {
            return new C1340C(new InterfaceC1339B[0]);
        }
        InterfaceC1339B[] interfaceC1339BArr = new InterfaceC1339B[i9];
        interfaceC1339BArr[0] = eVar;
        return new C1340C(interfaceC1339BArr);
    }
}
