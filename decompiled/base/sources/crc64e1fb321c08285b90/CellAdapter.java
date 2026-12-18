package crc64e1fb321c08285b90;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.view.ActionMode;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public abstract class CellAdapter extends BaseAdapter implements IGCUserPeer, AdapterView.OnItemLongClickListener, ActionMode.Callback, AdapterView.OnItemClickListener, ActionMode.Callback {
    private ArrayList refList;

    private native boolean n_onActionItemClicked(android.view.ActionMode actionMode, MenuItem menuItem);

    private native boolean n_onActionItemClicked(androidx.appcompat.view.ActionMode actionMode, MenuItem menuItem);

    private native boolean n_onCreateActionMode(android.view.ActionMode actionMode, Menu menu);

    private native boolean n_onCreateActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu);

    private native void n_onDestroyActionMode(android.view.ActionMode actionMode);

    private native void n_onDestroyActionMode(androidx.appcompat.view.ActionMode actionMode);

    private native void n_onItemClick(AdapterView adapterView, View view, int i, long j);

    private native boolean n_onItemLongClick(AdapterView adapterView, View view, int i, long j);

    private native boolean n_onPrepareActionMode(android.view.ActionMode actionMode, Menu menu);

    private native boolean n_onPrepareActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu);

    public CellAdapter() {
        if (getClass() == CellAdapter.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Compatibility.CellAdapter, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    public CellAdapter(Context context) {
        if (getClass() == CellAdapter.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Compatibility.CellAdapter, Microsoft.Maui.Controls", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        return n_onItemLongClick(adapterView, view, i, j);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(android.view.ActionMode actionMode, MenuItem menuItem) {
        return n_onActionItemClicked(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(android.view.ActionMode actionMode, Menu menu) {
        return n_onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(android.view.ActionMode actionMode) {
        n_onDestroyActionMode(actionMode);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(android.view.ActionMode actionMode, Menu menu) {
        return n_onPrepareActionMode(actionMode, menu);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Callback.onItemClick_enter(view, i);
        try {
            n_onItemClick(adapterView, view, i, j);
        } finally {
            Callback.onItemClick_exit();
        }
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onActionItemClicked(androidx.appcompat.view.ActionMode actionMode, MenuItem menuItem) {
        return n_onActionItemClicked(actionMode, menuItem);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onCreateActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu) {
        return n_onCreateActionMode(actionMode, menu);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public void onDestroyActionMode(androidx.appcompat.view.ActionMode actionMode) {
        n_onDestroyActionMode(actionMode);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onPrepareActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu) {
        return n_onPrepareActionMode(actionMode, menu);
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
