package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ShowableListMenu;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: b, reason: collision with root package name */
    private final float f1455b;

    /* renamed from: e, reason: collision with root package name */
    private final int f1456e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1457f;

    /* renamed from: g, reason: collision with root package name */
    final View f1458g;

    /* renamed from: h, reason: collision with root package name */
    private Runnable f1459h;

    /* renamed from: i, reason: collision with root package name */
    private Runnable f1460i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1461j;

    /* renamed from: k, reason: collision with root package name */
    private int f1462k;

    /* renamed from: l, reason: collision with root package name */
    private final int[] f1463l = new int[2];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = e0.this.f1458g.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e0.this.e();
        }
    }

    public e0(View view) {
        this.f1458g = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1455b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1456e = tapTimeout;
        this.f1457f = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1460i;
        if (runnable != null) {
            this.f1458g.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1459h;
        if (runnable2 != null) {
            this.f1458g.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        d0 d0Var;
        boolean z6;
        View view = this.f1458g;
        ShowableListMenu b7 = b();
        if (b7 != null && b7.a() && (d0Var = (d0) b7.k()) != null && d0Var.isShown()) {
            MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, obtainNoHistory);
            j(d0Var, obtainNoHistory);
            boolean e6 = d0Var.e(obtainNoHistory, this.f1462k);
            obtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1 && actionMasked != 3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (e6 && z6) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r1 != 3) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f1458g;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f1462k);
                    if (findPointerIndex >= 0 && !h(view, motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), this.f1455b)) {
                        a();
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                        return true;
                    }
                }
            }
            a();
        } else {
            this.f1462k = motionEvent.getPointerId(0);
            if (this.f1459h == null) {
                this.f1459h = new a();
            }
            view.postDelayed(this.f1459h, this.f1456e);
            if (this.f1460i == null) {
                this.f1460i = new b();
            }
            view.postDelayed(this.f1460i, this.f1457f);
        }
        return false;
    }

    private static boolean h(View view, float f6, float f7, float f8) {
        float f9 = -f8;
        if (f6 >= f9 && f7 >= f9 && f6 < (view.getRight() - view.getLeft()) + f8 && f7 < (view.getBottom() - view.getTop()) + f8) {
            return true;
        }
        return false;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f1463l);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f1463l);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    public abstract ShowableListMenu b();

    protected abstract boolean c();

    protected boolean d() {
        ShowableListMenu b7 = b();
        if (b7 != null && b7.a()) {
            b7.dismiss();
            return true;
        }
        return true;
    }

    void e() {
        a();
        View view = this.f1458g;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1461j = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z6;
        boolean z7 = this.f1461j;
        if (z7) {
            if (!f(motionEvent) && d()) {
                z6 = false;
            } else {
                z6 = true;
            }
        } else {
            if (g(motionEvent) && c()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1458g.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1461j = z6;
        if (z6 || z7) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1461j = false;
        this.f1462k = -1;
        Runnable runnable = this.f1459h;
        if (runnable != null) {
            this.f1458g.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
