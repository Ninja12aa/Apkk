package p400z3;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DependencyContainer.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    @NotNull
    public static final c a() {
        c.f38245a.getClass();
        b bVar = c.a.f38247b;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("DependencyContainer has to be setup first!");
    }

    public static final void b(@NotNull b container) {
        Intrinsics.checkNotNullParameter(container, "container");
        c.f38245a.getClass();
        if (c.a.f38247b == null) {
            c.a.f38247b = container;
        }
    }
}
