package B;

import E.Q;
import F.E;
import F.F;
import G.C0626d;
import G.ThreadFactoryC0623a;
import G.ThreadFactoryC0624b;
import Ie.T;
import Je.AbstractC0874a;
import O.K;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.adapter.SupportedSurfaceCombination;
import androidx.camera.camera2.pipe.internal.CameraPipeLifetime;
import androidx.camera.core.impl.SurfaceConfig;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f305c;

    public /* synthetic */ x(int i10, Object obj, Object obj2) {
        this.f303a = i10;
        this.f304b = obj;
        this.f305c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        String lowerCase;
        String[] strArrNames;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        Object obj = this.f305c;
        Object obj2 = this.f304b;
        switch (this.f303a) {
            case 0:
                Map map = (Map) obj2;
                if (map != null) {
                    return map;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                y yVar = (y) obj;
                Map<androidx.camera.camera2.pipe.k.a, K> map2 = yVar.f309d.get();
                Intrinsics.checkNotNullExpressionValue(map2, "get(...)");
                for (Map.Entry<androidx.camera.camera2.pipe.k.a, K> entry : map2.entrySet()) {
                    androidx.camera.camera2.pipe.k.a key = entry.getKey();
                    K value = entry.getValue();
                    androidx.camera.camera2.pipe.k kVarJ = yVar.a().getF2513c().j(key);
                    if (kVarJ != null) {
                        linkedHashMap.put(value, Q.a(kVarJ.f13289a));
                    }
                }
                return I.o(linkedHashMap);
            case 1:
                F f10 = (F) obj2;
                Executor executor = f10.f1820a.f13155d;
                if (executor != null) {
                    return executor;
                }
                C0626d.f2330a.getClass();
                ThreadFactoryC0624b threadFactoryC0624bB = C0626d.b(C0626d.f2332c, "CXCP-Camera-E");
                Intrinsics.checkNotNullParameter(threadFactoryC0624bB, "<this>");
                ThreadFactoryC0623a threadFactoryC0623a = new ThreadFactoryC0623a(f10.f1823d, threadFactoryC0624bB);
                Intrinsics.checkNotNullParameter(threadFactoryC0623a, "<this>");
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1, threadFactoryC0623a);
                Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
                ((CameraPipeLifetime) obj).a(CameraPipeLifetime.ShutdownType.THREAD, new E(executorServiceNewFixedThreadPool, z10 ? 1 : 0));
                return executorServiceNewFixedThreadPool;
            case 2:
                return Ge.j.a((String) obj2, Ge.l.d.f2507a, new Ge.f[0], new D7.b((T) obj, 3));
            case 3:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                AbstractC0874a abstractC0874a = (AbstractC0874a) obj;
                Ge.f fVar = (Ge.f) obj2;
                Object[] objArr = abstractC0874a.f4044a.f4082m && Intrinsics.a(fVar.getF2488b(), Ge.k.b.f2503a);
                Ke.t.d(fVar, abstractC0874a);
                int f3285c = fVar.getF2489c();
                for (int i10 = 0; i10 < f3285c; i10++) {
                    List<Annotation> listL = fVar.l(i10);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listL) {
                        if (obj3 instanceof Je.v) {
                            arrayList.add(obj3);
                        }
                    }
                    Je.v vVar = (Je.v) CollectionsKt.b0(arrayList);
                    if (vVar != null && (strArrNames = vVar.names()) != null) {
                        for (String lowerCase2 : strArrNames) {
                            if (objArr != false) {
                                lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            }
                            Ke.t.a(linkedHashMap2, fVar, lowerCase2, i10);
                        }
                    }
                    if (objArr == true) {
                        lowerCase = fVar.k(i10).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        Ke.t.a(linkedHashMap2, fVar, lowerCase, i10);
                    }
                }
                return linkedHashMap2.isEmpty() ? I.f() : linkedHashMap2;
            default:
                SupportedSurfaceCombination.b bVar = SupportedSurfaceCombination.f11542D;
                C.j jVar = C.j.f904a;
                androidx.camera.camera2.pipe.g cameraMetadata = ((SupportedSurfaceCombination) obj2).f11546a;
                jVar.getClass();
                Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
                List surfaceConfigs = (List) obj;
                Intrinsics.checkNotNullParameter(surfaceConfigs, "surfaceConfigs");
                if (Build.VERSION.SDK_INT >= 33) {
                    CameraCharacteristics.Key SCALER_AVAILABLE_STREAM_USE_CASES = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                    Intrinsics.checkNotNullExpressionValue(SCALER_AVAILABLE_STREAM_USE_CASES, "SCALER_AVAILABLE_STREAM_USE_CASES");
                    long[] jArr = (long[]) cameraMetadata.l0(SCALER_AVAILABLE_STREAM_USE_CASES);
                    if (jArr != null && jArr.length != 0) {
                        HashSet hashSet = new HashSet();
                        for (long j10 : jArr) {
                            hashSet.add(Long.valueOf(j10));
                        }
                        Iterator it = surfaceConfigs.iterator();
                        while (it.hasNext()) {
                            if (!hashSet.contains(Long.valueOf(((SurfaceConfig) it.next()).f13678c.getValue()))) {
                            }
                        }
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
