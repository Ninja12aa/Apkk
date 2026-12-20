package androidx.camera.camera2.pipe.compat;

import android.app.Activity;
import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.view.WindowManager;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1353a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12785c;

    public /* synthetic */ C1353a(int i10, Object obj, Object obj2) {
        this.f12783a = i10;
        this.f12784b = obj;
        this.f12785c = obj2;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f12783a) {
            case 0:
                ((Function1) this.f12784b).invoke((C1356b) this.f12785c);
                return Unit.f31176a;
            case 1:
                ((CameraManager) this.f12784b).unregisterAvailabilityCallback((M.a.C0165a) this.f12785c);
                return Unit.f31176a;
            case 2:
                ((C1354a0) this.f12784b).f12788c.unregisterAvailabilityCallback((Z.a) this.f12785c);
                return Unit.f31176a;
            case 3:
                ((CameraManager) this.f12784b).unregisterAvailabilityCallback((C1379j0.a) this.f12785c);
                return Unit.f31176a;
            default:
                p044cc.a aVar = (p044cc.a) this.f12784b;
                aVar.getClass();
                if (!p044cc.b.f16707a) {
                    Object systemService = ((Context) this.f12785c).getSystemService("window");
                    Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    return ((WindowManager) systemService).getDefaultDisplay();
                }
                Activity activity = aVar.f16706b;
                if (activity != null) {
                    return activity.getDisplay();
                }
                return null;
        }
    }
}
