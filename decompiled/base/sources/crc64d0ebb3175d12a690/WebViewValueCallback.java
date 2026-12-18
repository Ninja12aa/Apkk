package crc64d0ebb3175d12a690;

import android.webkit.ValueCallback;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class WebViewValueCallback implements IGCUserPeer, ValueCallback {
    private ArrayList refList;

    private native void n_onReceiveValue(Object obj);

    public WebViewValueCallback() {
        if (getClass() == WebViewValueCallback.class) {
            TypeManager.Activate("Colibri.App.Platforms.Android.Handlers.WebViewValueCallback, Colibri.App", "", this, new Object[0]);
        }
    }

    public WebViewValueCallback(String str) {
        if (getClass() == WebViewValueCallback.class) {
            TypeManager.Activate("Colibri.App.Platforms.Android.Handlers.WebViewValueCallback, Colibri.App", "System.String, System.Private.CoreLib", this, new Object[]{str});
        }
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        n_onReceiveValue(obj);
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
