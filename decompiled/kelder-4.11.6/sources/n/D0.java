package n;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.TextView;
import com.facebook.appevents.codeless.internal.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import mx.kelder.R;

/* loaded from: classes.dex */
public final class D0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: c0, reason: collision with root package name */
    public static D0 f11023c0;

    /* renamed from: d0, reason: collision with root package name */
    public static D0 f11024d0;

    /* renamed from: S, reason: collision with root package name */
    public final View f11025S;

    /* renamed from: T, reason: collision with root package name */
    public final CharSequence f11026T;

    /* renamed from: U, reason: collision with root package name */
    public final int f11027U;

    /* renamed from: V, reason: collision with root package name */
    public final C0 f11028V;

    /* renamed from: W, reason: collision with root package name */
    public final C0 f11029W;

    /* renamed from: X, reason: collision with root package name */
    public int f11030X;

    /* renamed from: Y, reason: collision with root package name */
    public int f11031Y;

    /* renamed from: Z, reason: collision with root package name */
    public E0 f11032Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f11033a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f11034b0;

    /* JADX WARN: Type inference failed for: r0v0, types: [n.C0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [n.C0] */
    public D0(View view, CharSequence charSequence) {
        final int i5 = 0;
        this.f11028V = new Runnable(this) { // from class: n.C0

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ D0 f11022T;

            {
                this.f11022T = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i5) {
                    case 0:
                        this.f11022T.c(false);
                        break;
                    default:
                        this.f11022T.a();
                        break;
                }
            }
        };
        final int i6 = 1;
        this.f11029W = new Runnable(this) { // from class: n.C0

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ D0 f11022T;

            {
                this.f11022T = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        this.f11022T.c(false);
                        break;
                    default:
                        this.f11022T.a();
                        break;
                }
            }
        };
        this.f11025S = view;
        this.f11026T = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = w0.J.f12294a;
        this.f11027U = Build.VERSION.SDK_INT >= 28 ? k0.l.l(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f11034b0 = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(D0 d02) {
        D0 d03 = f11023c0;
        if (d03 != null) {
            d03.f11025S.removeCallbacks(d03.f11028V);
        }
        f11023c0 = d02;
        if (d02 != null) {
            d02.f11025S.postDelayed(d02.f11028V, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        D0 d02 = f11024d0;
        View view = this.f11025S;
        if (d02 == this) {
            f11024d0 = null;
            E0 e02 = this.f11032Z;
            if (e02 != null) {
                View view2 = (View) e02.f11037U;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) e02.f11036T).getSystemService("window")).removeView(view2);
                }
                this.f11032Z = null;
                this.f11034b0 = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f11023c0 == this) {
            b(null);
        }
        view.removeCallbacks(this.f11029W);
    }

    public final void c(boolean z2) {
        int height;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long longPressTimeout;
        long j;
        long j6;
        View view = this.f11025S;
        if (view.isAttachedToWindow()) {
            b(null);
            D0 d02 = f11024d0;
            if (d02 != null) {
                d02.a();
            }
            f11024d0 = this;
            this.f11033a0 = z2;
            E0 e02 = new E0(view.getContext());
            this.f11032Z = e02;
            int i10 = this.f11030X;
            int i11 = this.f11031Y;
            boolean z6 = this.f11033a0;
            View view2 = (View) e02.f11037U;
            ViewParent parent = view2.getParent();
            Context context = (Context) e02.f11036T;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) e02.f11038V).setText(this.f11026T);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) e02.f11039W;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i10 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i11 + dimensionPixelOffset2;
                i5 = i11 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i5 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z6 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i9 = 1;
            } else {
                Rect rect = (Rect) e02.f11040X;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i6 = i10;
                    i7 = i5;
                    i8 = 0;
                    i9 = 1;
                } else {
                    Resources resources = context.getResources();
                    i9 = 1;
                    i6 = i10;
                    i7 = i5;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", Constants.PLATFORM);
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i8 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = (int[]) e02.f11042Z;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) e02.f11041Y;
                view.getLocationOnScreen(iArr2);
                int i12 = iArr2[i8] - iArr[i8];
                iArr2[i8] = i12;
                iArr2[i9] = iArr2[i9] - iArr[i9];
                layoutParams.x = (i12 + i6) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, i8);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i13 = iArr2[i9];
                int i14 = ((i13 + i7) - dimensionPixelOffset3) - measuredHeight;
                int i15 = i13 + height + dimensionPixelOffset3;
                if (z6) {
                    if (i14 >= 0) {
                        layoutParams.y = i14;
                    } else {
                        layoutParams.y = i15;
                    }
                } else if (measuredHeight + i15 <= rect.height()) {
                    layoutParams.y = i15;
                } else {
                    layoutParams.y = i14;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f11033a0) {
                j6 = 2500;
            } else {
                Field field = w0.I.f12291a;
                if ((view.getWindowSystemUiVisibility() & 1) == i9) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j6 = j - longPressTimeout;
            }
            C0 c02 = this.f11029W;
            view.removeCallbacks(c02);
            view.postDelayed(c02, j6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f11031Y) <= r2) goto L30;
     */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onHover(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            n.E0 r4 = r3.f11032Z
            r0 = 0
            if (r4 == 0) goto La
            boolean r4 = r3.f11033a0
            if (r4 == 0) goto La
            goto L6f
        La:
            android.view.View r4 = r3.f11025S
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L25
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L25
            goto L6f
        L25:
            int r1 = r5.getAction()
            r2 = 7
            if (r1 == r2) goto L38
            r4 = 10
            if (r1 == r4) goto L31
            goto L6f
        L31:
            r4 = 1
            r3.f11034b0 = r4
            r3.a()
            return r0
        L38:
            boolean r4 = r4.isEnabled()
            if (r4 == 0) goto L6f
            n.E0 r4 = r3.f11032Z
            if (r4 != 0) goto L6f
            float r4 = r5.getX()
            int r4 = (int) r4
            float r5 = r5.getY()
            int r5 = (int) r5
            boolean r1 = r3.f11034b0
            if (r1 != 0) goto L66
            int r1 = r3.f11030X
            int r1 = r4 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.f11027U
            if (r1 > r2) goto L66
            int r1 = r3.f11031Y
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r1 <= r2) goto L6f
        L66:
            r3.f11030X = r4
            r3.f11031Y = r5
            r3.f11034b0 = r0
            b(r3)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n.D0.onHover(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f11030X = view.getWidth() / 2;
        this.f11031Y = view.getHeight() / 2;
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
