package C6;

import Z6.j;
import java.util.concurrent.atomic.AtomicReference;
import s3.k;

/* loaded from: classes.dex */
public final class f implements Z6.g {

    /* renamed from: a, reason: collision with root package name */
    public Z6.h f1187a;

    public f(Z6.f fVar, String str) {
        new j(fVar, str).a(new A6.e(this, 1));
    }

    public final void a() {
        Z6.h hVar = this.f1187a;
        if (hVar == null || hVar.f8205a.getAndSet(true)) {
            return;
        }
        k kVar = hVar.f8206b;
        if (((AtomicReference) kVar.f16022c).get() != hVar) {
            return;
        }
        j jVar = (j) kVar.f16023d;
        jVar.f8207a.l(jVar.f8208b, null);
    }
}
