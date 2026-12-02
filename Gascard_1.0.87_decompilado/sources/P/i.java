package P;

import B.C0018j;
import H.W;
import O2.O0;
import android.view.Surface;
import d3.InterfaceFutureC0908a;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements K.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ l f3357H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ k f3358L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f3359M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ C0018j f3360Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C0018j f3361X;

    public /* synthetic */ i(l lVar, k kVar, int i6, C0018j c0018j, C0018j c0018j2) {
        this.f3357H = lVar;
        this.f3358L = kVar;
        this.f3359M = i6;
        this.f3360Q = c0018j;
        this.f3361X = c0018j2;
    }

    @Override // K.a
    public final InterfaceFutureC0908a apply(Object obj) {
        boolean z3;
        k kVar = this.f3358L;
        Surface surface = (Surface) obj;
        l lVar = this.f3357H;
        lVar.getClass();
        surface.getClass();
        try {
            kVar.d();
            m mVar = new m(surface, this.f3359M, lVar.f3375g.f1338a, this.f3360Q, this.f3361X);
            mVar.f3393d0.f5390L.a(new f(kVar, 1), O0.a());
            if (kVar.f3368r == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC1394c.f("Consumer can only be linked once.", z3);
            kVar.f3368r = mVar;
            return K.i.c(mVar);
        } catch (W e5) {
            return new K.k(1, e5);
        }
    }
}
