package androidx.camera.camera2.impl;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseSurfaceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0005\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lte/G;", "", "Landroid/view/Surface;", "kotlin.jvm.PlatformType", "", "<anonymous>", "(Lte/G;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseSurfaceManager$getSurfaces$2", f = "UseCaseSurfaceManager.kt", l = {258}, m = "invokeSuspend", v = 1)
public final class h1 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super List<Surface>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<O.K> f12202b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h1(List<? extends O.K> list, p045cd.b<? super h1> bVar) {
        super(2, bVar);
        this.f12202b = list;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new h1(this.f12202b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super List<Surface>> bVar) {
        return ((h1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12201a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            List<O.K> list = this.f12202b;
            ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(R.g.d(((O.K) it.next()).c()));
            }
            R.g.a aVar = R.g.f6424a;
            R.k kVar = new R.k(new ArrayList(arrayList), false, androidx.camera.core.impl.utils.executor.a.a());
            Intrinsics.checkNotNullExpressionValue(kVar, "successfulAsList(...)");
            this.f12201a = 1;
            obj = p111h0.d.a(kVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return obj;
    }
}
