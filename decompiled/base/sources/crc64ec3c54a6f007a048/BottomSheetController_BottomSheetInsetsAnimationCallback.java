package crc64ec3c54a6f007a048;

import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
import java.util.List;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class BottomSheetController_BottomSheetInsetsAnimationCallback extends WindowInsetsAnimationCompat.Callback implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat);

    private native WindowInsetsCompat n_onProgress(WindowInsetsCompat windowInsetsCompat, List list);

    private native WindowInsetsAnimationCompat.BoundsCompat n_onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat);

    public BottomSheetController_BottomSheetInsetsAnimationCallback(int i) {
        super(i);
        if (getClass() == BottomSheetController_BottomSheetInsetsAnimationCallback.class) {
            TypeManager.Activate("The49.Maui.BottomSheet.BottomSheetController+BottomSheetInsetsAnimationCallback, The49.Maui.BottomSheet", "System.Int32, System.Private.CoreLib", this, new Object[]{Integer.valueOf(i)});
        }
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        return n_onStart(windowInsetsAnimationCompat, boundsCompat);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        n_onPrepare(windowInsetsAnimationCompat);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
        return n_onProgress(windowInsetsCompat, list);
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
