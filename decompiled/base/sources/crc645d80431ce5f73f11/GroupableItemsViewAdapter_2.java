package crc645d80431ce5f73f11;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class GroupableItemsViewAdapter_2 extends SelectableItemsViewAdapter_2 implements IGCUserPeer {
    private ArrayList refList;

    private native int n_getItemViewType(int i);

    private native void n_onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i);

    private native RecyclerView.ViewHolder n_onCreateViewHolder(ViewGroup viewGroup, int i);

    public GroupableItemsViewAdapter_2() {
        if (getClass() == GroupableItemsViewAdapter_2.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Items.GroupableItemsViewAdapter`2, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    @Override // crc645d80431ce5f73f11.StructuredItemsViewAdapter_2, crc645d80431ce5f73f11.ItemsViewAdapter_2, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return n_getItemViewType(i);
    }

    @Override // crc645d80431ce5f73f11.StructuredItemsViewAdapter_2, crc645d80431ce5f73f11.ItemsViewAdapter_2, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return n_onCreateViewHolder(viewGroup, i);
    }

    @Override // crc645d80431ce5f73f11.SelectableItemsViewAdapter_2, crc645d80431ce5f73f11.StructuredItemsViewAdapter_2, crc645d80431ce5f73f11.ItemsViewAdapter_2, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        n_onBindViewHolder(viewHolder, i);
    }

    @Override // crc645d80431ce5f73f11.SelectableItemsViewAdapter_2, crc645d80431ce5f73f11.StructuredItemsViewAdapter_2, crc645d80431ce5f73f11.ItemsViewAdapter_2, mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // crc645d80431ce5f73f11.SelectableItemsViewAdapter_2, crc645d80431ce5f73f11.StructuredItemsViewAdapter_2, crc645d80431ce5f73f11.ItemsViewAdapter_2, mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
