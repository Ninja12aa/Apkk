package androidx.camera.camera2.pipe;

import E.C0575p;
import E.InterfaceC0569j;
import E.InterfaceC0570k;
import E.T;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p316te.N;
import p363we.C3328h;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: CameraBackend.kt */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    @Nullable
    g a(@NotNull String str);

    @Nullable
    default Object b(@NotNull CameraGraph.a aVar, @NotNull p045cd.b<? super o> bVar) {
        o.f13352b.getClass();
        return o.a(0);
    }

    @Nullable
    Set<Set<C0575p>> c();

    @NotNull
    void d();

    @NotNull
    InterfaceC0570k e(@NotNull InterfaceC0569j interfaceC0569j, @NotNull e eVar, @NotNull CameraGraph.a aVar, @NotNull H.p pVar, @NotNull v vVar, @NotNull T t10);

    @NotNull
    default InterfaceC3325e<List<C0575p>> f() {
        Object objG = g();
        if (objG == null) {
            objG = EmptyList.f31207a;
        }
        return new C3328h(objG);
    }

    @Nullable
    ArrayList g();

    @NotNull
    N i();
}
