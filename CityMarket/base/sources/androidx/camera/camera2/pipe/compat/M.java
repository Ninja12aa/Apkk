package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;
import p363we.C3322b;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/M;", "Landroidx/camera/camera2/pipe/compat/B0;", "LYc/a;", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "LG/y;", "threads", "Lte/r0;", "cameraPipeJob", "<init>", "(LYc/a;LG/y;Lte/r0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class M implements B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yc.a<CameraManager> f12604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G.y f12605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC3301r0 f12606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C3322b f12607d;

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lve/w;", "LE/p;", "", "<anonymous>", "(Lve/w;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraAvailabilityMonitor$availableCameraFlow$1", f = "RetryingCameraStateOpener.kt", l = {158}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p348ve.w<? super C0575p>, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f12609b;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/camera2/pipe/compat/M$a$a", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0165a extends CameraManager.AvailabilityCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p348ve.w<C0575p> f12611a;

            /* JADX WARN: Multi-variable type inference failed */
            public C0165a(p348ve.w<? super C0575p> wVar) {
                this.f12611a = wVar;
            }

            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public final void onCameraAvailable(String cameraIdString) {
                Intrinsics.checkNotNullParameter(cameraIdString, "cameraIdString");
                C0575p.b(cameraIdString);
                p348ve.n.a(this.f12611a, C0575p.a(cameraIdString));
            }
        }

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = M.this.new a(bVar);
            aVar.f12609b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p348ve.w<? super C0575p> wVar, p045cd.b<? super Unit> bVar) {
            return ((a) create(wVar, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            int i10 = 1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f12608a;
            if (i11 == 0) {
                kotlin.q.b(obj);
                p348ve.w wVar = (p348ve.w) this.f12609b;
                C0165a callback = new C0165a(wVar);
                M m10 = M.this;
                CameraManager cameraManager = m10.f12604a.get();
                int i12 = Build.VERSION.SDK_INT;
                G.y yVar = m10.f12605b;
                if (i12 >= 28) {
                    Intrinsics.c(cameraManager);
                    Executor executor = (Executor) yVar.f2399j.getValue();
                    int i13 = C1403w.f13083a;
                    Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
                    Intrinsics.checkNotNullParameter(executor, "executor");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    cameraManager.registerAvailabilityCallback(executor, callback);
                } else {
                    cameraManager.registerAvailabilityCallback(callback, yVar.a());
                }
                C1353a c1353a = new C1353a(i10, cameraManager, callback);
                this.f12608a = 1;
                if (p348ve.u.a(wVar, c1353a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    public M(@NotNull Yc.a<CameraManager> cameraManager, @NotNull G.y threads, @NotNull InterfaceC3301r0 cameraPipeJob) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        this.f12604a = cameraManager;
        this.f12605b = threads;
        this.f12606c = cameraPipeJob;
        this.f12607d = new C3322b(new a(null), null, 0, null, 14, null);
    }
}
