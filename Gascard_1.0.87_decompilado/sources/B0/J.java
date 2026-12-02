package B0;

import B.AbstractC0025m0;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.github.dart_lang.jni.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J extends FrameLayout {

    /* renamed from: H, reason: collision with root package name */
    public final ArrayList f414H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayList f415L;

    /* renamed from: M, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f416M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f417Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Context context, AttributeSet attributeSet, Y y2) {
        super(context, attributeSet);
        View view;
        H h6;
        String str;
        G5.i.f("context", context);
        G5.i.f("attrs", attributeSet);
        this.f414H = new ArrayList();
        this.f415L = new ArrayList();
        this.f417Q = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A0.a.f26b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        C C6 = y2.C(id);
        if (classAttribute != null && C6 == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                throw new IllegalStateException(AbstractC0025m0.D("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
            }
            Q H6 = y2.H();
            context.getClassLoader();
            C a6 = H6.a(classAttribute);
            G5.i.e("fm.fragmentFactory.insta…ontext.classLoader, name)", a6);
            a6.f383p0 = id;
            a6.f384q0 = id;
            a6.f385r0 = string;
            a6.f379l0 = y2;
            G g6 = y2.f475v;
            a6.f380m0 = g6;
            a6.f390x0 = true;
            if (g6 == null) {
                h6 = null;
            } else {
                h6 = g6.f399M;
            }
            if (h6 != null) {
                a6.f390x0 = true;
            }
            C0038a c0038a = new C0038a(y2);
            c0038a.f501o = true;
            a6.f391y0 = this;
            c0038a.e(getId(), a6, string);
            if (!c0038a.f494g) {
                Y y6 = c0038a.f502p;
                if (y6.f475v != null && !y6.f448I) {
                    y6.z(true);
                    c0038a.a(y6.f450K, y6.f451L);
                    y6.f456b = true;
                    try {
                        y6.U(y6.f450K, y6.f451L);
                        y6.d();
                        y6.f0();
                        y6.v();
                        ((HashMap) y6.f457c.f3285L).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        y6.d();
                        throw th;
                    }
                }
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        Iterator it = y2.f457c.s().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) it.next();
            C c6 = f0Var.f557c;
            if (c6.f384q0 == getId() && (view = c6.f392z0) != null && view.getParent() == null) {
                c6.f391y0 = this;
                f0Var.b();
            }
        }
    }

    public final void a(View view) {
        if (this.f415L.contains(view)) {
            this.f414H.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        C c6;
        G5.i.f("child", view);
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof C) {
            c6 = (C) tag;
        } else {
            c6 = null;
        }
        if (c6 != null) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        n0.T t6;
        G5.i.f("insets", windowInsets);
        n0.T c6 = n0.T.c(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f416M;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            G5.i.e("onApplyWindowInsetsListe…lyWindowInsets(v, insets)", onApplyWindowInsets);
            t6 = n0.T.c(null, onApplyWindowInsets);
        } else {
            Field field = n0.z.f12105a;
            WindowInsets b6 = c6.b();
            if (b6 != null) {
                WindowInsets b7 = n0.r.b(this, b6);
                if (!b7.equals(b6)) {
                    c6 = n0.T.c(this, b7);
                }
            }
            t6 = c6;
        }
        if (!t6.f12062a.l()) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                n0.z.a(getChildAt(i6), t6);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        G5.i.f("canvas", canvas);
        if (this.f417Q) {
            Iterator it = this.f414H.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        G5.i.f("canvas", canvas);
        G5.i.f("child", view);
        if (this.f417Q) {
            ArrayList arrayList = this.f414H;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        G5.i.f("view", view);
        this.f415L.remove(view);
        if (this.f414H.remove(view)) {
            this.f417Q = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends C> F getFragment() {
        H h6;
        C c6;
        Y j;
        View view = this;
        while (true) {
            h6 = null;
            if (view != null) {
                Object tag = view.getTag(R.id.fragment_container_view_tag);
                if (tag instanceof C) {
                    c6 = (C) tag;
                } else {
                    c6 = null;
                }
                if (c6 != null) {
                    break;
                }
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
            } else {
                c6 = null;
                break;
            }
        }
        if (c6 != null) {
            if (c6.t()) {
                j = c6.m();
            } else {
                throw new IllegalStateException("The Fragment " + c6 + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
        } else {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof H) {
                    h6 = (H) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (h6 != null) {
                j = h6.j();
            } else {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
        }
        return (F) j.C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        G5.i.f("insets", windowInsets);
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                View childAt = getChildAt(childCount);
                G5.i.e("view", childAt);
                a(childAt);
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        G5.i.f("view", view);
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i6) {
        View childAt = getChildAt(i6);
        G5.i.e("view", childAt);
        a(childAt);
        super.removeViewAt(i6);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        G5.i.f("view", view);
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i6, int i7) {
        int i8 = i6 + i7;
        for (int i9 = i6; i9 < i8; i9++) {
            View childAt = getChildAt(i9);
            G5.i.e("view", childAt);
            a(childAt);
        }
        super.removeViews(i6, i7);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i6, int i7) {
        int i8 = i6 + i7;
        for (int i9 = i6; i9 < i8; i9++) {
            View childAt = getChildAt(i9);
            G5.i.e("view", childAt);
            a(childAt);
        }
        super.removeViewsInLayout(i6, i7);
    }

    public final void setDrawDisappearingViewsLast(boolean z3) {
        this.f417Q = z3;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        G5.i.f("listener", onApplyWindowInsetsListener);
        this.f416M = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        G5.i.f("view", view);
        if (view.getParent() == this) {
            this.f415L.add(view);
        }
        super.startViewTransition(view);
    }
}
