package mono.com.dynatrace.android.agent.crash;

import com.dynatrace.android.agent.crash.CrashListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class CrashListenerImplementor implements IGCUserPeer, CrashListener {
    private ArrayList refList;

    private native void n_notifyCustomCrash(String str, String str2, String str3, String str4);

    private native void n_notifyJavaCrash(Thread thread, Throwable th);

    public CrashListenerImplementor() {
        if (getClass() == CrashListenerImplementor.class) {
            TypeManager.Activate("Dynatrace.MAUI.Binding.Android.Crash.ICrashListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.agent.crash.CrashListener
    public void notifyCustomCrash(String str, String str2, String str3, String str4) {
        n_notifyCustomCrash(str, str2, str3, str4);
    }

    @Override // com.dynatrace.android.agent.crash.CrashListener
    public void notifyJavaCrash(Thread thread, Throwable th) {
        n_notifyJavaCrash(thread, th);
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
