package androidx.camera.camera2.impl;

import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlashControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.FlashControl$applyScreenFlash$3", f = "FlashControl.kt", l = {188}, m = "invokeSuspend", v = 1)
public final class C1325l0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s<Unit> f12250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f12251c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325l0(InterfaceC3302s<Unit> interfaceC3302s, long j10, p045cd.b<? super C1325l0> bVar) {
        super(2, bVar);
        this.f12250b = interfaceC3302s;
        this.f12251c = j10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1325l0(this.f12250b, this.f12251c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1325l0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12249a;
        long j10 = this.f12251c;
        if (i10 == 0) {
            kotlin.q.b(obj);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "applyScreenFlash: Waiting for ScreenFlashListener to be completed");
            }
            this.f12249a = 1;
            obj = p364x.t.b(this.f12250b, j10, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            String str2 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "applyScreenFlash: ScreenFlashListener completed");
            }
        } else {
            String str3 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "applyScreenFlash: ScreenFlashListener completion timed out after " + j10 + " ms");
            }
        }
        return Unit.f31176a;
    }
}
