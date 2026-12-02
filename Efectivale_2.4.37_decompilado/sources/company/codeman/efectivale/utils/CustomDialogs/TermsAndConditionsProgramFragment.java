package company.codeman.efectivale.utils.CustomDialogs;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.k;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.R;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class TermsAndConditionsProgramFragment extends k {

    /* renamed from: t, reason: collision with root package name */
    private int f11385t;

    /* renamed from: u, reason: collision with root package name */
    private String f11386u;

    /* renamed from: v, reason: collision with root package name */
    private String f11387v;

    @BindView
    WebView wbTerminosDespensaPlus;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11388a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11389b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f11390c;

        a(String str, String str2, String str3) {
            this.f11388a = str;
            this.f11389b = str2;
            this.f11390c = str3;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            webView.evaluateJavascript("if (document.getElementsByTagName('precio').length > 0) {document.getElementsByTagName('precio')[0].innerText = '$" + this.f11388a + "';}if (document.getElementsByTagName('precio-letra').length > 0) {document.getElementsByTagName('precio-letra')[0].innerText = '" + this.f11389b + "';}if (document.getElementsByTagName('precio-cent').length > 0) {document.getElementsByTagName('precio-cent')[0].innerText = '" + this.f11390c + "';}", null);
        }
    }

    public TermsAndConditionsProgramFragment() {
        this.f11385t = 0;
        this.f11386u = "";
        this.f11387v = "";
    }

    private void D(WebView webView, String str, String str2) {
        String str3;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
        webView.setHorizontalScrollBarEnabled(false);
        int i6 = this.f11385t;
        if (i6 != 2 && i6 != 3 && i6 != 4) {
            webView.setWebViewClient(new WebViewClient());
        } else {
            String format = String.format(Locale.US, "%.2f", Double.valueOf(Double.parseDouble(str)));
            webView.setWebViewClient(new a(format, str2, format.substring(format.indexOf(".") + 1)));
        }
        int i7 = this.f11385t;
        if (i7 != 2) {
            if (i7 != 3) {
                if (i7 != 4) {
                    str3 = "terminos_plataforma_app.html";
                } else {
                    str3 = "terminos_efectivale_gadgets.html";
                }
            } else {
                str3 = "terminos_efectivale_protect.html";
            }
        } else {
            str3 = "terminos_programa_lealtad.html";
        }
        webView.loadUrl("file:///android_asset/" + str3);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Log.i("Following", "llego a onCreateView term class");
        View inflate = layoutInflater.inflate(R.layout.terminos_programa_lealtad_despensa_plus, viewGroup, false);
        ButterKnife.b(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        D(this.wbTerminosDespensaPlus, this.f11386u, this.f11387v);
    }

    public TermsAndConditionsProgramFragment(int i6, String str, String str2) {
        this.f11385t = i6;
        this.f11386u = str;
        this.f11387v = str2;
    }
}
