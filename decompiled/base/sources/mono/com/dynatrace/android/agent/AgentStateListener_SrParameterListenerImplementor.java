package mono.com.dynatrace.android.agent;

import com.dynatrace.android.agent.AgentStateListener;
import com.dynatrace.android.agent.data.Session;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class AgentStateListener_SrParameterListenerImplementor implements IGCUserPeer, AgentStateListener.SrParameterListener {
    private ArrayList refList;

    private native void n_onSrParameterReady(Session session, String str);

    public AgentStateListener_SrParameterListenerImplementor() {
        if (getClass() == AgentStateListener_SrParameterListenerImplementor.class) {
            TypeManager.Activate("Dynatrace.MAUI.Binding.Android.IAgentStateListener+ISrParameterListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.agent.AgentStateListener.SrParameterListener
    public void onSrParameterReady(Session session, String str) {
        n_onSrParameterReady(session, str);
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
