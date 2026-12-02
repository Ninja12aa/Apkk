package okhttp3.internal.connection;

import a6.c0;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.m;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class RouteDatabase {

    @NotNull
    private final Set<c0> _failedRoutes = new LinkedHashSet();

    public final synchronized void connected(@NotNull c0 c0Var) {
        h.f(c0Var, "route");
        this._failedRoutes.remove(c0Var);
    }

    public final synchronized void failed(@NotNull c0 c0Var) {
        h.f(c0Var, "failedRoute");
        this._failedRoutes.add(c0Var);
    }

    @NotNull
    public final synchronized Set<c0> getFailedRoutes() {
        return m.X(this._failedRoutes);
    }

    public final synchronized boolean shouldPostpone(@NotNull c0 c0Var) {
        h.f(c0Var, "route");
        return this._failedRoutes.contains(c0Var);
    }
}
