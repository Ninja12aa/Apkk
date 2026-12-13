package c8;

import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.lifecycle.G;
import b.C0416b;
import org.apache.tika.pipes.PipesConfigBase;

/* loaded from: classes.dex */
public final class e extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrintAttributes.MediaSize f9865a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PrintAttributes.Margins f9866b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f9867c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f9868d;

    public e(f fVar, PrintAttributes.MediaSize mediaSize, PrintAttributes.Margins margins, WebView webView) {
        this.f9868d = fVar;
        this.f9865a = mediaSize;
        this.f9866b = margins;
        this.f9867c = webView;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        PrintAttributes build = new PrintAttributes.Builder().setMediaSize(this.f9865a).setResolution(new PrintAttributes.Resolution("pdf", "pdf", PipesConfigBase.DEFAULT_STALE_FETCHER_TIMEOUT_SECONDS, PipesConfigBase.DEFAULT_STALE_FETCHER_TIMEOUT_SECONDS)).setMinMargins(this.f9866b).build();
        PrintDocumentAdapter createPrintDocumentAdapter = this.f9867c.createPrintDocumentAdapter("printing");
        f fVar = this.f9868d;
        createPrintDocumentAdapter.onLayout(null, build, null, new C0416b(fVar.f9870a, new G(this, 3), createPrintDocumentAdapter), null);
    }
}
