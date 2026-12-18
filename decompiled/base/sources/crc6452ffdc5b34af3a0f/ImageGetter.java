package crc6452ffdc5b34af3a0f;

import android.graphics.drawable.Drawable;
import android.text.Html;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ImageGetter implements IGCUserPeer, Html.ImageGetter {
    private ArrayList refList;

    private native Drawable n_getDrawable(String str);

    public ImageGetter() {
        if (getClass() == ImageGetter.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.ImageGetter, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // android.text.Html.ImageGetter
    public Drawable getDrawable(String str) {
        return n_getDrawable(str);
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
