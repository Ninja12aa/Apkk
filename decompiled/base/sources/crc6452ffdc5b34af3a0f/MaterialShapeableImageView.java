package crc6452ffdc5b34af3a0f;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MaterialShapeableImageView extends ShapeableImageView implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onMeasure(int i, int i2);

    public MaterialShapeableImageView(Context context) {
        super(context);
        if (getClass() == MaterialShapeableImageView.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MaterialShapeableImageView, Microsoft.Maui", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    public MaterialShapeableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (getClass() == MaterialShapeableImageView.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MaterialShapeableImageView, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android", this, new Object[]{context, attributeSet});
        }
    }

    public MaterialShapeableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (getClass() == MaterialShapeableImageView.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MaterialShapeableImageView, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, attributeSet, Integer.valueOf(i)});
        }
    }

    @Override // com.google.android.material.imageview.ShapeableImageView, android.widget.ImageView, android.view.View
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
