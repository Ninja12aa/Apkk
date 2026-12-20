package m7;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final a f31227c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final b f31228a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f31229b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public interface b {
        void a();

        e getInstance();

        Collection getListeners();
    }

    public q(b bVar) {
        aa.k.f(bVar, "youTubePlayerOwner");
        this.f31228a = bVar;
        this.f31229b = new Handler(Looper.getMainLooper());
    }

    private final m7.a l(String str) {
        return ha.q.n(str, "small", true) ? m7.a.SMALL : ha.q.n(str, "medium", true) ? m7.a.MEDIUM : ha.q.n(str, "large", true) ? m7.a.LARGE : ha.q.n(str, "hd720", true) ? m7.a.HD720 : ha.q.n(str, "hd1080", true) ? m7.a.HD1080 : ha.q.n(str, "highres", true) ? m7.a.HIGH_RES : ha.q.n(str, "default", true) ? m7.a.DEFAULT : m7.a.UNKNOWN;
    }

    private final m7.b m(String str) {
        return ha.q.n(str, "0.25", true) ? m7.b.RATE_0_25 : ha.q.n(str, "0.5", true) ? m7.b.RATE_0_5 : ha.q.n(str, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, true) ? m7.b.RATE_1 : ha.q.n(str, "1.5", true) ? m7.b.RATE_1_5 : ha.q.n(str, "2", true) ? m7.b.RATE_2 : m7.b.UNKNOWN;
    }

    private final c n(String str) {
        return ha.q.n(str, "2", true) ? c.INVALID_PARAMETER_IN_REQUEST : ha.q.n(str, "5", true) ? c.HTML_5_PLAYER : ha.q.n(str, "100", true) ? c.VIDEO_NOT_FOUND : (ha.q.n(str, "101", true) || ha.q.n(str, "150", true)) ? c.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER : c.UNKNOWN;
    }

    private final d o(String str) {
        return ha.q.n(str, "UNSTARTED", true) ? d.UNSTARTED : ha.q.n(str, "ENDED", true) ? d.ENDED : ha.q.n(str, "PLAYING", true) ? d.PLAYING : ha.q.n(str, "PAUSED", true) ? d.PAUSED : ha.q.n(str, "BUFFERING", true) ? d.BUFFERING : ha.q.n(str, "CUED", true) ? d.VIDEO_CUED : d.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(q qVar) {
        aa.k.f(qVar, "this$0");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).h(qVar.f31228a.getInstance());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(q qVar, c cVar) {
        aa.k.f(qVar, "this$0");
        aa.k.f(cVar, "$playerError");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).b(qVar.f31228a.getInstance(), cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(q qVar, m7.a aVar) {
        aa.k.f(qVar, "this$0");
        aa.k.f(aVar, "$playbackQuality");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).e(qVar.f31228a.getInstance(), aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(q qVar, m7.b bVar) {
        aa.k.f(qVar, "this$0");
        aa.k.f(bVar, "$playbackRate");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).c(qVar.f31228a.getInstance(), bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(q qVar) {
        aa.k.f(qVar, "this$0");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).j(qVar.f31228a.getInstance());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(q qVar, d dVar) {
        aa.k.f(qVar, "this$0");
        aa.k.f(dVar, "$playerState");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).g(qVar.f31228a.getInstance(), dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(q qVar, float f10) {
        aa.k.f(qVar, "this$0");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).d(qVar.f31228a.getInstance(), f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(q qVar, float f10) {
        aa.k.f(qVar, "this$0");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).i(qVar.f31228a.getInstance(), f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(q qVar, String str) {
        aa.k.f(qVar, "this$0");
        aa.k.f(str, "$videoId");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).a(qVar.f31228a.getInstance(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(q qVar, float f10) {
        aa.k.f(qVar, "this$0");
        Iterator it = qVar.f31228a.getListeners().iterator();
        while (it.hasNext()) {
            ((n7.c) it.next()).f(qVar.f31228a.getInstance(), f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(q qVar) {
        aa.k.f(qVar, "this$0");
        qVar.f31228a.a();
    }

    @JavascriptInterface
    public final boolean sendApiChange() {
        return this.f31229b.post(new Runnable() { // from class: m7.j
            @Override // java.lang.Runnable
            public final void run() {
                q.p(q.this);
            }
        });
    }

    @JavascriptInterface
    public final void sendError(String str) {
        aa.k.f(str, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        final c n10 = n(str);
        this.f31229b.post(new Runnable() { // from class: m7.g
            @Override // java.lang.Runnable
            public final void run() {
                q.q(q.this, n10);
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackQualityChange(String str) {
        aa.k.f(str, "quality");
        final m7.a l10 = l(str);
        this.f31229b.post(new Runnable() { // from class: m7.h
            @Override // java.lang.Runnable
            public final void run() {
                q.r(q.this, l10);
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackRateChange(String str) {
        aa.k.f(str, "rate");
        final m7.b m10 = m(str);
        this.f31229b.post(new Runnable() { // from class: m7.n
            @Override // java.lang.Runnable
            public final void run() {
                q.s(q.this, m10);
            }
        });
    }

    @JavascriptInterface
    public final boolean sendReady() {
        return this.f31229b.post(new Runnable() { // from class: m7.i
            @Override // java.lang.Runnable
            public final void run() {
                q.t(q.this);
            }
        });
    }

    @JavascriptInterface
    public final void sendStateChange(String str) {
        aa.k.f(str, "state");
        final d o10 = o(str);
        this.f31229b.post(new Runnable() { // from class: m7.p
            @Override // java.lang.Runnable
            public final void run() {
                q.u(q.this, o10);
            }
        });
    }

    @JavascriptInterface
    public final void sendVideoCurrentTime(String str) {
        aa.k.f(str, "seconds");
        try {
            final float parseFloat = Float.parseFloat(str);
            this.f31229b.post(new Runnable() { // from class: m7.k
                @Override // java.lang.Runnable
                public final void run() {
                    q.v(q.this, parseFloat);
                }
            });
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final void sendVideoDuration(String str) {
        aa.k.f(str, "seconds");
        try {
            if (TextUtils.isEmpty(str)) {
                str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
            }
            final float parseFloat = Float.parseFloat(str);
            this.f31229b.post(new Runnable() { // from class: m7.o
                @Override // java.lang.Runnable
                public final void run() {
                    q.w(q.this, parseFloat);
                }
            });
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendVideoId(final String str) {
        aa.k.f(str, "videoId");
        return this.f31229b.post(new Runnable() { // from class: m7.l
            @Override // java.lang.Runnable
            public final void run() {
                q.x(q.this, str);
            }
        });
    }

    @JavascriptInterface
    public final void sendVideoLoadedFraction(String str) {
        aa.k.f(str, "fraction");
        try {
            final float parseFloat = Float.parseFloat(str);
            this.f31229b.post(new Runnable() { // from class: m7.f
                @Override // java.lang.Runnable
                public final void run() {
                    q.y(q.this, parseFloat);
                }
            });
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendYouTubeIFrameAPIReady() {
        return this.f31229b.post(new Runnable() { // from class: m7.m
            @Override // java.lang.Runnable
            public final void run() {
                q.z(q.this);
            }
        });
    }
}
