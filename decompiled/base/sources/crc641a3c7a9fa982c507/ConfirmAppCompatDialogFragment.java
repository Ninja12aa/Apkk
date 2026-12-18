package crc641a3c7a9fa982c507;

import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ConfirmAppCompatDialogFragment extends AbstractAppCompatDialogFragment_1 implements IGCUserPeer {
    public static final String __md_methods = "";
    private ArrayList refList;

    static {
        Runtime.register("Controls.UserDialogs.Maui.ConfirmAppCompatDialogFragment, Controls.UserDialogs.Maui", ConfirmAppCompatDialogFragment.class, "");
    }

    public ConfirmAppCompatDialogFragment() {
        if (getClass() == ConfirmAppCompatDialogFragment.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.ConfirmAppCompatDialogFragment, Controls.UserDialogs.Maui", "", this, new Object[0]);
        }
    }

    public ConfirmAppCompatDialogFragment(int i) {
        super(i);
        if (getClass() == ConfirmAppCompatDialogFragment.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.ConfirmAppCompatDialogFragment, Controls.UserDialogs.Maui", "System.Int32, System.Private.CoreLib", this, new Object[]{Integer.valueOf(i)});
        }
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
