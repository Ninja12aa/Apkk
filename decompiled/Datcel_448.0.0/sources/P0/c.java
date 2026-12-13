package P0;

import O0.C0198i;
import O0.l;
import a1.I;
import a1.s;
import java.util.Locale;
import u7.AbstractC1330t;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class c implements i {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f5225h = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f5226i = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: a, reason: collision with root package name */
    public final l f5227a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5228b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5229c;

    /* renamed from: d, reason: collision with root package name */
    public I f5230d;

    /* renamed from: e, reason: collision with root package name */
    public long f5231e;

    /* renamed from: f, reason: collision with root package name */
    public long f5232f;

    /* renamed from: g, reason: collision with root package name */
    public int f5233g;

    public c(l lVar) {
        this.f5227a = lVar;
        String str = lVar.f4885c.f16970n;
        str.getClass();
        this.f5228b = "audio/amr-wb".equals(str);
        this.f5229c = lVar.f4884b;
        this.f5231e = -9223372036854775807L;
        this.f5233g = -1;
        this.f5232f = 0L;
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        this.f5231e = j9;
        this.f5232f = j10;
    }

    @Override // P0.i
    public final void b(long j9) {
        this.f5231e = j9;
    }

    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        int a2;
        AbstractC1506a.j(this.f5230d);
        int i10 = this.f5233g;
        if (i10 != -1 && i9 != (a2 = C0198i.a(i10))) {
            String str = AbstractC1527v.f17731a;
            Locale locale = Locale.US;
            AbstractC1506a.A("RtpAmrReader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a2, "; received: ", i9, "."));
        }
        c1521p.K(1);
        int h9 = (c1521p.h() >> 3) & 15;
        boolean z9 = (h9 >= 0 && h9 <= 8) || h9 == 15;
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        boolean z10 = this.f5228b;
        sb.append(z10 ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(h9);
        AbstractC1506a.b(sb.toString(), z9);
        int i11 = z10 ? f5226i[h9] : f5225h[h9];
        int a4 = c1521p.a();
        AbstractC1506a.b("compound payload not supported currently", a4 == i11);
        this.f5230d.d(c1521p, a4, 0);
        this.f5230d.b(E2.e.L(this.f5232f, j9, this.f5231e, this.f5229c), 1, a4, 0, null);
        this.f5233g = i9;
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 1);
        this.f5230d = w9;
        w9.c(this.f5227a.f4885c);
    }
}
