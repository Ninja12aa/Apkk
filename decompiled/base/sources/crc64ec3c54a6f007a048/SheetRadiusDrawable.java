package crc64ec3c54a6f007a048;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SheetRadiusDrawable extends GradientDrawable implements IGCUserPeer {
    public static final String __md_methods = "";
    private ArrayList refList;

    static {
        Runtime.register("The49.Maui.BottomSheet.SheetRadiusDrawable, The49.Maui.BottomSheet", SheetRadiusDrawable.class, "");
    }

    public SheetRadiusDrawable() {
        if (getClass() == SheetRadiusDrawable.class) {
            TypeManager.Activate("The49.Maui.BottomSheet.SheetRadiusDrawable, The49.Maui.BottomSheet", "", this, new Object[0]);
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
