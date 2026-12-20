package m4;

import android.content.Context;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.VideoView;
import com.genexus.android.core.activities.w0;
import com.genexus.android.core.controls.c1;
import com.medallia.digital.mobilesdk.j3;
import d3.a;
import i2.s;
import k3.w;
import u3.g0;

/* loaded from: classes.dex */
class i extends FrameLayout implements d3.a, m {
    private static boolean F;
    private final View.OnTouchListener A;
    private final View.OnClickListener B;
    private final View.OnClickListener C;
    private final View.OnTouchListener D;
    private final View.OnClickListener E;

    /* renamed from: a, reason: collision with root package name */
    private final c1 f31010a;

    /* renamed from: b, reason: collision with root package name */
    private final w f31011b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f31012c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f31013d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f31014e;

    /* renamed from: f, reason: collision with root package name */
    private float f31015f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f31016g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f31017h;

    /* renamed from: i, reason: collision with root package name */
    private String f31018i;

    /* renamed from: j, reason: collision with root package name */
    private m4.a f31019j;

    /* renamed from: k, reason: collision with root package name */
    private k4.d f31020k;

    /* renamed from: l, reason: collision with root package name */
    private MediaPlayer f31021l;

    /* renamed from: m, reason: collision with root package name */
    private VideoView f31022m;

    /* renamed from: n, reason: collision with root package name */
    private ProgressBar f31023n;

    /* renamed from: o, reason: collision with root package name */
    private ImageButton f31024o;

    /* renamed from: p, reason: collision with root package name */
    private ImageButton f31025p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f31026q;

    /* renamed from: r, reason: collision with root package name */
    private int f31027r;

    /* renamed from: s, reason: collision with root package name */
    private int f31028s;

    /* renamed from: t, reason: collision with root package name */
    private int f31029t;

    /* renamed from: u, reason: collision with root package name */
    private d f31030u;

    /* renamed from: v, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f31031v;

    /* renamed from: w, reason: collision with root package name */
    private final MediaPlayer.OnPreparedListener f31032w;

    /* renamed from: x, reason: collision with root package name */
    private final MediaPlayer.OnInfoListener f31033x;

    /* renamed from: y, reason: collision with root package name */
    private final MediaPlayer.OnErrorListener f31034y;

    /* renamed from: z, reason: collision with root package name */
    private final View.OnClickListener f31035z;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            i iVar = i.this;
            iVar.f31029t = ((int) iVar.f31022m.getY()) + i.this.f31022m.getHeight();
            i iVar2 = i.this;
            iVar2.f31028s = ((int) iVar2.getY()) + i.this.getHeight();
            i.this.c0();
        }
    }

    class b implements MediaPlayer.OnPreparedListener {
        b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            i.this.f31014e = true;
            i.this.f31021l = mediaPlayer;
            i.this.f31021l.setOnInfoListener(i.this.f31033x);
            i.this.a0();
            i.this.c(1);
            if (i.this.f31021l.getCurrentPosition() != i.this.f31027r) {
                i iVar = i.this;
                iVar.c(iVar.f31027r);
            }
            i.this.f();
            i.this.V(false);
            if (i.this.f31017h && !i.F) {
                i.this.Q();
                boolean unused = i.F = true;
            } else if (i.this.f31016g) {
                i.this.e();
            } else {
                i.this.W(0);
            }
        }
    }

    class c implements MediaPlayer.OnErrorListener {
        c() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            i.this.T();
            return n.e(i.this.getContext(), i.this.f31012c);
        }
    }

    private enum d {
        INIT,
        PAUSED,
        RESUMED
    }

    public i(Context context, w wVar, Uri uri, int i10, boolean z10, int i11, boolean z11, boolean z12, String str, k4.d dVar, c1 c1Var) {
        super(context);
        this.f31021l = null;
        this.f31022m = null;
        this.f31023n = null;
        this.f31024o = null;
        this.f31025p = null;
        this.f31026q = false;
        this.f31030u = d.INIT;
        this.f31031v = new a();
        this.f31032w = new b();
        this.f31033x = new MediaPlayer.OnInfoListener() { // from class: m4.b
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i12, int i13) {
                boolean J;
                J = i.this.J(mediaPlayer, i12, i13);
                return J;
            }
        };
        this.f31034y = new c();
        this.f31035z = new View.OnClickListener() { // from class: m4.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.K(view);
            }
        };
        this.A = new View.OnTouchListener() { // from class: m4.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean L;
                L = i.L(view, motionEvent);
                return L;
            }
        };
        this.B = new View.OnClickListener() { // from class: m4.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.M(view);
            }
        };
        this.C = new View.OnClickListener() { // from class: m4.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.N(view);
            }
        };
        this.D = new View.OnTouchListener() { // from class: m4.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean O;
                O = i.O(view, motionEvent);
                return O;
            }
        };
        this.E = new View.OnClickListener() { // from class: m4.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.P(view);
            }
        };
        this.f31010a = c1Var;
        this.f31011b = wVar;
        this.f31012c = uri;
        this.f31027r = i10;
        this.f31013d = z10;
        this.f31015f = i11;
        this.f31016g = z11;
        this.f31017h = z12;
        this.f31018i = str;
        F = false;
        this.f31020k = dVar;
        this.f31019j = null;
    }

    private boolean I() {
        c1 c1Var = this.f31010a;
        if (c1Var == null) {
            return false;
        }
        return c1Var.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean J(MediaPlayer mediaPlayer, int i10, int i11) {
        if (i10 == 701) {
            V(true);
        } else if (i10 == 702) {
            V(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view) {
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean L(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((ImageButton) view).setColorFilter(Color.argb(191, 0, 0, 0));
        } else if (motionEvent.getAction() == 1) {
            ((ImageButton) view).setColorFilter(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(View view) {
        k4.d dVar;
        if (!I() || (dVar = this.f31020k) == null) {
            return;
        }
        dVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(View view) {
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean O(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((ImageButton) view).setColorFilter(Color.argb(191, j3.f23711c, j3.f23711c, j3.f23711c));
        } else if (motionEvent.getAction() == 1) {
            ((ImageButton) view).setColorFilter(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(View view) {
        MediaPlayer mediaPlayer;
        if (!this.f31014e || (mediaPlayer = this.f31021l) == null || mediaPlayer.isPlaying()) {
            return;
        }
        b0();
    }

    private void R() {
        W(8);
        V(true);
        U();
        S();
        this.f31022m.setVideoURI(this.f31012c);
    }

    private void S() {
        this.f31022m.getViewTreeObserver().addOnGlobalLayoutListener(this.f31031v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        MediaPlayer mediaPlayer = this.f31021l;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
                this.f31014e = false;
            } catch (IllegalStateException unused) {
                g0.f34465j.b("MediaPlayer was not released because it was already freed");
            }
        }
    }

    private void U() {
        MediaPlayer mediaPlayer = this.f31021l;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.reset();
            } catch (IllegalStateException unused) {
                g0.f34465j.b("MediaPlayer was not reset because it was already freed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(boolean z10) {
        if (this.f31026q != z10) {
            this.f31026q = z10;
            this.f31023n.setVisibility(z10 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(int i10) {
        this.f31024o.setVisibility(i10);
        if (I()) {
            this.f31025p.setVisibility(i10);
        }
    }

    private void X(int i10) {
        this.f31027r = i10;
    }

    private void Y() {
        setOnClickListener(this.E);
        this.f31022m.setOnPreparedListener(this.f31032w);
        this.f31022m.setOnErrorListener(this.f31034y);
        this.f31024o.setOnClickListener(this.f31035z);
        this.f31024o.setOnTouchListener(this.A);
        this.f31025p.setOnClickListener(this.B);
    }

    private void Z() {
        this.f31022m = new VideoView(getContext());
        this.f31023n = new ProgressBar(getContext());
        this.f31024o = new ImageButton(getContext());
        this.f31025p = new ImageButton(getContext());
        if (!this.f31013d) {
            W(8);
        }
        this.f31022m.setBackgroundColor(0);
        this.f31023n.setBackgroundColor(0);
        this.f31024o.setBackgroundColor(0);
        this.f31025p.setBackgroundColor(0);
        this.f31023n.setIndeterminate(true);
        this.f31024o.setImageResource(s.C);
        this.f31025p.setImageResource(s.f29060e);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        layoutParams.leftMargin -= I() ? 75 : 0;
        addView(this.f31022m, 0, new FrameLayout.LayoutParams(-2, -2, 17));
        addView(this.f31023n, 1, new FrameLayout.LayoutParams(-2, -2, 17));
        addView(this.f31024o, 2, layoutParams);
        if (I()) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 17);
            layoutParams2.rightMargin -= 75;
            addView(this.f31025p, 3, layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        if (this.f31013d) {
            m4.a aVar = new m4.a(this.f31022m.getContext(), this.C, this.D, 30);
            this.f31019j = aVar;
            aVar.setForegroundGravity(this.f31011b.Q0());
            this.f31022m.setMediaController(this.f31019j);
        }
    }

    private void b0() {
        W(this.f31024o.getVisibility() == 0 ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        int i10 = (this.f31028s - this.f31029t) / 2;
        m4.a aVar = this.f31019j;
        if (aVar != null) {
            aVar.setPadding(0, 0, 0, i10 * 2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        layoutParams.leftMargin -= I() ? 75 : 0;
        layoutParams.topMargin -= i10;
        this.f31024o.setLayoutParams(layoutParams);
        if (I()) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 17);
            layoutParams2.rightMargin -= 75;
            layoutParams2.topMargin -= i10;
            this.f31025p.setLayoutParams(layoutParams2);
        }
    }

    private void d0(float f10) {
        if (Build.VERSION.SDK_INT < 23 || f10 == 0.0f || this.f31021l == null) {
            return;
        }
        PlaybackParams a10 = w0.a();
        a10.setSpeed(f10 / 100.0f);
        boolean isPlaying = this.f31021l.isPlaying();
        this.f31021l.setPlaybackParams(a10);
        if (!isPlaying) {
            this.f31021l.pause();
        }
        this.f31015f = f10;
    }

    protected void Q() {
        com.genexus.android.core.activities.k.t(getContext(), this.f31012c.toString(), this.f31013d, this.f31016g, f3.h.LANDSCAPE, this.f31021l.getCurrentPosition(), this.f31015f);
    }

    @Override // m4.m
    public void a(boolean z10) {
        this.f31016g = z10;
    }

    @Override // m4.m
    public void b(int i10) {
        float f10 = i10;
        if (this.f31015f != f10) {
            d0(f10);
        }
    }

    @Override // m4.m
    public void c(int i10) {
        if (this.f31021l == null || !this.f31014e) {
            return;
        }
        try {
            int g10 = n.g(i10);
            if (this.f31021l.getDuration() < g10 || g10 < 0) {
                if (this.f31021l.isPlaying()) {
                    this.f31021l.pause();
                }
                g10 = 0;
            }
            X(g10);
            this.f31021l.seekTo(g10);
        } catch (IllegalStateException unused) {
            X(0);
            g0.f34465j.d(String.format("Cannot seekTo %s because MediaPlayer is not prepared yet", Integer.valueOf(i10)));
        }
    }

    @Override // m4.m
    public void d() {
        c(0);
        f();
    }

    @Override // m4.m
    public void destroy() {
    }

    @Override // m4.m
    public void e() {
        if (this.f31021l == null || !this.f31014e) {
            a(true);
            return;
        }
        W(8);
        V(false);
        this.f31021l.start();
    }

    @Override // m4.m
    public void f() {
        MediaPlayer mediaPlayer = this.f31021l;
        if (mediaPlayer == null || !this.f31014e) {
            return;
        }
        try {
            if (mediaPlayer.isPlaying()) {
                this.f31021l.pause();
            }
            V(false);
        } catch (IllegalStateException unused) {
            g0.f34465j.d("Cannot pause video because MediaPlayer is not prepared.");
        }
    }

    @Override // m4.m
    public int g() {
        MediaPlayer mediaPlayer = this.f31021l;
        if (mediaPlayer == null) {
            return 0;
        }
        try {
            return n.h(mediaPlayer.getCurrentPosition());
        } catch (IllegalStateException unused) {
            return 0;
        }
    }

    @Override // m4.m
    public void h(Uri uri) {
        if (this.f31012c.equals(uri)) {
            return;
        }
        this.f31012c = uri;
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Z();
        Y();
        R();
    }

    @Override // d3.a
    public void s(a.EnumC0187a enumC0187a) {
        VideoView videoView = this.f31022m;
        if (videoView != null) {
            if (enumC0187a == a.EnumC0187a.ACTIVITY_PAUSED && this.f31030u != d.PAUSED) {
                try {
                    MediaPlayer mediaPlayer = this.f31021l;
                    if (mediaPlayer != null && mediaPlayer.getCurrentPosition() > 0) {
                        X(this.f31021l.getCurrentPosition());
                        f();
                    }
                    this.f31028s = 0;
                    this.f31029t = 0;
                } catch (IllegalStateException unused) {
                    X(0);
                    T();
                }
                this.f31030u = d.PAUSED;
                return;
            }
            if (enumC0187a == a.EnumC0187a.ACTIVITY_RESUMED) {
                d dVar = this.f31030u;
                d dVar2 = d.RESUMED;
                if (dVar != dVar2) {
                    R();
                    this.f31030u = dVar2;
                    return;
                }
            }
            if (enumC0187a == a.EnumC0187a.GRID_PAGE_CHANGED && this.f31019j != null && videoView.isShown()) {
                f();
                this.f31019j.hide();
            }
        }
    }
}
