package p380y;

import E.L;
import android.hardware.camera2.CaptureResult;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.compat.C1388o;
import androidx.camera.camera2.pipe.t;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: EvCompCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ly/m;", "Landroidx/camera/camera2/pipe/t$a;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m implements t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s<Integer> f37613b;

    public m(int i10, InterfaceC3302s<Integer> interfaceC3302s) {
        this.f37612a = i10;
        this.f37613b = interfaceC3302s;
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void D(L requestMetadata, long j10, C1386n result) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        CaptureResult.Key CONTROL_AE_STATE = CaptureResult.CONTROL_AE_STATE;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_STATE, "CONTROL_AE_STATE");
        C1388o c1388o = result.f13001c;
        Integer num = (Integer) c1388o.f0(CONTROL_AE_STATE);
        CaptureResult.Key CONTROL_AE_EXPOSURE_COMPENSATION = CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_EXPOSURE_COMPENSATION, "CONTROL_AE_EXPOSURE_COMPENSATION");
        Integer num2 = (Integer) c1388o.f0(CONTROL_AE_EXPOSURE_COMPENSATION);
        InterfaceC3302s<Integer> interfaceC3302s = this.f37613b;
        int i10 = this.f37612a;
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != i10) {
                return;
            }
            interfaceC3302s.f0(Integer.valueOf(i10));
            return;
        }
        int iIntValue = num.intValue();
        if ((iIntValue == 2 || iIntValue == 3 || iIntValue == 4) && num2.intValue() == i10) {
            interfaceC3302s.f0(Integer.valueOf(i10));
        }
    }
}
