package androidx.camera.camera2.pipe.compat;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/J0;", "it", "", "<anonymous>", "(Landroidx/camera/camera2/pipe/compat/J0;)Z"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.AndroidCameraState$awaitClosed$2", f = "VirtualCamera.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1374h extends p077ed.i implements Function2<J0, p045cd.b<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12907a;

    public C1374h(p045cd.b<? super C1374h> bVar) {
        super(2, bVar);
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        C1374h c1374h = new C1374h(bVar);
        c1374h.f12907a = obj;
        return c1374h;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(J0 j10, p045cd.b<? super Boolean> bVar) {
        return ((C1374h) create(j10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        return Boolean.valueOf(((J0) this.f12907a) instanceof K0);
    }
}
