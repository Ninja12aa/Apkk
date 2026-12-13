package Z7;

import I7.l;
import Q7.C0234m;
import Q7.I0;
import Q7.InterfaceC0233l;
import V7.t;
import V7.v;
import x7.C1502k;
import z7.k;

/* loaded from: classes.dex */
public final class c implements InterfaceC0233l, I0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0234m f8230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f8231b;

    public c(d dVar, C0234m c0234m) {
        this.f8231b = dVar;
        this.f8230a = c0234m;
    }

    @Override // Q7.I0
    public final void a(t tVar, int i9) {
        this.f8230a.a(tVar, i9);
    }

    @Override // Q7.InterfaceC0233l
    public final v c(Object obj, l lVar) {
        d dVar = this.f8231b;
        b bVar = new b(dVar, this, 1);
        v C8 = this.f8230a.C((C1502k) obj, bVar);
        if (C8 != null) {
            d.f8232g.set(dVar, null);
        }
        return C8;
    }

    @Override // Q7.InterfaceC0233l
    public final void e(Object obj) {
        this.f8230a.e(obj);
    }

    @Override // z7.InterfaceC1572f
    public final k getContext() {
        return this.f8230a.f5583e;
    }

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        this.f8230a.resumeWith(obj);
    }
}
