package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
public final class S0 {
    public static final p013ad.d a(Map map, H.y yVar) {
        p013ad.d builder = new p013ad.d();
        for (androidx.camera.camera2.pipe.k kVar : yVar.f2695i) {
            Surface surface = (Surface) map.get(E.Q.a(kVar.f13289a));
            if (surface != null) {
                Iterator<androidx.camera.camera2.pipe.s> it = kVar.f13290b.iterator();
                while (it.hasNext()) {
                    builder.put(E.H.a(it.next().getF2714a()), surface);
                }
            }
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.c();
    }

    @NotNull
    public static final C1373g1 b(@NotNull CameraGraph.a graphConfig, @NotNull H.y streamGraph, @NotNull Map<E.Q, ? extends Surface> surfaces) {
        Iterator<H.y.c> it;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        surfaces = surfaces;
        int i10 = 1;
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        Iterator it2 = ((p013ad.e) streamGraph.f2693g.entrySet()).iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            LinkedHashMap linkedHashMap6 = streamGraph.f2692f;
            if (!zHasNext) {
                for (androidx.camera.camera2.pipe.k kVar : streamGraph.f2695i) {
                    List<androidx.camera.camera2.pipe.s> list = kVar.f13290b;
                    int size = list.size();
                    int i11 = kVar.f13289a;
                    if (size == 1) {
                        Surface surface = surfaces.get(E.Q.a(i11));
                        if (surface != null) {
                            linkedHashMap4.put(E.H.a(((androidx.camera.camera2.pipe.s) CollectionsKt.Z(list)).getF2714a()), surface);
                        }
                    } else {
                        for (androidx.camera.camera2.pipe.s sVar : list) {
                            Object obj = linkedHashMap6.get(sVar);
                            if (obj == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            H.y.c cVar = (H.y.c) obj;
                            OutputConfiguration outputConfiguration = cVar.f2705f;
                            if (outputConfiguration == null) {
                                outputConfiguration = (OutputConfiguration) linkedHashMap5.get(cVar);
                            }
                            Surface surface2 = outputConfiguration != null ? outputConfiguration.getSurface() : surfaces.get(E.Q.a(i11));
                            if (surface2 != null) {
                                linkedHashMap4.put(E.H.a(sVar.getF2714a()), surface2);
                            }
                        }
                    }
                }
                Iterator<H.y.c> it3 = streamGraph.f2691e.iterator();
                C1395s c1395s = null;
                while (it3.hasNext()) {
                    H.y.c next = it3.next();
                    ArrayList arrayList2 = next.f2713n;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        Surface surface3 = surfaces.get(E.Q.a(((androidx.camera.camera2.pipe.k) it4.next()).f13289a));
                        if (surface3 != null) {
                            arrayList3.add(surface3);
                        }
                    }
                    OutputConfiguration outputConfiguration2 = next.f2705f;
                    if (outputConfiguration2 == null) {
                        outputConfiguration2 = (OutputConfiguration) linkedHashMap5.get(next);
                    }
                    OutputConfiguration outputConfiguration3 = outputConfiguration2;
                    ArrayList arrayList4 = next.f2713n;
                    if (outputConfiguration3 == null) {
                        androidx.camera.camera2.pipe.s.d dVar = next.f2706g;
                        boolean z10 = dVar != null;
                        it = it3;
                        linkedHashMap2 = linkedHashMap5;
                        Integer num = next.f2704e;
                        linkedHashMap = linkedHashMap4;
                        String str = next.f2703d;
                        if (z10 && arrayList3.size() != arrayList4.size()) {
                            C1395s.a aVar = C1395s.f13051b;
                            Intrinsics.c(dVar);
                            boolean z11 = arrayList4.size() > 1;
                            int iIntValue = num != null ? num.intValue() : -1;
                            String str2 = graphConfig.f12442a;
                            int i12 = C0575p.f1441b;
                            C1395s c1395sA = C1395s.a.a(aVar, null, null, dVar, next.f2707h, next.f2708i, next.f2709j, next.f2710k, next.f2712m, next.f2701b, z11, iIntValue, !Intrinsics.a(str, str2) ? str : null, 2);
                            if (c1395sA == null) {
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create AndroidOutputConfiguration for " + next);
                                }
                            } else {
                                arrayList.add(c1395sA);
                                Iterator it5 = arrayList4.iterator();
                                while (it5.hasNext()) {
                                    linkedHashMap3.put(E.Q.a(((androidx.camera.camera2.pipe.k) it5.next()).f13289a), c1395sA);
                                }
                            }
                        } else {
                            if (arrayList3.size() != arrayList4.size()) {
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj2 : arrayList4) {
                                    if (!surfaces.containsKey(E.Q.a(((androidx.camera.camera2.pipe.k) obj2).f13289a))) {
                                        arrayList5.add(obj2);
                                    }
                                }
                                throw new IllegalStateException(("Surfaces are not yet available for " + next + "! Missing surfaces for " + arrayList5 + '!').toString());
                            }
                            C1395s.a aVar2 = C1395s.f13051b;
                            Surface surface4 = (Surface) CollectionsKt.I(arrayList3);
                            boolean z12 = arrayList4.size() > 1;
                            int iIntValue2 = num != null ? num.intValue() : -1;
                            String str3 = graphConfig.f12442a;
                            int i13 = C0575p.f1441b;
                            C1395s c1395sA2 = C1395s.a.a(aVar2, surface4, null, null, next.f2707h, next.f2708i, next.f2709j, next.f2710k, next.f2712m, next.f2701b, z12, iIntValue2, !Intrinsics.a(str, str3) ? str : null, 6);
                            if (c1395sA2 == null) {
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create AndroidOutputConfiguration for " + next);
                                }
                            } else {
                                Iterator it6 = CollectionsKt.D(arrayList3).iterator();
                                while (it6.hasNext()) {
                                    c1395sA2.n((Surface) it6.next());
                                }
                                androidx.camera.camera2.pipe.k.a aVar3 = graphConfig.f12446e;
                                if (aVar3 != null) {
                                    androidx.camera.camera2.pipe.k kVarJ = streamGraph.j(aVar3);
                                    if (kVarJ == null) {
                                        throw new IllegalStateException("Postview Stream in StreamGraph cannot be null for reprocessing request");
                                    }
                                    if (c1395s == null && arrayList4.contains(kVarJ)) {
                                        c1395s = c1395sA2;
                                        it3 = it;
                                        linkedHashMap5 = linkedHashMap2;
                                        linkedHashMap4 = linkedHashMap;
                                    } else {
                                        arrayList.add(c1395sA2);
                                    }
                                } else {
                                    arrayList.add(c1395sA2);
                                }
                            }
                        }
                    } else {
                        if (arrayList3.size() != arrayList4.size()) {
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj3 : arrayList4) {
                                if (!surfaces.containsKey(E.Q.a(((androidx.camera.camera2.pipe.k) obj3).f13289a))) {
                                    arrayList6.add(obj3);
                                }
                            }
                            throw new IllegalStateException(("Surfaces are not yet available for " + next + "! Missing surfaces for " + arrayList6 + '!').toString());
                        }
                        arrayList.add(new C1395s(outputConfiguration3, false, 1, null, null));
                        it = it3;
                        linkedHashMap = linkedHashMap4;
                        linkedHashMap2 = linkedHashMap5;
                    }
                    it3 = it;
                    linkedHashMap5 = linkedHashMap2;
                    linkedHashMap4 = linkedHashMap;
                }
                return new C1373g1(arrayList, linkedHashMap3, c1395s, linkedHashMap4);
            }
            Map.Entry entry = (Map.Entry) it2.next();
            int i14 = ((E.Q) entry.getKey()).f1385a;
            androidx.camera.camera2.pipe.media.m mVar = (androidx.camera.camera2.pipe.media.m) entry.getValue();
            androidx.camera.camera2.pipe.k kVarA = streamGraph.a(i14);
            if (kVarA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            List<androidx.camera.camera2.pipe.s> list2 = kVarA.f13290b;
            if (list2.size() != i10) {
                if (Build.VERSION.SDK_INT < 31) {
                    throw new IllegalArgumentException("Cannot configure multiple outputs pre-S!");
                }
                Object objL = mVar.l(p174kotlin.jvm.internal.J.f31221a.b(androidx.camera.camera2.pipe.media.e.class));
                if (objL == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                List<OutputConfiguration> list3 = ((androidx.camera.camera2.pipe.media.e) objL).f13331e;
                if (list3.size() != list2.size()) {
                    throw new IllegalStateException("Check failed.");
                }
                int size2 = list2.size();
                int i15 = 0;
                while (i15 < size2) {
                    androidx.camera.camera2.pipe.s sVar2 = list2.get(i15);
                    OutputConfiguration outputConfiguration4 = list3.get(i15);
                    Object obj4 = linkedHashMap6.get(sVar2);
                    if (obj4 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    H.y.c cVar2 = (H.y.c) obj4;
                    Iterator it7 = it2;
                    if (cVar2.f2705f != null) {
                        throw new IllegalStateException("External OutputConfiguration shouldn't be set in multi-output streams configured with ImageSource.Config");
                    }
                    linkedHashMap5.put(cVar2, outputConfiguration4);
                    i10 = 1;
                    i15++;
                    it2 = it7;
                }
            }
        }
    }
}
