package mono.com.dynatrace.android.window;

import android.view.KeyEvent;
import com.dynatrace.android.window.OnKeyEventListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class OnKeyEventListenerImplementor implements IGCUserPeer, OnKeyEventListener {
    private ArrayList refList;

    private native void n_onKeyEvent(KeyEvent keyEvent);

    public OnKeyEventListenerImplementor() {
        if (getClass() == OnKeyEventListenerImplementor.class) {
            TypeManager.Activate("Com.Dynatrace.Android.Window.IOnKeyEventListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.window.OnKeyEventListener
    public void onKeyEvent(KeyEvent keyEvent) {
        n_onKeyEvent(keyEvent);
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
