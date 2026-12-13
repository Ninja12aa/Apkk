package Z4;

import java.util.Set;
import y5.C1540a;

/* loaded from: classes.dex */
public final class q implements y5.b {

    /* renamed from: a, reason: collision with root package name */
    public final Set f8166a;

    /* renamed from: b, reason: collision with root package name */
    public final y5.b f8167b;

    public q(Set set, y5.b bVar) {
        this.f8166a = set;
        this.f8167b = bVar;
    }

    @Override // y5.b
    public final void a(C1540a c1540a) {
        if (this.f8166a.contains(Q4.b.class)) {
            this.f8167b.a(c1540a);
            return;
        }
        throw new B6.b("Attempting to publish an undeclared event " + c1540a + ".");
    }
}
