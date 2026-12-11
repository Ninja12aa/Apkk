package y3;

import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class d extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public c f12666T;

    public final void D() {
        c cVar = this.f12666T;
        b bVar = cVar.f12662T;
        synchronized (bVar.f12661V) {
            bVar.f12660U.clear();
            E3.b bVar2 = bVar.f12661V;
            bVar2.f1419d = null;
            LinkedHashSet linkedHashSet = bVar2.f1418c;
            if (linkedHashSet != null) {
                linkedHashSet.clear();
            }
        }
        cVar.f12663U.e(-1);
    }
}
