package P0;

import B2.v;
import O0.C0198i;
import O0.l;
import a1.I;
import a1.s;
import java.util.Locale;
import u7.AbstractC1330t;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class k implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f5282a;

    /* renamed from: b, reason: collision with root package name */
    public I f5283b;

    /* renamed from: c, reason: collision with root package name */
    public long f5284c = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public int f5285d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f5286e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f5287f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f5288g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5289h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f5290i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f5291j;

    public k(l lVar) {
        this.f5282a = lVar;
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        this.f5284c = j9;
        this.f5286e = -1;
        this.f5288g = j10;
    }

    @Override // P0.i
    public final void b(long j9) {
        AbstractC1506a.i(this.f5284c == -9223372036854775807L);
        this.f5284c = j9;
    }

    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        AbstractC1506a.j(this.f5283b);
        int x8 = c1521p.x();
        if ((x8 & 16) == 16 && (x8 & 7) == 0) {
            if (this.f5289h && this.f5286e > 0) {
                I i10 = this.f5283b;
                i10.getClass();
                i10.b(this.f5287f, this.f5290i ? 1 : 0, this.f5286e, 0, null);
                this.f5286e = -1;
                this.f5287f = -9223372036854775807L;
                this.f5289h = false;
            }
            this.f5289h = true;
        } else {
            if (!this.f5289h) {
                AbstractC1506a.A("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return;
            }
            int a2 = C0198i.a(this.f5285d);
            if (i9 < a2) {
                String str = AbstractC1527v.f17731a;
                Locale locale = Locale.US;
                AbstractC1506a.A("RtpVP8Reader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a2, "; received: ", i9, ". Dropping packet."));
                return;
            }
        }
        if ((x8 & 128) != 0) {
            int x9 = c1521p.x();
            if ((x9 & 128) != 0 && (c1521p.x() & 128) != 0) {
                c1521p.K(1);
            }
            if ((x9 & 64) != 0) {
                c1521p.K(1);
            }
            if ((x9 & 32) != 0 || (16 & x9) != 0) {
                c1521p.K(1);
            }
        }
        if (this.f5286e == -1 && this.f5289h) {
            this.f5290i = (c1521p.h() & 1) == 0;
        }
        if (!this.f5291j) {
            int i11 = c1521p.f17718b;
            c1521p.J(i11 + 6);
            int q4 = c1521p.q() & 16383;
            int q5 = c1521p.q() & 16383;
            c1521p.J(i11);
            C1372o c1372o = this.f5282a.f4885c;
            if (q4 != c1372o.f16977u || q5 != c1372o.f16978v) {
                I i12 = this.f5283b;
                C1371n a4 = c1372o.a();
                a4.f16937t = q4;
                a4.f16938u = q5;
                v.p(a4, i12);
            }
            this.f5291j = true;
        }
        int a6 = c1521p.a();
        this.f5283b.d(c1521p, a6, 0);
        int i13 = this.f5286e;
        if (i13 == -1) {
            this.f5286e = a6;
        } else {
            this.f5286e = i13 + a6;
        }
        this.f5287f = E2.e.L(this.f5288g, j9, this.f5284c, 90000);
        if (z8) {
            I i14 = this.f5283b;
            i14.getClass();
            i14.b(this.f5287f, this.f5290i ? 1 : 0, this.f5286e, 0, null);
            this.f5286e = -1;
            this.f5287f = -9223372036854775807L;
            this.f5289h = false;
        }
        this.f5285d = i9;
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 2);
        this.f5283b = w9;
        w9.c(this.f5282a.f4885c);
    }
}
