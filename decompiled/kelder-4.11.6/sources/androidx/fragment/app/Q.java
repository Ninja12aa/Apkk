package androidx.fragment.app;

import B.AbstractC0020i;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import mx.kelder.R;

/* loaded from: classes.dex */
public final class Q extends FrameLayout {

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f5877S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f5878T;

    /* renamed from: U, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f5879U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f5880V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Context context, AttributeSet attrs, j0 fm) {
        super(context, attrs);
        View view;
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(attrs, "attrs");
        kotlin.jvm.internal.l.f(fm, "fm");
        this.f5877S = new ArrayList();
        this.f5878T = new ArrayList();
        this.f5880V = true;
        String classAttribute = attrs.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, L0.a.f2330b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        H B6 = fm.B(id);
        if (classAttribute != null && B6 == null) {
            if (id == -1) {
                throw new IllegalStateException(AbstractC0020i.j("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING));
            }
            C0646b0 G5 = fm.G();
            context.getClassLoader();
            H instantiate = H.instantiate(G5.f5928a.f5990v.f5883T, classAttribute, null);
            kotlin.jvm.internal.l.e(instantiate, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            instantiate.mFragmentId = id;
            instantiate.mContainerId = id;
            instantiate.mTag = string;
            instantiate.mFragmentManager = fm;
            instantiate.mHost = fm.f5990v;
            instantiate.onInflate(context, attrs, (Bundle) null);
            C0643a c0643a = new C0643a(fm);
            c0643a.f5908o = true;
            instantiate.mContainer = this;
            c0643a.e(getId(), instantiate, string);
            if (c0643a.f5901g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            j0 j0Var = c0643a.f5909p;
            if (j0Var.f5990v != null && !j0Var.f5963I) {
                j0Var.y(true);
                c0643a.a(j0Var.f5965K, j0Var.f5966L);
                j0Var.f5971b = true;
                try {
                    j0Var.S(j0Var.f5965K, j0Var.f5966L);
                    j0Var.d();
                    j0Var.c0();
                    boolean z2 = j0Var.f5964J;
                    r0 r0Var = j0Var.f5972c;
                    if (z2) {
                        j0Var.f5964J = false;
                        Iterator it = r0Var.d().iterator();
                        while (it.hasNext()) {
                            q0 q0Var = (q0) it.next();
                            H h6 = q0Var.f6056c;
                            if (h6.mDeferStart) {
                                if (j0Var.f5971b) {
                                    j0Var.f5964J = true;
                                } else {
                                    h6.mDeferStart = false;
                                    q0Var.k();
                                }
                            }
                        }
                    }
                    r0Var.f6061b.values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    j0Var.d();
                    throw th;
                }
            }
        }
        Iterator it2 = fm.f5972c.d().iterator();
        while (it2.hasNext()) {
            q0 q0Var2 = (q0) it2.next();
            H h7 = q0Var2.f6056c;
            if (h7.mContainerId == getId() && (view = h7.mView) != null && view.getParent() == null) {
                h7.mContainer = this;
                q0Var2.b();
            }
        }
    }

    public final void a(View view) {
        if (this.f5878T.contains(view)) {
            this.f5877S.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i5, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.l.f(child, "child");
        Object tag = child.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof H ? (H) tag : null) != null) {
            super.addView(child, i5, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        w0.g0 g0Var;
        kotlin.jvm.internal.l.f(insets, "insets");
        w0.g0 c6 = w0.g0.c(insets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f5879U;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, insets);
            kotlin.jvm.internal.l.e(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            g0Var = w0.g0.c(onApplyWindowInsets, null);
        } else {
            Field field = w0.I.f12291a;
            WindowInsets b2 = c6.b();
            if (b2 != null && !b2.equals(b2)) {
                c6 = w0.g0.c(b2, this);
            }
            g0Var = c6;
        }
        if (!g0Var.f12346a.q()) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                w0.I.a(getChildAt(i5), g0Var);
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.l.f(canvas, "canvas");
        if (this.f5880V) {
            Iterator it = this.f5877S.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        kotlin.jvm.internal.l.f(canvas, "canvas");
        kotlin.jvm.internal.l.f(child, "child");
        if (this.f5880V) {
            ArrayList arrayList = this.f5877S;
            if (!arrayList.isEmpty() && arrayList.contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        kotlin.jvm.internal.l.f(view, "view");
        this.f5878T.remove(view);
        if (this.f5877S.remove(view)) {
            this.f5880V = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends H> F getFragment() {
        M m6;
        H h6;
        j0 supportFragmentManager;
        View view = this;
        while (true) {
            m6 = null;
            if (view == null) {
                h6 = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            h6 = tag instanceof H ? (H) tag : null;
            if (h6 != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (h6 == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof M) {
                    m6 = (M) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (m6 == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            supportFragmentManager = m6.getSupportFragmentManager();
        } else {
            if (!h6.isAdded()) {
                throw new IllegalStateException("The Fragment " + h6 + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            supportFragmentManager = h6.getChildFragmentManager();
        }
        return (F) supportFragmentManager.B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets insets) {
        kotlin.jvm.internal.l.f(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View view = getChildAt(childCount);
                kotlin.jvm.internal.l.e(view, "view");
                a(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        kotlin.jvm.internal.l.f(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i5) {
        View view = getChildAt(i5);
        kotlin.jvm.internal.l.e(view, "view");
        a(view);
        super.removeViewAt(i5);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        kotlin.jvm.internal.l.f(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i5, int i6) {
        int i7 = i5 + i6;
        for (int i8 = i5; i8 < i7; i8++) {
            View view = getChildAt(i8);
            kotlin.jvm.internal.l.e(view, "view");
            a(view);
        }
        super.removeViews(i5, i6);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i5, int i6) {
        int i7 = i5 + i6;
        for (int i8 = i5; i8 < i7; i8++) {
            View view = getChildAt(i8);
            kotlin.jvm.internal.l.e(view, "view");
            a(view);
        }
        super.removeViewsInLayout(i5, i6);
    }

    public final void setDrawDisappearingViewsLast(boolean z2) {
        this.f5880V = z2;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.f5879U = listener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        kotlin.jvm.internal.l.f(view, "view");
        if (view.getParent() == this) {
            this.f5878T.add(view);
        }
        super.startViewTransition(view);
    }
}
