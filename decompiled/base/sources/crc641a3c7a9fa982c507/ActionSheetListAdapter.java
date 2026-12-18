package crc641a3c7a9fa982c507;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import java.util.ArrayList;
import java.util.List;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ActionSheetListAdapter extends ArrayAdapter implements IGCUserPeer {
    private ArrayList refList;

    private native View n_getView(int i, View view, ViewGroup viewGroup);

    public ActionSheetListAdapter(Context context, int i, int i2, List list) {
        super(context, i, i2, list);
        if (getClass() == ActionSheetListAdapter.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.ActionSheetListAdapter, Controls.UserDialogs.Maui", "Android.Content.Context, Mono.Android:System.Int32, System.Private.CoreLib:System.Int32, System.Private.CoreLib:System.Collections.Generic.IList`1<T>, System.Private.CoreLib", this, new Object[]{context, Integer.valueOf(i), Integer.valueOf(i2), list});
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return n_getView(i, view, viewGroup);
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
