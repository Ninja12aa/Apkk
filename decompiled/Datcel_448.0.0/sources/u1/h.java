package u1;

import a1.I;
import org.apache.tika.fork.ForkServer;
import v0.C1372o;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final I f16347a;

    /* renamed from: d, reason: collision with root package name */
    public s f16350d;

    /* renamed from: e, reason: collision with root package name */
    public e f16351e;

    /* renamed from: f, reason: collision with root package name */
    public int f16352f;

    /* renamed from: g, reason: collision with root package name */
    public int f16353g;

    /* renamed from: h, reason: collision with root package name */
    public int f16354h;

    /* renamed from: i, reason: collision with root package name */
    public int f16355i;

    /* renamed from: j, reason: collision with root package name */
    public final C1372o f16356j;
    public boolean m;

    /* renamed from: b, reason: collision with root package name */
    public final r f16348b = new r();

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f16349c = new C1521p();

    /* renamed from: k, reason: collision with root package name */
    public final C1521p f16357k = new C1521p(1);
    public final C1521p l = new C1521p();

    public h(I i9, s sVar, e eVar, C1372o c1372o) {
        this.f16347a = i9;
        this.f16350d = sVar;
        this.f16351e = eVar;
        this.f16356j = c1372o;
        this.f16350d = sVar;
        this.f16351e = eVar;
        i9.c(c1372o);
        e();
    }

    public final int a() {
        int i9 = !this.m ? this.f16350d.f16481g[this.f16352f] : this.f16348b.f16469j[this.f16352f] ? 1 : 0;
        return b() != null ? i9 | 1073741824 : i9;
    }

    public final q b() {
        if (this.m) {
            r rVar = this.f16348b;
            e eVar = rVar.f16460a;
            String str = AbstractC1527v.f17731a;
            int i9 = eVar.f16339a;
            q qVar = rVar.m;
            if (qVar == null) {
                q[] qVarArr = this.f16350d.f16475a.l;
                qVar = qVarArr == null ? null : qVarArr[i9];
            }
            if (qVar != null && qVar.f16455a) {
                return qVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f16352f++;
        if (!this.m) {
            return false;
        }
        int i9 = this.f16353g + 1;
        this.f16353g = i9;
        int[] iArr = this.f16348b.f16466g;
        int i10 = this.f16354h;
        if (i9 != iArr[i10]) {
            return true;
        }
        this.f16354h = i10 + 1;
        this.f16353g = 0;
        return false;
    }

    public final int d(int i9, int i10) {
        C1521p c1521p;
        q b9 = b();
        if (b9 == null) {
            return 0;
        }
        r rVar = this.f16348b;
        int i11 = b9.f16458d;
        if (i11 != 0) {
            c1521p = rVar.f16471n;
        } else {
            String str = AbstractC1527v.f17731a;
            byte[] bArr = b9.f16459e;
            int length = bArr.length;
            C1521p c1521p2 = this.l;
            c1521p2.H(bArr, length);
            i11 = bArr.length;
            c1521p = c1521p2;
        }
        boolean z8 = rVar.f16470k && rVar.l[this.f16352f];
        boolean z9 = z8 || i10 != 0;
        C1521p c1521p3 = this.f16357k;
        c1521p3.f17717a[0] = (byte) ((z9 ? 128 : 0) | i11);
        c1521p3.J(0);
        I i12 = this.f16347a;
        i12.d(c1521p3, 1, 1);
        i12.d(c1521p, i11, 1);
        if (!z9) {
            return i11 + 1;
        }
        C1521p c1521p4 = this.f16349c;
        if (!z8) {
            c1521p4.G(8);
            byte[] bArr2 = c1521p4.f17717a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i10 & 255);
            bArr2[4] = (byte) ((i9 >> 24) & 255);
            bArr2[5] = (byte) ((i9 >> 16) & 255);
            bArr2[6] = (byte) ((i9 >> 8) & 255);
            bArr2[7] = (byte) (i9 & 255);
            i12.d(c1521p4, 8, 1);
            return i11 + 9;
        }
        C1521p c1521p5 = rVar.f16471n;
        int D8 = c1521p5.D();
        c1521p5.K(-2);
        int i13 = (D8 * 6) + 2;
        if (i10 != 0) {
            c1521p4.G(i13);
            byte[] bArr3 = c1521p4.f17717a;
            c1521p5.i(bArr3, 0, i13);
            int i14 = (((bArr3[2] & ForkServer.ERROR) << 8) | (bArr3[3] & ForkServer.ERROR)) + i10;
            bArr3[2] = (byte) ((i14 >> 8) & 255);
            bArr3[3] = (byte) (i14 & 255);
        } else {
            c1521p4 = c1521p5;
        }
        i12.d(c1521p4, i13, 1);
        return i11 + 1 + i13;
    }

    public final void e() {
        r rVar = this.f16348b;
        rVar.f16463d = 0;
        rVar.f16473p = 0L;
        rVar.f16474q = false;
        rVar.f16470k = false;
        rVar.f16472o = false;
        rVar.m = null;
        this.f16352f = 0;
        this.f16354h = 0;
        this.f16353g = 0;
        this.f16355i = 0;
        this.m = false;
    }
}
