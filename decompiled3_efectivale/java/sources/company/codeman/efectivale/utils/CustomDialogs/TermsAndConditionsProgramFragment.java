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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class TermsAndConditionsProgramFragment extends k {

    /* renamed from: t, reason: collision with root package name */
    private int f11382t;

    /* renamed from: u, reason: collision with root package name */
    private String f11383u;

    /* renamed from: v, reason: collision with root package name */
    private String f11384v;

    @BindView
    WebView wbTerminosDespensaPlus;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class a extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11385a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11386b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f11387c;

        a(String str, String str2, String str3) {
            this.f11385a = str;
            this.f11386b = str2;
            this.f11387c = str3;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            webView.evaluateJavascript("if (document.getElementsByTagName('precio').length > 0) {document.getElementsByTagName('precio')[0].innerText = '$" + this.f11385a + "';}if (document.getElementsByTagName('precio-letra').length > 0) {document.getElementsByTagName('precio-letra')[0].innerText = '" + this.f11386b + "';}if (document.getElementsByTagName('precio-cent').length > 0) {document.getElementsByTagName('precio-cent')[0].innerText = '" + this.f11387c + "';}", null);
        }
    }

    public TermsAndConditionsProgramFragment() {
        this.f11382t = 0;
        this.f11383u = "";
        this.f11384v = "";
    }

    private void D(WebView webView, String str, String str2) {
        String str3;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
        webView.setHorizontalScrollBarEnabled(false);
        int i6 = this.f11382t;
        if (i6 != 2 && i6 != 3 && i6 != 4) {
            webView.setWebViewClient(new WebViewClient());
        } else {
            String format = String.format(Locale.US, "%.2f", Double.valueOf(Double.parseDouble(str)));
            webView.setWebViewClient(new a(format, str2, format.substring(format.indexOf(".") + 1)));
        }
        int i7 = this.f11382t;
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
        D(this.wbTerminosDespensaPlus, this.f11383u, this.f11384v);
    }

    public TermsAndConditionsProgramFragment(int i6, String str, String str2) {
        this.f11382t = i6;
        this.f11383u = str;
        this.f11384v = str2;
    }
}
