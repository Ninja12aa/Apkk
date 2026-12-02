package mono.android.view.accessibility;

import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class AccessibilityManager_HighContrastTextStateChangeListenerImplementor implements IGCUserPeer, AccessibilityManager.HighContrastTextStateChangeListener {
    public static final String __md_methods = "n_onHighContrastTextStateChanged:(Z)V:GetOnHighContrastTextStateChanged_ZHandler:Android.Views.Accessibility.AccessibilityManager/IHighContrastTextStateChangeListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native void n_onHighContrastTextStateChanged(boolean z);

    static {
        Runtime.register("Android.Views.Accessibility.AccessibilityManager+IHighContrastTextStateChangeListenerImplementor, Mono.Android", AccessibilityManager_HighContrastTextStateChangeListenerImplementor.class, __md_methods);
    }

    public AccessibilityManager_HighContrastTextStateChangeListenerImplementor() {
        if (getClass() == AccessibilityManager_HighContrastTextStateChangeListenerImplementor.class) {
            TypeManager.Activate("Android.Views.Accessibility.AccessibilityManager+IHighContrastTextStateChangeListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public void onHighContrastTextStateChanged(boolean z) {
        n_onHighContrastTextStateChanged(z);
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
