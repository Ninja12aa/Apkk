package crc64fca1d30384d65d1f;

import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class OnCompleteListener implements IGCUserPeer, com.google.android.gms.tasks.OnCompleteListener {
    private ArrayList refList;

    private native void n_onComplete(Task task);

    public OnCompleteListener() {
        if (getClass() == OnCompleteListener.class) {
            TypeManager.Activate("Broxel.Firebase.Core.Platforms.Android.OnCompleteListener, Broxel.Firebase.Core.Maui", "", this, new Object[0]);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        n_onComplete(task);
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
