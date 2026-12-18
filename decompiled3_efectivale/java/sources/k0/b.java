package k0;

import androidx.lifecycle.l;
import androidx.work.Operation;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b implements Operation {

    /* renamed from: c, reason: collision with root package name */
    private final l f13118c = new l();

    /* renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f13119d = androidx.work.impl.utils.futures.c.t();

    public b() {
        a(Operation.f4932b);
    }

    public void a(Operation.b bVar) {
        this.f13118c.i(bVar);
        if (bVar instanceof Operation.b.c) {
            this.f13119d.p((Operation.b.c) bVar);
        } else if (bVar instanceof Operation.b.a) {
            this.f13119d.q(((Operation.b.a) bVar).a());
        }
    }
}
