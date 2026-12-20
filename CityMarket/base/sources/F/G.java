package F;

import G.C0626d;
import G.ThreadFactoryC0623a;
import G.ThreadFactoryC0624b;
import androidx.camera.camera2.pipe.internal.CameraPipeLifetime;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3286j0;
import p316te.H;
import p316te.InterfaceC3301r0;
import p316te.N0;

/* JADX INFO: compiled from: ThreadConfigModule_ProvideThreadsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class G implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f1825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<CameraPipeLifetime> f1826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC3301r0> f1827c;

    private G(F f10, dagger.internal.d<CameraPipeLifetime> dVar, dagger.internal.d<InterfaceC3301r0> dVar2) {
        this.f1825a = f10;
        this.f1826b = dVar;
        this.f1827c = dVar2;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, ye.d] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, te.G] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, ye.d] */
    public static G.y a(F f10, CameraPipeLifetime cameraPipeLifetime, InterfaceC3301r0 cameraPipeJob) {
        f10.getClass();
        Intrinsics.checkNotNullParameter(cameraPipeLifetime, "cameraPipeLifetime");
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        ArrayList arrayList = new ArrayList();
        androidx.camera.camera2.pipe.h.g gVar = f10.f1820a;
        Executor executorA = gVar.f13154c;
        int i10 = f10.f1824e;
        if (executorA == null) {
            C0626d.f2330a.getClass();
            ThreadFactoryC0624b threadFactoryC0624bB = C0626d.b(C0626d.f2332c, "CXCP-IO-");
            Intrinsics.checkNotNullParameter(threadFactoryC0624bB, "<this>");
            executorA = C0626d.a(new ThreadFactoryC0623a(i10, threadFactoryC0624bB), 8);
            arrayList.add(executorA);
        }
        Executor executor = executorA;
        p316te.C cA = C3286j0.a(executor);
        Executor executorA2 = gVar.f13153b;
        if (executorA2 == null) {
            C0626d.f2330a.getClass();
            ThreadFactoryC0624b threadFactoryC0624bB2 = C0626d.b(C0626d.f2332c, "CXCP-BG-");
            Intrinsics.checkNotNullParameter(threadFactoryC0624bB2, "<this>");
            executorA2 = C0626d.a(new ThreadFactoryC0623a(i10, threadFactoryC0624bB2), f10.f1822c);
            arrayList.add(executorA2);
        }
        Executor executor2 = executorA2;
        p316te.C cA2 = C3286j0.a(executor2);
        Executor executorA3 = gVar.f13152a;
        if (executorA3 == null) {
            C0626d.f2330a.getClass();
            ThreadFactoryC0624b threadFactoryC0624bB3 = C0626d.b(C0626d.f2332c, "CXCP-");
            Intrinsics.checkNotNullParameter(threadFactoryC0624bB3, "<this>");
            executorA3 = C0626d.a(new ThreadFactoryC0623a(f10.f1823d, threadFactoryC0624bB3), f10.f1821b);
            arrayList.add(executorA3);
        }
        Executor executor3 = executorA3;
        p316te.C cA3 = C3286j0.a(executor3);
        cameraPipeLifetime.a(CameraPipeLifetime.ShutdownType.THREAD, new D(0, arrayList));
        Function0 eVar = gVar.f13157f;
        if (eVar == null) {
            eVar = new Ee.e(1, f10, cameraPipeLifetime);
        }
        Function0 function0 = eVar;
        B.x xVar = new B.x(1, f10, cameraPipeLifetime);
        I i11 = new I();
        I i12 = new I();
        ?? r10 = gVar.f13158g;
        if (r10 != 0) {
            i11.f31220a = r10;
            i12.f31220a = r10;
        } else {
            i11.f31220a = H.a(CoroutineContext.Element.a.c(cA3, new N0(cameraPipeJob)).k(new p316te.F("CXCP")));
            i12.f31220a = H.a(CoroutineContext.Element.a.c(new p316te.F("CXCP-Dispatch"), new N0(cameraPipeJob)));
            cameraPipeLifetime.a(CameraPipeLifetime.ShutdownType.SCOPE, new A3.c(2, i11, i12));
        }
        return new G.y((p316te.G) i11.f31220a, (p316te.G) i12.f31220a, executor, cA, executor2, cA2, executor3, cA3, function0, xVar);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1825a, this.f1826b.get(), this.f1827c.get());
    }
}
