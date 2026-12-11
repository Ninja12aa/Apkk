package k0;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* renamed from: k0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class WindowOnFrameMetricsAvailableListenerC1483d implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B2.q f10402a;

    public WindowOnFrameMetricsAvailableListenerC1483d(B2.q qVar) {
        this.f10402a = qVar;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i5) {
        B2.q qVar = this.f10402a;
        if ((qVar.f373S & 1) != 0) {
            SparseIntArray sparseIntArray = ((SparseIntArray[]) qVar.f374T)[0];
            long metric = frameMetrics.getMetric(8);
            if (sparseIntArray != null) {
                int i6 = (int) ((500000 + metric) / 1000000);
                if (metric >= 0) {
                    sparseIntArray.put(i6, sparseIntArray.get(i6) + 1);
                }
            }
        }
    }
}
