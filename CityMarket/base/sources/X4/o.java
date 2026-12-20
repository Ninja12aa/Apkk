package X4;

import java.util.Set;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class o implements U4.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<U4.c> f9411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f9412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f9413c;

    public o(Set<U4.c> set, n nVar, q qVar) {
        this.f9411a = set;
        this.f9412b = nVar;
        this.f9413c = qVar;
    }

    @Override // U4.j
    public final p a(String str, U4.c cVar, U4.h hVar) {
        Set<U4.c> set = this.f9411a;
        if (set.contains(cVar)) {
            return new p(this.f9412b, str, cVar, hVar, this.f9413c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
    }
}
