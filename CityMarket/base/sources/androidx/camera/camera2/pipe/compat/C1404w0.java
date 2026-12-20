package androidx.camera.camera2.pipe.compat;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2MetadataCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroidx/camera/camera2/pipe/g;", "<anonymous>", "(Lte/G;)Landroidx/camera/camera2/pipe/g;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2MetadataCache$getCameraMetadata$3", f = "Camera2MetadataCache.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1404w0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super androidx.camera.camera2.pipe.g>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1406x0 f13084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13085b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1404w0(C1406x0 c1406x0, String str, p045cd.b<? super C1404w0> bVar) {
        super(2, bVar);
        this.f13084a = c1406x0;
        this.f13085b = str;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1404w0(this.f13084a, this.f13085b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super androidx.camera.camera2.pipe.g> bVar) {
        return ((C1404w0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        return this.f13084a.a(this.f13085b);
    }
}
