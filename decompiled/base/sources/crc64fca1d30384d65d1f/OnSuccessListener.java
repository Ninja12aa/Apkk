package crc64fca1d30384d65d1f;

import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class OnSuccessListener implements IGCUserPeer, com.google.android.gms.tasks.OnSuccessListener {
    private ArrayList refList;

    private native void n_onSuccess(Object obj);

    public OnSuccessListener() {
        if (getClass() == OnSuccessListener.class) {
            TypeManager.Activate("Broxel.Firebase.Core.Platforms.Android.OnSuccessListener, Broxel.Firebase.Core.Maui", "", this, new Object[0]);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        n_onSuccess(obj);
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
