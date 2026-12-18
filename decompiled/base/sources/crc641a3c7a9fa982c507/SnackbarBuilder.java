package crc641a3c7a9fa982c507;

import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SnackbarBuilder extends Snackbar.Callback implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onDismissed(Snackbar snackbar, int i);

    private native void n_onShown(Snackbar snackbar);

    public SnackbarBuilder() {
        if (getClass() == SnackbarBuilder.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.SnackbarBuilder, Controls.UserDialogs.Maui", "", this, new Object[0]);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
    public void onShown(Snackbar snackbar) {
        n_onShown(snackbar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
    public void onDismissed(Snackbar snackbar, int i) {
        n_onDismissed(snackbar, i);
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
