package com.medallia.digital.mobilesdk;

import E0.InterfaceC0600v;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class DialogInterfaceOnCancelListenerC2501b2 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f24541o = 300;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f24542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2571n0 f24543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC2519e2 f24544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2565m0 f24545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Activity f24549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewGroup f24550i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Animation f24551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Animation f24552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AbstractC2619w f24553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Handler f24554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ViewOnTouchListenerC2624x f24555n;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$a */
    public class a extends RunnableC2573n2 {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (DialogInterfaceOnCancelListenerC2501b2.this.r() != null && DialogInterfaceOnCancelListenerC2501b2.this.r().getParent() != null) {
                ((ViewGroup) DialogInterfaceOnCancelListenerC2501b2.this.r().getParent()).removeView(DialogInterfaceOnCancelListenerC2501b2.this.r());
            }
            DialogInterfaceOnCancelListenerC2501b2.this.A();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2619w f24557a;

        public b(AbstractC2619w abstractC2619w) {
            this.f24557a = abstractC2619w;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = DialogInterfaceOnCancelListenerC2501b2.this;
            dialogInterfaceOnCancelListenerC2501b2.a(this.f24557a, new C2566m1(dialogInterfaceOnCancelListenerC2501b2.p(), C2566m1.a.buttonClicked, DialogInterfaceOnCancelListenerC2501b2.this.r().b()));
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$c */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2619w f24559a;

        public c(AbstractC2619w abstractC2619w) {
            this.f24559a = abstractC2619w;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterfaceOnCancelListenerC2501b2.this.a(this.f24559a);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$d */
    public class d extends ViewOnTouchListenerC2624x {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AbstractC2619w f24561q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2571n0 c2571n0, boolean z10, AbstractC2519e2 abstractC2519e2, AbstractC2619w abstractC2619w) {
            super(c2571n0, z10, abstractC2519e2);
            this.f24561q = abstractC2619w;
        }

        @Override // com.medallia.digital.mobilesdk.ViewOnTouchListenerC2624x
        public void c() {
            DialogInterfaceOnCancelListenerC2501b2.this.a(this.f24561q);
        }

        @Override // com.medallia.digital.mobilesdk.ViewOnTouchListenerC2624x
        public void d() {
            DialogInterfaceOnCancelListenerC2501b2.this.f24546e = true;
        }

        @Override // com.medallia.digital.mobilesdk.ViewOnTouchListenerC2624x
        public void e() {
            if (DialogInterfaceOnCancelListenerC2501b2.this.j().f25123b == C2571n0.b.BOTTOM) {
                AbstractC2619w abstractC2619w = this.f24561q;
                if (abstractC2619w != null) {
                    abstractC2619w.a(new C2566m1(DialogInterfaceOnCancelListenerC2501b2.this.p(), C2566m1.a.swipeDown, DialogInterfaceOnCancelListenerC2501b2.this.r().b()));
                }
                DialogInterfaceOnCancelListenerC2501b2.this.a(j.DOWN);
            }
        }

        @Override // com.medallia.digital.mobilesdk.ViewOnTouchListenerC2624x
        public void f() {
            AbstractC2619w abstractC2619w = this.f24561q;
            if (abstractC2619w != null) {
                abstractC2619w.a(new C2566m1(DialogInterfaceOnCancelListenerC2501b2.this.p(), C2566m1.a.swipeLeft, DialogInterfaceOnCancelListenerC2501b2.this.r().b()));
            }
            DialogInterfaceOnCancelListenerC2501b2.this.a(j.LEFT);
        }

        @Override // com.medallia.digital.mobilesdk.ViewOnTouchListenerC2624x
        public void g() {
            AbstractC2619w abstractC2619w = this.f24561q;
            if (abstractC2619w != null) {
                abstractC2619w.a(new C2566m1(DialogInterfaceOnCancelListenerC2501b2.this.p(), C2566m1.a.swipeRight, DialogInterfaceOnCancelListenerC2501b2.this.r().b()));
            }
            DialogInterfaceOnCancelListenerC2501b2.this.a(j.RIGHT);
        }

        @Override // com.medallia.digital.mobilesdk.ViewOnTouchListenerC2624x
        public void h() {
            if (DialogInterfaceOnCancelListenerC2501b2.this.j().f25123b == C2571n0.b.TOP) {
                AbstractC2619w abstractC2619w = this.f24561q;
                if (abstractC2619w != null) {
                    abstractC2619w.a(new C2566m1(DialogInterfaceOnCancelListenerC2501b2.this.p(), C2566m1.a.swipeUp, DialogInterfaceOnCancelListenerC2501b2.this.r().b()));
                }
                DialogInterfaceOnCancelListenerC2501b2.this.a(j.UP);
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = DialogInterfaceOnCancelListenerC2501b2.this;
            if (dialogInterfaceOnCancelListenerC2501b2.f24546e) {
                return;
            }
            dialogInterfaceOnCancelListenerC2501b2.a(k.REMOVE_BANNER);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$f */
    public class f extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f24564a;

        public f(View view) {
            this.f24564a = view;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            this.f24564a.performAccessibilityAction(64, null);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$g */
    public class g implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f24566a;

        public g(View view) {
            this.f24566a = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            long duration;
            this.f24566a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (DialogInterfaceOnCancelListenerC2501b2.this.k() != null) {
                DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = DialogInterfaceOnCancelListenerC2501b2.this;
                long jCurrentTimeMillis = 0;
                if (dialogInterfaceOnCancelListenerC2501b2.f24547f == 0) {
                    this.f24566a.startAnimation(dialogInterfaceOnCancelListenerC2501b2.k());
                    duration = DialogInterfaceOnCancelListenerC2501b2.this.k().getDuration();
                } else {
                    duration = 0;
                }
                if (-1 != DialogInterfaceOnCancelListenerC2501b2.this.j().f25122a) {
                    DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b3 = DialogInterfaceOnCancelListenerC2501b2.this;
                    if (dialogInterfaceOnCancelListenerC2501b3.f24547f == 0) {
                        dialogInterfaceOnCancelListenerC2501b3.f24547f = System.currentTimeMillis();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - DialogInterfaceOnCancelListenerC2501b2.this.f24547f;
                    }
                    if (DialogInterfaceOnCancelListenerC2501b2.this.r().c()) {
                        return;
                    }
                    DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b4 = DialogInterfaceOnCancelListenerC2501b2.this;
                    dialogInterfaceOnCancelListenerC2501b4.a((dialogInterfaceOnCancelListenerC2501b4.j().f25122a - jCurrentTimeMillis) + duration);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$h */
    public class h implements InterfaceC0600v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f24568a;

        public h(View view) {
            this.f24568a = view;
        }

        @Override // E0.InterfaceC0600v
        public E0.a0 onApplyWindowInsets(View view, E0.a0 a0Var) {
            DialogInterfaceOnCancelListenerC2501b2.this.a(this.f24568a, a0Var, false);
            return E0.a0.f1527b;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$i */
    public class i implements InterfaceC0600v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f24570a;

        public i(View view) {
            this.f24570a = view;
        }

        @Override // E0.InterfaceC0600v
        public E0.a0 onApplyWindowInsets(View view, E0.a0 a0Var) {
            DialogInterfaceOnCancelListenerC2501b2.this.a(this.f24570a, a0Var, true);
            return E0.L.i(view, a0Var);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$j */
    public enum j {
        UP,
        LEFT,
        RIGHT,
        DOWN;

        public Animation a(DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2) {
            int iOrdinal = ordinal();
            if (iOrdinal == 1) {
                return dialogInterfaceOnCancelListenerC2501b2.m();
            }
            if (iOrdinal != 2) {
                return iOrdinal != 3 ? dialogInterfaceOnCancelListenerC2501b2.o() : dialogInterfaceOnCancelListenerC2501b2.l();
            }
            return dialogInterfaceOnCancelListenerC2501b2.n();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b2$k */
    public enum k {
        DISPLAY_BANNER,
        ADD_BANNER_TO_VIEW,
        REMOVE_BANNER
    }

    private DialogInterfaceOnCancelListenerC2501b2(long j10, boolean z10, Activity activity, AbstractC2519e2 abstractC2519e2, C2571n0 c2571n0, AbstractC2619w abstractC2619w) {
        this.f24547f = j10;
        this.f24546e = z10;
        this.f24549h = activity;
        this.f24544c = abstractC2519e2;
        if (abstractC2519e2 != null) {
            this.f24548g = abstractC2519e2.b();
        }
        this.f24543b = c2571n0 == null ? C2571n0.f25121f : c2571n0;
        this.f24542a = null;
        this.f24553l = abstractC2619w;
        this.f24545d = new C2565m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        ViewGroup viewGroup;
        if (!x() || (viewGroup = (ViewGroup) r().getParent()) == null) {
            return;
        }
        viewGroup.removeView(r());
    }

    public static DialogInterfaceOnCancelListenerC2501b2 a(long j10, boolean z10, Activity activity, AbstractC2519e2 abstractC2519e2, C2571n0 c2571n0, AbstractC2619w abstractC2619w) {
        return new DialogInterfaceOnCancelListenerC2501b2(j10, z10, activity, abstractC2519e2, c2571n0, abstractC2619w);
    }

    private void a() {
        if (x()) {
            return;
        }
        AbstractC2519e2 abstractC2519e2R = r();
        if (abstractC2519e2R.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) abstractC2519e2R.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            Activity activityG = g();
            if (activityG == null || activityG.isFinishing()) {
                return;
            }
            if (j().f25123b == C2571n0.b.TOP) {
                layoutParams.gravity = 48;
            } else if (j().f25123b == C2571n0.b.BOTTOM) {
                layoutParams.gravity = 80;
            }
            if (activityG.getWindow() != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new f(abstractC2519e2R), f24541o);
                a(activityG.getWindow(), abstractC2519e2R);
                activityG.getWindow().addContentView(abstractC2519e2R, layoutParams);
            }
        }
        abstractC2519e2R.requestLayout();
        ViewTreeObserver viewTreeObserver = abstractC2519e2R.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new g(abstractC2519e2R));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j10) {
        Handler handler = new Handler();
        this.f24554m = handler;
        handler.postDelayed(new e(), j10);
    }

    public static void a(Activity activity, AbstractC2519e2 abstractC2519e2, C2571n0 c2571n0, AbstractC2619w abstractC2619w) {
        a(0L, false, activity, abstractC2519e2, c2571n0, abstractC2619w).B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, E0.a0 a0Var, boolean z10) {
        try {
            Rect rect = new Rect(0, 0, 0, 0);
            p318u0.b bVarG = a0Var.f1528a.g(7);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (z10) {
                Activity activity = this.f24549h;
                if (activity != null && activity.getWindow() != null) {
                    if (C2592q3.b(this.f24549h.getWindow())) {
                        rect.top = bVarG.f36477b;
                        J1.b("insetsMarginState updated with top margin API < 30");
                    }
                    if (C2592q3.a(this.f24549h.getWindow())) {
                        rect.bottom = bVarG.f36479d;
                        rect.left = bVarG.f36476a;
                        rect.right = bVarG.f36478c;
                        J1.b("insetsMarginState updated with bottom, right, left margins API < 30");
                    }
                }
            } else {
                rect.top = bVarG.f36477b;
                rect.bottom = bVarG.f36479d;
                rect.left = bVarG.f36476a;
                rect.right = bVarG.f36478c;
                J1.b("insetsMarginState updated with margins API >= 30");
            }
            marginLayoutParams.topMargin = rect.top;
            marginLayoutParams.bottomMargin = rect.bottom;
            marginLayoutParams.leftMargin = rect.left;
            marginLayoutParams.rightMargin = rect.right;
            view.setLayoutParams(marginLayoutParams);
            J1.b("banner view marginParams was updated");
            this.f24555n.a(rect);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    private void a(Window window, View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            h hVar = new h(view);
            WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
            E0.L.d.u(view, hVar);
            J1.b("Adding insets listener to API >= 30");
            return;
        }
        View decorView = window.getDecorView();
        i iVar = new i(view);
        WeakHashMap<View, E0.V> weakHashMap2 = E0.L.f1469a;
        E0.L.d.u(decorView, iVar);
        J1.b("Adding insets listener to API < 30");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(j jVar) {
        AbstractC2519e2 abstractC2519e2R = r();
        if (abstractC2519e2R == null) {
            return;
        }
        abstractC2519e2R.startAnimation(jVar.a(this));
        ViewGroup viewGroup = (ViewGroup) abstractC2519e2R.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(abstractC2519e2R);
        }
        c();
        e();
        d();
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(k kVar) {
        int iOrdinal = kVar.ordinal();
        if (iOrdinal == 0) {
            f();
            return;
        }
        if (iOrdinal == 1) {
            a();
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        if (h() != null) {
            h().b(new C2566m1(p(), C2566m1.b.timeoutPassed, r().b()));
        }
        if (j().f25123b == C2571n0.b.BOTTOM) {
            a(j.DOWN);
        } else {
            a(j.UP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AbstractC2619w abstractC2619w) {
        if (abstractC2619w != null) {
            abstractC2619w.c(new C2566m1(p(), r().b()));
        }
        if (j().f25123b == C2571n0.b.BOTTOM) {
            a(j.DOWN);
        } else {
            a(j.UP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AbstractC2619w abstractC2619w, C2566m1 c2566m1) {
        if (abstractC2619w != null) {
            abstractC2619w.a(c2566m1);
        }
        if (j().f25123b == C2571n0.b.BOTTOM) {
            a(j.DOWN);
        } else {
            a(j.UP);
        }
    }

    private void c() {
        this.f24549h = null;
    }

    private void d() {
        this.f24553l = null;
    }

    private void e() {
        this.f24550i = null;
    }

    private void f() {
        if (g() == null || r() == null || x()) {
            return;
        }
        AbstractC2619w abstractC2619wH = h();
        if (r().b() && r().e() != null) {
            r().e().setOnClickListener(new b(abstractC2619wH));
        }
        if (r().b() && r().f() != null) {
            r().f().setOnClickListener(new c(abstractC2619wH));
        }
        this.f24555n = new d(j(), !r().b(), this.f24544c, abstractC2619wH);
        r().setOnTouchListener(this.f24555n);
        a(k.ADD_BANNER_TO_VIEW);
        if (h() != null) {
            h().a();
        }
    }

    private Activity g() {
        return this.f24549h;
    }

    private AbstractC2619w h() {
        return this.f24553l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C2571n0 j() {
        return this.f24543b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation k() {
        if (this.f24551j == null && this.f24549h != null) {
            z();
            if (this.f24543b.f25123b == C2571n0.b.BOTTOM) {
                this.f24551j = this.f24545d.d(r());
            } else {
                this.f24551j = this.f24545d.c(r());
            }
        }
        return this.f24551j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation l() {
        if (this.f24552k == null && this.f24549h != null) {
            this.f24552k = this.f24545d.e(r());
        }
        return this.f24552k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation m() {
        if (this.f24549h != null) {
            this.f24552k = this.f24545d.f(r());
        }
        return this.f24552k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation n() {
        if (this.f24549h != null) {
            this.f24552k = this.f24545d.g(r());
        }
        return this.f24552k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation o() {
        if (this.f24552k == null && this.f24549h != null) {
            this.f24552k = this.f24545d.h(r());
        }
        return this.f24552k;
    }

    private boolean v() {
        AbstractC2519e2 abstractC2519e2 = this.f24544c;
        return (abstractC2519e2 == null || abstractC2519e2.getParent() == null) ? false : true;
    }

    private void z() {
        AbstractC2519e2 abstractC2519e2R = r();
        ViewGroup viewGroup = this.f24550i;
        abstractC2519e2R.measure(viewGroup != null ? View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(this.f24549h.getWindow().getDecorView().getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public void B() {
        f();
    }

    public void b() {
        try {
            Activity activityG = g();
            if (activityG == null) {
                activityG = (Activity) S1.c().d().getBaseContext();
            }
            activityG.runOnUiThread(new a());
            Handler handler = this.f24554m;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f24554m = null;
            }
            this.f24553l = null;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public long i() {
        return this.f24547f;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }

    public C2566m1.c p() {
        if (r() == null) {
            return null;
        }
        if (r().c()) {
            return C2566m1.c.StickyByConfiguration;
        }
        if (w()) {
            return C2566m1.c.StickyByGesture;
        }
        if (r().c()) {
            return null;
        }
        return C2566m1.c.No;
    }

    public CharSequence q() {
        return this.f24542a;
    }

    public AbstractC2519e2 r() {
        return this.f24544c;
    }

    public ViewGroup s() {
        return this.f24550i;
    }

    public void t() {
        if (j().f25123b == C2571n0.b.BOTTOM) {
            a(j.DOWN);
        } else {
            a(j.UP);
        }
    }

    public String toString() {
        return "Banner{text=" + ((Object) this.f24542a) + ", configuration=" + this.f24543b + ", customView=" + this.f24544c + ", activity=" + this.f24549h + ", viewGroup=" + this.f24550i + ", inAnimation=" + this.f24551j + ", outAnimation=" + this.f24552k + ", bannerCallbacks=" + this.f24553l + '}';
    }

    public boolean u() {
        return this.f24548g;
    }

    public boolean w() {
        return this.f24546e;
    }

    public boolean x() {
        return this.f24549h != null && v();
    }

    public boolean y() {
        if (r() == null) {
            return false;
        }
        r().d();
        return false;
    }
}
