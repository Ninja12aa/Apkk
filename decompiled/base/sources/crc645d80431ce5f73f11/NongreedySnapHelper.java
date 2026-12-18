package crc645d80431ce5f73f11;

import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public abstract class NongreedySnapHelper extends LinearSnapHelper implements IGCUserPeer {
    private ArrayList refList;

    private native void n_attachToRecyclerView(RecyclerView recyclerView);

    public NongreedySnapHelper() {
        if (getClass() == NongreedySnapHelper.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Items.NongreedySnapHelper, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(RecyclerView recyclerView) {
        n_attachToRecyclerView(recyclerView);
    }

    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
