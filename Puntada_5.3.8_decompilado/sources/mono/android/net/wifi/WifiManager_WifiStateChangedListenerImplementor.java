package mono.android.net.wifi;

import android.net.wifi.WifiManager;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class WifiManager_WifiStateChangedListenerImplementor implements IGCUserPeer, WifiManager.WifiStateChangedListener {
    public static final String __md_methods = "n_onWifiStateChanged:()V:GetOnWifiStateChangedHandler:Android.Net.Wifi.WifiManager/IWifiStateChangedListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native void n_onWifiStateChanged();

    static {
        Runtime.register("Android.Net.Wifi.WifiManager+IWifiStateChangedListenerImplementor, Mono.Android", WifiManager_WifiStateChangedListenerImplementor.class, __md_methods);
    }

    public WifiManager_WifiStateChangedListenerImplementor() {
        if (getClass() == WifiManager_WifiStateChangedListenerImplementor.class) {
            TypeManager.Activate("Android.Net.Wifi.WifiManager+IWifiStateChangedListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public void onWifiStateChanged() {
        n_onWifiStateChanged();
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
