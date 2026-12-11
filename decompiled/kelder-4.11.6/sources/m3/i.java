package m3;

import H0.o;
import i1.n;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class i implements Iterable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ String f10934S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ E2.j f10935T;

    public i(E2.j jVar, String str) {
        this.f10934S = str;
        this.f10935T = jVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        E2.j jVar = this.f10935T;
        String str = this.f10934S;
        n nVar = (n) jVar.f1350a;
        nVar.getClass();
        return new h(nVar, jVar, str);
    }

    public final String toString() {
        o oVar = new o(", ", 2);
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        oVar.a(sb, iterator());
        sb.append(']');
        return sb.toString();
    }
}
