package C0;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;
import android.webkit.WebView;
import org.apache.tika.utils.StringUtils;
import u7.C1303K;
import u7.C1313c;
import u7.C1323m;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f629a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f630b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f631c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f633e;

    public /* synthetic */ G(Context context, boolean z8, L l, D0.o oVar) {
        this.f631c = context;
        this.f630b = z8;
        this.f632d = l;
        this.f633e = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlaybackSession createPlaybackSession;
        D0.l lVar;
        LogSessionId sessionId;
        boolean equals;
        LogSessionId unused;
        switch (this.f629a) {
            case 0:
                Context context = (Context) this.f631c;
                boolean z8 = this.f630b;
                L l = (L) this.f632d;
                D0.o oVar = (D0.o) this.f633e;
                MediaMetricsManager c3 = D0.i.c(context.getSystemService("media_metrics"));
                if (c3 == null) {
                    lVar = null;
                } else {
                    createPlaybackSession = c3.createPlaybackSession();
                    lVar = new D0.l(context, createPlaybackSession);
                }
                if (lVar == null) {
                    AbstractC1506a.A("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z8) {
                    l.getClass();
                    D0.f fVar = l.f687s;
                    fVar.getClass();
                    fVar.f1261f.a(lVar);
                }
                sessionId = lVar.f1292d.getSessionId();
                synchronized (oVar) {
                    D0.n nVar = oVar.f1316b;
                    nVar.getClass();
                    LogSessionId logSessionId = (LogSessionId) nVar.f1314b;
                    unused = LogSessionId.LOG_SESSION_ID_NONE;
                    equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
                    AbstractC1506a.i(equals);
                    nVar.f1314b = sessionId;
                }
                return;
            default:
                O7.k kVar = new O7.k(3);
                u7.V v9 = (u7.V) this.f631c;
                C1323m c1323m = v9.f16633a;
                c1323m.getClass();
                WebView webViewArg = (WebView) this.f632d;
                kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
                String urlArg = (String) this.f633e;
                kotlin.jvm.internal.k.f(urlArg, "urlArg");
                C4.k kVar2 = c1323m.f16684a;
                kVar2.getClass();
                if (!((C1313c) kVar2.f1097b).d(v9)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
                Z6.f fVar2 = (Z6.f) kVar2.f1096a;
                new J5.B((Object) fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(v9, webViewArg, urlArg, Boolean.valueOf(this.f630b)), new C1303K(kVar, 1));
                return;
        }
    }

    public /* synthetic */ G(u7.V v9, WebView webView, String str, boolean z8) {
        this.f631c = v9;
        this.f632d = webView;
        this.f633e = str;
        this.f630b = z8;
    }
}
