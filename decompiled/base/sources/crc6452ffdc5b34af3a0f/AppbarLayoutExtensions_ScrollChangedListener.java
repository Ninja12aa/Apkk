package crc6452ffdc5b34af3a0f;

import android.view.ViewTreeObserver;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class AppbarLayoutExtensions_ScrollChangedListener implements IGCUserPeer, ViewTreeObserver.OnScrollChangedListener {
    private ArrayList refList;

    private native void n_onScrollChanged();

    public AppbarLayoutExtensions_ScrollChangedListener() {
        if (getClass() == AppbarLayoutExtensions_ScrollChangedListener.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.AppbarLayoutExtensions+ScrollChangedListener, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        n_onScrollChanged();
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
