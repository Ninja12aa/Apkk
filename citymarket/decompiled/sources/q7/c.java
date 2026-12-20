package q7;

import aa.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.InputStream;
import java.util.Collection;
import java.util.Set;
import m7.q;
import n9.u;
import o9.w;
import z9.l;

/* loaded from: classes3.dex */
public final class c extends WebView implements q.b {

    /* renamed from: a, reason: collision with root package name */
    private final n7.b f32995a;

    /* renamed from: b, reason: collision with root package name */
    private final f f32996b;

    /* renamed from: c, reason: collision with root package name */
    private l f32997c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f32998d;

    public static final class a extends WebChromeClient {

        /* renamed from: q7.c$a$a, reason: collision with other inner class name */
        static final class C0281a extends aa.l implements z9.a {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ WebChromeClient.CustomViewCallback f33000b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0281a(WebChromeClient.CustomViewCallback customViewCallback) {
                super(0);
                this.f33000b = customViewCallback;
            }

            public final void a() {
                this.f33000b.onCustomViewHidden();
            }

            @Override // z9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return u.f31761a;
            }
        }

        a() {
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
            return defaultVideoPoster == null ? Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565) : defaultVideoPoster;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            c.this.f32995a.b();
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            k.f(view, "view");
            k.f(customViewCallback, "callback");
            super.onShowCustomView(view, customViewCallback);
            c.this.f32995a.a(view, new C0281a(customViewCallback));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, n7.b bVar, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        k.f(context, "context");
        k.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f32995a = bVar;
        this.f32996b = new f(this);
    }

    private final void d(o7.a aVar) {
        String x10;
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setCacheMode(-1);
        addJavascriptInterface(new q(this), "YouTubePlayerBridge");
        InputStream openRawResource = getResources().openRawResource(l7.a.f30578a);
        k.e(openRawResource, "resources.openRawResourc…R.raw.ayp_youtube_player)");
        x10 = ha.q.x(d.a(openRawResource), "<<injectedPlayerVars>>", aVar.toString(), false, 4, null);
        loadDataWithBaseURL(aVar.b(), x10, "text/html", "utf-8", null);
        setWebChromeClient(new a());
    }

    @Override // m7.q.b
    public void a() {
        l lVar = this.f32997c;
        if (lVar == null) {
            k.s("youTubePlayerInitListener");
            lVar = null;
        }
        lVar.j(this.f32996b);
    }

    public final boolean c(n7.c cVar) {
        k.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return this.f32996b.j().add(cVar);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f32996b.m();
        super.destroy();
    }

    public final void e(l lVar, o7.a aVar) {
        k.f(lVar, "initListener");
        this.f32997c = lVar;
        if (aVar == null) {
            aVar = o7.a.f32155b.a();
        }
        d(aVar);
    }

    public final boolean f() {
        return this.f32998d;
    }

    @Override // m7.q.b
    public m7.e getInstance() {
        return this.f32996b;
    }

    @Override // m7.q.b
    public Collection<n7.c> getListeners() {
        Set X;
        X = w.X(this.f32996b.j());
        return X;
    }

    public final m7.e getYoutubePlayer$core_release() {
        return this.f32996b;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        if (this.f32998d && (i10 == 8 || i10 == 4)) {
            return;
        }
        super.onWindowVisibilityChanged(i10);
    }

    public final void setBackgroundPlaybackEnabled$core_release(boolean z10) {
        this.f32998d = z10;
    }

    public /* synthetic */ c(Context context, n7.b bVar, AttributeSet attributeSet, int i10, int i11, aa.g gVar) {
        this(context, bVar, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }
}
