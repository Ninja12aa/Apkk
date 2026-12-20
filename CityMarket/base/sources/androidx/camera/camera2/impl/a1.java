package androidx.camera.camera2.impl;

import O.AbstractC0961l;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/M;", "", "<anonymous>", "()Lte/M;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$updateRepeatingRequestAsync$1$1", f = "UseCaseCameraRequestControl.kt", l = {428}, m = "invokeSuspend", v = 1)
public final class a1 extends p077ed.i implements Function1<p045cd.b<? super p316te.M<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collection<UseCase> f12038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W0 f12040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a1(Collection<? extends UseCase> collection, boolean z10, W0 w10, p045cd.b<? super a1> bVar) {
        super(1, bVar);
        this.f12038b = collection;
        this.f12039c = z10;
        this.f12040d = w10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
        return new a1(this.f12038b, this.f12039c, this.f12040d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super p316te.M<? extends Unit>> bVar) {
        return ((a1) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12037a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
            return obj;
        }
        kotlin.q.b(obj);
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl: Building SessionConfig...");
        }
        p364x.C c10 = new p364x.C(this.f12038b, this.f12039c);
        SessionConfig extractTemplate = ((SessionConfig.g) c10.f37132e.getValue()).c() ? (SessionConfig) c10.f37133f.getValue() : null;
        if (extractTemplate == null) {
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Using default SessionConfig");
            }
            SessionConfig.b bVar = new SessionConfig.b();
            bVar.f13656b.f13744c = 1;
            extractTemplate = bVar.c();
            Intrinsics.checkNotNullExpressionValue(extractTemplate, "build(...)");
        }
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl: SessionConfig built. Updating state...");
        }
        W0 w10 = this.f12040d;
        LinkedHashMap linkedHashMap = w10.f11940k;
        UseCaseCameraRequestControl.Type type = UseCaseCameraRequestControl.Type.SESSION_CONFIG;
        W0.a aVar = W0.f11927l;
        l1 executor = w10.f11934e.f12274e;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(extractTemplate, "<this>");
        C1302a.C0161a c0161a = new C1302a.C0161a();
        androidx.camera.core.impl.i iVar = extractTemplate.f13652g;
        if (!iVar.a().equals(androidx.camera.core.impl.u.f13788a)) {
            CaptureRequest.Key CONTROL_AE_TARGET_FPS_RANGE = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_TARGET_FPS_RANGE, "CONTROL_AE_TARGET_FPS_RANGE");
            c0161a.e(CONTROL_AE_TARGET_FPS_RANGE, iVar.a());
        }
        Config config = iVar.f13736b;
        Intrinsics.checkNotNullExpressionValue(config, "getImplementationOptions(...)");
        c0161a.d(config);
        Intrinsics.checkNotNullParameter(extractTemplate, "<this>");
        O.q0 q0Var = iVar.f13741g;
        Intrinsics.checkNotNullExpressionValue(q0Var, "getTagBundle(...)");
        Intrinsics.checkNotNullParameter(q0Var, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Set<String> setKeySet = q0Var.f5405a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "listKeys(...)");
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Iterator it2 = it;
            Object obj2 = q0Var.f5405a.get(str2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Any");
            linkedHashMap2.put(str2, obj2);
            it = it2;
            q0Var = q0Var;
        }
        LinkedHashMap linkedHashMapQ = p174kotlin.collections.I.q(linkedHashMap2);
        Intrinsics.checkNotNullParameter(extractTemplate, "<this>");
        Intrinsics.checkNotNullParameter(executor, "callbackExecutor");
        C1322k.a aVar2 = C1322k.f12233d;
        List<AbstractC0961l> list = iVar.f13739e;
        Intrinsics.checkNotNullExpressionValue(list, "getRepeatingCameraCaptureCallbacks(...)");
        List<AbstractC0961l> callbacks = list;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(executor, "executor");
        C1322k c1322k = new C1322k();
        Iterator<T> it3 = callbacks.iterator();
        while (it3.hasNext()) {
            c1322k.a((AbstractC0961l) it3.next(), executor);
        }
        Set setC = p174kotlin.collections.N.c(c1322k);
        Intrinsics.checkNotNullParameter(extractTemplate, "$this$extractTemplate");
        linkedHashMap.put(type, new W0.b(c0161a, linkedHashMapQ, setC, E.N.a(iVar.f13737c), null));
        List listUnmodifiableList = Collections.unmodifiableList(iVar.f13735a);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "getSurfaces(...)");
        LinkedHashSet linkedHashSetB = w10.f11932c.b(listUnmodifiableList);
        String str3 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "UseCaseCameraRequestControlImpl: State update processing.");
        }
        W0.b bVarP = W0.p(w10.f11940k);
        this.f12037a = 1;
        Object objR = w10.r(bVarP, linkedHashSetB, this);
        return objR == coroutineSingletons ? coroutineSingletons : objR;
    }
}
