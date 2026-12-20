package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import android.hardware.camera2.CameraAccessException;
import android.util.Log;
import java.util.ArrayList;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Lb0/d;", "<anonymous>", "(Lte/G;)Lb0/d;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2DeviceCache$getOrInitializeDeviceSetupCompat$deferred$1$1$1", f = "Camera2DeviceCache.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1383l0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super p016b0.d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1389o0 f12976b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383l0(String str, C1389o0 c1389o0, p045cd.b<? super C1383l0> bVar) {
        super(2, bVar);
        this.f12975a = str;
        this.f12976b = c1389o0;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1383l0(this.f12975a, this.f12976b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super p016b0.d> bVar) {
        return ((C1383l0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        G.i.f2339a.getClass();
        boolean z10 = G.i.f2340b;
        String str = this.f12975a;
        if (z10) {
            Log.d("CXCP", "Initializing CameraDeviceSetupCompat for " + ((Object) C0575p.c(str)));
        }
        C1389o0 c1389o0 = this.f12976b;
        androidx.camera.camera2.pipe.internal.c cVar = c1389o0.f13016c;
        try {
            p016b0.e eVar = (p016b0.e) c1389o0.f13025l.getValue();
            eVar.getClass();
            ArrayList arrayList = new ArrayList();
            p016b0.f fVar = eVar.f16185a;
            if (fVar != null) {
                arrayList.add(fVar.a(str));
            }
            p016b0.c cVar2 = eVar.f16186b;
            if (cVar2 != null) {
                try {
                    arrayList.add(cVar2.a(str));
                } catch (UnsupportedOperationException unused) {
                }
            }
            return new p016b0.a(arrayList);
        } catch (Exception e10) {
            if (e10 instanceof CameraAccessException) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.a.a((CameraAccessException) e10), str, true);
            } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.f1435k, str, false);
            } else {
                if (!(e10 instanceof IllegalStateException)) {
                    throw e10;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            return null;
        }
    }
}
