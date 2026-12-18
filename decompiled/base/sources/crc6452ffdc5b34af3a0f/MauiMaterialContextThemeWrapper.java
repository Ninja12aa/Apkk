package crc6452ffdc5b34af3a0f;

import android.content.Context;
import android.view.ContextThemeWrapper;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MauiMaterialContextThemeWrapper extends ContextThemeWrapper implements IGCUserPeer {
    public static final String __md_methods = "";
    private ArrayList refList;

    static {
        Runtime.register("Microsoft.Maui.Platform.MauiMaterialContextThemeWrapper, Microsoft.Maui", MauiMaterialContextThemeWrapper.class, "");
    }

    public MauiMaterialContextThemeWrapper(Context context, int i) {
        super(context, i);
        if (getClass() == MauiMaterialContextThemeWrapper.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiMaterialContextThemeWrapper, Microsoft.Maui", "Android.Content.Context, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, Integer.valueOf(i)});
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
