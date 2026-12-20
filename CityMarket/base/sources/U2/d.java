package U2;

import X.h;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.impl.C1322k;
import androidx.camera.core.F;
import java.util.Map;
import p174kotlin.jvm.internal.Intrinsics;
import p364x.n;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8297e;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f8293a = i10;
        this.f8294b = obj;
        this.f8295c = obj2;
        this.f8296d = obj3;
        this.f8297e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8297e;
        Object obj2 = this.f8296d;
        Object obj3 = this.f8295c;
        Object obj4 = this.f8294b;
        switch (this.f8293a) {
            case 0:
                String str = ((W2.b) obj3).f8817f;
                e eVar = (e) obj4;
                eVar.getClass();
                p304t2.c cVar = (p304t2.c) obj2;
                Throwable th = cVar.f36036b;
                p224o2.a aVar = (p224o2.a) obj;
                if (th != null) {
                    aVar.a(str, (Exception) th);
                } else {
                    T t10 = cVar.f36035a;
                    Intrinsics.c(t10);
                    Z2.c responseModel = (Z2.c) t10;
                    for (Z2.a aVar2 : eVar.f8300c.f10162a) {
                        aVar2.getClass();
                        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
                        if (aVar2.b(responseModel)) {
                            aVar2.a(responseModel);
                        }
                    }
                    int i10 = responseModel.f10163a;
                    if (200 > i10 || i10 >= 300) {
                        aVar.b(str, responseModel);
                    } else {
                        aVar.d(str, responseModel);
                    }
                }
                break;
            case 1:
                F f10 = (F) obj3;
                Map map = (Map) obj2;
                h0.b.a aVar3 = (h0.b.a) obj;
                h hVar = (h) obj4;
                hVar.getClass();
                try {
                    hVar.f9223a.e(f10, map);
                    aVar3.a(null);
                } catch (RuntimeException e10) {
                    aVar3.c(e10);
                    return;
                }
                break;
            default:
                C1322k.a aVar4 = C1322k.f12233d;
                ((n.a) obj4).f37259a.onCaptureCompleted((CameraCaptureSession) obj3, (CaptureRequest) obj2, (TotalCaptureResult) obj);
                break;
        }
    }
}
