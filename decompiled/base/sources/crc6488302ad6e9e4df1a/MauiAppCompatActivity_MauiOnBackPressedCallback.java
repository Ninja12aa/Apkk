package crc6488302ad6e9e4df1a;

import androidx.activity.OnBackPressedCallback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MauiAppCompatActivity_MauiOnBackPressedCallback extends OnBackPressedCallback implements IGCUserPeer {
    private ArrayList refList;

    private native void n_handleOnBackPressed();

    public MauiAppCompatActivity_MauiOnBackPressedCallback(boolean z) {
        super(z);
        if (getClass() == MauiAppCompatActivity_MauiOnBackPressedCallback.class) {
            TypeManager.Activate("Microsoft.Maui.MauiAppCompatActivity+MauiOnBackPressedCallback, Microsoft.Maui", "System.Boolean, System.Private.CoreLib", this, new Object[]{Boolean.valueOf(z)});
        }
    }

    @Override // androidx.activity.OnBackPressedCallback
    public void handleOnBackPressed() {
        n_handleOnBackPressed();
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
