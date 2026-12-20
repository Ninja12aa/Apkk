package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.hardware.camera2.CameraManager;
import java.util.ArrayList;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lve/w;", "", "LE/p;", "", "<anonymous>", "(Lve/w;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2DeviceCache$createCameraIdListFlow$1", f = "Camera2DeviceCache.kt", l = {235}, m = "invokeSuspend", v = 1)
public final class C1379j0 extends p077ed.i implements Function2<p348ve.w<? super List<? extends C0575p>>, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1389o0 f12951c;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.j0$a */
    /* JADX INFO: compiled from: Camera2DeviceCache.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/camera2/pipe/compat/j0$a", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1389o0 f12952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p348ve.w<List<C0575p>> f12953b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C1389o0 c1389o0, p348ve.w<? super List<C0575p>> wVar) {
            this.f12952a = c1389o0;
            this.f12953b = wVar;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAvailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            C1389o0.a(this.f12952a, this.f12953b, cameraId, true);
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraUnavailable(String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            C1389o0.a(this.f12952a, this.f12953b, cameraId, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1379j0(C1389o0 c1389o0, p045cd.b<? super C1379j0> bVar) {
        super(2, bVar);
        this.f12951c = c1389o0;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        C1379j0 c1379j0 = new C1379j0(this.f12951c, bVar);
        c1379j0.f12950b = obj;
        return c1379j0;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p348ve.w<? super List<? extends C0575p>> wVar, p045cd.b<? super Unit> bVar) {
        return ((C1379j0) create(wVar, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12949a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            p348ve.w wVar = (p348ve.w) this.f12950b;
            a aVar = new a(this.f12951c, wVar);
            CameraManager cameraManager = this.f12951c.f13014a.get();
            cameraManager.registerAvailabilityCallback(aVar, this.f12951c.f13015b.a());
            C1389o0 c1389o0 = this.f12951c;
            synchronized (c1389o0.f13019f) {
                arrayList = c1389o0.f13020g;
            }
            if (arrayList != null) {
                this.f12951c.getClass();
                C1389o0.e(wVar, arrayList);
            } else {
                ArrayList arrayListD = this.f12951c.d();
                if (arrayListD != null) {
                    this.f12951c.getClass();
                    C1389o0.e(wVar, arrayListD);
                }
            }
            C1353a c1353a = new C1353a(3, cameraManager, aVar);
            this.f12949a = 1;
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
