package Y7;

/* JADX INFO: renamed from: Y7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventGDTLogger_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1288j implements p008a8.b<C1286h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<N7.b<U4.j>> f10054a;

    private C1288j(p008a8.e<N7.b<U4.j>> eVar) {
        this.f10054a = eVar;
    }

    public static C1288j a(p008a8.c cVar) {
        return new C1288j(cVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new C1286h(this.f10054a.get());
    }
}
