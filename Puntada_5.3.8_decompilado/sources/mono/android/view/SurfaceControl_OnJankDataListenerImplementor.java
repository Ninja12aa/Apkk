package mono.android.view;

import android.view.SurfaceControl;
import java.util.ArrayList;
import java.util.List;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SurfaceControl_OnJankDataListenerImplementor implements IGCUserPeer, SurfaceControl.OnJankDataListener {
    public static final String __md_methods = "n_onJankDataAvailable:(Ljava/util/List;)V:GetOnJankDataAvailable_Ljava_util_List_Handler:Android.Views.SurfaceControl/IOnJankDataListenerInvoker, Mono.Android, Version=0.0.0.0, Culture=neutral, PublicKeyToken=null\n";
    private ArrayList refList;

    private native void n_onJankDataAvailable(List list);

    static {
        Runtime.register("Android.Views.SurfaceControl+IOnJankDataListenerImplementor, Mono.Android", SurfaceControl_OnJankDataListenerImplementor.class, __md_methods);
    }

    public SurfaceControl_OnJankDataListenerImplementor() {
        if (getClass() == SurfaceControl_OnJankDataListenerImplementor.class) {
            TypeManager.Activate("Android.Views.SurfaceControl+IOnJankDataListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    public void onJankDataAvailable(List list) {
        n_onJankDataAvailable(list);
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
