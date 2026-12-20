package q7;

import aa.k;
import aa.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import n9.u;
import p7.b;

/* loaded from: classes3.dex */
public final class a extends q7.b {

    /* renamed from: a, reason: collision with root package name */
    private final q7.c f32980a;

    /* renamed from: b, reason: collision with root package name */
    private final p7.b f32981b;

    /* renamed from: c, reason: collision with root package name */
    private final p7.f f32982c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f32983d;

    /* renamed from: e, reason: collision with root package name */
    private z9.a f32984e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f32985f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f32986g;

    /* renamed from: q7.a$a, reason: collision with other inner class name */
    public static final class C0279a extends n7.a {
        C0279a() {
        }

        @Override // n7.a, n7.c
        public void g(m7.e eVar, m7.d dVar) {
            k.f(eVar, "youTubePlayer");
            k.f(dVar, "state");
            if (dVar != m7.d.PLAYING || a.this.l()) {
                return;
            }
            eVar.b();
        }
    }

    public static final class b extends n7.a {
        b() {
        }

        @Override // n7.a, n7.c
        public void j(m7.e eVar) {
            k.f(eVar, "youTubePlayer");
            a.this.setYouTubePlayerReady$core_release(true);
            Iterator it = a.this.f32985f.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
            a.this.f32985f.clear();
            eVar.h(this);
        }
    }

    public static final class c implements b.a {
        c() {
        }

        @Override // p7.b.a
        public void a() {
            if (a.this.m()) {
                a.this.f32982c.m(a.this.getWebViewYouTubePlayer$core_release().getYoutubePlayer$core_release());
            } else {
                a.this.f32984e.b();
            }
        }

        @Override // p7.b.a
        public void b() {
        }
    }

    static final class d extends l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        public static final d f32990b = new d();

        d() {
            super(0);
        }

        public final void a() {
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return u.f31761a;
        }
    }

    static final class e extends l implements z9.a {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ o7.a f32992c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ n7.c f32993d;

        /* renamed from: q7.a$e$a, reason: collision with other inner class name */
        static final class C0280a extends l implements z9.l {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ n7.c f32994b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0280a(n7.c cVar) {
                super(1);
                this.f32994b = cVar;
            }

            public final void a(m7.e eVar) {
                k.f(eVar, "it");
                eVar.a(this.f32994b);
            }

            @Override // z9.l
            public /* bridge */ /* synthetic */ Object j(Object obj) {
                a((m7.e) obj);
                return u.f31761a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(o7.a aVar, n7.c cVar) {
            super(0);
            this.f32992c = aVar;
            this.f32993d = cVar;
        }

        public final void a() {
            a.this.getWebViewYouTubePlayer$core_release().e(new C0280a(this.f32993d), this.f32992c);
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return u.f31761a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, n7.b bVar, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        k.f(context, "context");
        k.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        q7.c cVar = new q7.c(context, bVar, null, 0, 12, null);
        this.f32980a = cVar;
        Context applicationContext = context.getApplicationContext();
        k.e(applicationContext, "context.applicationContext");
        p7.b bVar2 = new p7.b(applicationContext);
        this.f32981b = bVar2;
        p7.f fVar = new p7.f();
        this.f32982c = fVar;
        this.f32984e = d.f32990b;
        this.f32985f = new LinkedHashSet();
        this.f32986g = true;
        addView(cVar, new FrameLayout.LayoutParams(-1, -1));
        cVar.c(fVar);
        cVar.c(new C0279a());
        cVar.c(new b());
        bVar2.d().add(new c());
    }

    public final boolean getCanPlay$core_release() {
        return this.f32986g;
    }

    public final q7.c getWebViewYouTubePlayer$core_release() {
        return this.f32980a;
    }

    public final void k(n7.c cVar, boolean z10, o7.a aVar) {
        k.f(cVar, "youTubePlayerListener");
        k.f(aVar, "playerOptions");
        if (this.f32983d) {
            throw new IllegalStateException("This YouTubePlayerView has already been initialized.");
        }
        if (z10) {
            this.f32981b.e();
        }
        e eVar = new e(aVar, cVar);
        this.f32984e = eVar;
        if (z10) {
            return;
        }
        eVar.b();
    }

    public final boolean l() {
        return this.f32986g || this.f32980a.f();
    }

    public final boolean m() {
        return this.f32983d;
    }

    public final void n() {
        this.f32982c.k();
        this.f32986g = true;
    }

    public final void o() {
        this.f32980a.getYoutubePlayer$core_release().b();
        this.f32982c.l();
        this.f32986g = false;
    }

    public final void p() {
        this.f32981b.a();
        removeView(this.f32980a);
        this.f32980a.removeAllViews();
        this.f32980a.destroy();
    }

    public final void setCustomPlayerUi(View view) {
        k.f(view, "view");
        removeViews(1, getChildCount() - 1);
        addView(view);
    }

    public final void setYouTubePlayerReady$core_release(boolean z10) {
        this.f32983d = z10;
    }

    public /* synthetic */ a(Context context, n7.b bVar, AttributeSet attributeSet, int i10, int i11, aa.g gVar) {
        this(context, bVar, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }
}
