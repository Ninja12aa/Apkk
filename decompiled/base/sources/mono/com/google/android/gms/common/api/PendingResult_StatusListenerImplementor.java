package mono.com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class PendingResult_StatusListenerImplementor implements IGCUserPeer, PendingResult.StatusListener {
    private ArrayList refList;

    private native void n_onComplete(Status status);

    public PendingResult_StatusListenerImplementor() {
        if (getClass() == PendingResult_StatusListenerImplementor.class) {
            TypeManager.Activate("Android.Gms.Common.Apis.PendingResult+IStatusListenerImplementor, Xamarin.GooglePlayServices.Base", "", this, new Object[0]);
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public void onComplete(Status status) {
        n_onComplete(status);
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
