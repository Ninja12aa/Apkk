package androidx.camera.camera2.impl;

import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.impl.SessionConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseSurfaceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)Z"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseSurfaceManager$setupAsync$1$deferred$1", f = "UseCaseSurfaceManager.kt", l = {97}, m = "invokeSuspend", v = 1)
public final class j1 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p364x.C f12227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f12228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<O.K> f12229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f12230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map<O.K, E.Q> f12231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CameraGraph f12232h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j1(p364x.C c10, k1 k1Var, List<? extends O.K> list, long j10, Map<O.K, E.Q> map, CameraGraph cameraGraph, p045cd.b<? super j1> bVar) {
        super(2, bVar);
        this.f12227c = c10;
        this.f12228d = k1Var;
        this.f12229e = list;
        this.f12230f = j10;
        this.f12231g = map;
        this.f12232h = cameraGraph;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        j1 j1Var = new j1(this.f12227c, this.f12228d, this.f12229e, this.f12230f, this.f12231g, this.f12232h, bVar);
        j1Var.f12226b = obj;
        return j1Var;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Boolean> bVar) {
        return ((j1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        p316te.G g10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12225a;
        try {
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.G g11 = (p316te.G) this.f12226b;
                if (!((SessionConfig.g) this.f12227c.f37132e.getValue()).c()) {
                    throw new IllegalStateException("Check failed.");
                }
                k1 k1Var = this.f12228d;
                List<O.K> list = this.f12229e;
                long j10 = this.f12230f;
                this.f12226b = g11;
                this.f12225a = 1;
                Object objC = k1.c(k1Var, list, j10, this);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                g10 = g11;
                obj = objC;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (p316te.G) this.f12226b;
                kotlin.q.b(obj);
            }
            List list2 = (List) obj;
            if (!p316te.H.d(g10) || list2.isEmpty()) {
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(4, "CXCP")) {
                    Log.i(C1306c.f12063a, "Failed to get Surfaces: isActive=" + p316te.H.d(g10) + ", surfaces=" + list2);
                }
                return Boolean.FALSE;
            }
            this.f12228d.getClass();
            if (list2.isEmpty() || list2.contains(null)) {
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "Surface setup failed: Some Surfaces are invalid");
                }
                this.f12227c.a(this.f12229e.get(list2.indexOf(null)));
                return Boolean.FALSE;
            }
            k1 k1Var2 = this.f12228d;
            Object obj2 = k1Var2.f12244e;
            List<O.K> list3 = this.f12229e;
            synchronized (obj2) {
                try {
                    List<O.K> list4 = list3;
                    int iC = p174kotlin.collections.H.c(p174kotlin.collections.q.m(list4, 10));
                    if (iC < 16) {
                        iC = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                    for (Object obj3 : list4) {
                        Object obj4 = list2.get(list3.indexOf((O.K) obj3));
                        if (obj4 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        linkedHashMap.put((Surface) obj4, obj3);
                    }
                    k1Var2.f12247h = linkedHashMap;
                    k1.d(k1Var2);
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Map<O.K, E.Q> map = this.f12231g;
            List<O.K> list5 = this.f12229e;
            CameraGraph cameraGraph = this.f12232h;
            k1 k1Var3 = this.f12228d;
            for (Map.Entry<O.K, E.Q> entry : map.entrySet()) {
                int i11 = entry.getValue().f1385a;
                Surface surface = (Surface) list2.get(list5.indexOf(entry.getKey()));
                String str3 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Configured " + surface + " for " + ((Object) E.Q.b(i11)));
                }
                cameraGraph.v0(i11, surface);
                k1Var3.f12242c.b(i11, entry.getKey(), cameraGraph);
            }
            String str4 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(4, "CXCP")) {
                Log.i(C1306c.f12063a, "Surface setup complete");
            }
            return Boolean.TRUE;
        } catch (O.K.a e10) {
            String str5 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "Failed to get Surfaces: Surfaces closed", e10);
            }
            p364x.C c10 = this.f12227c;
            O.K k10 = e10.f5304a;
            Intrinsics.checkNotNullExpressionValue(k10, "getDeferrableSurface(...)");
            c10.a(k10);
            return Boolean.FALSE;
        } catch (p316te.S0 unused) {
            String str6 = C1306c.f12063a;
            long j11 = this.f12230f;
            if (androidx.camera.core.h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "Failed to get Surfaces within " + j11 + " ms");
            }
            return Boolean.FALSE;
        }
    }
}
