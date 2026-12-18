package mono.com.dynatrace.android.agent.comm;

import com.dynatrace.android.agent.comm.CommunicationProblemListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class CommunicationProblemListenerImplementor implements IGCUserPeer, CommunicationProblemListener {
    private ArrayList refList;

    private native void n_onError(Throwable th);

    private native void n_onFailure(int i, String str, String str2);

    public CommunicationProblemListenerImplementor() {
        if (getClass() == CommunicationProblemListenerImplementor.class) {
            TypeManager.Activate("Dynatrace.MAUI.Binding.Android.Comm.ICommunicationProblemListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.agent.comm.CommunicationProblemListener
    public void onError(Throwable th) {
        n_onError(th);
    }

    @Override // com.dynatrace.android.agent.comm.CommunicationProblemListener
    public void onFailure(int i, String str, String str2) {
        n_onFailure(i, str, str2);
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
