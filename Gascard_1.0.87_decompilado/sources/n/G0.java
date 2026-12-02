package n;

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
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import c0.AbstractC0747F;
import com.github.dart_lang.jni.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import n0.AbstractC1445A;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: d0, reason: collision with root package name */
    public static G0 f11835d0;

    /* renamed from: e0, reason: collision with root package name */
    public static G0 f11836e0;

    /* renamed from: H, reason: collision with root package name */
    public final View f11837H;

    /* renamed from: L, reason: collision with root package name */
    public final CharSequence f11838L;

    /* renamed from: M, reason: collision with root package name */
    public final int f11839M;

    /* renamed from: Q, reason: collision with root package name */
    public final F0 f11840Q;

    /* renamed from: X, reason: collision with root package name */
    public final F0 f11841X;

    /* renamed from: Y, reason: collision with root package name */
    public int f11842Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f11843Z;

    /* renamed from: a0, reason: collision with root package name */
    public H0 f11844a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f11845b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f11846c0;

    /* JADX WARN: Type inference failed for: r0v0, types: [n.F0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [n.F0] */
    public G0(View view, CharSequence charSequence) {
        int scaledTouchSlop;
        final int i6 = 0;
        this.f11840Q = new Runnable(this) { // from class: n.F0

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ G0 f11834L;

            {
                this.f11834L = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        this.f11834L.c(false);
                        return;
                    default:
                        this.f11834L.a();
                        return;
                }
            }
        };
        final int i7 = 1;
        this.f11841X = new Runnable(this) { // from class: n.F0

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ G0 f11834L;

            {
                this.f11834L = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i7) {
                    case 0:
                        this.f11834L.c(false);
                        return;
                    default:
                        this.f11834L.a();
                        return;
                }
            }
        };
        this.f11837H = view;
        this.f11838L = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = AbstractC1445A.f12034a;
        if (Build.VERSION.SDK_INT >= 28) {
            scaledTouchSlop = AbstractC0747F.m(viewConfiguration);
        } else {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop() / 2;
        }
        this.f11839M = scaledTouchSlop;
        this.f11846c0 = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(G0 g02) {
        G0 g03 = f11835d0;
        if (g03 != null) {
            g03.f11837H.removeCallbacks(g03.f11840Q);
        }
        f11835d0 = g02;
        if (g02 != null) {
            g02.f11837H.postDelayed(g02.f11840Q, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        G0 g02 = f11836e0;
        View view = this.f11837H;
        if (g02 == this) {
            f11836e0 = null;
            H0 h0 = this.f11844a0;
            if (h0 != null) {
                View view2 = (View) h0.f11848L;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) h0.f11847H).getSystemService("window")).removeView(view2);
                }
                this.f11844a0 = null;
                this.f11846c0 = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f11835d0 == this) {
            b(null);
        }
        view.removeCallbacks(this.f11841X);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, n.H0] */
    public final void c(boolean z3) {
        int height;
        int i6;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        int i11;
        long longPressTimeout;
        long j;
        long j6;
        View view = this.f11837H;
        if (!view.isAttachedToWindow()) {
            return;
        }
        b(null);
        G0 g02 = f11836e0;
        if (g02 != null) {
            g02.a();
        }
        f11836e0 = this;
        this.f11845b0 = z3;
        Context context = view.getContext();
        ?? obj = new Object();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        obj.f11850Q = layoutParams;
        obj.f11851X = new Rect();
        obj.f11852Y = new int[2];
        obj.f11853Z = new int[2];
        obj.f11847H = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        obj.f11848L = inflate;
        obj.f11849M = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(H0.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
        View view2 = (View) obj.f11848L;
        Context context2 = (Context) obj.f11847H;
        this.f11844a0 = obj;
        int i12 = this.f11842Y;
        int i13 = this.f11843Z;
        boolean z6 = this.f11845b0;
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) obj.f11850Q;
        if (view2.getParent() != null && view2.getParent() != null) {
            ((WindowManager) context2.getSystemService("window")).removeView(view2);
        }
        ((TextView) obj.f11849M).setText(this.f11838L);
        int[] iArr = (int[]) obj.f11853Z;
        int[] iArr2 = (int[]) obj.f11852Y;
        Rect rect = (Rect) obj.f11851X;
        layoutParams2.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i12 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
            height = i13 + dimensionPixelOffset2;
            i6 = i13 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i6 = 0;
        }
        layoutParams2.gravity = 49;
        Resources resources = context2.getResources();
        if (z6) {
            i7 = R.dimen.tooltip_y_offset_touch;
        } else {
            i7 = R.dimen.tooltip_y_offset_non_touch;
        }
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i7);
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
        int i14 = i12;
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
            i10 = 1;
        } else {
            rootView.getWindowVisibleDisplayFrame(rect);
            if (rect.left < 0 && rect.top < 0) {
                Resources resources2 = context2.getResources();
                i10 = 1;
                i8 = i6;
                z4 = z6;
                int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
                if (identifier != 0) {
                    i11 = resources2.getDimensionPixelSize(identifier);
                } else {
                    i11 = 0;
                }
                DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                i9 = 0;
                rect.set(0, i11, displayMetrics.widthPixels, displayMetrics.heightPixels);
            } else {
                i8 = i6;
                z4 = z6;
                i9 = 0;
                i10 = 1;
            }
            rootView.getLocationOnScreen(iArr);
            view.getLocationOnScreen(iArr2);
            int i15 = iArr2[i9] - iArr[i9];
            iArr2[i9] = i15;
            iArr2[i10] = iArr2[i10] - iArr[i10];
            layoutParams2.x = (i15 + i14) - (rootView.getWidth() / 2);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, i9);
            view2.measure(makeMeasureSpec, makeMeasureSpec);
            int measuredHeight = view2.getMeasuredHeight();
            int i16 = iArr2[i10];
            int i17 = ((i16 + i8) - dimensionPixelOffset3) - measuredHeight;
            int i18 = i16 + height + dimensionPixelOffset3;
            if (z4) {
                if (i17 >= 0) {
                    layoutParams2.y = i17;
                } else {
                    layoutParams2.y = i18;
                }
            } else if (measuredHeight + i18 <= rect.height()) {
                layoutParams2.y = i18;
            } else {
                layoutParams2.y = i17;
            }
        }
        ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
        view.addOnAttachStateChangeListener(this);
        if (this.f11845b0) {
            j6 = 2500;
        } else {
            Field field = n0.z.f12105a;
            if ((view.getWindowSystemUiVisibility() & 1) == i10) {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j = 3000;
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j = 15000;
            }
            j6 = j - longPressTimeout;
        }
        F0 f02 = this.f11841X;
        view.removeCallbacks(f02);
        view.postDelayed(f02, j6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f11843Z) <= r2) goto L30;
     */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f11844a0 == null || !this.f11845b0) {
            View view2 = this.f11837H;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f11846c0 = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f11844a0 == null) {
                    int x6 = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    if (!this.f11846c0) {
                        int abs = Math.abs(x6 - this.f11842Y);
                        int i6 = this.f11839M;
                        if (abs <= i6) {
                        }
                    }
                    this.f11842Y = x6;
                    this.f11843Z = y2;
                    this.f11846c0 = false;
                    b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f11842Y = view.getWidth() / 2;
        this.f11843Z = view.getHeight() / 2;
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
