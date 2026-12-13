package P0;

import O0.C0198i;
import O0.l;
import a1.I;
import a1.s;
import android.util.Log;
import java.util.Locale;
import u7.AbstractC1330t;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f5277a;

    /* renamed from: b, reason: collision with root package name */
    public I f5278b;

    /* renamed from: c, reason: collision with root package name */
    public long f5279c = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public long f5280d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f5281e = -1;

    public j(l lVar) {
        this.f5277a = lVar;
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        this.f5279c = j9;
        this.f5280d = j10;
    }

    @Override // P0.i
    public final void b(long j9) {
        this.f5279c = j9;
    }

    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        int a2;
        this.f5278b.getClass();
        int i10 = this.f5281e;
        if (i10 != -1 && i9 != (a2 = C0198i.a(i10))) {
            String str = AbstractC1527v.f17731a;
            Locale locale = Locale.US;
            Log.w("RtpPcmReader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a2, "; received: ", i9, "."));
        }
        long L8 = E2.e.L(this.f5280d, j9, this.f5279c, this.f5277a.f4884b);
        int a4 = c1521p.a();
        this.f5278b.d(c1521p, a4, 0);
        this.f5278b.b(L8, 1, a4, 0, null);
        this.f5281e = i9;
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 1);
        this.f5278b = w9;
        w9.c(this.f5277a.f4885c);
    }
}
