package q;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.linn.datcel.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class e1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: x, reason: collision with root package name */
    public static e1 f15273x;

    /* renamed from: y, reason: collision with root package name */
    public static e1 f15274y;

    /* renamed from: a, reason: collision with root package name */
    public final View f15275a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f15276b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15277c;

    /* renamed from: d, reason: collision with root package name */
    public final d1 f15278d;

    /* renamed from: e, reason: collision with root package name */
    public final d1 f15279e;

    /* renamed from: f, reason: collision with root package name */
    public int f15280f;

    /* renamed from: t, reason: collision with root package name */
    public int f15281t;

    /* renamed from: u, reason: collision with root package name */
    public f1 f15282u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f15283v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f15284w;

    /* JADX WARN: Type inference failed for: r0v0, types: [q.d1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [q.d1] */
    public e1(View view, CharSequence charSequence) {
        final int i9 = 0;
        this.f15278d = new Runnable(this) { // from class: q.d1

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e1 f15261b;

            {
                this.f15261b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i9) {
                    case 0:
                        this.f15261b.c(false);
                        break;
                    default:
                        this.f15261b.a();
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f15279e = new Runnable(this) { // from class: q.d1

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e1 f15261b;

            {
                this.f15261b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f15261b.c(false);
                        break;
                    default:
                        this.f15261b.a();
                        break;
                }
            }
        };
        this.f15275a = view;
        this.f15276b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = U.M.f6630a;
        this.f15277c = Build.VERSION.SDK_INT >= 28 ? M.b.i(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f15284w = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(e1 e1Var) {
        e1 e1Var2 = f15273x;
        if (e1Var2 != null) {
            e1Var2.f15275a.removeCallbacks(e1Var2.f15278d);
        }
        f15273x = e1Var;
        if (e1Var != null) {
            e1Var.f15275a.postDelayed(e1Var.f15278d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        e1 e1Var = f15274y;
        View view = this.f15275a;
        if (e1Var == this) {
            f15274y = null;
            f1 f1Var = this.f15282u;
            if (f1Var != null) {
                View view2 = (View) f1Var.f15289b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) f1Var.f15288a).getSystemService("window")).removeView(view2);
                }
                this.f15282u = null;
                this.f15284w = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f15273x == this) {
            b(null);
        }
        view.removeCallbacks(this.f15279e);
    }

    public final void c(boolean z8) {
        int height;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long longPressTimeout;
        long j9;
        long j10;
        View view = this.f15275a;
        if (view.isAttachedToWindow()) {
            b(null);
            e1 e1Var = f15274y;
            if (e1Var != null) {
                e1Var.a();
            }
            f15274y = this;
            this.f15283v = z8;
            Context context = view.getContext();
            f1 f1Var = new f1();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            f1Var.f15291d = layoutParams;
            f1Var.f15292e = new Rect();
            f1Var.f15293f = new int[2];
            f1Var.f15294t = new int[2];
            f1Var.f15288a = context;
            View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            f1Var.f15289b = inflate;
            f1Var.f15290c = (TextView) inflate.findViewById(R.id.message);
            layoutParams.setTitle(f1.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            this.f15282u = f1Var;
            int i14 = this.f15280f;
            int i15 = this.f15281t;
            boolean z9 = this.f15283v;
            View view2 = (View) f1Var.f15289b;
            ViewParent parent = view2.getParent();
            Context context2 = (Context) f1Var.f15288a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) f1Var.f15290c).setText(this.f15276b);
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) f1Var.f15291d;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i14 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i15 + dimensionPixelOffset2;
                i9 = i15 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i9 = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z9 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                Context context3 = view.getContext();
                while (true) {
                    if (!(context3 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                    context3 = ((ContextWrapper) context3).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i13 = 1;
            } else {
                Rect rect = (Rect) f1Var.f15292e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i10 = i14;
                    i11 = i9;
                    i12 = 0;
                    i13 = 1;
                } else {
                    Resources resources = context2.getResources();
                    i13 = 1;
                    i10 = i14;
                    i11 = i9;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i12 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = (int[]) f1Var.f15294t;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) f1Var.f15293f;
                view.getLocationOnScreen(iArr2);
                int i16 = iArr2[i12] - iArr[i12];
                iArr2[i12] = i16;
                iArr2[i13] = iArr2[i13] - iArr[i13];
                layoutParams2.x = (i16 + i10) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, i12);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i17 = iArr2[i13];
                int i18 = ((i17 + i11) - dimensionPixelOffset3) - measuredHeight;
                int i19 = i17 + height + dimensionPixelOffset3;
                if (z9) {
                    if (i18 >= 0) {
                        layoutParams2.y = i18;
                    } else {
                        layoutParams2.y = i19;
                    }
                } else if (measuredHeight + i19 <= rect.height()) {
                    layoutParams2.y = i19;
                } else {
                    layoutParams2.y = i18;
                }
            }
            ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.f15283v) {
                j10 = 2500;
            } else {
                WeakHashMap weakHashMap = U.L.f6624a;
                if ((view.getWindowSystemUiVisibility() & 1) == i13) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j9 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j9 = 15000;
                }
                j10 = j9 - longPressTimeout;
            }
            d1 d1Var = this.f15279e;
            view.removeCallbacks(d1Var);
            view.postDelayed(d1Var, j10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f15281t) <= r2) goto L30;
     */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f15282u == null || !this.f15283v) {
            View view2 = this.f15275a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f15284w = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f15282u == null) {
                    int x8 = (int) motionEvent.getX();
                    int y8 = (int) motionEvent.getY();
                    if (!this.f15284w) {
                        int abs = Math.abs(x8 - this.f15280f);
                        int i9 = this.f15277c;
                        if (abs <= i9) {
                        }
                    }
                    this.f15280f = x8;
                    this.f15281t = y8;
                    this.f15284w = false;
                    b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f15280f = view.getWidth() / 2;
        this.f15281t = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
