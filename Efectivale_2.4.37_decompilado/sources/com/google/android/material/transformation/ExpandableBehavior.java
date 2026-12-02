package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.expandable.ExpandableWidget;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.b {

    /* renamed from: a, reason: collision with root package name */
    private int f10215a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f10216b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f10217e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ExpandableWidget f10218f;

        a(View view, int i6, ExpandableWidget expandableWidget) {
            this.f10216b = view;
            this.f10217e = i6;
            this.f10218f = expandableWidget;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f10216b.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f10215a == this.f10217e) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                ExpandableWidget expandableWidget = this.f10218f;
                expandableBehavior.H((View) expandableWidget, this.f10216b, expandableWidget.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f10215a = 0;
    }

    private boolean F(boolean z6) {
        if (z6) {
            int i6 = this.f10215a;
            if (i6 != 0 && i6 != 2) {
                return false;
            }
            return true;
        }
        if (this.f10215a != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected ExpandableWidget G(CoordinatorLayout coordinatorLayout, View view) {
        List s6 = coordinatorLayout.s(view);
        int size = s6.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = (View) s6.get(i6);
            if (e(coordinatorLayout, view, view2)) {
                return (ExpandableWidget) view2;
            }
        }
        return null;
    }

    protected abstract boolean H(View view, View view2, boolean z6, boolean z7);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public abstract boolean e(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i6;
        ExpandableWidget expandableWidget = (ExpandableWidget) view2;
        if (F(expandableWidget.a())) {
            if (expandableWidget.a()) {
                i6 = 1;
            } else {
                i6 = 2;
            }
            this.f10215a = i6;
            return H((View) expandableWidget, view, expandableWidget.a(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        ExpandableWidget G;
        int i7;
        if (!ViewCompat.U(view) && (G = G(coordinatorLayout, view)) != null && F(G.a())) {
            if (G.a()) {
                i7 = 1;
            } else {
                i7 = 2;
            }
            this.f10215a = i7;
            view.getViewTreeObserver().addOnPreDrawListener(new a(view, i7, G));
            return false;
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10215a = 0;
    }
}
