package Q3;

import K3.l;
import Y2.T7;
import Y2.W7;
import android.content.Context;

/* loaded from: classes.dex */
public final class i extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public final K3.h f2962T;

    public i(K3.h hVar) {
        super(0);
        this.f2962T = hVar;
    }

    @Override // K3.e
    public final Object r(Object obj) {
        O3.h hVar = (O3.h) obj;
        T7 a3 = W7.a(hVar.c());
        Context b2 = this.f2962T.b();
        C2.g.f822b.getClass();
        return new a(a3, (C2.g.a(b2) >= 204700000 || hVar.d()) ? new d(b2, hVar, a3) : new l(b2), hVar);
    }
}
