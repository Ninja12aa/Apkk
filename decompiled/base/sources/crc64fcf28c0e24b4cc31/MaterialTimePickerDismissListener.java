package crc64fcf28c0e24b4cc31;

import android.content.DialogInterface;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MaterialTimePickerDismissListener implements IGCUserPeer, DialogInterface.OnDismissListener {
    private ArrayList refList;

    private native void n_onDismiss(DialogInterface dialogInterface);

    public MaterialTimePickerDismissListener() {
        if (getClass() == MaterialTimePickerDismissListener.class) {
            TypeManager.Activate("Microsoft.Maui.Handlers.MaterialTimePickerDismissListener, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        n_onDismiss(dialogInterface);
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
