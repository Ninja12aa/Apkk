package mono.com.dynatrace.android.agent;

import android.app.Application;
import com.dynatrace.android.agent.AgentStateListener;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.data.Session;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class AgentStateListenerImplementor implements IGCUserPeer, AgentStateListener {
    private ArrayList refList;

    private native void n_onAgentStarted(Application application, Configuration configuration, ServerConfiguration serverConfiguration, PrivacyRules privacyRules);

    private native void n_onNewSessionStarted(ServerConfiguration serverConfiguration, Session session, int i, AgentStateListener.SrParameterListener srParameterListener);

    private native void n_onServerConfigurationChanged(ServerConfiguration serverConfiguration);

    private native void n_onServerIdForceChanged(int i);

    private native void n_onSessionStatusChanged(Session session, ServerConfiguration serverConfiguration, AgentStateListener.SrParameterListener srParameterListener);

    public AgentStateListenerImplementor() {
        if (getClass() == AgentStateListenerImplementor.class) {
            TypeManager.Activate("Dynatrace.MAUI.Binding.Android.IAgentStateListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.agent.AgentStateListener
    public void onAgentStarted(Application application, Configuration configuration, ServerConfiguration serverConfiguration, PrivacyRules privacyRules) {
        n_onAgentStarted(application, configuration, serverConfiguration, privacyRules);
    }

    @Override // com.dynatrace.android.agent.AgentStateListener
    public void onNewSessionStarted(ServerConfiguration serverConfiguration, Session session, int i, AgentStateListener.SrParameterListener srParameterListener) {
        n_onNewSessionStarted(serverConfiguration, session, i, srParameterListener);
    }

    @Override // com.dynatrace.android.agent.AgentStateListener
    public void onServerConfigurationChanged(ServerConfiguration serverConfiguration) {
        n_onServerConfigurationChanged(serverConfiguration);
    }

    @Override // com.dynatrace.android.agent.AgentStateListener
    public void onServerIdForceChanged(int i) {
        n_onServerIdForceChanged(i);
    }

    @Override // com.dynatrace.android.agent.AgentStateListener
    public void onSessionStatusChanged(Session session, ServerConfiguration serverConfiguration, AgentStateListener.SrParameterListener srParameterListener) {
        n_onSessionStatusChanged(session, serverConfiguration, srParameterListener);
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
