package a1;

import androidx.lifecycle.t;
import androidx.work.o;

/* loaded from: classes.dex */
public class c implements o {

    /* renamed from: c, reason: collision with root package name */
    private final t f351c = new t();

    /* renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.d f352d = androidx.work.impl.utils.futures.d.s();

    public c() {
        a(o.f5195b);
    }

    public void a(o.b bVar) {
        this.f351c.l(bVar);
        if (bVar instanceof o.b.c) {
            this.f352d.o((o.b.c) bVar);
        } else if (bVar instanceof o.b.a) {
            this.f352d.p(((o.b.a) bVar).a());
        }
    }
}
