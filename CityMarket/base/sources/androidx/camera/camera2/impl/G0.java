package androidx.camera.camera2.impl;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.InterfaceC1427n;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.State3AControl$update$$inlined$confineLaunch$1", f = "State3AControl.kt", l = {}, m = "invokeSuspend", v = 1)
public final class G0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f11768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p174kotlin.jvm.internal.H f11769b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(p045cd.b bVar, E0 e10, p174kotlin.jvm.internal.H h10) {
        super(2, bVar);
        this.f11768a = e10;
        this.f11769b = h10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new G0(bVar, this.f11768a, this.f11769b);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((G0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        E0.a aVar;
        int iIntValue;
        List listI0;
        int i10 = 1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        E0 e10 = this.f11768a;
        long j10 = this.f11769b.f31219a;
        UseCaseCameraRequestControl useCaseCameraRequestControl = e10.f11743e;
        if (useCaseCameraRequestControl == null) {
            e10.d(new InterfaceC1427n.a("Camera is not active."));
        } else {
            synchronized (e10.f11742d) {
                z10 = j10 == e10.f11745g;
            }
            if (z10) {
                synchronized (e10.f11742d) {
                    aVar = new E0.a(e10.f11746h, e10.f11747i, e10.f11748j, e10.f11749k, e10.f11750l);
                }
                int iE = e10.e(aVar.f11751a, aVar.f11753c, aVar.f11754d);
                Integer num = aVar.f11755e;
                int i11 = 4;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    int i12 = aVar.f11752b;
                    iIntValue = (i12 == 1 || i12 != 3) ? 4 : 3;
                }
                Pair pair = new Pair(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(C1330o.d(e10.f11739a.getF12302c(), iE)));
                CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                androidx.camera.camera2.pipe.g f12302c = e10.f11739a.getF12302c();
                Intrinsics.checkNotNullParameter(f12302c, "<this>");
                if (C1330o.b(f12302c).contains(Integer.valueOf(iIntValue))) {
                    i11 = iIntValue;
                } else if (!C1330o.b(f12302c).contains(4)) {
                    i11 = C1330o.b(f12302c).contains(1) ? 1 : 0;
                }
                Pair pair2 = new Pair(key, Integer.valueOf(i11));
                CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
                androidx.camera.camera2.pipe.g f12302c2 = e10.f11739a.getF12302c();
                Intrinsics.checkNotNullParameter(f12302c2, "<this>");
                try {
                    p316te.M<Unit> mJ = useCaseCameraRequestControl.j(p174kotlin.collections.I.h(pair, pair2, new Pair(key2, Integer.valueOf((C1330o.c(f12302c2).contains(1) || C1330o.c(f12302c2).contains(1)) ? 1 : 0))), UseCaseCameraRequestControl.Type.DEFAULT, V0.f11921b);
                    synchronized (e10.f11742d) {
                        listI0 = CollectionsKt.i0(e10.f11744f);
                    }
                    mJ.L(new S.k(i10, listI0, e10));
                } catch (Exception e11) {
                    e10.d(e11);
                }
            }
        }
        return Unit.f31176a;
    }
}
