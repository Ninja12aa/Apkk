package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.Executor;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2CameraStatusMonitor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lve/w;", "Landroidx/camera/camera2/pipe/internal/g$a;", "", "<anonymous>", "(Lve/w;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraStatusMonitor$cameraStatusFlow$1", f = "Camera2CameraStatusMonitor.kt", l = {114}, m = "invokeSuspend", v = 1)
public final class Z extends p077ed.i implements Function2<p348ve.w<? super androidx.camera.camera2.pipe.internal.g.a>, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1354a0 f12776c;

    /* JADX INFO: compiled from: Camera2CameraStatusMonitor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/camera2/pipe/compat/Z$a", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p348ve.w<androidx.camera.camera2.pipe.internal.g.a> f12777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1354a0 f12778b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(p348ve.w<? super androidx.camera.camera2.pipe.internal.g.a> wVar, C1354a0 c1354a0) {
            this.f12777a = wVar;
            this.f12778b = c1354a0;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAccessPrioritiesChanged() {
            G.i iVar = G.i.f2339a;
            iVar.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "Camera access priorities have changed");
            }
            Object objA = p348ve.n.a(this.f12777a, androidx.camera.camera2.pipe.internal.g.a.b.f13211a);
            if (objA instanceof ve.l.c) {
                p348ve.l.b(objA);
                iVar.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to emit CameraPrioritiesChanged");
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAvailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            if (Intrinsics.a(cameraId, this.f12778b.f12787b)) {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Camera " + cameraId + " has become available");
                }
                C0575p.b(cameraId);
                Object objA = p348ve.n.a(this.f12777a, new androidx.camera.camera2.pipe.internal.g.a.C0173a(cameraId, null));
                if (objA instanceof ve.l.c) {
                    p348ve.l.b(objA);
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to emit CameraAvailable(" + cameraId + ')');
                    }
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraUnavailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            if (Intrinsics.a(cameraId, this.f12778b.f12787b)) {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Camera " + cameraId + " has become unavailable");
                }
                C0575p.b(cameraId);
                Object objA = p348ve.n.a(this.f12777a, new androidx.camera.camera2.pipe.internal.g.a.c(cameraId, null));
                if (objA instanceof ve.l.c) {
                    p348ve.l.b(objA);
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to emit CameraUnavailable(" + cameraId + ')');
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(C1354a0 c1354a0, p045cd.b<? super Z> bVar) {
        super(2, bVar);
        this.f12776c = c1354a0;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        Z z10 = new Z(this.f12776c, bVar);
        z10.f12775b = obj;
        return z10;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p348ve.w<? super androidx.camera.camera2.pipe.internal.g.a> wVar, p045cd.b<? super Unit> bVar) {
        return ((Z) create(wVar, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12774a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            p348ve.w wVar = (p348ve.w) this.f12775b;
            C1354a0 c1354a0 = this.f12776c;
            a callback = new a(wVar, c1354a0);
            if (Build.VERSION.SDK_INT >= 28) {
                CameraManager cameraManager = c1354a0.f12788c;
                Intrinsics.checkNotNullExpressionValue(cameraManager, "access$getManager$p(...)");
                Executor executor = c1354a0.f12786a.f2396g;
                int i11 = C1403w.f13083a;
                Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
                Intrinsics.checkNotNullParameter(executor, "executor");
                Intrinsics.checkNotNullParameter(callback, "callback");
                cameraManager.registerAvailabilityCallback(executor, callback);
            } else {
                c1354a0.f12788c.registerAvailabilityCallback(callback, c1354a0.f12786a.a());
            }
            C1353a c1353a = new C1353a(2, c1354a0, callback);
            this.f12774a = 1;
            if (p348ve.u.a(wVar, c1353a, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return Unit.f31176a;
    }
}
