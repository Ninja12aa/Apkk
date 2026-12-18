package mono.android.content;

import android.content.DialogInterface;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class DialogInterface_OnCancelListenerImplementor implements IGCUserPeer, DialogInterface.OnCancelListener {
    private ArrayList refList;

    private native void n_onCancel(DialogInterface dialogInterface);

    public DialogInterface_OnCancelListenerImplementor() {
        if (getClass() == DialogInterface_OnCancelListenerImplementor.class) {
            TypeManager.Activate("Android.Content.IDialogInterfaceOnCancelListenerImplementor, Mono.Android", "", this, new Object[0]);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n_onCancel(dialogInterface);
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
