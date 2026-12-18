package company.codeman.efectivale.navigations.home.webviewgeneral;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
