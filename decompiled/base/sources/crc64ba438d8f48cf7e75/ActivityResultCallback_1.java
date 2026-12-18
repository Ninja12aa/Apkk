package crc64ba438d8f48cf7e75;

import androidx.activity.result.ActivityResultCallback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ActivityResultCallback_1 implements IGCUserPeer, ActivityResultCallback {
    private ArrayList refList;

    private native void n_onActivityResult(Object obj);

    public ActivityResultCallback_1() {
        if (getClass() == ActivityResultCallback_1.class) {
            TypeManager.Activate("Microsoft.Maui.ApplicationModel.ActivityResultCallback`1, Microsoft.Maui.Essentials", "", this, new Object[0]);
        }
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        n_onActivityResult(obj);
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
