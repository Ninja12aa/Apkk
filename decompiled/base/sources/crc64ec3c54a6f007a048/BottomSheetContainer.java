package crc64ec3c54a6f007a048;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class BottomSheetContainer extends FrameLayout implements IGCUserPeer {
    public static final String __md_methods = "";
    private ArrayList refList;

    static {
        Runtime.register("The49.Maui.BottomSheet.BottomSheetContainer, The49.Maui.BottomSheet", BottomSheetContainer.class, "");
    }

    public BottomSheetContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        if (getClass() == BottomSheetContainer.class) {
            TypeManager.Activate("The49.Maui.BottomSheet.BottomSheetContainer, The49.Maui.BottomSheet", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android:System.Int32, System.Private.CoreLib:System.Int32, System.Private.CoreLib", this, new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)});
        }
    }

    public BottomSheetContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (getClass() == BottomSheetContainer.class) {
            TypeManager.Activate("The49.Maui.BottomSheet.BottomSheetContainer, The49.Maui.BottomSheet", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, attributeSet, Integer.valueOf(i)});
        }
    }

    public BottomSheetContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (getClass() == BottomSheetContainer.class) {
            TypeManager.Activate("The49.Maui.BottomSheet.BottomSheetContainer, The49.Maui.BottomSheet", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android", this, new Object[]{context, attributeSet});
        }
    }

    public BottomSheetContainer(Context context) {
        super(context);
        if (getClass() == BottomSheetContainer.class) {
            TypeManager.Activate("The49.Maui.BottomSheet.BottomSheetContainer, The49.Maui.BottomSheet", "Android.Content.Context, Mono.Android", this, new Object[]{context});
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
