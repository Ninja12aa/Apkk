package androidx.camera.camera2.pipe;

import E.C0564e;
import E.C0575p;
import E.C0577s;
import E.InterfaceC0563d;
import E.InterfaceC0572m;
import F.C0622g;
import G.C0628f;
import android.os.Trace;
import androidx.camera.camera2.impl.C1319i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraPipe.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/i;", "Landroidx/camera/camera2/pipe/h;", "LF/h;", "component", "<init>", "(LF/h;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final F.h f13159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f13161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13162e;

    public i(@NotNull F.h component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.f13159b = component;
        this.f13160c = j.f13288a.b();
        this.f13161d = new Object();
    }

    @Override // androidx.camera.camera2.pipe.h
    @NotNull
    public final InterfaceC0572m a() {
        androidx.camera.camera2.pipe.internal.b bVar;
        synchronized (this.f13161d) {
            if (this.f13162e) {
                throw new IllegalStateException("Check failed.");
            }
            bVar = ((F.t) this.f13159b).f1918x.get();
        }
        return bVar;
    }

    @Override // androidx.camera.camera2.pipe.h
    @NotNull
    public final CameraGraph b(@NotNull CameraGraph.a config) {
        CameraGraph cameraGraphE;
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this.f13161d) {
            if (this.f13162e) {
                throw new IllegalStateException("Check failed.");
            }
            e.f13127b.getClass();
            cameraGraphE = e(config, new e("CameraGraph-" + e.f13128c.b(), null));
        }
        return cameraGraphE;
    }

    @Override // androidx.camera.camera2.pipe.h
    @Nullable
    public final Object c(@NotNull CameraGraph.a aVar, @NotNull C1319i0.a aVar2) {
        b f13195f;
        synchronized (this.f13161d) {
            try {
                if (this.f13162e) {
                    throw new IllegalStateException("Check failed.");
                }
                InterfaceC0563d interfaceC0563d = aVar.f12456o;
                if (interfaceC0563d != null) {
                    f13195f = interfaceC0563d.a(((F.t) this.f13159b).f1919y.get());
                } else {
                    String str = aVar.f12455n;
                    if (str != null) {
                        b bVarB = ((F.t) this.f13159b).f1917w.get().b(str);
                        if (bVarB == null) {
                            throw new IllegalStateException(("Failed to initialize " + ((Object) C0564e.b(str)) + " from " + aVar).toString());
                        }
                        f13195f = bVarB;
                    } else {
                        f13195f = ((F.t) this.f13159b).f1917w.get().getF13195f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f13195f != null) {
            return f13195f.b(aVar, aVar2);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // androidx.camera.camera2.pipe.h
    @NotNull
    public final C0577s d() {
        C0577s c0577s;
        synchronized (this.f13161d) {
            if (this.f13162e) {
                throw new IllegalStateException("Check failed.");
            }
            c0577s = ((F.t) this.f13159b).f1920z.get();
        }
        return c0577s;
    }

    public final CameraGraph e(CameraGraph.a aVar, e eVar) {
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection("CXCP#CameraGraph-" + ((Object) C0575p.c(aVar.f12442a)));
            return new F.s(new F.r(((F.t) this.f13159b).f1897c).f1871a, new C0622g(aVar, eVar)).f1890s.get();
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.camera.camera2.pipe.h
    public final void shutdown() {
        synchronized (this.f13161d) {
            if (this.f13162e) {
                throw new IllegalStateException("Check failed.");
            }
            ((F.t) this.f13159b).f1899e.get().b();
            this.f13162e = true;
            Unit unit = Unit.f31176a;
        }
    }

    @NotNull
    public final String toString() {
        return "CameraPipe-" + this.f13160c;
    }
}
