package crc6452ffdc5b34af3a0f;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MauiMaterialSearchBarTextInputEditText extends TextInputEditText implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onMeasure(int i, int i2);

    private native void n_onSelectionChanged(int i, int i2);

    public MauiMaterialSearchBarTextInputEditText(Context context) {
        super(context);
        if (getClass() == MauiMaterialSearchBarTextInputEditText.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiMaterialSearchBarTextInputEditText, Microsoft.Maui", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    public MauiMaterialSearchBarTextInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (getClass() == MauiMaterialSearchBarTextInputEditText.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiMaterialSearchBarTextInputEditText, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android", this, new Object[]{context, attributeSet});
        }
    }

    public MauiMaterialSearchBarTextInputEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (getClass() == MauiMaterialSearchBarTextInputEditText.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiMaterialSearchBarTextInputEditText, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, attributeSet, Integer.valueOf(i)});
        }
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        n_onSelectionChanged(i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        n_onMeasure(i, i2);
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
