package mono.android.app.sdksandbox.sdkprovider;

import android.app.sdksandbox.sdkprovider.SdkSandboxClientImportanceListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SdkSandboxClientImportanceListenerImplementor implements IGCUserPeer, SdkSandboxClientImportanceListener {
    public static final String __md_methods = "n_onForegroundImportanceChanged:(Z)V:GetOnForegroundImportanceChanged_ZHandler:Android.App.SdkSandbox.SdkProvider.ISdkSandboxClientImportanceListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native void n_onForegroundImportanceChanged(boolean z);

    static {
        Runtime.register("Android.App.SdkSandbox.SdkProvider.ISdkSandboxClientImportanceListenerImplementor, Mono.Android", SdkSandboxClientImportanceListenerImplementor.class, __md_methods);
    }

    public SdkSandboxClientImportanceListenerImplementor() {
        if (getClass() == SdkSandboxClientImportanceListenerImplementor.class) {
            TypeManager.Activate("Android.App.SdkSandbox.SdkProvider.ISdkSandboxClientImportanceListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public void onForegroundImportanceChanged(boolean z) {
        n_onForegroundImportanceChanged(z);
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
