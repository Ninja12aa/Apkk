package crc6452ffdc5b34af3a0f;

import android.webkit.JavascriptInterface;
import com.microsoft.maui.RefreshViewJavaScriptInterface;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class RefreshViewWebViewScrollCapture_ScrollCaptureState extends RefreshViewJavaScriptInterface implements IGCUserPeer {
    private ArrayList refList;

    private native void n_setCanScrollUp(boolean z);

    public RefreshViewWebViewScrollCapture_ScrollCaptureState() {
        if (getClass() == RefreshViewWebViewScrollCapture_ScrollCaptureState.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.RefreshViewWebViewScrollCapture+ScrollCaptureState, Microsoft.Maui", "", this, new Object[0]);
        }
    }

    @Override // com.microsoft.maui.RefreshViewJavaScriptInterface
    @JavascriptInterface
    public void setCanScrollUp(boolean z) {
        n_setCanScrollUp(z);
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
