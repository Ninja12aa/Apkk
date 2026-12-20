package N1;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: OperationImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements androidx.work.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.z<androidx.work.n.b> f4936c = new androidx.lifecycle.z<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.b<androidx.work.n.b.c> f4937d = androidx.work.impl.utils.futures.b.j();

    public o() {
        a(androidx.work.n.f16169b);
    }

    public final void a(@NonNull androidx.work.n.b bVar) {
        this.f4936c.l(bVar);
        boolean z10 = bVar instanceof androidx.work.n.b.c;
        androidx.work.impl.utils.futures.b<androidx.work.n.b.c> bVar2 = this.f4937d;
        if (z10) {
            bVar2.k((androidx.work.n.b.c) bVar);
        } else if (bVar instanceof androidx.work.n.b.a) {
            bVar2.l(((androidx.work.n.b.a) bVar).f16170a);
        }
    }
}
