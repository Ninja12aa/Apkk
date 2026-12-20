package C;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.F;
import androidx.camera.core.h0;
import androidx.camera.core.impl.v;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicRangeResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LC/e;", "", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "<init>", "(Landroidx/camera/camera2/pipe/g;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p380y.h f892c;

    /* JADX INFO: compiled from: DynamicRangeResolver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LC/e$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f893a = new a();

        private a() {
        }

        @Nullable
        public static F a(@NotNull androidx.camera.camera2.pipe.g cameraMetadata) {
            Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
            CameraCharacteristics.Key REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE = CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE;
            Intrinsics.checkNotNullExpressionValue(REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE, "REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE");
            Long l9 = (Long) cameraMetadata.l0(REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l9 == null) {
                return null;
            }
            d.f887a.getClass();
            return (F) d.f888b.get(l9);
        }
    }

    public e(@NotNull androidx.camera.camera2.pipe.g cameraMetadata) {
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        this.f890a = cameraMetadata;
        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
        int[] iArr = (int[]) cameraMetadata.l0(REQUEST_AVAILABLE_CAPABILITIES);
        this.f891b = iArr != null ? C2978n.o(iArr, 18) : false;
        p380y.h.f37605b.getClass();
        this.f892c = y.h.a.a(cameraMetadata);
    }

    public static boolean a(F f10, F f11) {
        int i10;
        if (!f11.b()) {
            throw new IllegalStateException(("Fully specified range " + f11 + " not actually fully specified.").toString());
        }
        int i11 = f10.f13468a;
        int i12 = f11.f13468a;
        if (i11 == 2 && i12 == 1) {
            return false;
        }
        return (i11 == 2 || i11 == 0 || i11 == i12) && ((i10 = f10.f13469b) == 0 || i10 == f11.f13469b);
    }

    public static boolean b(F f10, F f11, LinkedHashSet linkedHashSet) {
        if (linkedHashSet.contains(f11)) {
            return a(f10, f11);
        }
        String str = C1306c.f12063a;
        if (!h0.e(3, "CXCP")) {
            return false;
        }
        Log.d(C1306c.f12063a, "DynamicRangeResolver: Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + f10 + "\nCandidate dynamic range:\n  " + f11);
        return false;
    }

    public static F c(F f10, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        if (f10.f13468a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            F f11 = (F) it.next();
            int i10 = f11.f13468a;
            if (!f11.b()) {
                throw new IllegalStateException("Fully specified DynamicRange must have fully defined encoding.");
            }
            if (i10 != 1 && b(f10, f11, linkedHashSet2)) {
                return f11;
            }
        }
        return null;
    }

    public static void e(LinkedHashSet linkedHashSet, F dynamicRange, p380y.h hVar) {
        D0.f.g("Cannot update already-empty constraints.", !linkedHashSet.isEmpty());
        hVar.getClass();
        Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
        Set<F> setC = hVar.f37606a.c(dynamicRange);
        if (setC.isEmpty()) {
            return;
        }
        Set setL0 = CollectionsKt.l0(linkedHashSet);
        linkedHashSet.retainAll(setC);
        if (linkedHashSet.isEmpty()) {
            throw new IllegalArgumentException(("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + dynamicRange + "\nConstraints:\n  " + setC + "\nExisting constraints:\n  " + setL0).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x021f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0229  */
    /* JADX WARN: Code duplicated, block: B:85:0x0235  */
    /* JADX WARN: Code duplicated, block: B:92:0x024d  */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x024d, please report this as an issue */
    @NotNull
    public final LinkedHashMap d(@NotNull ArrayList existingSurfaces, @NotNull List newUseCaseConfigs, @NotNull List useCasePriorityOrder) {
        String str;
        String str2;
        Iterator it;
        Set<F> set;
        Iterator it2;
        F f10;
        F fA;
        Intrinsics.checkNotNullParameter(existingSurfaces, "existingSurfaces");
        Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
        Intrinsics.checkNotNullParameter(useCasePriorityOrder, "useCasePriorityOrder");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it3 = existingSurfaces.iterator();
        while (true) {
            str = "getDynamicRange(...)";
            if (!it3.hasNext()) {
                break;
            }
            F fC = ((androidx.camera.core.impl.b) it3.next()).c();
            Intrinsics.checkNotNullExpressionValue(fC, "getDynamicRange(...)");
            linkedHashSet.add(fC);
        }
        p380y.h hVar = this.f892c;
        Set<F> setA = hVar.f37606a.a();
        LinkedHashSet linkedHashSetK0 = CollectionsKt.k0(setA);
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(linkedHashSetK0, (F) it4.next(), hVar);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = useCasePriorityOrder.iterator();
        while (it5.hasNext()) {
            v vVar = (v) newUseCaseConfigs.get(((Number) it5.next()).intValue());
            F fI = vVar.i();
            Intrinsics.checkNotNullExpressionValue(fI, "getDynamicRange(...)");
            if (fI.equals(F.f13461c)) {
                arrayList3.add(vVar);
            } else {
                int i10 = fI.f13468a;
                if (i10 != 2) {
                    int i11 = fI.f13469b;
                    if ((i10 == 0 || i11 != 0) && (i10 != 0 || i11 == 0)) {
                        arrayList.add(vVar);
                    }
                }
                arrayList2.add(vVar);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            v vVar2 = (v) it6.next();
            F fI2 = vVar2.i();
            Intrinsics.checkNotNullExpressionValue(fI2, str);
            String strK = vVar2.K();
            Intrinsics.checkNotNullExpressionValue(strK, "getTargetName(...)");
            if (fI2.b()) {
                if (linkedHashSetK0.contains(fI2)) {
                    f10 = fI2;
                } else {
                    f10 = null;
                }
                set = setA;
                str2 = str;
                it = it6;
            } else {
                int i12 = fI2.f13468a;
                int i13 = fI2.f13469b;
                if (i12 != 1 || i13 != 0) {
                    F SDR = c(fI2, linkedHashSet, linkedHashSetK0);
                    str2 = str;
                    it = it6;
                    if (SDR == null) {
                        SDR = c(fI2, linkedHashSet2, linkedHashSetK0);
                        if (SDR == null) {
                            SDR = F.f13462d;
                            set = setA;
                            Intrinsics.checkNotNullExpressionValue(SDR, "SDR");
                            if (!b(fI2, SDR, linkedHashSetK0)) {
                                if (i12 != 2 || (i13 != 10 && i13 != 0)) {
                                    it2 = linkedHashSetK0.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            f10 = null;
                                            break;
                                        }
                                        SDR = (F) it2.next();
                                        if (SDR.b()) {
                                            throw new IllegalStateException("Candidate dynamic range must be fully specified.");
                                        }
                                        if (!SDR.equals(F.f13462d) && a(fI2, SDR)) {
                                            String str3 = C1306c.f12063a;
                                            if (h0.e(3, "CXCP")) {
                                                Log.d(C1306c.f12063a, "DynamicRangeResolver: Resolved dynamic range for use case " + strK + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + fI2 + "\n->\n" + SDR);
                                            }
                                        }
                                    }
                                } else {
                                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        a.f893a.getClass();
                                        fA = a.a(this.f890a);
                                        if (fA != null) {
                                            linkedHashSet3.add(fA);
                                        }
                                    } else {
                                        fA = null;
                                    }
                                    F HLG_10_BIT = F.f13463e;
                                    Intrinsics.checkNotNullExpressionValue(HLG_10_BIT, "HLG_10_BIT");
                                    linkedHashSet3.add(HLG_10_BIT);
                                    F fC2 = c(fI2, linkedHashSet3, linkedHashSetK0);
                                    if (fC2 == null) {
                                        it2 = linkedHashSetK0.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                f10 = null;
                                                break;
                                            }
                                            SDR = (F) it2.next();
                                            if (SDR.b()) {
                                                throw new IllegalStateException("Candidate dynamic range must be fully specified.");
                                            }
                                            if (!SDR.equals(F.f13462d)) {
                                                String str4 = C1306c.f12063a;
                                                if (h0.e(3, "CXCP")) {
                                                    Log.d(C1306c.f12063a, "DynamicRangeResolver: Resolved dynamic range for use case " + strK + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + fI2 + "\n->\n" + SDR);
                                                }
                                            }
                                        }
                                    } else {
                                        String str5 = C1306c.f12063a;
                                        if (h0.e(3, "CXCP")) {
                                            String str6 = C1306c.f12063a;
                                            StringBuilder sbQ = C1443e.q("DynamicRangeResolver: Resolved dynamic range for use case ", strK, "from ");
                                            sbQ.append(fC2.equals(fA) ? "recommended" : "required");
                                            sbQ.append(" 10-bit supported dynamic range.\n");
                                            sbQ.append(fI2);
                                            sbQ.append("\n->\n");
                                            sbQ.append(fC2);
                                            Log.d(str6, sbQ.toString());
                                        }
                                        f10 = fC2;
                                    }
                                }
                            } else {
                                String str7 = C1306c.f12063a;
                                if (h0.e(3, "CXCP")) {
                                    Log.d(C1306c.f12063a, "DynamicRangeResolver: Resolved dynamic range for use case " + strK + " to no compatible HDR dynamic ranges.\n" + fI2 + "\n->\n" + SDR);
                                }
                            }
                            f10 = SDR;
                            break;
                        }
                        String str8 = C1306c.f12063a;
                        if (h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "DynamicRangeResolver: Resolved dynamic range for use case " + strK + " from concurrently bound use case.\n" + fI2 + "\n->\n" + SDR);
                        }
                    } else {
                        String str9 = C1306c.f12063a;
                        if (h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "DynamicRangeResolver: Resolved dynamic range for use case " + strK + " from existing attached surface.\n" + fI2 + "\n->\n" + SDR);
                        }
                    }
                    set = setA;
                    f10 = SDR;
                    break;
                }
                F f11 = F.f13462d;
                if (linkedHashSetK0.contains(f11)) {
                    f10 = f11;
                } else {
                    f10 = null;
                }
                set = setA;
                str2 = str;
                it = it6;
            }
            if (f10 == null) {
                throw new IllegalArgumentException("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  " + vVar2.K() + "\nRequested dynamic range:\n  " + fI2 + "\nSupported dynamic ranges:\n  " + set + "\nConstrained set of concurrent dynamic ranges:\n  " + linkedHashSetK0);
            }
            e(linkedHashSetK0, f10, hVar);
            linkedHashMap.put(vVar2, f10);
            if (!linkedHashSet.contains(f10)) {
                linkedHashSet2.add(f10);
            }
            it6 = it;
            str = str2;
            setA = set;
        }
        return linkedHashMap;
    }
}
