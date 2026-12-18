package crc645d80431ce5f73f11;

import android.view.ViewTreeObserver;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MauiCarouselRecyclerView_CarouselViewOnGlobalLayoutListener implements IGCUserPeer, ViewTreeObserver.OnGlobalLayoutListener {
    private ArrayList refList;

    private native void n_onGlobalLayout();

    public MauiCarouselRecyclerView_CarouselViewOnGlobalLayoutListener() {
        if (getClass() == MauiCarouselRecyclerView_CarouselViewOnGlobalLayoutListener.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Items.MauiCarouselRecyclerView+CarouselViewOnGlobalLayoutListener, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    public MauiCarouselRecyclerView_CarouselViewOnGlobalLayoutListener(MauiCarouselRecyclerView mauiCarouselRecyclerView) {
        if (getClass() == MauiCarouselRecyclerView_CarouselViewOnGlobalLayoutListener.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Handlers.Items.MauiCarouselRecyclerView+CarouselViewOnGlobalLayoutListener, Microsoft.Maui.Controls", "Microsoft.Maui.Controls.Handlers.Items.MauiCarouselRecyclerView, Microsoft.Maui.Controls", this, new Object[]{mauiCarouselRecyclerView});
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        n_onGlobalLayout();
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
