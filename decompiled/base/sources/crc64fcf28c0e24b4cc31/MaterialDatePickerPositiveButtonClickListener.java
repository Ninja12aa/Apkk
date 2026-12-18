package crc64fcf28c0e24b4cc31;

import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MaterialDatePickerPositiveButtonClickListener implements IGCUserPeer, MaterialPickerOnPositiveButtonClickListener {
    private ArrayList refList;

    private native void n_onPositiveButtonClick(Object obj);

    public MaterialDatePickerPositiveButtonClickListener() {
        if (getClass() == MaterialDatePickerPositiveButtonClickListener.class) {
            TypeManager.Activate("Microsoft.Maui.Handlers.MaterialDatePickerPositiveButtonClickListener, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener
    public void onPositiveButtonClick(Object obj) {
        n_onPositiveButtonClick(obj);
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
