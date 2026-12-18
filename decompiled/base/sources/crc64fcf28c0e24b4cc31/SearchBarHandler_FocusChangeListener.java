package crc64fcf28c0e24b4cc31;

import android.view.View;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SearchBarHandler_FocusChangeListener implements IGCUserPeer, View.OnFocusChangeListener {
    private ArrayList refList;

    private native void n_onFocusChange(View view, boolean z);

    public SearchBarHandler_FocusChangeListener() {
        if (getClass() == SearchBarHandler_FocusChangeListener.class) {
            TypeManager.Activate("Microsoft.Maui.Handlers.SearchBarHandler+FocusChangeListener, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        n_onFocusChange(view, z);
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
