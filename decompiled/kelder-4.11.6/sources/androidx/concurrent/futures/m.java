package androidx.concurrent.futures;

/* loaded from: classes.dex */
public final class m extends j {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ n f5595S;

    public m(n nVar) {
        this.f5595S = nVar;
    }

    @Override // androidx.concurrent.futures.j
    public final String pendingToString() {
        k kVar = (k) this.f5595S.f5596S.get();
        if (kVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + kVar.f5591a + "]";
    }
}
