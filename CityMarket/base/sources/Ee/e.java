package Ee;

import F.F;
import Ge.j;
import O.C0953d;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Range;
import androidx.camera.camera2.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.pipe.internal.CameraPipeLifetime;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p234oc.m;
import p234oc.r;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1802c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f1800a = i10;
        this.f1801b = obj;
        this.f1802c = obj2;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = 1;
        Object obj = this.f1802c;
        Object obj2 = this.f1801b;
        switch (this.f1800a) {
            case 0:
                return j.a((String) obj2, Ge.d.a.f2477a, new Ge.f[0], new D7.a((f) obj, i10));
            case 1:
                F f10 = (F) obj2;
                Handler handler = f10.f1820a.f13156e;
                if (handler != null) {
                    return handler;
                }
                HandlerThread handlerThread = new HandlerThread("CXCP-Camera-H", f10.f1823d);
                handlerThread.start();
                ((CameraPipeLifetime) obj).a(CameraPipeLifetime.ShutdownType.THREAD, new C6.h(handlerThread, 2));
                return new Handler(handlerThread.getLooper());
            case 2:
                r rVar = ((m) obj2).f34059r;
                if (rVar != null) {
                    Integer numD = ((C0953d) ((p032c0.b) obj).a()).h().d();
                    rVar.invoke(Integer.valueOf(numD != null ? numD.intValue() : 0));
                }
                return Unit.f31176a;
            default:
                AeFpsRangeLegacyQuirk.a aVar = AeFpsRangeLegacyQuirk.f11589c;
                CameraCharacteristics.Key CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
                Intrinsics.checkNotNullExpressionValue(CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES, "CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES");
                Range[] rangeArr = (Range[]) ((androidx.camera.camera2.pipe.g) obj2).l0(CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                ((AeFpsRangeLegacyQuirk) obj).getClass();
                Range range = null;
                if (rangeArr != null && rangeArr.length != 0) {
                    for (Range range2 : rangeArr) {
                        Integer numValueOf = (Integer) range2.getUpper();
                        Integer numValueOf2 = (Integer) range2.getLower();
                        if (((Number) range2.getUpper()).intValue() >= 1000) {
                            numValueOf = Integer.valueOf(((Number) range2.getUpper()).intValue() / 1000);
                        }
                        if (((Number) range2.getLower()).intValue() >= 1000) {
                            numValueOf2 = Integer.valueOf(((Number) range2.getLower()).intValue() / 1000);
                        }
                        Range range3 = new Range(numValueOf2, numValueOf);
                        Integer num = (Integer) range3.getUpper();
                        if (num != null && num.intValue() == 30 && (range == null || ((Number) range3.getLower()).intValue() < ((Number) range.getLower()).intValue())) {
                            range = range3;
                        }
                    }
                }
                return range;
        }
    }
}
