package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseSurfaceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseSurfaceManager$setupAsync$1$4", f = "UseCaseSurfaceManager.kt", l = {}, m = "invokeSuspend", v = 1)
public final class i1 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p364x.C f12214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.K.a f12215b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(p364x.C c10, O.K.a aVar, p045cd.b<? super i1> bVar) {
        super(2, bVar);
        this.f12214a = c10;
        this.f12215b = aVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new i1(this.f12214a, this.f12215b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((i1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        O.K k10 = this.f12215b.f5304a;
        Intrinsics.checkNotNullExpressionValue(k10, "getDeferrableSurface(...)");
        this.f12214a.a(k10);
        return Unit.f31176a;
    }
}
