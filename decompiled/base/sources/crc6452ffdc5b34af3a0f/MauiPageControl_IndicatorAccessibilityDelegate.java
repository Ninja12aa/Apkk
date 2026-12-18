package crc6452ffdc5b34af3a0f;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MauiPageControl_IndicatorAccessibilityDelegate extends View.AccessibilityDelegate implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo);

    public MauiPageControl_IndicatorAccessibilityDelegate() {
        if (getClass() == MauiPageControl_IndicatorAccessibilityDelegate.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiPageControl+IndicatorAccessibilityDelegate, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        n_onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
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
