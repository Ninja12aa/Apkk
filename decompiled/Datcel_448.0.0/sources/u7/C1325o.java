package u7;

import android.webkit.DownloadListener;
import org.apache.tika.utils.StringUtils;

/* renamed from: u7.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1325o implements DownloadListener {

    /* renamed from: a, reason: collision with root package name */
    public final C1326p f16691a;

    public C1325o(C1326p c1326p) {
        this.f16691a = c1326p;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(final String str, final String str2, final String str3, final String str4, final long j9) {
        C1326p c1326p = this.f16691a;
        c1326p.f16692a.v(new Runnable() { // from class: u7.n
            @Override // java.lang.Runnable
            public final void run() {
                O7.k kVar = new O7.k(1);
                C1325o c1325o = C1325o.this;
                C1326p c1326p2 = c1325o.f16691a;
                String urlArg = str;
                kotlin.jvm.internal.k.f(urlArg, "urlArg");
                String userAgentArg = str2;
                kotlin.jvm.internal.k.f(userAgentArg, "userAgentArg");
                String contentDispositionArg = str3;
                kotlin.jvm.internal.k.f(contentDispositionArg, "contentDispositionArg");
                String mimetypeArg = str4;
                kotlin.jvm.internal.k.f(mimetypeArg, "mimetypeArg");
                C4.k kVar2 = c1326p2.f16692a;
                kVar2.getClass();
                if (!((C1313c) kVar2.f1097b).d(c1325o)) {
                    h.e.n("missing-instance-error", "Callback to `DownloadListener.onDownloadStart` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
                Z6.f fVar = (Z6.f) kVar2.f1096a;
                new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(c1325o, urlArg, userAgentArg, contentDispositionArg, mimetypeArg, Long.valueOf(j9)), new C1336z(kVar, 0));
            }
        });
    }
}
