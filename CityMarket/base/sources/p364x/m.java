package p364x;

import A.A;
import B.a;
import B.e;
import D0.f;
import E.C0575p;
import E.C0579u;
import E.InterfaceC0572m;
import O.C0960k;
import O.F;
import O.InterfaceC0967s;
import O.p0;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.adapter.SupportedSurfaceCombination;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1315g0;
import androidx.camera.camera2.impl.C1319i0;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.f0;
import androidx.camera.core.h0;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.b;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.collections.t;
import p174kotlin.jvm.internal.Intrinsics;
import p380y.p;

/* JADX INFO: compiled from: CameraSurfaceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lx/m;", "LO/s;", "Landroid/content/Context;", "context", "", "cameraComponent", "", "", "availableCameraIds", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Ljava/util/Set;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m implements InterfaceC0967s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f37253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f37254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f37255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public Object f37256d;

    public m(@NotNull Context context, @Nullable Object obj, @NotNull Set<String> availableCameraIds) throws f0 {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(availableCameraIds, "availableCameraIds");
        this.f37253a = context;
        Intrinsics.d(obj, "null cannot be cast to non-null type androidx.camera.camera2.config.CameraAppComponent");
        this.f37254b = (a) obj;
        this.f37255c = new Object();
        this.f37256d = I.f();
        try {
            c(CollectionsKt.i0(availableCameraIds));
        } catch (F e10) {
            throw new f0(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Map] */
    @Override // O.InterfaceC0967s
    @NotNull
    public final SurfaceConfig b(int i10, @NotNull String cameraId, int i11, @NotNull Size size, @NotNull StreamUseCase streamUseCase) {
        SupportedSurfaceCombination supportedSurfaceCombination;
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        f.a("No such camera id in supported combination list: ".concat(cameraId), this.f37256d.containsKey(cameraId));
        synchronized (this.f37255c) {
            supportedSurfaceCombination = (SupportedSurfaceCombination) this.f37256d.get(cameraId);
        }
        if (supportedSurfaceCombination != null) {
            return supportedSurfaceCombination.r(i10, i11, size, streamUseCase);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: ".concat(cameraId));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.Map] */
    @Override // O.U
    public final void c(@NotNull List<String> cameraIds) throws F {
        List<String> listS;
        Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
        synchronized (this.f37255c) {
            listS = CollectionsKt.S(cameraIds, this.f37256d.keySet());
            Unit unit = Unit.f31176a;
        }
        if (!listS.isEmpty()) {
            String str = C1306c.f12063a;
            if (h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Creating new surface combinations for: " + listS);
            }
        }
        a aVar = this.f37254b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!listS.isEmpty()) {
            try {
                for (String str2 : listS) {
                    InterfaceC0572m interfaceC0572mB = aVar.b();
                    C0575p.b(str2);
                    g gVarC = interfaceC0572mB.c(str2, null);
                    if (gVarC != null) {
                        CameraCharacteristics.Key SCALER_STREAM_CONFIGURATION_MAP = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP, "SCALER_STREAM_CONFIGURATION_MAP");
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) gVarC.l0(SCALER_STREAM_CONFIGURATION_MAP);
                        androidx.camera.camera2.compat.quirk.a aVar2 = new androidx.camera.camera2.compat.quirk.a(gVarC, new p(streamConfigurationMap, new A(gVarC, streamConfigurationMap)));
                        Context context = this.f37253a;
                        e.f214a.getClass();
                        linkedHashMap.put(str2, new SupportedSurfaceCombination(context, gVarC, e.a.a(str2, aVar2), Build.VERSION.SDK_INT >= 35 ? new C1319i0(gVarC, aVar.a(), aVar2) : androidx.camera.core.featuregroup.impl.a.f13611b));
                    }
                }
            } catch (C0579u e10) {
                throw new F("Failed to query camera metadata", e10);
            } catch (Exception e11) {
                throw new F("Failed to build surface combinations", e11);
            }
        }
        synchronized (this.f37255c) {
            try {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str3 : cameraIds) {
                    if (this.f37256d.containsKey(str3)) {
                        Object obj = this.f37256d.get(str3);
                        Intrinsics.c(obj);
                        linkedHashMap2.put(str3, obj);
                    }
                }
                linkedHashMap2.putAll(linkedHashMap);
                this.f37256d = linkedHashMap2;
                String str4 = C1306c.f12063a;
                if (h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Committed new surface combination map. Total cameras: " + linkedHashMap2.size());
                }
                Unit unit2 = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // O.InterfaceC0967s
    @NotNull
    public final p0 d(int i10, @NotNull String cameraId, @NotNull ArrayList attachedSurfaces, @NotNull LinkedHashMap sizesMap, @NotNull VideoStabilization videoStabilization, boolean z10, boolean z11) {
        SupportedSurfaceCombination supportedSurfaceCombination;
        boolean z12;
        LinkedHashMap linkedHashMap;
        boolean z13;
        int i11;
        int i12;
        int i13;
        SupportedSurfaceCombination.CheckingMethod checkingMethod;
        ArrayList arrayList;
        List list;
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(attachedSurfaces, "existingSurfaces");
        Intrinsics.checkNotNullParameter(sizesMap, "newUseCaseConfigsSupportedSizeMap");
        Intrinsics.checkNotNullParameter(videoStabilization, "videoStabilization");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        f.a("No such camera id in supported combination list: ".concat(cameraId), this.f37256d.containsKey(cameraId));
        synchronized (this.f37255c) {
            supportedSurfaceCombination = (SupportedSurfaceCombination) this.f37256d.get(cameraId);
        }
        if (supportedSurfaceCombination == null) {
            throw new IllegalArgumentException("No such camera id in supported combination list: ".concat(cameraId));
        }
        Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
        Intrinsics.checkNotNullParameter(sizesMap, "newUseCaseConfigsSupportedSizeMap");
        Intrinsics.checkNotNullParameter(videoStabilization, "videoStabilization");
        C1315g0 c1315g0 = supportedSurfaceCombination.f11570y;
        synchronized (c1315g0.f12185c) {
            c1315g0.f12188f = c1315g0.a();
            Unit unit = Unit.f31176a;
        }
        if (supportedSurfaceCombination.f11567v == null) {
            supportedSurfaceCombination.d();
        } else {
            C0960k c0960k = new C0960k(((C0960k) supportedSurfaceCombination.n()).f5373a, ((C0960k) supportedSurfaceCombination.n()).f5374b, supportedSurfaceCombination.f11570y.c(), ((C0960k) supportedSurfaceCombination.n()).f5376d, ((C0960k) supportedSurfaceCombination.n()).f5377e, ((C0960k) supportedSurfaceCombination.n()).f5378f, ((C0960k) supportedSurfaceCombination.n()).f5379g, ((C0960k) supportedSurfaceCombination.n()).f5380h, ((C0960k) supportedSurfaceCombination.n()).f5381i);
            Intrinsics.checkNotNullExpressionValue(c0960k, "create(...)");
            Intrinsics.checkNotNullParameter(c0960k, "<set-?>");
            supportedSurfaceCombination.f11567v = c0960k;
        }
        C.g.a aVar = C.g.f896f;
        Set newUseCaseConfigs = sizesMap.keySet();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
        Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
        int i14 = 10;
        ArrayList arrayList2 = new ArrayList(q.m(attachedSurfaces, 10));
        Iterator it = attachedSurfaces.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((b) it.next()).f()));
        }
        ArrayList arrayList3 = new ArrayList(q.m(newUseCaseConfigs, 10));
        Iterator it2 = newUseCaseConfigs.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((v) it2.next()).H()));
        }
        ArrayList arrayListV = CollectionsKt.V(arrayList3, arrayList2);
        if (arrayListV.isEmpty()) {
            z12 = false;
            break;
        }
        Iterator it3 = arrayListV.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z12 = false;
                break;
            }
            if (((Number) it3.next()).intValue() == 1) {
                z12 = true;
                break;
            }
        }
        if (z12 && !arrayListV.isEmpty()) {
            Iterator it4 = arrayListV.iterator();
            while (it4.hasNext()) {
                if (((Number) it4.next()).intValue() != 1) {
                    throw new IllegalArgumentException("All sessionTypes should be high-speed when any of them is high-speed");
                }
            }
        }
        if (z12) {
            C.g gVar = supportedSurfaceCombination.f11545C;
            gVar.getClass();
            Intrinsics.checkNotNullParameter(sizesMap, "sizesMap");
            List listA = C.g.a(CollectionsKt.i0(sizesMap.values()));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : listA) {
                if (((List) gVar.f902e.getValue()).contains((Size) obj)) {
                    arrayList4.add(obj);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(H.c(sizesMap.size()));
            for (Map.Entry entry : sizesMap.entrySet()) {
                Object key = entry.getKey();
                List list2 = (List) entry.getValue();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : list2) {
                    if (arrayList4.contains((Size) obj2)) {
                        arrayList5.add(obj2);
                    }
                }
                linkedHashMap2.put(key, arrayList5);
            }
            linkedHashMap = linkedHashMap2;
        } else {
            linkedHashMap = sizesMap;
        }
        List<v> listI0 = CollectionsKt.i0(linkedHashMap.keySet());
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator it5 = listI0.iterator();
        while (it5.hasNext()) {
            int iR = ((v) it5.next()).r();
            if (!arrayList7.contains(Integer.valueOf(iR))) {
                arrayList7.add(Integer.valueOf(iR));
            }
        }
        t.o(arrayList7);
        Intrinsics.checkNotNullParameter(arrayList7, "<this>");
        Collections.reverse(arrayList7);
        Iterator it6 = arrayList7.iterator();
        while (it6.hasNext()) {
            int iIntValue = ((Number) it6.next()).intValue();
            for (v vVar : listI0) {
                if (iIntValue == vVar.r()) {
                    arrayList6.add(Integer.valueOf(listI0.indexOf(vVar)));
                }
            }
        }
        LinkedHashMap linkedHashMapD = supportedSurfaceCombination.f11544B.d(attachedSurfaces, listI0, arrayList6);
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "resolvedDynamicRanges = " + linkedHashMapD);
        }
        SupportedSurfaceCombination.f11542D.getClass();
        Iterator it7 = attachedSurfaces.iterator();
        while (true) {
            if (!it7.hasNext()) {
                Iterator it8 = linkedHashMap.keySet().iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        z13 = false;
                        break;
                    }
                    if (((v) it8.next()).m() == 4101) {
                    }
                }
            } else if (((b) it7.next()).d() == 4101) {
            }
            z13 = true;
            break;
        }
        Iterator it9 = attachedSurfaces.iterator();
        Boolean boolValueOf = null;
        while (it9.hasNext()) {
            boolean zJ = ((b) it9.next()).j();
            if (boolValueOf != null && !boolValueOf.equals(Boolean.valueOf(zJ))) {
                throw new IllegalStateException("All isStrictFpsRequired should be the same");
            }
            boolValueOf = Boolean.valueOf(zJ);
        }
        Iterator it10 = listI0.iterator();
        while (it10.hasNext()) {
            boolean zO = ((v) it10.next()).O();
            if (boolValueOf != null && !boolValueOf.equals(Boolean.valueOf(zO))) {
                throw new IllegalStateException("All isStrictFpsRequired should be the same");
            }
            boolValueOf = Boolean.valueOf(zO);
        }
        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
        Range<Integer> FRAME_RATE_RANGE_UNSPECIFIED = u.f13788a;
        Intrinsics.checkNotNullExpressionValue(FRAME_RATE_RANGE_UNSPECIFIED, "FRAME_RATE_RANGE_UNSPECIFIED");
        Iterator it11 = attachedSurfaces.iterator();
        while (it11.hasNext()) {
            Range<Integer> rangeI = ((b) it11.next()).i();
            Intrinsics.checkNotNullExpressionValue(rangeI, "getTargetFrameRate(...)");
            FRAME_RATE_RANGE_UNSPECIFIED = SupportedSurfaceCombination.p(rangeI, FRAME_RATE_RANGE_UNSPECIFIED, zBooleanValue);
        }
        Iterator it12 = arrayList6.iterator();
        while (it12.hasNext()) {
            Range<Integer> rangeJ = ((v) listI0.get(((Number) it12.next()).intValue())).J(u.f13788a);
            Intrinsics.c(rangeJ);
            FRAME_RATE_RANGE_UNSPECIFIED = SupportedSurfaceCombination.p(rangeJ, FRAME_RATE_RANGE_UNSPECIFIED, zBooleanValue);
        }
        Pair pair = new Pair(Boolean.valueOf(zBooleanValue), FRAME_RATE_RANGE_UNSPECIFIED);
        boolean zBooleanValue2 = ((Boolean) pair.f31174a).booleanValue();
        Range range = (Range) pair.f31175b;
        boolean z14 = videoStabilization == VideoStabilization.PREVIEW;
        String str2 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "getSuggestedStreamSpecifications: isPreviewStabilizationSupported = " + supportedSurfaceCombination.f11565t + ", isFeatureComboInvocation = " + z11);
        }
        if (z14 && !supportedSurfaceCombination.f11565t && z11) {
            throw new IllegalArgumentException("Preview stabilization is not supported by the camera.");
        }
        Intrinsics.c(range);
        Iterator it13 = linkedHashMapD.values().iterator();
        do {
            if (!it13.hasNext()) {
                i14 = 8;
                break;
            }
        } while (((androidx.camera.core.F) it13.next()).f13469b != 10);
        SupportedSurfaceCombination.c cVar = new SupportedSurfaceCombination.c(i10, i14, z10, videoStabilization, z13, z12, z11, false, range, zBooleanValue2);
        supportedSurfaceCombination.u(cVar);
        Collection collectionValues = linkedHashMapD.values();
        if (z11) {
            ?? Contains = collectionValues.contains(androidx.camera.core.F.f13463e);
            Integer num = (Integer) range.getUpper();
            if (num != null && num.intValue() == 60) {
                i11 = 1;
                i12 = Contains + 1;
            } else {
                i11 = 1;
                i12 = Contains;
            }
            if (videoStabilization == VideoStabilization.ON || videoStabilization == VideoStabilization.PREVIEW) {
                i13 = i12;
                i13 = i12 + i11;
            }
            if (z13) {
                i13 += i11;
            }
            checkingMethod = i13 > i11 ? SupportedSurfaceCombination.CheckingMethod.WITH_FEATURE_COMBO : i13 == i11 ? SupportedSurfaceCombination.CheckingMethod.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT : SupportedSurfaceCombination.CheckingMethod.WITHOUT_FEATURE_COMBO;
        } else {
            checkingMethod = SupportedSurfaceCombination.CheckingMethod.WITHOUT_FEATURE_COMBO;
        }
        String str3 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "resolveSpecsByCheckingMethod: checkingMethod = " + checkingMethod);
        }
        int i15 = SupportedSurfaceCombination.d.f11587a[checkingMethod.ordinal()];
        if (i15 == 1) {
            SupportedSurfaceCombination.c cVarA = SupportedSurfaceCombination.c.a(cVar, false, null, 895);
            supportedSurfaceCombination.u(cVarA);
            return supportedSurfaceCombination.q(cVarA, attachedSurfaces, linkedHashMap, listI0, arrayList6, linkedHashMapD);
        }
        if (i15 == 2) {
            boolean z15 = cVar.f11583g;
            Range<Integer> range2 = cVar.f11585i;
            if (z15 && range2 == u.f13788a && cVar.f11584h) {
                range2 = L.b.f4509e;
            }
            SupportedSurfaceCombination.c cVarA2 = SupportedSurfaceCombination.c.a(cVar, true, range2, 639);
            supportedSurfaceCombination.u(cVarA2);
            return supportedSurfaceCombination.q(cVarA2, attachedSurfaces, linkedHashMap, listI0, arrayList6, linkedHashMapD);
        }
        if (i15 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        try {
            SupportedSurfaceCombination.c cVarA3 = SupportedSurfaceCombination.c.a(cVar, false, null, 895);
            supportedSurfaceCombination.u(cVarA3);
            arrayList = arrayList6;
            list = listI0;
            try {
                return supportedSurfaceCombination.q(cVarA3, attachedSurfaces, linkedHashMap, list, arrayList, linkedHashMapD);
            } catch (IllegalArgumentException e10) {
                e = e10;
                String str4 = C1306c.f12063a;
                if (h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Failed to find a supported combination without feature combo, trying again with feature combo", e);
                }
                SupportedSurfaceCombination.c cVarA4 = SupportedSurfaceCombination.c.a(cVar, true, null, 895);
                supportedSurfaceCombination.u(cVarA4);
                return supportedSurfaceCombination.q(cVarA4, attachedSurfaces, linkedHashMap, list, arrayList, linkedHashMapD);
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
            arrayList = arrayList6;
            list = listI0;
        }
    }
}
