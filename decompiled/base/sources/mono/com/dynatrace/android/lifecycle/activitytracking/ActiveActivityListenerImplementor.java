package mono.com.dynatrace.android.lifecycle.activitytracking;

import com.dynatrace.android.lifecycle.activitytracking.ActiveActivityListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ActiveActivityListenerImplementor implements IGCUserPeer, ActiveActivityListener {
    private ArrayList refList;

    private native void n_onActiveActivityChanged(String str);

    public ActiveActivityListenerImplementor() {
        if (getClass() == ActiveActivityListenerImplementor.class) {
            TypeManager.Activate("Com.Dynatrace.Android.Lifecycle.Activitytracking.IActiveActivityListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.lifecycle.activitytracking.ActiveActivityListener
    public void onActiveActivityChanged(String str) {
        n_onActiveActivityChanged(str);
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
