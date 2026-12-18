package crc64338477404e88479c;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ToolbarExtensions_AccessibilityDelegateCompatImpl extends AccessibilityDelegateCompat implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    public ToolbarExtensions_AccessibilityDelegateCompatImpl() {
        if (getClass() == ToolbarExtensions_AccessibilityDelegateCompatImpl.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Platform.ToolbarExtensions+AccessibilityDelegateCompatImpl, Microsoft.Maui.Controls", "", this, new Object[0]);
        }
    }

    public ToolbarExtensions_AccessibilityDelegateCompatImpl(View.AccessibilityDelegate accessibilityDelegate) {
        super(accessibilityDelegate);
        if (getClass() == ToolbarExtensions_AccessibilityDelegateCompatImpl.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Platform.ToolbarExtensions+AccessibilityDelegateCompatImpl, Microsoft.Maui.Controls", "Android.Views.View+AccessibilityDelegate, Mono.Android", this, new Object[]{accessibilityDelegate});
        }
    }

    public ToolbarExtensions_AccessibilityDelegateCompatImpl(String str, String str2) {
        if (getClass() == ToolbarExtensions_AccessibilityDelegateCompatImpl.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Platform.ToolbarExtensions+AccessibilityDelegateCompatImpl, Microsoft.Maui.Controls", "System.String, System.Private.CoreLib:System.String, System.Private.CoreLib", this, new Object[]{str, str2});
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        n_onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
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
