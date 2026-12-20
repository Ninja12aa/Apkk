package com.google.android.material.behavior;

import E0.L;
import E0.V;
import F0.h;
import N0.c;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.e;
import com.google.android.material.snackbar.g;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f19573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f19574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19577e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f19578f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19579g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19580h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f19581i = new a();

    public class a extends c.AbstractC0069c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19583b = -1;

        public a() {
        }

        @Override // N0.c.AbstractC0069c
        public final int a(int i10, @NonNull View view) {
            int width;
            int width2;
            int width3;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            boolean z10 = view.getLayoutDirection() == 1;
            int i11 = SwipeDismissBehavior.this.f19577e;
            if (i11 == 0) {
                if (z10) {
                    width = this.f19582a - view.getWidth();
                    width2 = this.f19582a;
                } else {
                    width = this.f19582a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i11 != 1) {
                width = this.f19582a - view.getWidth();
                width2 = view.getWidth() + this.f19582a;
            } else if (z10) {
                width = this.f19582a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f19582a - view.getWidth();
                width2 = this.f19582a;
            }
            return Math.min(Math.max(width, i10), width2);
        }

        @Override // N0.c.AbstractC0069c
        public final int b(int i10, @NonNull View view) {
            return view.getTop();
        }

        @Override // N0.c.AbstractC0069c
        public final int c(@NonNull View view) {
            return view.getWidth();
        }

        @Override // N0.c.AbstractC0069c
        public final void e(int i10, @NonNull View view) {
            this.f19583b = i10;
            this.f19582a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
                swipeDismissBehavior.f19576d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                swipeDismissBehavior.f19576d = false;
            }
        }

        @Override // N0.c.AbstractC0069c
        public final void f(int i10) {
            e eVar = SwipeDismissBehavior.this.f19574b;
            if (eVar != null) {
                BaseTransientBottomBar baseTransientBottomBar = eVar.f20303a;
                if (i10 == 0) {
                    g.a().c(baseTransientBottomBar.f20276s);
                } else if (i10 == 1 || i10 == 2) {
                    g.a().b(baseTransientBottomBar.f20276s);
                }
            }
        }

        @Override // N0.c.AbstractC0069c
        public final void g(@NonNull View view, int i10, int i11) {
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f10 = width * swipeDismissBehavior.f19579g;
            float width2 = view.getWidth() * swipeDismissBehavior.f19580h;
            float fAbs = Math.abs(i10 - this.f19582a);
            if (fAbs <= f10) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f10) / (width2 - f10))), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0052  */
        /* JADX WARN: Code duplicated, block: B:29:0x0056  */
        /* JADX WARN: Code duplicated, block: B:32:0x005f  */
        /* JADX WARN: Code duplicated, block: B:33:0x0061  */
        /* JADX WARN: Code duplicated, block: B:34:0x0066  */
        @Override // N0.c.AbstractC0069c
        public final void h(@NonNull View view, float f10, float f11) {
            int i10;
            int left;
            int i11;
            e eVar;
            this.f19583b = -1;
            int width = view.getWidth();
            boolean z10 = true;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            if (f10 != 0.0f) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                boolean z11 = view.getLayoutDirection() == 1;
                int i12 = swipeDismissBehavior.f19577e;
                if (i12 != 2 && (i12 != 0 ? i12 != 1 || (!z11 ? f10 < 0.0f : f10 > 0.0f) : !z11 ? f10 > 0.0f : f10 < 0.0f)) {
                    i10 = this.f19582a;
                    z10 = false;
                } else if (f10 >= 0.0f) {
                    left = view.getLeft();
                    i11 = this.f19582a;
                    if (left < i11) {
                        i10 = this.f19582a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f19582a - width;
                }
            } else {
                if (Math.abs(view.getLeft() - this.f19582a) < Math.round(view.getWidth() * swipeDismissBehavior.f19578f)) {
                    i10 = this.f19582a;
                    z10 = false;
                } else if (f10 >= 0.0f) {
                    left = view.getLeft();
                    i11 = this.f19582a;
                    if (left < i11) {
                        i10 = this.f19582a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f19582a - width;
                }
            }
            if (swipeDismissBehavior.f19573a.q(i10, view.getTop())) {
                b bVar = new b(view, z10);
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                view.postOnAnimation(bVar);
            } else {
                if (!z10 || (eVar = swipeDismissBehavior.f19574b) == null) {
                    return;
                }
                eVar.a(view);
            }
        }

        @Override // N0.c.AbstractC0069c
        public final boolean i(int i10, View view) {
            int i11 = this.f19583b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.w(view);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f19585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f19586b;

        public b(View view, boolean z10) {
            this.f19585a = view;
            this.f19586b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            c cVar = swipeDismissBehavior.f19573a;
            View view = this.f19585a;
            if (cVar != null && cVar.f()) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                view.postOnAnimation(this);
            } else {
                if (!this.f19586b || (eVar = swipeDismissBehavior.f19574b) == null) {
                    return;
                }
                eVar.a(view);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        boolean zP = this.f19575c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zP = coordinatorLayout.p(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f19575c = zP;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f19575c = false;
        }
        if (!zP) {
            return false;
        }
        if (this.f19573a == null) {
            this.f19573a = c.g(coordinatorLayout, this.f19581i);
        }
        return !this.f19576d && this.f19573a.r(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (v10.getImportantForAccessibility() == 0) {
            v10.setImportantForAccessibility(1);
            L.k(1048576, v10);
            L.h(0, v10);
            if (w(v10)) {
                L.l(v10, h.a.f1950j, new p054d6.b(this));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean v(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (this.f19573a == null) {
            return false;
        }
        if (this.f19576d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f19573a.l(motionEvent);
        return true;
    }

    public boolean w(@NonNull View view) {
        return true;
    }
}
