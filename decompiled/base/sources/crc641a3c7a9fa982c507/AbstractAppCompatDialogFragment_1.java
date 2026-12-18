package crc641a3c7a9fa982c507;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public abstract class AbstractAppCompatDialogFragment_1 extends AppCompatDialogFragment implements IGCUserPeer {
    private ArrayList refList;

    private native Dialog n_onCreateDialog(Bundle bundle);

    private native void n_onDetach();

    private native void n_onSaveInstanceState(Bundle bundle);

    public AbstractAppCompatDialogFragment_1() {
        if (getClass() == AbstractAppCompatDialogFragment_1.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.AbstractAppCompatDialogFragment`1, Controls.UserDialogs.Maui", "", this, new Object[0]);
        }
    }

    public AbstractAppCompatDialogFragment_1(int i) {
        super(i);
        if (getClass() == AbstractAppCompatDialogFragment_1.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.AbstractAppCompatDialogFragment`1, Controls.UserDialogs.Maui", "System.Int32, System.Private.CoreLib", this, new Object[]{Integer.valueOf(i)});
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        n_onSaveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return n_onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        n_onDetach();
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
