package mono.android.telephony.satellite;

import android.telephony.satellite.SatelliteStateChangeListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SatelliteStateChangeListenerImplementor implements IGCUserPeer, SatelliteStateChangeListener {
    public static final String __md_methods = "n_onEnabledStateChanged:(Z)V:GetOnEnabledStateChanged_ZHandler:Android.Telephony.Satellite.ISatelliteStateChangeListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native void n_onEnabledStateChanged(boolean z);

    static {
        Runtime.register("Android.Telephony.Satellite.ISatelliteStateChangeListenerImplementor, Mono.Android", SatelliteStateChangeListenerImplementor.class, __md_methods);
    }

    public SatelliteStateChangeListenerImplementor() {
        if (getClass() == SatelliteStateChangeListenerImplementor.class) {
            TypeManager.Activate("Android.Telephony.Satellite.ISatelliteStateChangeListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public void onEnabledStateChanged(boolean z) {
        n_onEnabledStateChanged(z);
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
