package mono.android.widget;

import android.view.View;
import android.widget.AdapterView;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class AdapterView_OnItemClickListenerImplementor implements IGCUserPeer, AdapterView.OnItemClickListener {
    private ArrayList refList;

    private native void n_onItemClick(AdapterView adapterView, View view, int i, long j);

    public AdapterView_OnItemClickListenerImplementor() {
        if (getClass() == AdapterView_OnItemClickListenerImplementor.class) {
            TypeManager.Activate("Android.Widget.AdapterView+IOnItemClickListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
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
