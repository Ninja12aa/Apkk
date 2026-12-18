package mono.com.dynatrace.android.lifecycle.activitytracking.metrics;

import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ScreenMetricsListenerImplementor implements IGCUserPeer, ScreenMetricsListener {
    private ArrayList refList;

    private native void n_onScreenMetrics(ScreenMetrics screenMetrics);

    public ScreenMetricsListenerImplementor() {
        if (getClass() == ScreenMetricsListenerImplementor.class) {
            TypeManager.Activate("Com.Dynatrace.Android.Lifecycle.Activitytracking.Metrics.IScreenMetricsListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsListener
    public void onScreenMetrics(ScreenMetrics screenMetrics) {
        n_onScreenMetrics(screenMetrics);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
