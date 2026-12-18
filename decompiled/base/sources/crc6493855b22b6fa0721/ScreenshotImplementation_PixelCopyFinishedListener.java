package crc6493855b22b6fa0721;

import android.view.PixelCopy;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ScreenshotImplementation_PixelCopyFinishedListener implements IGCUserPeer, PixelCopy.OnPixelCopyFinishedListener {
    private ArrayList refList;

    private native void n_onPixelCopyFinished(int i);

    public ScreenshotImplementation_PixelCopyFinishedListener() {
        if (getClass() == ScreenshotImplementation_PixelCopyFinishedListener.class) {
            TypeManager.Activate("Microsoft.Maui.Media.ScreenshotImplementation+PixelCopyFinishedListener, Microsoft.Maui.Essentials", "", this, new Object[0]);
        }
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public void onPixelCopyFinished(int i) {
        n_onPixelCopyFinished(i);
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
