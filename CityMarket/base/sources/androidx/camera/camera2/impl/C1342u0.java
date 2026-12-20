package androidx.camera.camera2.impl;

import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FocusMeteringControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.FocusMeteringControl$triggerFocusTimeout$1", f = "FocusMeteringControl.kt", l = {280}, m = "invokeSuspend", v = 1)
public final class C1342u0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s<androidx.camera.core.I> f12359c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1342u0(long j10, InterfaceC3302s<androidx.camera.core.I> interfaceC3302s, p045cd.b<? super C1342u0> bVar) {
        super(2, bVar);
        this.f12358b = j10;
        this.f12359c = interfaceC3302s;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1342u0(this.f12358b, this.f12359c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1342u0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12357a;
        long j10 = this.f12358b;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f12357a = 1;
            if (p316te.P.a(j10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "triggerFocusTimeout: completing with focus result unsuccessful after " + j10 + " ms");
        }
        androidx.camera.core.I iA = androidx.camera.core.I.a(false);
        Intrinsics.checkNotNullExpressionValue(iA, "create(...)");
        this.f12359c.f0(iA);
        return Unit.f31176a;
    }
}
