package crc641a3c7a9fa982c507;

import android.content.DialogInterface;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ActionSheetAppCompatDialogFragment extends AbstractAppCompatDialogFragment_1 implements IGCUserPeer {
    private ArrayList refList;

    private native void n_dismiss();

    private native void n_onCancel(DialogInterface dialogInterface);

    public ActionSheetAppCompatDialogFragment() {
        if (getClass() == ActionSheetAppCompatDialogFragment.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.ActionSheetAppCompatDialogFragment, Controls.UserDialogs.Maui", "", this, new Object[0]);
        }
    }

    public ActionSheetAppCompatDialogFragment(int i) {
        super(i);
        if (getClass() == ActionSheetAppCompatDialogFragment.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.ActionSheetAppCompatDialogFragment, Controls.UserDialogs.Maui", "System.Int32, System.Private.CoreLib", this, new Object[]{Integer.valueOf(i)});
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n_onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        n_dismiss();
    }

    @Override // crc641a3c7a9fa982c507.AbstractAppCompatDialogFragment_1, mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // crc641a3c7a9fa982c507.AbstractAppCompatDialogFragment_1, mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
