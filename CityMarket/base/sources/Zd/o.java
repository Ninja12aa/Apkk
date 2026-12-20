package Zd;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function1;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: ResolutionScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface o {

    /* JADX INFO: compiled from: ResolutionScope.kt */
    public static final class a {
        public static Collection a(o oVar, d dVar, int i10) {
            if ((i10 & 1) != 0) {
                dVar = d.f10390l;
            }
            l.f10411a.getClass();
            return oVar.d(dVar, l.a.f10413b);
        }
    }

    @NotNull
    Collection<InterfaceC3369g> d(@NotNull d dVar, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> function1);

    @Nullable
    InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Gd.b bVar);
}
