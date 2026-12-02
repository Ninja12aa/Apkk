package c0;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class WindowOnFrameMetricsAvailableListenerC0755d implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2.o f6332a;

    public WindowOnFrameMetricsAvailableListenerC0755d(r2.o oVar) {
        this.f6332a = oVar;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i6) {
        r2.o oVar = this.f6332a;
        int i7 = oVar.f12531a;
        if ((i7 & 1) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[0], frameMetrics.getMetric(8));
        }
        if ((i7 & 2) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[1], frameMetrics.getMetric(1));
        }
        if ((i7 & 4) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[2], frameMetrics.getMetric(3));
        }
        if ((i7 & 8) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[3], frameMetrics.getMetric(4));
        }
        if ((i7 & 16) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[4], frameMetrics.getMetric(5));
        }
        if ((i7 & 64) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[6], frameMetrics.getMetric(7));
        }
        if ((i7 & 32) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[5], frameMetrics.getMetric(6));
        }
        if ((i7 & RecognitionOptions.ITF) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[7], frameMetrics.getMetric(0));
        }
        if ((i7 & RecognitionOptions.QR_CODE) != 0) {
            r2.o.a(((SparseIntArray[]) oVar.f12532b)[8], frameMetrics.getMetric(2));
        }
    }
}
