package F;

import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.H;
import p316te.InterfaceC3301r0;
import p316te.N0;
import p395ye.C3391d;

/* JADX INFO: compiled from: SharedCameraGraphModules_Companion_ProvideCameraGraphCoroutineScopeFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class z implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<G.y> f1937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC3301r0> f1938b;

    private z(dagger.internal.d<G.y> dVar, dagger.internal.d<InterfaceC3301r0> dVar2) {
        this.f1937a = dVar;
        this.f1938b = dVar2;
    }

    public static C3391d a(G.y threads, InterfaceC3301r0 cameraPipeJob) {
        y.f1936a.getClass();
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        N0 n10 = new N0(cameraPipeJob);
        p316te.C c10 = threads.f2397h;
        p316te.F f10 = new p316te.F("CXCP-Graph");
        c10.getClass();
        return H.a(CoroutineContext.Element.a.c(CoroutineContext.Element.a.c(f10, c10), n10));
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1937a.get(), this.f1938b.get());
    }
}
