package androidx.camera.camera2.impl;

import android.util.Log;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3273d;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$defaultNoFlashCapture$$inlined$invoke$1", f = "CapturePipeline.kt", l = {312, 885}, m = "invokeSuspend", v = 1)
public final class C1345w extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f12380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f12382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1345w(List list, p045cd.b bVar, boolean z10, CapturePipelineImpl capturePipelineImpl) {
        super(2, bVar);
        this.f12380b = list;
        this.f12381c = z10;
        this.f12382d = capturePipelineImpl;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1345w(this.f12380b, bVar, this.f12381c, this.f12382d);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1345w) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12379a;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.q.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#defaultNoFlashCapture: Unlocking 3A done");
            }
            return Unit.f31176a;
        }
        kotlin.q.b(obj);
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal");
        }
        List list = this.f12380b;
        this.f12379a = 1;
        if (C3273d.b(list, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        String str3 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal done");
        }
        if (this.f12381c) {
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#defaultNoFlashCapture: Unlocking 3A");
            }
            long j10 = U.f11911b;
            this.f12379a = 2;
            if (CapturePipelineImpl.e(this.f12382d, j10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            String str4 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#defaultNoFlashCapture: Unlocking 3A done");
            }
        }
        return Unit.f31176a;
    }
}
