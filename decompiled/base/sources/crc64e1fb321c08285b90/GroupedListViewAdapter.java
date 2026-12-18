package crc64e1fb321c08285b90;

import android.content.Context;
import android.widget.SectionIndexer;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class GroupedListViewAdapter extends ListViewAdapter implements IGCUserPeer, SectionIndexer {
    private ArrayList refList;

    private native int n_getPositionForSection(int i);

    private native int n_getSectionForPosition(int i);

    private native Object[] n_getSections();

    public GroupedListViewAdapter() {
        if (getClass() == GroupedListViewAdapter.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Compatibility.GroupedListViewAdapter, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    public GroupedListViewAdapter(Context context) {
        if (getClass() == GroupedListViewAdapter.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Compatibility.GroupedListViewAdapter, Microsoft.Maui.Controls", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i) {
        return n_getPositionForSection(i);
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i) {
        return n_getSectionForPosition(i);
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        return n_getSections();
    }

    @Override // crc64e1fb321c08285b90.ListViewAdapter, crc64e1fb321c08285b90.CellAdapter, mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // crc64e1fb321c08285b90.ListViewAdapter, crc64e1fb321c08285b90.CellAdapter, mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
