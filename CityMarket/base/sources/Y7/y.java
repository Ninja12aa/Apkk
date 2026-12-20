package Y7;

import android.content.Context;

/* JADX INFO: compiled from: ProcessDataManagerImpl_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class y implements p008a8.b<C1301x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<Context> f10091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.e<W> f10092b;

    private y(p008a8.e<Context> eVar, p008a8.e<W> eVar2) {
        this.f10091a = eVar;
        this.f10092b = eVar2;
    }

    public static y a(p008a8.c cVar, p008a8.e eVar) {
        return new y(cVar, eVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new C1301x(this.f10091a.get(), this.f10092b.get());
    }
}
