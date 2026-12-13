package P0;

import B2.v;
import O0.C0198i;
import O0.l;
import a1.AbstractC0350b;
import a1.I;
import a1.s;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import u7.AbstractC1330t;
import v0.C1371n;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f5270a;

    /* renamed from: b, reason: collision with root package name */
    public I f5271b;

    /* renamed from: d, reason: collision with root package name */
    public long f5273d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5275f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5276g;

    /* renamed from: c, reason: collision with root package name */
    public long f5272c = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f5274e = -1;

    public h(l lVar) {
        this.f5270a = lVar;
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        this.f5272c = j9;
        this.f5273d = j10;
    }

    @Override // P0.i
    public final void b(long j9) {
        this.f5272c = j9;
    }

    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        AbstractC1506a.j(this.f5271b);
        if (!this.f5275f) {
            int i10 = c1521p.f17718b;
            AbstractC1506a.b("ID Header has insufficient data", c1521p.f17719c > 18);
            AbstractC1506a.b("ID Header missing", c1521p.v(8, StandardCharsets.UTF_8).equals("OpusHead"));
            AbstractC1506a.b("version number must always be 1", c1521p.x() == 1);
            c1521p.J(i10);
            ArrayList c3 = AbstractC0350b.c(c1521p.f17717a);
            C1371n a2 = this.f5270a.f4885c.a();
            a2.f16933p = c3;
            v.p(a2, this.f5271b);
            this.f5275f = true;
        } else if (this.f5276g) {
            int a4 = C0198i.a(this.f5274e);
            if (i9 != a4) {
                String str = AbstractC1527v.f17731a;
                Locale locale = Locale.US;
                AbstractC1506a.A("RtpOpusReader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a4, "; received: ", i9, "."));
            }
            int a6 = c1521p.a();
            this.f5271b.d(c1521p, a6, 0);
            this.f5271b.b(E2.e.L(this.f5273d, j9, this.f5272c, 48000), 1, a6, 0, null);
        } else {
            AbstractC1506a.b("Comment Header has insufficient data", c1521p.f17719c >= 8);
            AbstractC1506a.b("Comment Header should follow ID Header", c1521p.v(8, StandardCharsets.UTF_8).equals("OpusTags"));
            this.f5276g = true;
        }
        this.f5274e = i9;
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 1);
        this.f5271b = w9;
        w9.c(this.f5270a.f4885c);
    }
}
