package crc64e1fb321c08285b90;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ListViewRenderer_ListViewSwipeRefreshLayoutListener implements IGCUserPeer, SwipeRefreshLayout.OnRefreshListener {
    private ArrayList refList;

    private native void n_onRefresh();

    public ListViewRenderer_ListViewSwipeRefreshLayoutListener() {
        if (getClass() == ListViewRenderer_ListViewSwipeRefreshLayoutListener.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Compatibility.ListViewRenderer+ListViewSwipeRefreshLayoutListener, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    public ListViewRenderer_ListViewSwipeRefreshLayoutListener(ListViewRenderer listViewRenderer) {
        if (getClass() == ListViewRenderer_ListViewSwipeRefreshLayoutListener.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Compatibility.ListViewRenderer+ListViewSwipeRefreshLayoutListener, Microsoft.Maui.Controls", "Microsoft.Maui.Controls.Handlers.Compatibility.ListViewRenderer, Microsoft.Maui.Controls", this, new Object[]{listViewRenderer});
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        Callback.onRefresh_enter();
        try {
            n_onRefresh();
        } finally {
            Callback.onRefresh_exit();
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
