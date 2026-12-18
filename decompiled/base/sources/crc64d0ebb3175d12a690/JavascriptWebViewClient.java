package crc64d0ebb3175d12a690;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class JavascriptWebViewClient extends WebViewClient implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onPageFinished(WebView webView, String str);

    public JavascriptWebViewClient() {
        if (getClass() == JavascriptWebViewClient.class) {
            TypeManager.Activate("Colibri.App.Platforms.Android.Handlers.JavascriptWebViewClient, Colibri.App", "", this, new Object[0]);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        n_onPageFinished(webView, str);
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
