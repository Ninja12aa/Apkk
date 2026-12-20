package com.genexus.android.core.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Insets;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.VideoView;
import com.genexus.android.core.controls.LoadingIndicatorView;
import com.google.common.net.HttpHeaders;
import com.medallia.digital.mobilesdk.j3;

@SuppressLint({"ClickableViewAccessibility"})
/* loaded from: classes.dex */
public class VideoViewActivity extends androidx.appcompat.app.d implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener {

    /* renamed from: o, reason: collision with root package name */
    private LoadingIndicatorView f6551o = null;

    /* renamed from: p, reason: collision with root package name */
    private VideoView f6552p = null;

    /* renamed from: q, reason: collision with root package name */
    private View f6553q = null;

    /* renamed from: r, reason: collision with root package name */
    private m4.a f6554r = null;

    /* renamed from: s, reason: collision with root package name */
    private Uri f6555s = null;

    /* renamed from: t, reason: collision with root package name */
    private boolean f6556t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f6557u = false;

    /* renamed from: v, reason: collision with root package name */
    private boolean f6558v = true;

    /* renamed from: w, reason: collision with root package name */
    private float f6559w = 100.0f;

    /* renamed from: x, reason: collision with root package name */
    private String f6560x = null;

    /* renamed from: y, reason: collision with root package name */
    private int f6561y = 0;

    /* renamed from: z, reason: collision with root package name */
    private int f6562z = 0;
    private boolean A = true;
    private boolean B = false;
    private Boolean C = null;
    private Handler D = null;
    private Runnable E = new Runnable() { // from class: com.genexus.android.core.activities.c1
        @Override // java.lang.Runnable
        public final void run() {
            VideoViewActivity.this.m0();
        }
    };
    private View.OnClickListener F = new View.OnClickListener() { // from class: com.genexus.android.core.activities.d1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoViewActivity.this.n0(view);
        }
    };
    private View.OnTouchListener G = new View.OnTouchListener() { // from class: com.genexus.android.core.activities.x0
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            boolean o02;
            o02 = VideoViewActivity.o0(view, motionEvent);
            return o02;
        }
    };

    private void A0() {
        this.f6552p.start();
    }

    private void B0() {
        this.f6552p.seekTo(0);
        this.f6552p.pause();
        this.f6551o.setVisibility(8);
    }

    private void C0(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("vnd.youtube:" + (uri.getQueryParameter("v") != null ? uri.getQueryParameter("v") : uri.getLastPathSegment())));
        if (new y3.w(this).d(intent, 65536L).size() > 0) {
            startActivity(intent);
        }
    }

    private void i0() {
        ViewGroup.LayoutParams layoutParams = this.f6554r.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).setMargins(0, 0, 0, j0());
        }
    }

    private int j0() {
        return Build.VERSION.SDK_INT >= 30 ? k0() : l0();
    }

    private int k0() {
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int navigationBars;
        Insets insetsIgnoringVisibility;
        int i10;
        int i11;
        currentWindowMetrics = getWindowManager().getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        navigationBars = WindowInsets.Type.navigationBars();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(navigationBars);
        i10 = insetsIgnoringVisibility.bottom;
        i11 = insetsIgnoringVisibility.top;
        return i10 - i11;
    }

    private int l0() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.heightPixels;
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        if (i11 > i10) {
            return i11 - i10;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0() {
        u0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean o0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((ImageButton) view).setColorFilter(Color.argb(191, j3.f23711c, j3.f23711c, j3.f23711c));
        } else if (motionEvent.getAction() == 1) {
            ((ImageButton) view).setColorFilter(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean p0(View view, MotionEvent motionEvent) {
        this.D.removeCallbacks(this.E);
        this.D.post(this.E);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsets q0(View view, WindowInsets windowInsets) {
        int navigationBars;
        boolean isVisible;
        WindowInsets windowInsets2;
        navigationBars = WindowInsets.Type.navigationBars();
        isVisible = windowInsets.isVisible(navigationBars);
        if (!this.A && isVisible) {
            u0(true);
        }
        this.A = isVisible;
        windowInsets2 = WindowInsets.CONSUMED;
        return windowInsets2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(int i10) {
        int i11 = this.f6562z ^ i10;
        this.f6562z = i10;
        if ((i11 & 2) == 0 || (i10 & 2) != 0) {
            return;
        }
        u0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(View view) {
        this.D.removeCallbacks(this.E);
        this.D.postDelayed(this.E, 2000L);
    }

    private void t0(boolean z10) {
        m4.a aVar = this.f6554r;
        if (aVar != null) {
            if (!this.B) {
                this.C = Boolean.valueOf(z10);
            } else if (!z10) {
                aVar.hide();
            } else {
                aVar.show(0);
                i0();
            }
        }
    }

    private void u0(boolean z10) {
        WindowInsetsController insetsController;
        int statusBars;
        WindowInsetsController insetsController2;
        int navigationBars;
        WindowInsetsController insetsController3;
        int statusBars2;
        t0(z10);
        if (z10) {
            this.D.removeCallbacks(this.E);
            this.D.postDelayed(this.E, 2000L);
        }
        if (Build.VERSION.SDK_INT < 30) {
            v0(z10);
            return;
        }
        getWindow().setDecorFitsSystemWindows(false);
        if (z10) {
            insetsController3 = getWindow().getInsetsController();
            statusBars2 = WindowInsets.Type.statusBars();
            insetsController3.show(statusBars2);
        } else {
            insetsController = getWindow().getInsetsController();
            statusBars = WindowInsets.Type.statusBars();
            insetsController.hide(statusBars);
            insetsController2 = getWindow().getInsetsController();
            navigationBars = WindowInsets.Type.navigationBars();
            insetsController2.hide(navigationBars);
        }
    }

    private void v0(boolean z10) {
        this.f6553q.setSystemUiVisibility(!z10 ? 1798 : 1792);
    }

    private void w0() {
        this.f6552p.setOnPreparedListener(this);
        this.f6552p.setOnErrorListener(this);
        this.f6552p.setOnCompletionListener(this);
        this.f6553q.setOnTouchListener(new View.OnTouchListener() { // from class: com.genexus.android.core.activities.y0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean p02;
                p02 = VideoViewActivity.this.p0(view, motionEvent);
                return p02;
            }
        });
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6553q.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.genexus.android.core.activities.z0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    WindowInsets q02;
                    q02 = VideoViewActivity.this.q0(view, windowInsets);
                    return q02;
                }
            });
        } else {
            x0();
        }
    }

    private void x0() {
        this.f6553q.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.genexus.android.core.activities.b1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i10) {
                VideoViewActivity.this.r0(i10);
            }
        });
    }

    private void y0() {
        setContentView(i2.u.f29156z);
        this.f6552p = (VideoView) findViewById(i2.t.f29116r);
        this.f6551o = (LoadingIndicatorView) findViewById(i2.t.f29120t);
        this.f6553q = getWindow().getDecorView();
    }

    private void z0() {
        m4.a aVar = new m4.a(this.f6552p.getContext(), this.F, this.G, 140);
        this.f6554r = aVar;
        aVar.setAnchorView(this.f6552p);
        this.f6552p.setMediaController(this.f6554r);
        this.f6554r.setOnClickListener(new View.OnClickListener() { // from class: com.genexus.android.core.activities.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoViewActivity.this.s0(view);
            }
        });
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        if (this.f6556t) {
            setResult(-1);
            finish();
        }
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        Object lastCustomNonConfigurationInstance = getLastCustomNonConfigurationInstance();
        if (lastCustomNonConfigurationInstance != null) {
            this.f6561y = Integer.parseInt(lastCustomNonConfigurationInstance.toString());
        }
        Intent intent = getIntent();
        if (intent.hasExtra(HttpHeaders.LINK)) {
            this.f6555s = Uri.parse(intent.getStringExtra(HttpHeaders.LINK));
        }
        if (intent.hasExtra("IsAudio")) {
            this.f6556t = intent.getBooleanExtra("IsAudio", false);
        }
        if (intent.hasExtra("ShowButtons")) {
            this.f6557u = intent.getBooleanExtra("ShowButtons", false);
        }
        if (intent.hasExtra("Orientation")) {
            this.f6560x = intent.getStringExtra("Orientation");
        }
        if (intent.hasExtra("CurrentPosition")) {
            this.f6561y = intent.getIntExtra("CurrentPosition", 0);
        }
        if (intent.hasExtra("AutoPlay")) {
            this.f6558v = intent.getBooleanExtra("AutoPlay", true);
        }
        if (intent.hasExtra("PlaybackRate")) {
            this.f6559w = intent.getFloatExtra("PlaybackRate", 100.0f);
        }
        if (m4.n.d(this.f6555s.toString())) {
            C0(this.f6555s);
            finish();
            return;
        }
        if (this.f6556t) {
            ActivityHelper.Q(this, u3.g0.f34458c.e());
        }
        String str = this.f6560x;
        if (str != null) {
            f3.h hVar = f3.h.LANDSCAPE;
            if (!str.equals(hVar.toString())) {
                hVar = f3.h.PORTRAIT;
            }
            ActivityHelper.Q(this, hVar);
        }
        this.D = new Handler(Looper.getMainLooper());
        y0();
        w0();
        if (this.f6557u) {
            z0();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        B0();
        return m4.n.e(this, this.f6555s);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f6561y = this.f6552p.getCurrentPosition();
        this.f6551o.setVisibility(8);
        this.f6552p.suspend();
        this.B = false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.B = true;
        Boolean bool = this.C;
        if (bool != null) {
            t0(bool.booleanValue());
            this.C = null;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            float f10 = this.f6559w;
            if (f10 > 0.0f && f10 != 100.0f) {
                PlaybackParams a10 = w0.a();
                a10.setSpeed(f10 / 100.0f);
                boolean isPlaying = mediaPlayer.isPlaying();
                mediaPlayer.setPlaybackParams(a10);
                if (!isPlaying) {
                    mediaPlayer.pause();
                }
            }
        }
        this.f6551o.setVisibility(8);
        if (this.f6558v) {
            A0();
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.D.removeCallbacks(this.E);
        this.D.post(this.E);
        this.f6551o.setVisibility(0);
        this.f6552p.resume();
    }

    @Override // androidx.activity.ComponentActivity
    public Object onRetainCustomNonConfigurationInstance() {
        int i10 = this.f6561y;
        if (i10 > 0) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f6552p.setVideoURI(this.f6555s);
        int i10 = this.f6561y;
        if (i10 > 0) {
            this.f6552p.seekTo(i10);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.f6552p != null) {
            B0();
        }
    }
}
