package B;

import androidx.camera.camera2.impl.C1303a0;
import androidx.camera.camera2.impl.m1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraModule_Companion_ProvideCamera2CameraControlFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<p380y.e> f215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<m1> f216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<C1303a0> f217c;

    private f(dagger.internal.d<p380y.e> dVar, dagger.internal.d<m1> dVar2, dagger.internal.d<C1303a0> dVar3) {
        this.f215a = dVar;
        this.f216b = dVar2;
        this.f217c = dVar3;
    }

    public static D.a a(p380y.e compat, m1 threads, C1303a0 requestListener) {
        e.f214a.getClass();
        Intrinsics.checkNotNullParameter(compat, "compat");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        D.a.f1111e.getClass();
        Intrinsics.checkNotNullParameter(compat, "compat");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        return new D.a(compat, threads, requestListener, null);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f215a.get(), this.f216b.get(), this.f217c.get());
    }
}
