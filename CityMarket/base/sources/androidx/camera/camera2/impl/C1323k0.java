package androidx.camera.camera2.impl;

import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlashControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.FlashControl$applyScreenFlash$2", f = "FlashControl.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1323k0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f12237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1335q0 f12238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.U.k f12239c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1323k0(long j10, C1335q0 c1335q0, androidx.camera.core.U.k kVar, p045cd.b<? super C1323k0> bVar) {
        super(2, bVar);
        this.f12237a = j10;
        this.f12238b = c1335q0;
        this.f12239c = kVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1323k0(this.f12237a, this.f12238b, this.f12239c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1323k0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        long jCurrentTimeMillis = System.currentTimeMillis() + this.f12237a;
        androidx.camera.core.U.j jVar = this.f12238b.f12311h;
        if (jVar != null) {
            jVar.a(jCurrentTimeMillis, this.f12239c);
        }
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "applyScreenFlash: ScreenFlash.apply() invoked, expirationTimeMillis = " + jCurrentTimeMillis);
        }
        return Unit.f31176a;
    }
}
