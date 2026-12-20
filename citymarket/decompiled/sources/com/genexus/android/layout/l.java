package com.genexus.android.layout;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.WindowInsets;
import k3.g0;

/* loaded from: classes.dex */
public final class l extends GxLayout implements o {

    /* renamed from: n, reason: collision with root package name */
    private k3.v f7710n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7711o;

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final int G(boolean z10) {
        return z10 ? 32 : 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets H(View view, int i10, View view2, WindowInsets windowInsets) {
        int navigationBars;
        Insets insets;
        int ime;
        Insets insets2;
        int i11;
        int i12;
        aa.k.f(windowInsets, "insets");
        navigationBars = WindowInsets.Type.navigationBars();
        insets = windowInsets.getInsets(navigationBars);
        aa.k.e(insets, "insets.getInsets(WindowI…ts.Type.navigationBars())");
        ime = WindowInsets.Type.ime();
        insets2 = windowInsets.getInsets(ime);
        aa.k.e(insets2, "insets.getInsets(WindowInsets.Type.ime())");
        i11 = insets.bottom;
        i12 = insets2.bottom;
        view.setPadding(0, i10, 0, i11 + i12);
        return windowInsets;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (ha.q.z(r1, "GxSoftInputAdjustPan", true) != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void setContentSizeChange(k3.v vVar) {
        Activity activity = null;
        if ((vVar != null ? vVar.s() : null) == null) {
            return;
        }
        boolean z10 = true;
        if (!p3.e.h(vVar)) {
            if (p3.e.f(vVar)) {
                String name = vVar.r().getName();
                aa.k.e(name, "layout.table.name");
            }
            if (!p3.e.g(vVar)) {
                return;
            } else {
                z10 = false;
            }
        }
        Context context = getContext();
        Activity activity2 = context instanceof Activity ? (Activity) context : null;
        if (activity2 == null) {
            Context context2 = getContext();
            ContextThemeWrapper contextThemeWrapper = context2 instanceof ContextThemeWrapper ? (ContextThemeWrapper) context2 : null;
            if (contextThemeWrapper != null) {
                Context baseContext = contextThemeWrapper.getBaseContext();
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                }
            }
            if (activity == null) {
                return;
            } else {
                activity2 = activity;
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            activity2.getWindow().setDecorFitsSystemWindows(z10);
            if (!z10) {
                final int n10 = y2.a.n(activity2);
                final View findViewById = activity2.findViewById(R.id.content);
                setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.genexus.android.layout.k
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        WindowInsets H;
                        H = l.H(findViewById, n10, view, windowInsets);
                        return H;
                    }
                });
            }
        }
        activity2.getWindow().setSoftInputMode(G(z10));
    }

    @Override // com.genexus.android.layout.o
    public void f() {
        if (!(!this.f7711o)) {
            throw new IllegalStateException("GxRootLayout.afterExpandLayout() should not be called twice.".toString());
        }
        this.f7711o = true;
    }

    @Override // com.genexus.android.layout.o
    public View getFirstChild() {
        View childAt = getChildAt(0);
        aa.k.e(childAt, "getChildAt(0)");
        return childAt;
    }

    @Override // com.genexus.android.layout.GxLayout, com.genexus.android.layout.n
    public void n(d5.c cVar, g0 g0Var) {
        aa.k.f(cVar, "coordinator");
        aa.k.f(g0Var, "table");
        if (!g0Var.f2()) {
            throw new IllegalArgumentException("GxRootLayout should only be used for the root table of a layout.".toString());
        }
        super.n(cVar, g0Var);
        k3.v p12 = g0Var.p1();
        this.f7710n = p12;
        setContentSizeChange(p12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (ha.q.z(r0, "GxAutoMeasure", true) != false) goto L8;
     */
    @Override // com.genexus.android.layout.GxLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i10, int i11) {
        k3.v vVar = this.f7710n;
        if (vVar != null) {
            if (!p3.e.g(vVar)) {
                String name = vVar.r().getName();
                aa.k.e(name, "it.table.name");
            }
            x(i11);
        }
        super.onMeasure(i10, i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, k3.v vVar, d5.c cVar) {
        super(context, vVar.r(), cVar);
        aa.k.f(vVar, "layout");
    }
}
