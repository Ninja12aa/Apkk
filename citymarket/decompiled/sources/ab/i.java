package ab;

import java.util.LinkedHashSet;
import java.util.Set;
import va.f0;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final Set f639a = new LinkedHashSet();

    public final synchronized void a(f0 f0Var) {
        aa.k.f(f0Var, "route");
        this.f639a.remove(f0Var);
    }

    public final synchronized void b(f0 f0Var) {
        aa.k.f(f0Var, "failedRoute");
        this.f639a.add(f0Var);
    }

    public final synchronized boolean c(f0 f0Var) {
        aa.k.f(f0Var, "route");
        return this.f639a.contains(f0Var);
    }
}
