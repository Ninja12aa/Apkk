package crc64fca1d30384d65d1f;

import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class OnFailureListener implements IGCUserPeer, com.google.android.gms.tasks.OnFailureListener {
    private ArrayList refList;

    private native void n_onFailure(Exception exc);

    public OnFailureListener() {
        if (getClass() == OnFailureListener.class) {
            TypeManager.Activate("Broxel.Firebase.Core.Platforms.Android.OnFailureListener, Broxel.Firebase.Core.Maui", "", this, new Object[0]);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        n_onFailure(exc);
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
