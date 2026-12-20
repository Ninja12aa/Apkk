package com.onesignal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.webkit.WebView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import com.google.android.gms.location.places.Place;
import com.google.api.client.http.HttpStatusCodes;
import com.onesignal.k5;
import com.onesignal.q;
import com.onesignal.w3;

/* loaded from: classes3.dex */
class b0 {

    /* renamed from: v, reason: collision with root package name */
    private static final int f24936v = Color.parseColor("#00000000");

    /* renamed from: w, reason: collision with root package name */
    private static final int f24937w = Color.parseColor("#BB000000");

    /* renamed from: x, reason: collision with root package name */
    private static final int f24938x = s3.b(4);

    /* renamed from: a, reason: collision with root package name */
    private PopupWindow f24939a;

    /* renamed from: b, reason: collision with root package name */
    private Activity f24940b;

    /* renamed from: e, reason: collision with root package name */
    private int f24943e;

    /* renamed from: j, reason: collision with root package name */
    private double f24948j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f24949k;

    /* renamed from: n, reason: collision with root package name */
    private boolean f24952n;

    /* renamed from: o, reason: collision with root package name */
    private p1 f24953o;

    /* renamed from: p, reason: collision with root package name */
    private k5.m f24954p;

    /* renamed from: q, reason: collision with root package name */
    private WebView f24955q;

    /* renamed from: r, reason: collision with root package name */
    private RelativeLayout f24956r;

    /* renamed from: s, reason: collision with root package name */
    private q f24957s;

    /* renamed from: t, reason: collision with root package name */
    private j f24958t;

    /* renamed from: u, reason: collision with root package name */
    private Runnable f24959u;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f24941c = new Handler();

    /* renamed from: f, reason: collision with root package name */
    private int f24944f = s3.b(24);

    /* renamed from: g, reason: collision with root package name */
    private int f24945g = s3.b(24);

    /* renamed from: h, reason: collision with root package name */
    private int f24946h = s3.b(24);

    /* renamed from: i, reason: collision with root package name */
    private int f24947i = s3.b(24);

    /* renamed from: l, reason: collision with root package name */
    private boolean f24950l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f24951m = false;

    /* renamed from: d, reason: collision with root package name */
    private int f24942d = -1;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24960a;

        a(int i10) {
            this.f24960a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.w wVar;
            String str;
            if (b0.this.f24955q == null) {
                wVar = w3.w.WARN;
                str = "WebView height update skipped, new height will be used once it is displayed.";
            } else {
                ViewGroup.LayoutParams layoutParams = b0.this.f24955q.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = this.f24960a;
                    b0.this.f24955q.setLayoutParams(layoutParams);
                    if (b0.this.f24957s != null) {
                        q qVar = b0.this.f24957s;
                        b0 b0Var = b0.this;
                        qVar.i(b0Var.F(this.f24960a, b0Var.f24954p, b0.this.f24952n));
                        return;
                    }
                    return;
                }
                wVar = w3.w.WARN;
                str = "WebView height update skipped because of null layoutParams, new height will be used once it is displayed.";
            }
            w3.g1(wVar, str);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RelativeLayout.LayoutParams f24962a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ RelativeLayout.LayoutParams f24963b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ q.c f24964c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ k5.m f24965d;

        b(RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, q.c cVar, k5.m mVar) {
            this.f24962a = layoutParams;
            this.f24963b = layoutParams2;
            this.f24964c = cVar;
            this.f24965d = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f24955q == null) {
                return;
            }
            b0.this.f24955q.setLayoutParams(this.f24962a);
            Context applicationContext = b0.this.f24940b.getApplicationContext();
            b0.this.S(applicationContext, this.f24963b, this.f24964c);
            b0.this.T(applicationContext);
            b0 b0Var = b0.this;
            b0Var.H(b0Var.f24956r);
            if (b0.this.f24958t != null) {
                b0 b0Var2 = b0.this;
                b0Var2.z(this.f24965d, b0Var2.f24957s, b0.this.f24956r);
            }
            b0.this.Y();
        }
    }

    class c implements q.b {
        c() {
        }

        @Override // com.onesignal.q.b
        public void a() {
            b0.this.f24951m = true;
        }

        @Override // com.onesignal.q.b
        public void b() {
            b0.this.f24951m = false;
        }

        @Override // com.onesignal.q.b
        public void onDismiss() {
            if (b0.this.f24958t != null) {
                b0.this.f24958t.c();
            }
            b0.this.L(null);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f24958t != null) {
                b0.this.f24958t.c();
            }
            if (b0.this.f24940b == null) {
                b0.this.f24950l = true;
            } else {
                b0.this.K(null);
                b0.this.f24959u = null;
            }
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f24969a;

        e(Activity activity) {
            this.f24969a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.this.I(this.f24969a);
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k5.l f24971a;

        f(k5.l lVar) {
            this.f24971a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f24949k && b0.this.f24956r != null) {
                b0 b0Var = b0.this;
                b0Var.v(b0Var.f24956r, this.f24971a);
                return;
            }
            b0.this.C();
            k5.l lVar = this.f24971a;
            if (lVar != null) {
                lVar.onComplete();
            }
        }
    }

    class g implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CardView f24973a;

        g(CardView cardView) {
            this.f24973a = cardView;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (Build.VERSION.SDK_INT == 23) {
                this.f24973a.setCardElevation(s3.b(5));
            }
            if (b0.this.f24958t != null) {
                b0.this.f24958t.b();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k5.l f24975a;

        h(k5.l lVar) {
            this.f24975a = lVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b0.this.C();
            k5.l lVar = this.f24975a;
            if (lVar != null) {
                lVar.onComplete();
            }
        }
    }

    static /* synthetic */ class i {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24977a;

        static {
            int[] iArr = new int[k5.m.values().length];
            f24977a = iArr;
            try {
                iArr[k5.m.TOP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24977a[k5.m.BOTTOM_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24977a[k5.m.CENTER_MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24977a[k5.m.FULL_SCREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    interface j {
        void a();

        void b();

        void c();
    }

    b0(WebView webView, p1 p1Var, boolean z10) {
        this.f24952n = false;
        this.f24955q = webView;
        this.f24954p = p1Var.c();
        this.f24943e = p1Var.d();
        this.f24948j = p1Var.b() == null ? 0.0d : p1Var.b().doubleValue();
        this.f24949k = !this.f24954p.a();
        this.f24952n = z10;
        this.f24953o = p1Var;
        Q(p1Var);
    }

    private void A(View view, int i10, Animation.AnimationListener animationListener) {
        y3.a(view, (-i10) - this.f24946h, 0.0f, 1000, new a4(0.1d, 8.0d), animationListener).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        P();
        j jVar = this.f24958t;
        if (jVar != null) {
            jVar.a();
        }
    }

    private Animation.AnimationListener D(CardView cardView) {
        return new g(cardView);
    }

    private CardView E(Context context) {
        CardView cardView = new CardView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f24954p == k5.m.FULL_SCREEN ? -1 : -2);
        layoutParams.addRule(13);
        cardView.setLayoutParams(layoutParams);
        cardView.setCardElevation(Build.VERSION.SDK_INT == 23 ? 0.0f : s3.b(5));
        cardView.setRadius(s3.b(8));
        cardView.setClipChildren(false);
        cardView.setClipToPadding(false);
        cardView.setPreventCornerOverlap(false);
        cardView.setCardBackgroundColor(0);
        return cardView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q.c F(int i10, k5.m mVar, boolean z10) {
        int i11;
        q.c cVar = new q.c();
        cVar.f25460d = this.f24945g;
        cVar.f25458b = this.f24946h;
        cVar.f25464h = z10;
        cVar.f25462f = i10;
        cVar.f25461e = N();
        int i12 = i.f24977a[mVar.ordinal()];
        if (i12 == 1) {
            i11 = this.f24946h - f24938x;
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 == 4) {
                        i10 = N() - (this.f24947i + this.f24946h);
                        cVar.f25462f = i10;
                    }
                    cVar.f25463g = mVar == k5.m.TOP_BANNER ? 0 : 1;
                    return cVar;
                }
                int N = (N() / 2) - (i10 / 2);
                cVar.f25459c = f24938x + N;
                cVar.f25458b = N;
                cVar.f25457a = N;
                cVar.f25463g = mVar == k5.m.TOP_BANNER ? 0 : 1;
                return cVar;
            }
            cVar.f25457a = N() - i10;
            i11 = this.f24947i + f24938x;
        }
        cVar.f25459c = i11;
        cVar.f25463g = mVar == k5.m.TOP_BANNER ? 0 : 1;
        return cVar;
    }

    private RelativeLayout.LayoutParams G() {
        int i10;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f24942d, -1);
        int i11 = i.f24977a[this.f24954p.ordinal()];
        if (i11 == 1) {
            i10 = 10;
        } else {
            if (i11 != 2) {
                if (i11 == 3 || i11 == 4) {
                    layoutParams.addRule(13);
                }
                return layoutParams;
            }
            i10 = 12;
        }
        layoutParams.addRule(i10);
        layoutParams.addRule(14);
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r5 != 4) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H(RelativeLayout relativeLayout) {
        boolean z10 = this.f24949k;
        int i10 = z10 ? -1 : this.f24942d;
        int i11 = z10 ? -1 : -2;
        int i12 = 1;
        PopupWindow popupWindow = new PopupWindow((View) relativeLayout, i10, i11, true);
        this.f24939a = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f24939a.setTouchable(true);
        this.f24939a.setClippingEnabled(false);
        if (!this.f24949k) {
            int i13 = i.f24977a[this.f24954p.ordinal()];
            if (i13 == 1) {
                i12 = 49;
            } else if (i13 == 2) {
                i12 = 81;
            } else if (i13 != 3) {
            }
            androidx.core.widget.h.b(this.f24939a, !this.f24953o.g() ? 1000 : Place.TYPE_ADMINISTRATIVE_AREA_LEVEL_3);
            this.f24939a.showAtLocation(this.f24940b.getWindow().getDecorView().getRootView(), i12, 0, 0);
        }
        i12 = 0;
        androidx.core.widget.h.b(this.f24939a, !this.f24953o.g() ? 1000 : Place.TYPE_ADMINISTRATIVE_AREA_LEVEL_3);
        this.f24939a.showAtLocation(this.f24940b.getWindow().getDecorView().getRootView(), i12, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(Activity activity) {
        if (s3.k(activity) && this.f24956r == null) {
            W(activity);
        } else {
            new Handler().postDelayed(new e(activity), 200L);
        }
    }

    private void J() {
        this.f24956r = null;
        this.f24957s = null;
        this.f24955q = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(k5.l lVar) {
        OSUtils.R(new f(lVar), 600);
    }

    private int N() {
        return s3.f(this.f24940b);
    }

    private void Q(p1 p1Var) {
        this.f24946h = p1Var.e() ? s3.b(24) : 0;
        this.f24947i = p1Var.e() ? s3.b(24) : 0;
        this.f24944f = p1Var.f() ? s3.b(24) : 0;
        this.f24945g = p1Var.f() ? s3.b(24) : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(Context context, RelativeLayout.LayoutParams layoutParams, q.c cVar) {
        q qVar = new q(context);
        this.f24957s = qVar;
        if (layoutParams != null) {
            qVar.setLayoutParams(layoutParams);
        }
        this.f24957s.i(cVar);
        this.f24957s.h(new c());
        if (this.f24955q.getParent() != null) {
            ((ViewGroup) this.f24955q.getParent()).removeAllViews();
        }
        CardView E = E(context);
        E.setTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
        E.addView(this.f24955q);
        this.f24957s.setPadding(this.f24944f, this.f24946h, this.f24945g, this.f24947i);
        this.f24957s.setClipChildren(false);
        this.f24957s.setClipToPadding(false);
        this.f24957s.addView(E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f24956r = relativeLayout;
        relativeLayout.setBackgroundDrawable(new ColorDrawable(0));
        this.f24956r.setClipChildren(false);
        this.f24956r.setClipToPadding(false);
        this.f24956r.addView(this.f24957s);
    }

    private void V(k5.m mVar, RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, q.c cVar) {
        OSUtils.S(new b(layoutParams, layoutParams2, cVar, mVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (this.f24948j > 0.0d && this.f24959u == null) {
            d dVar = new d();
            this.f24959u = dVar;
            this.f24941c.postDelayed(dVar, ((long) this.f24948j) * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(View view, k5.l lVar) {
        w(view, HttpStatusCodes.STATUS_CODE_BAD_REQUEST, f24937w, f24936v, new h(lVar)).start();
    }

    private ValueAnimator w(View view, int i10, int i11, int i12, Animator.AnimatorListener animatorListener) {
        return y3.b(view, i10, i11, i12, animatorListener);
    }

    private void x(View view, int i10, Animation.AnimationListener animationListener) {
        y3.a(view, i10 + this.f24947i, 0.0f, 1000, new a4(0.1d, 8.0d), animationListener).start();
    }

    private void y(View view, View view2, Animation.AnimationListener animationListener, Animator.AnimatorListener animatorListener) {
        Animation c10 = y3.c(view, 1000, new a4(0.1d, 8.0d), animationListener);
        ValueAnimator w10 = w(view2, HttpStatusCodes.STATUS_CODE_BAD_REQUEST, f24936v, f24937w, animatorListener);
        c10.start();
        w10.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(k5.m mVar, View view, View view2) {
        CardView cardView = (CardView) view.findViewWithTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
        Animation.AnimationListener D = D(cardView);
        int i10 = i.f24977a[mVar.ordinal()];
        if (i10 == 1) {
            A(cardView, this.f24955q.getHeight(), D);
            return;
        }
        if (i10 == 2) {
            x(cardView, this.f24955q.getHeight(), D);
        } else if (i10 == 3 || i10 == 4) {
            y(view, view2, D, null);
        }
    }

    void B() {
        if (this.f24950l) {
            this.f24950l = false;
            L(null);
        }
    }

    void K(k5.l lVar) {
        q qVar = this.f24957s;
        if (qVar != null) {
            qVar.g();
            L(lVar);
            return;
        }
        w3.b(w3.w.ERROR, "No host presenter to trigger dismiss animation, counting as dismissed already", new Throwable());
        J();
        if (lVar != null) {
            lVar.onComplete();
        }
    }

    k5.m M() {
        return this.f24954p;
    }

    boolean O() {
        return this.f24951m;
    }

    void P() {
        w3.g1(w3.w.DEBUG, "InAppMessageView removing views");
        Runnable runnable = this.f24959u;
        if (runnable != null) {
            this.f24941c.removeCallbacks(runnable);
            this.f24959u = null;
        }
        q qVar = this.f24957s;
        if (qVar != null) {
            qVar.removeAllViews();
        }
        PopupWindow popupWindow = this.f24939a;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        J();
    }

    void R(j jVar) {
        this.f24958t = jVar;
    }

    void U(WebView webView) {
        this.f24955q = webView;
        webView.setBackgroundColor(0);
    }

    void W(Activity activity) {
        this.f24940b = activity;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f24943e);
        layoutParams.addRule(13);
        RelativeLayout.LayoutParams G = this.f24949k ? G() : null;
        k5.m mVar = this.f24954p;
        V(mVar, layoutParams, G, F(this.f24943e, mVar, this.f24952n));
    }

    void X(Activity activity) {
        I(activity);
    }

    void Z(int i10) {
        this.f24943e = i10;
        OSUtils.S(new a(i10));
    }

    public String toString() {
        return "InAppMessageView{currentActivity=" + this.f24940b + ", pageWidth=" + this.f24942d + ", pageHeight=" + this.f24943e + ", displayDuration=" + this.f24948j + ", hasBackground=" + this.f24949k + ", shouldDismissWhenActive=" + this.f24950l + ", isDragging=" + this.f24951m + ", disableDragDismiss=" + this.f24952n + ", displayLocation=" + this.f24954p + ", webView=" + this.f24955q + '}';
    }
}
