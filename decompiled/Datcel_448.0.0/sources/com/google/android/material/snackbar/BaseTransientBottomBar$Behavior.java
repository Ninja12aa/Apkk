package com.google.android.material.snackbar;

import Y7.b;
import Y7.d;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import k4.c;

/* loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: h, reason: collision with root package name */
    public final b f10487h;

    public BaseTransientBottomBar$Behavior() {
        b bVar = new b(24);
        this.f10256e = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f10257f = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f10255d = 0;
        this.f10487h = bVar;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, G.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f10487h.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (d.f8098b == null) {
                    d.f8098b = new d();
                }
                synchronized (d.f8098b.f8099a) {
                }
            }
        } else if (coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (d.f8098b == null) {
                d.f8098b = new d();
            }
            synchronized (d.f8098b.f8099a) {
            }
        }
        return super.f(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean r(View view) {
        this.f10487h.getClass();
        return view instanceof c;
    }
}
