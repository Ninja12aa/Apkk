package androidx.fragment.app;

import B2.v;
import U.B;
import U.L;
import U.q0;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import k0.AbstractC0903a;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0923F;
import l0.C0930M;
import l0.C0937U;
import l0.C0939W;
import l0.C0942a;
import l0.C0967z;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f9032a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9033b;

    /* renamed from: c, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f9034c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9035d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        String str;
        k.f(context, "context");
        this.f9032a = new ArrayList();
        this.f9033b = new ArrayList();
        this.f9035d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0903a.f13663b, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    public final void a(View view) {
        if (this.f9033b.contains(view)) {
            this.f9032a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i9, ViewGroup.LayoutParams layoutParams) {
        k.f(child, "child");
        Object tag = child.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof AbstractComponentCallbacksC0965x ? (AbstractComponentCallbacksC0965x) tag : null) != null) {
            super.addView(child, i9, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        q0 q0Var;
        k.f(insets, "insets");
        q0 g2 = q0.g(null, insets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f9034c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, insets);
            k.e(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            q0Var = q0.g(null, onApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = L.f6624a;
            WindowInsets f9 = g2.f();
            if (f9 != null) {
                WindowInsets b9 = B.b(this, f9);
                if (!b9.equals(f9)) {
                    g2 = q0.g(this, b9);
                }
            }
            q0Var = g2;
        }
        if (!q0Var.f6712a.m()) {
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                L.b(getChildAt(i9), q0Var);
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        if (this.f9035d) {
            Iterator it = this.f9032a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j9) {
        k.f(canvas, "canvas");
        k.f(child, "child");
        if (this.f9035d) {
            ArrayList arrayList = this.f9032a;
            if (!arrayList.isEmpty() && arrayList.contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j9);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        k.f(view, "view");
        this.f9033b.remove(view);
        if (this.f9032a.remove(view)) {
            this.f9035d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends AbstractComponentCallbacksC0965x> F getFragment() {
        AbstractActivityC0918A abstractActivityC0918A;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x;
        C0930M p9;
        View view = this;
        while (true) {
            abstractActivityC0918A = null;
            if (view == null) {
                abstractComponentCallbacksC0965x = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            abstractComponentCallbacksC0965x = tag instanceof AbstractComponentCallbacksC0965x ? (AbstractComponentCallbacksC0965x) tag : null;
            if (abstractComponentCallbacksC0965x != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (abstractComponentCallbacksC0965x == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof AbstractActivityC0918A) {
                    abstractActivityC0918A = (AbstractActivityC0918A) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (abstractActivityC0918A == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            p9 = abstractActivityC0918A.p();
        } else {
            if (!abstractComponentCallbacksC0965x.x()) {
                throw new IllegalStateException("The Fragment " + abstractComponentCallbacksC0965x + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            p9 = abstractComponentCallbacksC0965x.p();
        }
        return (F) p9.B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets insets) {
        k.f(insets, "insets");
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
                k.e(view, "view");
                a(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        k.f(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i9) {
        View view = getChildAt(i9);
        k.e(view, "view");
        a(view);
        super.removeViewAt(i9);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        k.f(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i9, int i10) {
        int i11 = i9 + i10;
        for (int i12 = i9; i12 < i11; i12++) {
            View view = getChildAt(i12);
            k.e(view, "view");
            a(view);
        }
        super.removeViews(i9, i10);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i9, int i10) {
        int i11 = i9 + i10;
        for (int i12 = i9; i12 < i11; i12++) {
            View view = getChildAt(i12);
            k.e(view, "view");
            a(view);
        }
        super.removeViewsInLayout(i9, i10);
    }

    public final void setDrawDisappearingViewsLast(boolean z8) {
        this.f9035d = z8;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f9034c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        k.f(view, "view");
        if (view.getParent() == this) {
            this.f9033b.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attrs, C0930M fm) {
        super(context, attrs);
        View view;
        k.f(context, "context");
        k.f(attrs, "attrs");
        k.f(fm, "fm");
        this.f9032a = new ArrayList();
        this.f9033b = new ArrayList();
        this.f9035d = true;
        String classAttribute = attrs.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, AbstractC0903a.f13663b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        AbstractComponentCallbacksC0965x B8 = fm.B(id);
        if (classAttribute != null && B8 == null) {
            if (id == -1) {
                throw new IllegalStateException(v.k("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : StringUtils.EMPTY));
            }
            C0923F G8 = fm.G();
            context.getClassLoader();
            AbstractComponentCallbacksC0965x a2 = G8.a(classAttribute);
            k.e(a2, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            a2.f13975K = id;
            a2.f13976L = id;
            a2.f13977M = string;
            a2.f13971G = fm;
            C0967z c0967z = fm.f13790w;
            a2.f13972H = c0967z;
            a2.f13982S = true;
            if ((c0967z == null ? null : c0967z.f14013b) != null) {
                a2.f13982S = true;
            }
            C0942a c0942a = new C0942a(fm);
            c0942a.f13866o = true;
            a2.f13983T = this;
            a2.f13967C = true;
            c0942a.f(getId(), a2, string, 1);
            if (!c0942a.f13860g) {
                C0930M c0930m = c0942a.f13868q;
                if (c0930m.f13790w != null && !c0930m.f13764J) {
                    c0930m.y(true);
                    C0942a c0942a2 = c0930m.f13777h;
                    if (c0942a2 != null) {
                        c0942a2.f13869r = false;
                        c0942a2.d();
                        if (C0930M.J(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + c0930m.f13777h + " as part of execSingleAction for action " + c0942a);
                        }
                        c0930m.f13777h.e(false, false);
                        c0930m.f13777h.a(c0930m.f13766L, c0930m.f13767M);
                        Iterator it = c0930m.f13777h.f13854a.iterator();
                        while (it.hasNext()) {
                            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0939W) it.next()).f13837b;
                            if (abstractComponentCallbacksC0965x != null) {
                                abstractComponentCallbacksC0965x.f14010z = false;
                            }
                        }
                        c0930m.f13777h = null;
                    }
                    c0942a.a(c0930m.f13766L, c0930m.f13767M);
                    c0930m.f13771b = true;
                    try {
                        c0930m.V(c0930m.f13766L, c0930m.f13767M);
                        c0930m.d();
                        c0930m.g0();
                        if (c0930m.f13765K) {
                            c0930m.f13765K = false;
                            c0930m.e0();
                        }
                        ((HashMap) c0930m.f13772c.f13833b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        c0930m.d();
                        throw th;
                    }
                }
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        Iterator it2 = fm.f13772c.k().iterator();
        while (it2.hasNext()) {
            C0937U c0937u = (C0937U) it2.next();
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
            if (abstractComponentCallbacksC0965x2.f13976L == getId() && (view = abstractComponentCallbacksC0965x2.f13984U) != null && view.getParent() == null) {
                abstractComponentCallbacksC0965x2.f13983T = this;
                c0937u.b();
                c0937u.k();
            }
        }
    }
}
