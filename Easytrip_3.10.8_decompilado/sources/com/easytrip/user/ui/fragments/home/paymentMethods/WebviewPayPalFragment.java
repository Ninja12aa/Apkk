package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.navigation.fragment.FragmentKt;
import com.easytrip.user.R;
import com.easytrip.user.databinding.FragmentWebviewPayPalBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: WebviewPayPalFragment.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0003J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/WebviewPayPalFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentWebviewPayPalBinding;", "linkPayPal", "", "initView", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WebviewPayPalFragment extends BaseFragment {
    private FragmentWebviewPayPalBinding _binding;
    private String linkPayPal = "";

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object obj = requireArguments().get("linkPayPal");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        this.linkPayPal = (String) obj;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_webview_pay_pal, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding = (FragmentWebviewPayPalBinding) inflate;
        this._binding = fragmentWebviewPayPalBinding;
        if (fragmentWebviewPayPalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding = null;
        }
        View root = fragmentWebviewPayPalBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    private final void initView() {
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding = this._binding;
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding2 = null;
        if (fragmentWebviewPayPalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding = null;
        }
        fragmentWebviewPayPalBinding.wbPayPalRecharges.setVisibility(4);
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding3 = this._binding;
        if (fragmentWebviewPayPalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding3 = null;
        }
        fragmentWebviewPayPalBinding3.loader.setVisibility(0);
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding4 = this._binding;
        if (fragmentWebviewPayPalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding4 = null;
        }
        fragmentWebviewPayPalBinding4.wbPayPalRecharges.getSettings().setJavaScriptEnabled(true);
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding5 = this._binding;
        if (fragmentWebviewPayPalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding5 = null;
        }
        fragmentWebviewPayPalBinding5.wbPayPalRecharges.getSettings().setLoadWithOverviewMode(true);
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding6 = this._binding;
        if (fragmentWebviewPayPalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding6 = null;
        }
        fragmentWebviewPayPalBinding6.wbPayPalRecharges.getSettings().setUseWideViewPort(true);
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding7 = this._binding;
        if (fragmentWebviewPayPalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding7 = null;
        }
        fragmentWebviewPayPalBinding7.wbPayPalRecharges.getSettings().setDomStorageEnabled(true);
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding8 = this._binding;
        if (fragmentWebviewPayPalBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding8 = null;
        }
        fragmentWebviewPayPalBinding8.wbPayPalRecharges.setVisibility(4);
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding9 = this._binding;
        if (fragmentWebviewPayPalBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding9 = null;
        }
        fragmentWebviewPayPalBinding9.wbPayPalRecharges.setWebChromeClient(new WebChromeClient());
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding10 = this._binding;
        if (fragmentWebviewPayPalBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentWebviewPayPalBinding10 = null;
        }
        fragmentWebviewPayPalBinding10.wbPayPalRecharges.setWebViewClient(new WebViewClient() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.WebviewPayPalFragment$initView$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding11;
                FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding12;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                fragmentWebviewPayPalBinding11 = WebviewPayPalFragment.this._binding;
                FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding13 = null;
                if (fragmentWebviewPayPalBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentWebviewPayPalBinding11 = null;
                }
                fragmentWebviewPayPalBinding11.wbPayPalRecharges.setVisibility(0);
                fragmentWebviewPayPalBinding12 = WebviewPayPalFragment.this._binding;
                if (fragmentWebviewPayPalBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentWebviewPayPalBinding13 = fragmentWebviewPayPalBinding12;
                }
                fragmentWebviewPayPalBinding13.loader.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            @Deprecated(message = "Deprecated in Java")
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding11;
                FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding12;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                String host = Uri.parse(url).getHost();
                view.loadUrl(url);
                if (Intrinsics.areEqual(host, url)) {
                    return false;
                }
                fragmentWebviewPayPalBinding11 = WebviewPayPalFragment.this._binding;
                FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding13 = null;
                if (fragmentWebviewPayPalBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentWebviewPayPalBinding11 = null;
                }
                fragmentWebviewPayPalBinding11.wbPayPalRecharges.setVisibility(0);
                fragmentWebviewPayPalBinding12 = WebviewPayPalFragment.this._binding;
                if (fragmentWebviewPayPalBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentWebviewPayPalBinding13 = fragmentWebviewPayPalBinding12;
                }
                fragmentWebviewPayPalBinding13.loader.setVisibility(8);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageStarted(view, url, favicon);
                if (StringsKt.endsWith$default(url, "/login", false, 2, (Object) null)) {
                    FragmentKt.findNavController(WebviewPayPalFragment.this).popBackStack();
                }
            }
        });
        FragmentWebviewPayPalBinding fragmentWebviewPayPalBinding11 = this._binding;
        if (fragmentWebviewPayPalBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentWebviewPayPalBinding2 = fragmentWebviewPayPalBinding11;
        }
        fragmentWebviewPayPalBinding2.wbPayPalRecharges.loadUrl(this.linkPayPal);
    }
}
