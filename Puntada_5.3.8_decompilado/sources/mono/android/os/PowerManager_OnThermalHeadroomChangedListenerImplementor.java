package mono.android.os;

import android.os.PowerManager;
import java.util.ArrayList;
import java.util.Map;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class PowerManager_OnThermalHeadroomChangedListenerImplementor implements IGCUserPeer, PowerManager.OnThermalHeadroomChangedListener {
    public static final String __md_methods = "n_onThermalHeadroomChanged:(FFILjava/util/Map;)V:GetOnThermalHeadroomChanged_FFILjava_util_Map_Handler:Android.OS.PowerManager/IOnThermalHeadroomChangedListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native void n_onThermalHeadroomChanged(float f, float f2, int i, Map map);

    static {
        Runtime.register("Android.OS.PowerManager+IOnThermalHeadroomChangedListenerImplementor, Mono.Android", PowerManager_OnThermalHeadroomChangedListenerImplementor.class, __md_methods);
    }

    public PowerManager_OnThermalHeadroomChangedListenerImplementor() {
        if (getClass() == PowerManager_OnThermalHeadroomChangedListenerImplementor.class) {
            TypeManager.Activate("Android.OS.PowerManager+IOnThermalHeadroomChangedListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public void onThermalHeadroomChanged(float f, float f2, int i, Map map) {
        n_onThermalHeadroomChanged(f, f2, i, map);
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
