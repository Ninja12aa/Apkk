package mono.com.dynatrace.android.window;

import android.view.MotionEvent;
import com.dynatrace.android.window.OnTouchEventListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class OnTouchEventListenerImplementor implements IGCUserPeer, OnTouchEventListener {
    private ArrayList refList;

    private native void n_onTouchEvent(MotionEvent motionEvent);

    public OnTouchEventListenerImplementor() {
        if (getClass() == OnTouchEventListenerImplementor.class) {
            TypeManager.Activate("Com.Dynatrace.Android.Window.IOnTouchEventListenerImplementor, Dynatrace.MAUI.Binding.Android", "", this, new Object[0]);
        }
    }

    @Override // com.dynatrace.android.window.OnTouchEventListener
    public void onTouchEvent(MotionEvent motionEvent) {
        n_onTouchEvent(motionEvent);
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
