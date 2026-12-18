package crc64fcf28c0e24b4cc31;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SearchBarHandler_QueryEditorTouchListener implements IGCUserPeer, View.OnTouchListener {
    private ArrayList refList;

    private native boolean n_onTouch(View view, MotionEvent motionEvent);

    public SearchBarHandler_QueryEditorTouchListener() {
        if (getClass() == SearchBarHandler_QueryEditorTouchListener.class) {
            TypeManager.Activate("Microsoft.Maui.Handlers.SearchBarHandler+QueryEditorTouchListener, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return n_onTouch(view, motionEvent);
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
