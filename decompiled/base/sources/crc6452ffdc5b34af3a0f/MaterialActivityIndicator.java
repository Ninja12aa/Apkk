package crc6452ffdc5b34af3a0f;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MaterialActivityIndicator extends CircularProgressIndicator implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onMeasure(int i, int i2);

    public MaterialActivityIndicator(Context context) {
        super(context);
        if (getClass() == MaterialActivityIndicator.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MaterialActivityIndicator, Microsoft.Maui", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    public MaterialActivityIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (getClass() == MaterialActivityIndicator.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MaterialActivityIndicator, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android", this, new Object[]{context, attributeSet});
        }
    }

    public MaterialActivityIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (getClass() == MaterialActivityIndicator.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MaterialActivityIndicator, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, attributeSet, Integer.valueOf(i)});
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator, android.widget.ProgressBar, android.view.View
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
