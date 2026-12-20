package androidx.camera.camera2.pipe.compat;

import android.os.Build;
import androidx.camera.camera2.pipe.CameraGraph;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CaptureSessionsModule_ProvideSessionFactoryFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1377i0 implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<C1392q> f12931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<C1390p> f12932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<r> f12933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<C1397t> f12934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.d<C1382l> f12935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.d<CameraGraph.a> f12936f;

    private C1377i0(dagger.internal.d<C1392q> dVar, dagger.internal.d<C1390p> dVar2, dagger.internal.d<r> dVar3, dagger.internal.d<C1397t> dVar4, dagger.internal.d<C1382l> dVar5, dagger.internal.d<CameraGraph.a> dVar6) {
        this.f12931a = dVar;
        this.f12932b = dVar2;
        this.f12933c = dVar3;
        this.f12934d = dVar4;
        this.f12935e = dVar5;
        this.f12936f = dVar6;
    }

    public static R0 a(Yc.a<C1392q> androidMProvider, Yc.a<C1390p> androidMHighSpeedProvider, Yc.a<r> androidNProvider, Yc.a<C1397t> androidPProvider, Yc.a<C1382l> androidExtensionProvider, CameraGraph.a graphConfig) {
        r rVar;
        C1375h0.f12908a.getClass();
        Intrinsics.checkNotNullParameter(androidMProvider, "androidMProvider");
        Intrinsics.checkNotNullParameter(androidMHighSpeedProvider, "androidMHighSpeedProvider");
        Intrinsics.checkNotNullParameter(androidNProvider, "androidNProvider");
        Intrinsics.checkNotNullParameter(androidPProvider, "androidPProvider");
        Intrinsics.checkNotNullParameter(androidExtensionProvider, "androidExtensionProvider");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        int i10 = graphConfig.f12449h;
        CameraGraph.d.f12474b.getClass();
        if (CameraGraph.d.a(i10, CameraGraph.d.f12476d)) {
            if (Build.VERSION.SDK_INT < 31) {
                throw new IllegalStateException("Cannot use Extension sessions below Android S");
            }
            C1382l c1382l = androidExtensionProvider.get();
            Intrinsics.checkNotNullExpressionValue(c1382l, "get(...)");
            rVar = c1382l;
        } else if (Build.VERSION.SDK_INT >= 28) {
            C1397t c1397t = androidPProvider.get();
            Intrinsics.checkNotNullExpressionValue(c1397t, "get(...)");
            rVar = c1397t;
        } else {
            if (CameraGraph.d.a(graphConfig.f12449h, CameraGraph.d.f12475c)) {
                C1390p c1390p = androidMHighSpeedProvider.get();
                Intrinsics.checkNotNullExpressionValue(c1390p, "get(...)");
                rVar = c1390p;
            } else {
                r rVar2 = androidNProvider.get();
                Intrinsics.checkNotNullExpressionValue(rVar2, "get(...)");
                rVar = rVar2;
            }
        }
        dagger.internal.c.b(rVar);
        return rVar;
    }

    @Override // Yc.a
    public final Object get() {
        CameraGraph.a aVar = this.f12936f.get();
        return a(this.f12931a, this.f12932b, this.f12933c, this.f12934d, this.f12935e, aVar);
    }
}
