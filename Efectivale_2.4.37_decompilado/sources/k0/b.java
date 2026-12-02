package k0;

import androidx.lifecycle.l;
import androidx.work.Operation;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements Operation {

    /* renamed from: c, reason: collision with root package name */
    private final l f13121c = new l();

    /* renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f13122d = androidx.work.impl.utils.futures.c.t();

    public b() {
        a(Operation.f4932b);
    }

    public void a(Operation.b bVar) {
        this.f13121c.i(bVar);
        if (bVar instanceof Operation.b.c) {
            this.f13122d.p((Operation.b.c) bVar);
        } else if (bVar instanceof Operation.b.a) {
            this.f13122d.q(((Operation.b.a) bVar).a());
        }
    }
}
