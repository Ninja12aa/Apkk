package androidx.media3.exoplayer.smoothstreaming;

import A0.g;
import A0.l;
import E0.x;
import H0.c;
import H0.j;
import I0.f;
import S0.AbstractC0251a;
import S0.I;
import W0.p;
import i4.e;
import java.util.List;
import p7.C1073K;
import v0.C1381x;
import z5.C1563d;

/* loaded from: classes.dex */
public final class SsMediaSource$Factory implements I {

    /* renamed from: a, reason: collision with root package name */
    public final f f9157a;

    /* renamed from: b, reason: collision with root package name */
    public final g f9158b;

    /* renamed from: c, reason: collision with root package name */
    public final e f9159c;

    /* renamed from: d, reason: collision with root package name */
    public final c f9160d;

    /* renamed from: e, reason: collision with root package name */
    public final C1563d f9161e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9162f;

    public SsMediaSource$Factory(g gVar) {
        f fVar = new f(gVar);
        this.f9157a = fVar;
        this.f9158b = gVar;
        this.f9160d = new c();
        this.f9161e = new C1563d(25);
        this.f9162f = 30000L;
        this.f9159c = new e(19);
        fVar.f3030b = true;
    }

    @Override // S0.I
    public final void b(boolean z8) {
        this.f9157a.f3030b = z8;
    }

    @Override // S0.I
    public final AbstractC0251a c(C1381x c1381x) {
        c1381x.f17010b.getClass();
        p xVar = new x(14);
        List list = c1381x.f17010b.f17004c;
        p lVar = !list.isEmpty() ? new l(18, xVar, list) : xVar;
        j b9 = this.f9160d.b(c1381x);
        C1563d c1563d = this.f9161e;
        return new Q0.c(c1381x, this.f9158b, lVar, this.f9157a, this.f9159c, b9, c1563d, this.f9162f);
    }

    @Override // S0.I
    public final void d(C1073K c1073k) {
        this.f9157a.f3032d = c1073k;
    }
}
