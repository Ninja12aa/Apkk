package Z4;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class j implements Iterable, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ a5.c f5114S;

    public j(a5.c cVar) {
        this.f5114S = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a5.b(this.f5114S);
    }
}
