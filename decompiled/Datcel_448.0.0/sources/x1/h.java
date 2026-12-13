package x1;

import a1.C0348A;
import a1.I;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import java.util.ArrayList;
import java.util.Arrays;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class h implements q {

    /* renamed from: a, reason: collision with root package name */
    public final l f17451a;

    /* renamed from: b, reason: collision with root package name */
    public final C1372o f17452b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f17453c;

    /* renamed from: f, reason: collision with root package name */
    public I f17456f;

    /* renamed from: g, reason: collision with root package name */
    public int f17457g;

    /* renamed from: h, reason: collision with root package name */
    public int f17458h;

    /* renamed from: i, reason: collision with root package name */
    public long[] f17459i;

    /* renamed from: j, reason: collision with root package name */
    public long f17460j;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f17455e = AbstractC1527v.f17732b;

    /* renamed from: d, reason: collision with root package name */
    public final C1521p f17454d = new C1521p();

    public h(l lVar, C1372o c1372o) {
        C1372o c1372o2;
        this.f17451a = lVar;
        if (c1372o != null) {
            C1371n a2 = c1372o.a();
            a2.m = AbstractC1341D.n("application/x-media3-cues");
            a2.f16929j = c1372o.f16970n;
            a2.f16916K = lVar.y();
            c1372o2 = new C1372o(a2);
        } else {
            c1372o2 = null;
        }
        this.f17452b = c1372o2;
        this.f17453c = new ArrayList();
        this.f17458h = 0;
        this.f17459i = AbstractC1527v.f17733c;
        this.f17460j = -9223372036854775807L;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        int i9 = this.f17458h;
        AbstractC1506a.i((i9 == 0 || i9 == 5) ? false : true);
        this.f17460j = j10;
        if (this.f17458h == 2) {
            this.f17458h = 1;
        }
        if (this.f17458h == 4) {
            this.f17458h = 3;
        }
    }

    public final void b(g gVar) {
        AbstractC1506a.j(this.f17456f);
        byte[] bArr = gVar.f17450b;
        int length = bArr.length;
        C1521p c1521p = this.f17454d;
        c1521p.getClass();
        c1521p.H(bArr, bArr.length);
        this.f17456f.d(c1521p, length, 0);
        this.f17456f.b(gVar.f17449a, 1, length, 0, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if (r23.f17457g != r13) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
    
        if (r0 == (-1)) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0080, code lost:
    
        r4 = r23.f17460j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0084, code lost:
    
        if (r4 == (-9223372036854775807L)) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0086, code lost:
    
        r0 = new x1.k(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0091, code lost:
    
        r23.f17451a.C(r23.f17455e, 0, r23.f17457g, r0, new u7.C1300H(r23, 11));
        java.util.Collections.sort(r8);
        r23.f17459i = new long[r8.size()];
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bb, code lost:
    
        if (r0 >= r8.size()) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00bd, code lost:
    
        r23.f17459i[r0] = ((x1.g) r8.get(r0)).f17449a;
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ce, code lost:
    
        r23.f17455e = y0.AbstractC1527v.f17732b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d2, code lost:
    
        r23.f17458h = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008e, code lost:
    
        r0 = x1.k.f17463c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00cc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00db, code lost:
    
        throw v0.C1342E.a(r0, "SubtitleParser failed.");
     */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        long j9;
        int i9 = this.f17458h;
        AbstractC1506a.i((i9 == 0 || i9 == 5) ? false : true);
        if (this.f17458h == 1) {
            int l = ((n) rVar).f8367c != -1 ? D3.c.l(((n) rVar).f8367c) : 1024;
            if (l > this.f17455e.length) {
                this.f17455e = new byte[l];
            }
            this.f17457g = 0;
            this.f17458h = 2;
        }
        int i10 = this.f17458h;
        ArrayList arrayList = this.f17453c;
        if (i10 == 2) {
            byte[] bArr = this.f17455e;
            if (bArr.length == this.f17457g) {
                this.f17455e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.f17455e;
            int i11 = this.f17457g;
            n nVar = (n) rVar;
            int read = nVar.read(bArr2, i11, bArr2.length - i11);
            if (read != -1) {
                this.f17457g += read;
            }
            long j10 = nVar.f8367c;
            if (j10 != -1) {
                j9 = -1;
            } else {
                j9 = -1;
            }
        } else {
            j9 = -1;
        }
        if (this.f17458h == 3) {
            if (((n) rVar).j(((n) rVar).f8367c != j9 ? D3.c.l(((n) rVar).f8367c) : 1024) == -1) {
                long j11 = this.f17460j;
                for (int e9 = j11 == -9223372036854775807L ? 0 : AbstractC1527v.e(this.f17459i, j11, true); e9 < arrayList.size(); e9++) {
                    b((g) arrayList.get(e9));
                }
                this.f17458h = 4;
            }
        }
        return this.f17458h == 4 ? -1 : 0;
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        return true;
    }

    @Override // a1.q
    public final void l(s sVar) {
        AbstractC1506a.i(this.f17458h == 0);
        I w9 = sVar.w(0, 3);
        this.f17456f = w9;
        C1372o c1372o = this.f17452b;
        if (c1372o != null) {
            w9.c(c1372o);
            sVar.j();
            sVar.h(new C0348A(new long[]{0}, new long[]{0}, -9223372036854775807L));
        }
        this.f17458h = 1;
    }

    @Override // a1.q
    public final void release() {
        if (this.f17458h == 5) {
            return;
        }
        this.f17451a.a();
        this.f17458h = 5;
    }
}
