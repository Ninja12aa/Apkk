package company.codeman.efectivale.navigations.home.webviewgeneral;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class WebViewGeneralFragment_ViewBinding implements Unbinder {
    private WebViewGeneralFragment target;

    @UiThread
    public WebViewGeneralFragment_ViewBinding(WebViewGeneralFragment webViewGeneralFragment, View view) {
        this.target = webViewGeneralFragment;
        webViewGeneralFragment.wvGeneral = (WebView) a.c(view, R.id.wv_general, "field 'wvGeneral'", WebView.class);
    }

    @CallSuper
    public void unbind() {
        WebViewGeneralFragment webViewGeneralFragment = this.target;
        if (webViewGeneralFragment != null) {
            this.target = null;
            webViewGeneralFragment.wvGeneral = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
