package u;

import android.hardware.camera2.TotalCaptureResult;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class J implements H.a, androidx.concurrent.futures.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11882S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f11883T;

    public /* synthetic */ J(int i5, Object obj) {
        this.f11883T = obj;
        this.f11882S = i5;
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj;
        M m6 = (M) this.f11883T;
        m6.getClass();
        if (D.N.g(totalCaptureResult, this.f11882S)) {
            m6.f11894g = M.f11887k;
        }
        return m6.f11896i.b(totalCaptureResult);
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        E2.p pVar = (E2.p) this.f11883T;
        pVar.getClass();
        int i5 = this.f11882S;
        ((G.k) pVar.f1382d).execute(new Y0.a(pVar, kVar, i5, 5));
        return "setExposureCompensationIndex[" + i5 + "]";
    }
}
