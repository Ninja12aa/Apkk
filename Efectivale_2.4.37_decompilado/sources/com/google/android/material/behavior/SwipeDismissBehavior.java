package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.p;
import r.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.b {

    /* renamed from: a, reason: collision with root package name */
    r.a f9126a;

    /* renamed from: b, reason: collision with root package name */
    OnDismissListener f9127b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9128c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f9129d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f9131f;

    /* renamed from: e, reason: collision with root package name */
    private float f9130e = 0.0f;

    /* renamed from: g, reason: collision with root package name */
    int f9132g = 2;

    /* renamed from: h, reason: collision with root package name */
    float f9133h = 0.5f;

    /* renamed from: i, reason: collision with root package name */
    float f9134i = 0.0f;

    /* renamed from: j, reason: collision with root package name */
    float f9135j = 0.5f;

    /* renamed from: k, reason: collision with root package name */
    private final a.c f9136k = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnDismissListener {
        void a(View view);

        void b(int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends a.c {

        /* renamed from: a, reason: collision with root package name */
        private int f9137a;

        /* renamed from: b, reason: collision with root package name */
        private int f9138b = -1;

        a() {
        }

        private boolean a(View view, float f6) {
            boolean z6;
            if (f6 != 0.0f) {
                if (ViewCompat.B(view) == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int i6 = SwipeDismissBehavior.this.f9132g;
                if (i6 == 2) {
                    return true;
                }
                if (i6 == 0) {
                    if (z6) {
                        if (f6 >= 0.0f) {
                            return false;
                        }
                        return true;
                    }
                    if (f6 <= 0.0f) {
                        return false;
                    }
                    return true;
                }
                if (i6 == 1) {
                    if (z6) {
                        if (f6 <= 0.0f) {
                            return false;
                        }
                        return true;
                    }
                    if (f6 < 0.0f) {
                        return true;
                    }
                }
                return false;
            }
            if (Math.abs(view.getLeft() - this.f9137a) < Math.round(view.getWidth() * SwipeDismissBehavior.this.f9133h)) {
                return false;
            }
            return true;
        }

        @Override // r.a.c
        public int clampViewPositionHorizontal(View view, int i6, int i7) {
            boolean z6;
            int width;
            int width2;
            int width3;
            if (ViewCompat.B(view) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i8 = SwipeDismissBehavior.this.f9132g;
            if (i8 == 0) {
                if (z6) {
                    width = this.f9137a - view.getWidth();
                    width2 = this.f9137a;
                } else {
                    width = this.f9137a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i8 == 1) {
                if (z6) {
                    width = this.f9137a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                } else {
                    width = this.f9137a - view.getWidth();
                    width2 = this.f9137a;
                }
            } else {
                width = this.f9137a - view.getWidth();
                width2 = view.getWidth() + this.f9137a;
            }
            return SwipeDismissBehavior.H(width, i6, width2);
        }

        @Override // r.a.c
        public int clampViewPositionVertical(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // r.a.c
        public int getViewHorizontalDragRange(View view) {
            return view.getWidth();
        }

        @Override // r.a.c
        public void onViewCaptured(View view, int i6) {
            this.f9138b = i6;
            this.f9137a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f9129d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f9129d = false;
            }
        }

        @Override // r.a.c
        public void onViewDragStateChanged(int i6) {
            OnDismissListener onDismissListener = SwipeDismissBehavior.this.f9127b;
            if (onDismissListener != null) {
                onDismissListener.b(i6);
            }
        }

        @Override // r.a.c
        public void onViewPositionChanged(View view, int i6, int i7, int i8, int i9) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f9134i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f9135j;
            float abs = Math.abs(i6 - this.f9137a);
            if (abs <= width) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, abs), 1.0f));
            }
        }

        @Override // r.a.c
        public void onViewReleased(View view, float f6, float f7) {
            int i6;
            boolean z6;
            OnDismissListener onDismissListener;
            this.f9138b = -1;
            int width = view.getWidth();
            if (a(view, f6)) {
                if (f6 >= 0.0f) {
                    int left = view.getLeft();
                    int i7 = this.f9137a;
                    if (left >= i7) {
                        i6 = i7 + width;
                        z6 = true;
                    }
                }
                i6 = this.f9137a - width;
                z6 = true;
            } else {
                i6 = this.f9137a;
                z6 = false;
            }
            if (SwipeDismissBehavior.this.f9126a.O(i6, view.getTop())) {
                ViewCompat.h0(view, new c(view, z6));
            } else if (z6 && (onDismissListener = SwipeDismissBehavior.this.f9127b) != null) {
                onDismissListener.a(view);
            }
        }

        @Override // r.a.c
        public boolean tryCaptureView(View view, int i6) {
            int i7 = this.f9138b;
            if ((i7 == -1 || i7 == i6) && SwipeDismissBehavior.this.F(view)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements AccessibilityViewCommand {
        b() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean a(View view, AccessibilityViewCommand.a aVar) {
            int width;
            boolean z6 = false;
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            if (ViewCompat.B(view) == 1) {
                z6 = true;
            }
            int i6 = SwipeDismissBehavior.this.f9132g;
            if ((i6 == 0 && z6) || (i6 == 1 && !z6)) {
                width = -view.getWidth();
            } else {
                width = view.getWidth();
            }
            ViewCompat.Z(view, width);
            view.setAlpha(0.0f);
            OnDismissListener onDismissListener = SwipeDismissBehavior.this.f9127b;
            if (onDismissListener != null) {
                onDismissListener.a(view);
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final View f9141b;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f9142e;

        c(View view, boolean z6) {
            this.f9141b = view;
            this.f9142e = z6;
        }

        @Override // java.lang.Runnable
        public void run() {
            OnDismissListener onDismissListener;
            r.a aVar = SwipeDismissBehavior.this.f9126a;
            if (aVar != null && aVar.m(true)) {
                ViewCompat.h0(this.f9141b, this);
            } else if (this.f9142e && (onDismissListener = SwipeDismissBehavior.this.f9127b) != null) {
                onDismissListener.a(this.f9141b);
            }
        }
    }

    static float G(float f6, float f7, float f8) {
        return Math.min(Math.max(f6, f7), f8);
    }

    static int H(int i6, int i7, int i8) {
        return Math.min(Math.max(i6, i7), i8);
    }

    private void I(ViewGroup viewGroup) {
        r.a o6;
        if (this.f9126a == null) {
            if (this.f9131f) {
                o6 = r.a.n(viewGroup, this.f9130e, this.f9136k);
            } else {
                o6 = r.a.o(viewGroup, this.f9136k);
            }
            this.f9126a = o6;
        }
    }

    static float J(float f6, float f7, float f8) {
        return (f8 - f6) / (f7 - f6);
    }

    private void N(View view) {
        ViewCompat.j0(view, 1048576);
        if (F(view)) {
            ViewCompat.l0(view, p.a.f3010y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f9126a != null) {
            if (!this.f9129d || motionEvent.getActionMasked() != 3) {
                this.f9126a.F(motionEvent);
                return true;
            }
            return true;
        }
        return false;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f6) {
        this.f9135j = G(0.0f, f6, 1.0f);
    }

    public void L(float f6) {
        this.f9134i = G(0.0f, f6, 1.0f);
    }

    public void M(int i6) {
        this.f9132g = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z6 = this.f9128c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.f9128c = false;
            }
        } else {
            z6 = coordinatorLayout.C(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f9128c = z6;
        }
        if (z6) {
            I(coordinatorLayout);
            if (!this.f9129d && this.f9126a.P(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        boolean l6 = super.l(coordinatorLayout, view, i6);
        if (ViewCompat.z(view) == 0) {
            ViewCompat.z0(view, 1);
            N(view);
        }
        return l6;
    }
}
