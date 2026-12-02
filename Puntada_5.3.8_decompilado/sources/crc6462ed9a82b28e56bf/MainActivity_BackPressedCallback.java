package crc6462ed9a82b28e56bf;

import androidx.activity.OnBackPressedCallback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MainActivity_BackPressedCallback extends OnBackPressedCallback implements IGCUserPeer {
    public static final String __md_methods = "n_handleOnBackPressed:()V:GetHandleOnBackPressedHandler\n";
    private ArrayList refList;

    private native void n_handleOnBackPressed();

    static {
        Runtime.register("YenaV4.MainActivity+BackPressedCallback, Puntada", MainActivity_BackPressedCallback.class, "n_handleOnBackPressed:()V:GetHandleOnBackPressedHandler\n");
    }

    public MainActivity_BackPressedCallback(boolean z) {
        super(z);
        if (getClass() == MainActivity_BackPressedCallback.class) {
            TypeManager.Activate("YenaV4.MainActivity+BackPressedCallback, Puntada", "System.Boolean, System.Private.CoreLib", this, new Object[]{Boolean.valueOf(z)});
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
