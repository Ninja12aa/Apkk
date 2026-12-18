package crc64b5e713d400f589b7;

import android.content.Context;
import com.microsoft.maui.PlatformDrawable;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MauiDrawable extends PlatformDrawable implements IGCUserPeer {
    private ArrayList refList;

    private native void n_updateClipPath(int i, int i2);

    public MauiDrawable(Context context) {
        super(context);
        if (getClass() == MauiDrawable.class) {
            TypeManager.Activate("Microsoft.Maui.Graphics.MauiDrawable, Microsoft.Maui", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    @Override // com.microsoft.maui.PlatformDrawable
    public void updateClipPath(int i, int i2) {
        n_updateClipPath(i, i2);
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
