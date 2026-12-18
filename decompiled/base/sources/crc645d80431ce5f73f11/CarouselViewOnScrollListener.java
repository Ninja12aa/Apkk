package crc645d80431ce5f73f11;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class CarouselViewOnScrollListener extends RecyclerViewScrollListener_2 implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onScrollStateChanged(RecyclerView recyclerView, int i);

    private native void n_onScrolled(RecyclerView recyclerView, int i, int i2);

    public CarouselViewOnScrollListener() {
        if (getClass() == CarouselViewOnScrollListener.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Items.CarouselViewOnScrollListener, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    @Override // crc645d80431ce5f73f11.RecyclerViewScrollListener_2, androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        n_onScrollStateChanged(recyclerView, i);
    }

    @Override // crc645d80431ce5f73f11.RecyclerViewScrollListener_2, androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        n_onScrolled(recyclerView, i, i2);
    }

    @Override // crc645d80431ce5f73f11.RecyclerViewScrollListener_2, mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // crc645d80431ce5f73f11.RecyclerViewScrollListener_2, mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
