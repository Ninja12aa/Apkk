package P0;

import O0.C0198i;
import O0.l;
import a1.I;
import a1.s;
import java.util.Locale;
import u7.AbstractC1330t;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: a, reason: collision with root package name */
    public int f5263a;

    /* renamed from: b, reason: collision with root package name */
    public int f5264b;

    /* renamed from: c, reason: collision with root package name */
    public int f5265c;

    /* renamed from: d, reason: collision with root package name */
    public long f5266d;

    /* renamed from: e, reason: collision with root package name */
    public long f5267e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f5268f;

    /* renamed from: g, reason: collision with root package name */
    public Object f5269g;

    public g(l lVar) {
        this.f5268f = lVar;
        this.f5266d = -9223372036854775807L;
        this.f5264b = -1;
    }

    @Override // P0.i
    public void a(long j9, long j10) {
        this.f5266d = j9;
        this.f5267e = j10;
        this.f5265c = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if ((r24.h() >> 6) == 0) goto L26;
     */
    @Override // P0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(C1521p c1521p, long j9, int i9, boolean z8) {
        int a2;
        int i10 = 1;
        AbstractC1506a.j((I) this.f5269g);
        int i11 = this.f5264b;
        if (i11 != -1 && i9 != (a2 = C0198i.a(i11))) {
            String str = AbstractC1527v.f17731a;
            Locale locale = Locale.US;
            AbstractC1506a.A("RtpMpeg4Reader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a2, "; received: ", i9, ". Dropping packet."));
        }
        int a4 = c1521p.a();
        ((I) this.f5269g).d(c1521p, a4, 0);
        if (this.f5265c == 0) {
            byte[] bArr = c1521p.f17717a;
            byte[] bArr2 = {0, 0, 1, -74};
            if (bArr == null) {
                throw new NullPointerException("array");
            }
            int i12 = 0;
            loop0: while (true) {
                if (i12 >= bArr.length - 3) {
                    i12 = -1;
                    break;
                }
                for (int i13 = 0; i13 < 4; i13++) {
                    if (bArr[i12 + i13] != bArr2[i13]) {
                        break;
                    }
                }
                break loop0;
                i12++;
            }
            if (i12 != -1) {
                c1521p.J(i12 + 4);
            }
            i10 = 0;
            this.f5263a = i10;
        }
        this.f5265c += a4;
        if (z8) {
            if (this.f5266d == -9223372036854775807L) {
                this.f5266d = j9;
            }
            ((I) this.f5269g).b(E2.e.L(this.f5267e, j9, this.f5266d, 90000), this.f5263a, this.f5265c, 0, null);
            this.f5265c = 0;
        }
        this.f5264b = i9;
    }

    @Override // P0.i
    public void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 2);
        this.f5269g = w9;
        String str = AbstractC1527v.f17731a;
        w9.c(((l) this.f5268f).f4885c);
    }

    public g(int i9, int i10, C1372o c1372o, int i11, Object obj, long j9, long j10) {
        this.f5263a = i9;
        this.f5264b = i10;
        this.f5268f = c1372o;
        this.f5265c = i11;
        this.f5269g = obj;
        this.f5266d = j9;
        this.f5267e = j10;
    }

    @Override // P0.i
    public void b(long j9) {
    }
}
