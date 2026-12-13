package H1;

import org.apache.tika.fork.ForkServer;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2807a;

    /* renamed from: b, reason: collision with root package name */
    public final C1526u f2808b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f2809c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2810d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2811e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2812f;

    /* renamed from: g, reason: collision with root package name */
    public long f2813g;

    /* renamed from: h, reason: collision with root package name */
    public long f2814h;

    /* renamed from: i, reason: collision with root package name */
    public long f2815i;

    public z(int i9) {
        this.f2807a = i9;
        switch (i9) {
            case 1:
                this.f2808b = new C1526u(0L);
                this.f2813g = -9223372036854775807L;
                this.f2814h = -9223372036854775807L;
                this.f2815i = -9223372036854775807L;
                this.f2809c = new C1521p();
                break;
            default:
                this.f2808b = new C1526u(0L);
                this.f2813g = -9223372036854775807L;
                this.f2814h = -9223372036854775807L;
                this.f2815i = -9223372036854775807L;
                this.f2809c = new C1521p();
                break;
        }
    }

    public static int b(byte[] bArr, int i9) {
        return (bArr[i9 + 3] & ForkServer.ERROR) | ((bArr[i9] & ForkServer.ERROR) << 24) | ((bArr[i9 + 1] & ForkServer.ERROR) << 16) | ((bArr[i9 + 2] & ForkServer.ERROR) << 8);
    }

    public static long c(C1521p c1521p) {
        int i9 = c1521p.f17718b;
        if (c1521p.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c1521p.i(bArr, 0, 9);
        c1521p.J(i9);
        byte b9 = bArr[0];
        if ((b9 & 196) == 68) {
            byte b10 = bArr[2];
            if ((b10 & 4) == 4) {
                byte b11 = bArr[4];
                if ((b11 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j9 = b9;
                    long j10 = b10;
                    return ((j10 & 3) << 13) | ((j9 & 3) << 28) | (((56 & j9) >> 3) << 30) | ((bArr[1] & 255) << 20) | (((j10 & 248) >> 3) << 15) | ((bArr[3] & 255) << 5) | ((b11 & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(a1.n nVar) {
        switch (this.f2807a) {
            case 0:
                byte[] bArr = AbstractC1527v.f17732b;
                C1521p c1521p = this.f2809c;
                c1521p.getClass();
                c1521p.H(bArr, bArr.length);
                this.f2810d = true;
                nVar.f8370f = 0;
                break;
            default:
                byte[] bArr2 = AbstractC1527v.f17732b;
                C1521p c1521p2 = this.f2809c;
                c1521p2.getClass();
                c1521p2.H(bArr2, bArr2.length);
                this.f2810d = true;
                nVar.f8370f = 0;
                break;
        }
    }
}
