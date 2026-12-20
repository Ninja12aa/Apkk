package F;

import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2ControllerConfig_ProvideStreamGraphFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0618c implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0617b f1835a;

    private C0618c(C0617b c0617b) {
        this.f1835a = c0617b;
    }

    public static H.y a(C0617b c0617b) {
        androidx.camera.camera2.pipe.v vVar = c0617b.f1832e;
        Intrinsics.d(vVar, "null cannot be cast to non-null type androidx.camera.camera2.pipe.graph.StreamGraphImpl");
        return (H.y) vVar;
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f1835a);
    }
}
