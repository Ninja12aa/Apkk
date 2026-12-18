package crc64a518922fab5519f8;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class DroidImageView extends AppCompatImageView implements IGCUserPeer {
    private ArrayList refList;

    private native void n_invalidate();

    public DroidImageView(Context context) {
        super(context);
        if (getClass() == DroidImageView.class) {
            TypeManager.Activate("FFImageLoading.Maui.Platform.DroidImageView, FFImageLoading.Maui", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    public DroidImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (getClass() == DroidImageView.class) {
            TypeManager.Activate("FFImageLoading.Maui.Platform.DroidImageView, FFImageLoading.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android", this, new Object[]{context, attributeSet});
        }
    }

    public DroidImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (getClass() == DroidImageView.class) {
            TypeManager.Activate("FFImageLoading.Maui.Platform.DroidImageView, FFImageLoading.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, attributeSet, Integer.valueOf(i)});
        }
    }

    @Override // android.view.View
    public void invalidate() {
        n_invalidate();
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
