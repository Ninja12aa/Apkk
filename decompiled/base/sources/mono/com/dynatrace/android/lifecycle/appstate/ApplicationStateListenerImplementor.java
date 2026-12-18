package mono.com.dynatrace.android.lifecycle.appstate;

import com.dynatrace.android.lifecycle.appstate.ApplicationStateListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ApplicationStateListenerImplementor implements IGCUserPeer, ApplicationStateListener {
    private ArrayList refList;

    private native void n_onBackground();

    private native void n_onForeground();

    public ApplicationStateListenerImplementor() {
        if (getClass() == ApplicationStateListenerImplementor.class) {
            TypeManager.Activate("Com.Dynatrace.Android.Lifecycle.Appstate.IApplicationStateListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.lifecycle.appstate.ApplicationStateListener
    public void onBackground() {
        n_onBackground();
    }

    @Override // com.dynatrace.android.lifecycle.appstate.ApplicationStateListener
    public void onForeground() {
        n_onForeground();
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
