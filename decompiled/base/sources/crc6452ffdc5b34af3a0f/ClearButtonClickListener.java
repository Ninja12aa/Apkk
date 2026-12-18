package crc6452ffdc5b34af3a0f;

import android.view.View;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ClearButtonClickListener implements IGCUserPeer, View.OnClickListener {
    private ArrayList refList;

    private native void n_onClick(View view);

    public ClearButtonClickListener() {
        if (getClass() == ClearButtonClickListener.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.ClearButtonClickListener, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    public ClearButtonClickListener(MauiMaterialSearchBarTextInputLayout mauiMaterialSearchBarTextInputLayout) {
        if (getClass() == ClearButtonClickListener.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.ClearButtonClickListener, Microsoft.Maui", "Microsoft.Maui.Platform.MauiMaterialSearchBarTextInputLayout, Microsoft.Maui", this, new Object[]{mauiMaterialSearchBarTextInputLayout});
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Callback.onClick_enter(view);
        try {
            n_onClick(view);
        } finally {
            Callback.onClick_exit();
        }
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
