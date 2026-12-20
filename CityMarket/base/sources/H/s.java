package H;

import E.C0560a;
import E.C0561b;
import E.C0562c;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphState3A.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH/s;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p300se.e<x> f2658a = p300se.b.d(new x(null, null, null, null, null, null, null, null, null, null, 1023, null));

    /* JADX WARN: Code duplicated, block: B:63:0x0089  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00c5  */
    public static void b(s sVar, C0560a c0560a, C0561b c0561b, C0562c c0562c, E.v vVar, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, int i10) {
        List<MeteringRectangle> list4;
        List<MeteringRectangle> list5;
        List<MeteringRectangle> list6;
        C0560a c0560a2 = (i10 & 1) != 0 ? null : c0560a;
        C0561b c0561b2 = (i10 & 2) != 0 ? null : c0561b;
        C0562c c0562c2 = (i10 & 4) != 0 ? null : c0562c;
        E.v vVar2 = (i10 & 8) != 0 ? null : vVar;
        List list7 = (i10 & 16) != 0 ? null : list;
        List list8 = (i10 & 32) != 0 ? null : list2;
        List list9 = (i10 & 64) != 0 ? null : list3;
        Boolean bool4 = (i10 & 128) != 0 ? null : bool;
        Boolean bool5 = (i10 & 256) != 0 ? null : bool2;
        Boolean bool6 = (i10 & 512) != 0 ? null : bool3;
        p300se.e<x> eVar = sVar.f2658a;
        while (true) {
            x xVar = eVar.value;
            x xVar2 = xVar;
            C0560a c0560a3 = c0560a2 == null ? xVar2.f2667a : c0560a2;
            C0561b c0561b3 = c0561b2 == null ? xVar2.f2668b : c0561b2;
            C0562c c0562c3 = c0562c2 == null ? xVar2.f2669c : c0562c2;
            C0560a c0560a4 = c0560a2;
            E.v vVar3 = vVar2 == null ? xVar2.f2670d : vVar2;
            if (list7 != null) {
                List list10 = list7;
                if (list10.isEmpty()) {
                    list10 = null;
                }
                List<MeteringRectangle> list11 = list10;
                list4 = list11 == null ? xVar2.f2671e : list11;
            }
            if (list8 != null) {
                List list12 = list8;
                if (list12.isEmpty()) {
                    list12 = null;
                }
                List<MeteringRectangle> list13 = list12;
                list5 = list13 == null ? xVar2.f2672f : list13;
            }
            if (list9 != null) {
                List list14 = list9;
                if (list14.isEmpty()) {
                    list14 = null;
                }
                List<MeteringRectangle> list15 = list14;
                list6 = list15 == null ? xVar2.f2673g : list15;
            }
            List list16 = list7;
            Boolean bool7 = bool4 == null ? xVar2.f2674h : bool4;
            List list17 = list8;
            Boolean bool8 = bool5 == null ? xVar2.f2675i : bool5;
            Boolean bool9 = bool6;
            if (bool6 == null) {
                bool6 = xVar2.f2676j;
            }
            xVar2.getClass();
            if (eVar.a(xVar, new x(c0560a3, c0561b3, c0562c3, vVar3, list4, list5, list6, bool7, bool8, bool6, null))) {
                return;
            }
            c0560a2 = c0560a4;
            c0561b2 = c0561b2;
            c0562c2 = c0562c2;
            vVar2 = vVar2;
            list7 = list16;
            list8 = list17;
            bool6 = bool9;
        }
    }

    @NotNull
    public final LinkedHashMap a() {
        x xVar = this.f2658a.value;
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0560a c0560a = xVar.f2667a;
        if (c0560a != null) {
            CaptureRequest.Key CONTROL_AE_MODE = CaptureRequest.CONTROL_AE_MODE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_MODE, "CONTROL_AE_MODE");
            linkedHashMap.put(CONTROL_AE_MODE, Integer.valueOf(c0560a.f1390a));
        }
        C0561b c0561b = xVar.f2668b;
        if (c0561b != null) {
            CaptureRequest.Key CONTROL_AF_MODE = CaptureRequest.CONTROL_AF_MODE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AF_MODE, "CONTROL_AF_MODE");
            linkedHashMap.put(CONTROL_AF_MODE, Integer.valueOf(c0561b.f1394a));
        }
        C0562c c0562c = xVar.f2669c;
        if (c0562c != null) {
            CaptureRequest.Key CONTROL_AWB_MODE = CaptureRequest.CONTROL_AWB_MODE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_MODE, "CONTROL_AWB_MODE");
            linkedHashMap.put(CONTROL_AWB_MODE, Integer.valueOf(c0562c.f1397a));
        }
        E.v vVar = xVar.f2670d;
        if (vVar != null) {
            CaptureRequest.Key FLASH_MODE = CaptureRequest.FLASH_MODE;
            Intrinsics.checkNotNullExpressionValue(FLASH_MODE, "FLASH_MODE");
            linkedHashMap.put(FLASH_MODE, Integer.valueOf(vVar.f1456a));
        }
        List<MeteringRectangle> list = xVar.f2671e;
        if (list != null) {
            CaptureRequest.Key CONTROL_AE_REGIONS = CaptureRequest.CONTROL_AE_REGIONS;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_REGIONS, "CONTROL_AE_REGIONS");
            linkedHashMap.put(CONTROL_AE_REGIONS, list.toArray(new MeteringRectangle[0]));
        }
        List<MeteringRectangle> list2 = xVar.f2672f;
        if (list2 != null) {
            CaptureRequest.Key CONTROL_AF_REGIONS = CaptureRequest.CONTROL_AF_REGIONS;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AF_REGIONS, "CONTROL_AF_REGIONS");
            linkedHashMap.put(CONTROL_AF_REGIONS, list2.toArray(new MeteringRectangle[0]));
        }
        List<MeteringRectangle> list3 = xVar.f2673g;
        if (list3 != null) {
            CaptureRequest.Key CONTROL_AWB_REGIONS = CaptureRequest.CONTROL_AWB_REGIONS;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_REGIONS, "CONTROL_AWB_REGIONS");
            linkedHashMap.put(CONTROL_AWB_REGIONS, list3.toArray(new MeteringRectangle[0]));
        }
        Boolean bool = xVar.f2674h;
        if (bool != null) {
            CaptureRequest.Key CONTROL_AE_LOCK = CaptureRequest.CONTROL_AE_LOCK;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_LOCK, "CONTROL_AE_LOCK");
            linkedHashMap.put(CONTROL_AE_LOCK, bool);
        }
        Boolean bool2 = xVar.f2676j;
        if (bool2 != null) {
            CaptureRequest.Key CONTROL_AWB_LOCK = CaptureRequest.CONTROL_AWB_LOCK;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_LOCK, "CONTROL_AWB_LOCK");
            linkedHashMap.put(CONTROL_AWB_LOCK, bool2);
        }
        return linkedHashMap;
    }
}
