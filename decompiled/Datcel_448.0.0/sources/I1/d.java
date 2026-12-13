package I1;

import a1.I;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class d implements q {

    /* renamed from: a, reason: collision with root package name */
    public s f3222a;

    /* renamed from: b, reason: collision with root package name */
    public I f3223b;

    /* renamed from: e, reason: collision with root package name */
    public b f3226e;

    /* renamed from: c, reason: collision with root package name */
    public int f3224c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f3225d = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f3227f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f3228g = -1;

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f3224c = j9 == 0 ? 0 : 4;
        b bVar = this.f3226e;
        if (bVar != null) {
            bVar.b(j10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x022f, code lost:
    
        if (r6 != 65534) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x025b  */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        byte[] bArr;
        int A8;
        AbstractC1506a.j(this.f3223b);
        String str = AbstractC1527v.f17731a;
        int i9 = this.f3224c;
        if (i9 == 0) {
            AbstractC1506a.i(((n) rVar).f8368d == 0);
            int i10 = this.f3227f;
            if (i10 != -1) {
                ((n) rVar).k(i10, false);
                this.f3224c = 4;
                return 0;
            }
            n nVar = (n) rVar;
            if (!g.a(nVar)) {
                throw C1342E.a(null, "Unsupported or unrecognized wav file type.");
            }
            nVar.k((int) (nVar.u() - nVar.f8368d), false);
            this.f3224c = 1;
            return 0;
        }
        long j9 = -1;
        if (i9 == 1) {
            C1521p c1521p = new C1521p(8);
            n nVar2 = (n) rVar;
            f b9 = f.b(nVar2, c1521p);
            if (b9.f3234a != 1685272116) {
                nVar2.f8370f = 0;
            } else {
                nVar2.b(8, false);
                c1521p.J(0);
                n nVar3 = (n) rVar;
                nVar3.t(c1521p.f17717a, 0, 8, false);
                j9 = c1521p.n();
                nVar3.k(((int) b9.f3235b) + 8, false);
            }
            this.f3225d = j9;
            this.f3224c = 2;
            return 0;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 != 4) {
                    throw new IllegalStateException();
                }
                AbstractC1506a.i(this.f3228g != -1);
                long j10 = this.f3228g - ((n) rVar).f8368d;
                b bVar = this.f3226e;
                bVar.getClass();
                return bVar.c((n) rVar, j10) ? -1 : 0;
            }
            ((n) rVar).f8370f = 0;
            n nVar4 = (n) rVar;
            f b10 = g.b(1684108385, nVar4, new C1521p(8));
            nVar4.k(8, false);
            Pair create = Pair.create(Long.valueOf(nVar4.f8368d), Long.valueOf(b10.f3235b));
            this.f3227f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j11 = this.f3225d;
            if (j11 != -1 && longValue == 4294967295L) {
                longValue = j11;
            }
            long j12 = this.f3227f + longValue;
            this.f3228g = j12;
            long j13 = nVar4.f8367c;
            if (j13 != -1 && j12 > j13) {
                AbstractC1506a.A("WavExtractor", "Data exceeds input length: " + this.f3228g + ", " + j13);
                this.f3228g = j13;
            }
            b bVar2 = this.f3226e;
            bVar2.getClass();
            bVar2.a(this.f3227f, this.f3228g);
            this.f3224c = 4;
            return 0;
        }
        C1521p c1521p2 = new C1521p(16);
        n nVar5 = (n) rVar;
        long j14 = g.b(1718449184, nVar5, c1521p2).f3235b;
        AbstractC1506a.i(j14 >= 16);
        nVar5.t(c1521p2.f17717a, 0, 16, false);
        c1521p2.J(0);
        int q4 = c1521p2.q();
        int q5 = c1521p2.q();
        int p9 = c1521p2.p();
        c1521p2.p();
        int q9 = c1521p2.q();
        int q10 = c1521p2.q();
        int i11 = ((int) j14) - 16;
        if (i11 > 0) {
            bArr = new byte[i11];
            ((n) rVar).t(bArr, 0, i11, false);
            if (q4 == 65534 && i11 == 24) {
                C1521p c1521p3 = new C1521p(bArr);
                c1521p3.q();
                int q11 = c1521p3.q();
                if (q11 != 0 && q11 != q10) {
                    throw C1342E.c("validBits ( " + q11 + ")  != bitsPerSample( " + q10 + ") are not supported");
                }
                int p10 = c1521p3.p();
                if ((p10 >> 18) != 0) {
                    throw C1342E.c("invalid channel mask " + p10);
                }
                if (p10 != 0 && Integer.bitCount(p10) != q5) {
                    throw C1342E.c("invalid number of channels (" + Integer.bitCount(p10) + ") in channel mask " + p10);
                }
                int q12 = c1521p3.q();
                byte[] bArr2 = new byte[14];
                c1521p3.i(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, g.f3236a) && !Arrays.equals(bArr2, g.f3237b)) {
                    throw C1342E.c("invalid wav format extension guid");
                }
                q4 = q12;
            }
        } else {
            bArr = AbstractC1527v.f17732b;
        }
        n nVar6 = (n) rVar;
        nVar6.k((int) (nVar6.u() - nVar6.f8368d), false);
        e eVar = new e();
        eVar.f3229a = q5;
        eVar.f3230b = p9;
        eVar.f3231c = q9;
        eVar.f3232d = q10;
        eVar.f3233e = bArr;
        if (q4 == 17) {
            this.f3226e = new a(this.f3222a, this.f3223b, eVar);
        } else if (q4 == 6) {
            this.f3226e = new c(this.f3222a, this.f3223b, eVar, "audio/g711-alaw", -1);
        } else if (q4 == 7) {
            this.f3226e = new c(this.f3222a, this.f3223b, eVar, "audio/g711-mlaw", -1);
        } else {
            if (q4 != 1) {
                if (q4 == 3) {
                    if (q10 == 32) {
                        A8 = 4;
                        if (A8 == 0) {
                            throw C1342E.c("Unsupported WAV format type: " + q4);
                        }
                        this.f3226e = new c(this.f3222a, this.f3223b, eVar, "audio/raw", A8);
                    }
                }
                A8 = 0;
                if (A8 == 0) {
                }
            }
            A8 = AbstractC1527v.A(q10, ByteOrder.LITTLE_ENDIAN);
            if (A8 == 0) {
            }
        }
        this.f3224c = 3;
        return 0;
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        return g.a((n) rVar);
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f3222a = sVar;
        this.f3223b = sVar.w(0, 1);
        sVar.j();
    }

    @Override // a1.q
    public final void release() {
    }
}
