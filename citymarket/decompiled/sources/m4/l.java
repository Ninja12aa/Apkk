package m4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;
import m4.n;
import o7.a;
import s4.o;
import u3.g0;
import y3.w;

/* loaded from: classes.dex */
class l extends FrameLayout implements m {

    /* renamed from: a, reason: collision with root package name */
    private n.c f31059a;

    /* renamed from: b, reason: collision with root package name */
    private o f31060b;

    /* renamed from: c, reason: collision with root package name */
    private YouTubePlayerView f31061c;

    /* renamed from: d, reason: collision with root package name */
    private m7.e f31062d;

    /* renamed from: e, reason: collision with root package name */
    private p7.g f31063e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f31064f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f31065g;

    /* renamed from: h, reason: collision with root package name */
    private int f31066h;

    class a implements n7.b {
        a() {
        }

        @Override // n7.b
        public void a(View view, z9.a aVar) {
            g0.f34465j.b("enter full screen");
            l lVar = l.this;
            lVar.w(lVar.f31060b);
            aVar.b();
            l.this.f31062d.c();
        }

        @Override // n7.b
        public void b() {
            g0.f34465j.b("leave full screen");
        }
    }

    class b extends n7.a {
        b() {
        }

        @Override // n7.a, n7.c
        public void j(m7.e eVar) {
            g0.f34465j.h("GxYouTubeVideoView", "Player Initialized.");
            l.this.f31062d = eVar;
            l.this.f31063e = new p7.g();
            eVar.a(l.this.f31063e);
            if (l.this.f31059a != null) {
                g0.f34465j.h("GxYouTubeVideoView", "Video Cued.");
                if (l.this.f31065g) {
                    l lVar = l.this;
                    lVar.u(lVar.f31059a);
                } else {
                    l lVar2 = l.this;
                    lVar2.s(lVar2.f31059a);
                }
            }
        }
    }

    public l(Context context, Uri uri, boolean z10) {
        super(context);
        this.f31060b = null;
        this.f31061c = null;
        this.f31062d = null;
        this.f31063e = null;
        this.f31064f = null;
        this.f31066h = 100;
        this.f31059a = n.a(uri.toString());
        this.f31065g = z10;
        o oVar = (o) n5.d.a(o.class, context);
        this.f31060b = oVar;
        if (oVar == null) {
            throw new IllegalArgumentException("GxYouTubeVideoView: Invalid context");
        }
        this.f31061c = new YouTubePlayerView(oVar);
        o7.a c10 = new a.C0264a().d(1).e(1).c();
        this.f31061c.setEnableAutomaticInitialization(false);
        this.f31061c.j(new a());
        this.f31061c.k(new b(), c10);
        addView(this.f31061c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(n.c cVar) {
        if (this.f31062d == null) {
            g0.f34465j.d("Cannot cueVideo because Player is not prepared yet");
        } else {
            this.f31062d.d(cVar.f31072a, t(cVar));
        }
    }

    private int t(n.c cVar) {
        Integer num = cVar.f31073b;
        if (num != null) {
            return num.intValue();
        }
        if (this.f31064f == null) {
            return 0;
        }
        g0.f34465j.h("GxYouTubeVideoView", "Set Video PendingSeek start: " + this.f31064f);
        int intValue = this.f31064f.intValue();
        this.f31064f = null;
        return intValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(n.c cVar) {
        if (this.f31062d == null) {
            g0.f34465j.d("Cannot loadVideo because Player is not prepared yet");
        } else {
            this.f31062d.g(cVar.f31072a, t(cVar));
        }
    }

    private void v(n.c cVar) {
        n.c cVar2 = this.f31059a;
        if (cVar2 == null || !cVar.f31072a.equals(cVar2.f31072a)) {
            this.f31059a = cVar;
            s(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(Activity activity) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("vnd.youtube:" + this.f31059a.f31072a));
        if (new w(activity).d(intent, 65536L).size() > 0) {
            activity.startActivity(intent);
        } else {
            g0.f34465j.g("Youtube app not found for play video full screen");
        }
    }

    @Override // m4.m
    public void a(boolean z10) {
        this.f31065g = z10;
    }

    @Override // m4.m
    public void b(int i10) {
        if (i10 != 0) {
            this.f31066h = i10 / 100;
        }
    }

    @Override // m4.m
    public void c(int i10) {
        m7.e eVar = this.f31062d;
        if (eVar != null) {
            eVar.e(i10);
        } else {
            g0.f34465j.d(String.format("Cannot seekTo %s because Player is not prepared yet", Integer.valueOf(i10)));
            this.f31064f = Integer.valueOf(i10);
        }
    }

    @Override // m4.m
    public void d() {
        c(0);
        f();
    }

    @Override // m4.m
    public void destroy() {
        YouTubePlayerView youTubePlayerView = this.f31061c;
        if (youTubePlayerView != null) {
            youTubePlayerView.n();
        }
    }

    @Override // m4.m
    public void e() {
        m7.e eVar = this.f31062d;
        if (eVar != null) {
            eVar.f();
        }
    }

    @Override // m4.m
    public void f() {
        m7.e eVar = this.f31062d;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // m4.m
    public int g() {
        return Float.valueOf(this.f31063e.k()).intValue();
    }

    @Override // m4.m
    public void h(Uri uri) {
        n.c a10 = n.a(uri.toString());
        if (a10 != null) {
            v(a10);
        }
    }
}
