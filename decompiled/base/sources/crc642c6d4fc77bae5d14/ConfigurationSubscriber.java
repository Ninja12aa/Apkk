package crc642c6d4fc77bae5d14;

import java.util.ArrayList;
import java.util.Map;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ConfigurationSubscriber implements IGCUserPeer, com.dynatrace.android.agent.conf.ConfigurationSubscriber {
    private ArrayList refList;

    private native void n_notify(Map map);

    public ConfigurationSubscriber() {
        if (getClass() == ConfigurationSubscriber.class) {
            TypeManager.Activate("Dynatrace.MAUI.Android.ConfigurationSubscriber, Dynatrace.MAUI.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.agent.conf.ConfigurationSubscriber
    public void notify(Map map) {
        n_notify(map);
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
