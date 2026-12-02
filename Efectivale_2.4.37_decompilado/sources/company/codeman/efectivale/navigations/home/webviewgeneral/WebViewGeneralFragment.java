package company.codeman.efectivale.navigations.home.webviewgeneral;

import android.app.ProgressDialog;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.base.BasePresenterEmpty;
import company.codeman.efectivale.base.BaseViewEmpty;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class WebViewGeneralFragment extends BaseFragmentMVP<BaseModelEmpty, BaseViewEmpty, BasePresenterEmpty> {
    private boolean isStatusSuccess;
    private ProgressDialog progressDialog;

    @BindView
    WebView wvGeneral;
    private WebChromeClient webChromeClient = new WebChromeClient() { // from class: company.codeman.efectivale.navigations.home.webviewgeneral.WebViewGeneralFragment.1
        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z6, boolean z7, Message message) {
            WebView webView2 = new WebView(WebViewGeneralFragment.this.getActivity());
            webView.addView(webView2);
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
    };
    private WebViewClient serverWebClient = new WebViewClient() { // from class: company.codeman.efectivale.navigations.home.webviewgeneral.WebViewGeneralFragment.2
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Log.e("PRUEBAS", "onPageFinished " + str);
            if (WebViewGeneralFragment.this.progressDialog != null) {
                WebViewGeneralFragment.this.progressDialog.dismiss();
            }
            boolean unused = WebViewGeneralFragment.this.isStatusSuccess;
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i6, String str, String str2) {
            if (i6 == -2) {
                WebViewGeneralFragment.this.isStatusSuccess = false;
            }
            super.onReceivedError(webView, i6, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
    };

    private void loadView(int i6) {
        this.isStatusSuccess = true;
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
        }
        WebSettings settings = this.wvGeneral.getSettings();
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        this.wvGeneral.setWebViewClient(this.serverWebClient);
        this.wvGeneral.setWebChromeClient(this.webChromeClient);
        if (i6 != 1) {
            if (i6 != 2) {
                return;
            }
            this.wvGeneral.loadUrl(getString(R.string.link_about));
            return;
        }
        this.wvGeneral.loadUrl(getString(R.string.link_notice_privacy));
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_web_view_general;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        if (getArguments() != null) {
            loadView(getArguments().getInt("ARG_TYPE_WEB_VIEW"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public BaseModelEmpty createPresentationModel() {
        return new BaseModelEmpty();
    }
}
