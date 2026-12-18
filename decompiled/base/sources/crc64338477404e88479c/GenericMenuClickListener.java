package crc64338477404e88479c;

import android.view.MenuItem;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class GenericMenuClickListener implements IGCUserPeer, MenuItem.OnMenuItemClickListener {
    private ArrayList refList;

    private native boolean n_onMenuItemClick(MenuItem menuItem);

    public GenericMenuClickListener() {
        if (getClass() == GenericMenuClickListener.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Platform.GenericMenuClickListener, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Callback.onMenuItemClick_enter(menuItem);
        try {
            return n_onMenuItemClick(menuItem);
        } finally {
            Callback.onMenuItemClick_exit();
        }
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
