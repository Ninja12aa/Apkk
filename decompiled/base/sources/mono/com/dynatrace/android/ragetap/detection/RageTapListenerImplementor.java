package mono.com.dynatrace.android.ragetap.detection;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.ragetap.detection.RageTap;
import com.dynatrace.android.ragetap.detection.RageTapListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class RageTapListenerImplementor implements IGCUserPeer, RageTapListener {
    private ArrayList refList;

    private native void n_onRageTap(Session session, RageTap rageTap, boolean z);

    public RageTapListenerImplementor() {
        if (getClass() == RageTapListenerImplementor.class) {
            TypeManager.Activate("Com.Dynatrace.Android.Ragetap.Detection.IRageTapListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.ragetap.detection.RageTapListener
    public void onRageTap(Session session, RageTap rageTap, boolean z) {
        n_onRageTap(session, rageTap, z);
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
