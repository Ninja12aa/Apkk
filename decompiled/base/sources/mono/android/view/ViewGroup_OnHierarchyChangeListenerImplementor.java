package mono.android.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ViewGroup_OnHierarchyChangeListenerImplementor implements IGCUserPeer, ViewGroup.OnHierarchyChangeListener {
    private ArrayList refList;

    private native void n_onChildViewAdded(View view, View view2);

    private native void n_onChildViewRemoved(View view, View view2);

    public ViewGroup_OnHierarchyChangeListenerImplementor() {
        if (getClass() == ViewGroup_OnHierarchyChangeListenerImplementor.class) {
            TypeManager.Activate("Android.Views.ViewGroup+IOnHierarchyChangeListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        n_onChildViewAdded(view, view2);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        n_onChildViewRemoved(view, view2);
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
