package G2;

import org.jetbrains.annotations.NotNull;
import p193m3.j;

/* JADX INFO: compiled from: CoreComponent.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    @NotNull
    public static final a a() {
        a.f2408a.getClass();
        j jVar = a.C0032a.f2410b;
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalStateException("DependencyContainer has to be setup first!");
    }
}
