package mono.android.hardware.display;

import android.hardware.display.VirtualDisplayConfig;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class VirtualDisplayConfig_BrightnessListenerImplementor implements IGCUserPeer, VirtualDisplayConfig.BrightnessListener {
    public static final String __md_methods = "n_onBrightnessChanged:(F)V:GetOnBrightnessChanged_FHandler:Android.Hardware.Display.VirtualDisplayConfig/IBrightnessListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native void n_onBrightnessChanged(float f);

    static {
        Runtime.register("Android.Hardware.Display.VirtualDisplayConfig+IBrightnessListenerImplementor, Mono.Android", VirtualDisplayConfig_BrightnessListenerImplementor.class, __md_methods);
    }

    public VirtualDisplayConfig_BrightnessListenerImplementor() {
        if (getClass() == VirtualDisplayConfig_BrightnessListenerImplementor.class) {
            TypeManager.Activate("Android.Hardware.Display.VirtualDisplayConfig+IBrightnessListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public void onBrightnessChanged(float f) {
        n_onBrightnessChanged(f);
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
