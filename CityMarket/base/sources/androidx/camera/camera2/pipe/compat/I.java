package androidx.camera.camera2.pipe.compat;

import G.C0627e;
import android.os.Build;
import androidx.camera.camera2.pipe.internal.CameraPipeLifetime;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;
import p395ye.C3391d;

/* JADX INFO: compiled from: AudioRestrictionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B#\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/I;", "Landroidx/camera/camera2/pipe/compat/F;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime;", "cameraPipeLifetime", "Lte/r0;", "cameraPipeJob", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime;Lte/r0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C3391d f12570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0627e f12571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f12572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<F.a> f12574e;

    public I(@NotNull G.y threads, @NotNull CameraPipeLifetime cameraPipeLifetime, @NotNull InterfaceC3301r0 cameraPipeJob) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraPipeLifetime, "cameraPipeLifetime");
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        p316te.N0 n10 = new p316te.N0(cameraPipeJob);
        p316te.C c10 = threads.f2397h;
        p316te.F f10 = new p316te.F("CXCP-AudioRestrictionControllerImpl");
        c10.getClass();
        this.f12570a = p316te.H.a(CoroutineContext.Element.a.c(CoroutineContext.Element.a.c(f10, c10), n10));
        this.f12571b = new C0627e();
        this.f12572c = new Object();
        this.f12573d = new LinkedHashMap();
        this.f12574e = new CopyOnWriteArrayList<>();
        cameraPipeLifetime.a(CameraPipeLifetime.ShutdownType.SCOPE, new C6.h(this, 11));
    }

    @Override // androidx.camera.camera2.pipe.compat.F
    public final void a(@NotNull E0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        this.f12574e.remove(listener);
    }

    @Override // androidx.camera.camera2.pipe.compat.F
    public final void b(@NotNull C1365e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        synchronized (this.f12572c) {
            try {
                this.f12574e.add(listener);
                androidx.camera.camera2.pipe.a aVarD = d();
                if (aVarD != null) {
                    G.m.b(this.f12571b, this.f12570a, new G(listener, aVarD, null));
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.F
    public final void c(@NotNull H.b cameraGraph) {
        Intrinsics.checkNotNullParameter(cameraGraph, "cameraGraph");
        synchronized (this.f12572c) {
            androidx.camera.camera2.pipe.a aVarD = d();
            this.f12573d.remove(cameraGraph);
            androidx.camera.camera2.pipe.a aVarD2 = d();
            if (aVarD2 != null && !aVarD2.equals(aVarD)) {
                G.m.b(this.f12571b, this.f12570a, new H(this, aVarD2, null));
            }
            Unit unit = Unit.f31176a;
        }
    }

    public final androidx.camera.camera2.pipe.a d() {
        LinkedHashMap linkedHashMap = this.f12573d;
        androidx.camera.camera2.pipe.a.f12478b.getClass();
        int i10 = androidx.camera.camera2.pipe.a.f12480d;
        if (linkedHashMap.containsValue(androidx.camera.camera2.pipe.a.a(i10))) {
            return androidx.camera.camera2.pipe.a.a(i10);
        }
        synchronized (this.f12572c) {
        }
        int i11 = androidx.camera.camera2.pipe.a.f12479c;
        if (linkedHashMap.containsValue(androidx.camera.camera2.pipe.a.a(i11))) {
            return androidx.camera.camera2.pipe.a.a(i11);
        }
        synchronized (this.f12572c) {
        }
        if (linkedHashMap.containsValue(androidx.camera.camera2.pipe.a.a(0))) {
            return androidx.camera.camera2.pipe.a.a(0);
        }
        synchronized (this.f12572c) {
        }
        return null;
    }
}
