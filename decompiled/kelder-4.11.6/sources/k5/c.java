package k5;

import F4.p;
import H0.o;
import I4.k;
import R4.q;
import c5.C0754h;
import c5.InterfaceC0752f;
import c5.p0;
import h5.s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class c implements InterfaceC0752f, p0 {

    /* renamed from: S, reason: collision with root package name */
    public final C0754h f10529S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ d f10530T;

    public c(d dVar, C0754h c0754h) {
        this.f10530T = dVar;
        this.f10529S = c0754h;
    }

    @Override // c5.p0
    public final void a(s sVar, int i5) {
        this.f10529S.a(sVar, i5);
    }

    @Override // c5.InterfaceC0752f
    public final o b(Object obj, q qVar) {
        final d dVar = this.f10530T;
        q qVar2 = new q() { // from class: k5.b
            @Override // R4.q
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f10531g;
                this.getClass();
                d dVar2 = d.this;
                atomicReferenceFieldUpdater.set(dVar2, null);
                dVar2.f(null);
                return p.f1660a;
            }
        };
        o b2 = this.f10529S.b((p) obj, qVar2);
        if (b2 != null) {
            d.f10531g.set(dVar, null);
        }
        return b2;
    }

    @Override // I4.f
    public final k getContext() {
        return this.f10529S.f6613W;
    }

    @Override // c5.InterfaceC0752f
    public final void h(Object obj) {
        this.f10529S.h(obj);
    }

    @Override // I4.f
    public final void resumeWith(Object obj) {
        this.f10529S.resumeWith(obj);
    }
}
