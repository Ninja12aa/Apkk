package p032c0;

import O.D;
import O.InterfaceC0968t;
import android.os.Trace;
import androidx.camera.camera2.impl.e1;
import androidx.camera.core.C1435w;
import androidx.camera.core.CameraX;
import androidx.camera.core.UseCase;
import androidx.camera.core.g0;
import androidx.camera.core.impl.CameraInternal;
import androidx.lifecycle.InterfaceC1494q;
import java.util.Arrays;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p364x.C3349d;
import p364x.j;

/* JADX INFO: compiled from: ProcessCameraProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lc0/h;", "", "Lc0/d;", "lifecycleCameraProvider", "<init>", "(Lc0/d;)V", "a", "camera-lifecycle"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f16444b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final h f16445c = new h(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f16446a;

    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lc0/h$a;", "", "<init>", "()V", "Lc0/h;", "sAppInstance", "Lc0/h;", "camera-lifecycle"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private h(d dVar) {
        this.f16446a = dVar;
    }

    @NotNull
    public final b a(@NotNull InterfaceC1494q lifecycleOwner, @NotNull C1435w cameraSelector, @NotNull UseCase... useCases) {
        int iA;
        D d10;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        UseCase[] useCases2 = (UseCase[]) Arrays.copyOf(useCases, useCases.length);
        d dVar = this.f16446a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCases2, "useCases");
        p366x1.a.a("CX:bindToLifecycle");
        try {
            CameraX cameraX = dVar.f16429e;
            if (cameraX != null) {
                Intrinsics.c(cameraX);
                InterfaceC0968t interfaceC0968t = cameraX.f13443g;
                if (interfaceC0968t == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                iA = interfaceC0968t.getF37200e().a();
            } else {
                iA = 0;
            }
            if (iA == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            CameraX cameraX2 = dVar.f16429e;
            if (cameraX2 != null) {
                InterfaceC0968t interfaceC0968t2 = cameraX2.f13443g;
                if (interfaceC0968t2 == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                C3349d f37200e = interfaceC0968t2.getF37200e();
                synchronized (f37200e.f37186c) {
                    f37200e.f37190g = 1;
                    d10 = f37200e.f37187d;
                }
                if (d10 != null) {
                    f37200e.f37191h = false;
                    f37200e.f37188e = EmptyList.f31207a;
                    Iterator<CameraInternal> it = d10.h().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        CameraInternal next = it.next();
                        j jVar = next instanceof j ? (j) next : null;
                        if (jVar != null) {
                            e1 e1Var = jVar.f37225a;
                            synchronized (e1Var.f12152m) {
                                e1Var.f12157r = true;
                                Unit unit = Unit.f31176a;
                            }
                        }
                    }
                }
            }
            b bVarD = d.d(dVar, lifecycleOwner, cameraSelector, new g0(C2978n.t(useCases2), null, null, 6, null));
            Trace.endSection();
            return bVarD;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
