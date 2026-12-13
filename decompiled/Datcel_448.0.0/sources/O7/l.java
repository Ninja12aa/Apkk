package O7;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class l implements Iterable, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P7.c f5206a;

    public l(P7.c cVar) {
        this.f5206a = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new P7.b(this.f5206a);
    }
}
