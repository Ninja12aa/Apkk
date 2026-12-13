package l5;

import j5.AbstractC0876n;
import java.util.Comparator;
import o5.l;
import o5.q;

/* loaded from: classes.dex */
public final class f implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f14176a;

    public f(g gVar) {
        this.f14176a = gVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C0980c c0980c = (C0980c) obj;
        C0980c c0980c2 = (C0980c) obj2;
        AbstractC0876n.c((c0980c.f14170d == null || c0980c2.f14170d == null) ? false : true);
        return ((l) this.f14176a.f14179c).compare(new q(c0980c.f14170d, c0980c.f14168b.f14685a), new q(c0980c2.f14170d, c0980c2.f14168b.f14685a));
    }
}
