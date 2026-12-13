package k;

import U.InterfaceC0289n;
import U.L;
import U.Z;
import U.a0;
import U.b0;
import U.c0;
import U.d0;
import U.e0;
import U.q0;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.linn.datcel.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import q.i1;
import q.j1;

/* loaded from: classes.dex */
public final class o implements InterfaceC0289n, p.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f13582a;

    public /* synthetic */ o(x xVar) {
        this.f13582a = xVar;
    }

    @Override // p.w
    public void a(p.l lVar, boolean z8) {
        w wVar;
        p.l k2 = lVar.k();
        int i9 = 0;
        boolean z9 = k2 != lVar;
        if (z9) {
            lVar = k2;
        }
        x xVar = this.f13582a;
        w[] wVarArr = xVar.f13634Y;
        int length = wVarArr != null ? wVarArr.length : 0;
        while (true) {
            if (i9 < length) {
                wVar = wVarArr[i9];
                if (wVar != null && wVar.f13601h == lVar) {
                    break;
                } else {
                    i9++;
                }
            } else {
                wVar = null;
                break;
            }
        }
        if (wVar != null) {
            if (!z9) {
                xVar.r(wVar, z8);
            } else {
                xVar.p(wVar.f13594a, wVar, k2);
                xVar.r(wVar, true);
            }
        }
    }

    @Override // U.InterfaceC0289n
    public q0 i(View view, q0 q0Var) {
        int i9;
        boolean z8;
        q0 q0Var2;
        boolean z9;
        int d4 = q0Var.d();
        x xVar = this.f13582a;
        xVar.getClass();
        int d7 = q0Var.d();
        ActionBarContextView actionBarContextView = xVar.f13619I;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i9 = 0;
            z8 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xVar.f13619I.getLayoutParams();
            if (xVar.f13619I.isShown()) {
                if (xVar.f13650p0 == null) {
                    xVar.f13650p0 = new Rect();
                    xVar.f13651q0 = new Rect();
                }
                Rect rect = xVar.f13650p0;
                Rect rect2 = xVar.f13651q0;
                rect.set(q0Var.b(), q0Var.d(), q0Var.c(), q0Var.a());
                ViewGroup viewGroup = xVar.f13624N;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z10 = j1.f15300a;
                    i1.a(viewGroup, rect, rect2);
                } else {
                    if (!j1.f15300a) {
                        j1.f15300a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            j1.f15301b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                j1.f15301b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = j1.f15301b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e9) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e9);
                        }
                    }
                }
                int i10 = rect.top;
                int i11 = rect.left;
                int i12 = rect.right;
                ViewGroup viewGroup2 = xVar.f13624N;
                WeakHashMap weakHashMap = L.f6624a;
                q0 a2 = U.E.a(viewGroup2);
                int b9 = a2 == null ? 0 : a2.b();
                int c3 = a2 == null ? 0 : a2.c();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z9 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z9 = true;
                }
                Context context = xVar.f13656x;
                if (i10 <= 0 || xVar.P != null) {
                    View view2 = xVar.P;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != b9 || marginLayoutParams2.rightMargin != c3) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = b9;
                            marginLayoutParams2.rightMargin = c3;
                            xVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    xVar.P = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b9;
                    layoutParams.rightMargin = c3;
                    xVar.f13624N.addView(xVar.P, -1, layoutParams);
                }
                View view4 = xVar.P;
                r11 = view4 != null;
                if (r11 && view4.getVisibility() != 0) {
                    View view5 = xVar.P;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!xVar.f13630U && r11) {
                    d7 = 0;
                }
                z8 = r11;
                r11 = z9;
                i9 = 0;
            } else {
                i9 = 0;
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z8 = false;
                } else {
                    z8 = false;
                    r11 = false;
                }
            }
            if (r11) {
                xVar.f13619I.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = xVar.P;
        if (view6 != null) {
            view6.setVisibility(z8 ? i9 : 8);
        }
        if (d4 != d7) {
            int b10 = q0Var.b();
            int c9 = q0Var.c();
            int a4 = q0Var.a();
            int i15 = Build.VERSION.SDK_INT;
            e0 d0Var = i15 >= 34 ? new d0(q0Var) : i15 >= 31 ? new c0(q0Var) : i15 >= 30 ? new b0(q0Var) : i15 >= 29 ? new a0(q0Var) : new Z(q0Var);
            d0Var.g(L.c.b(b10, d7, c9, a4));
            q0Var2 = d0Var.b();
        } else {
            q0Var2 = q0Var;
        }
        WeakHashMap weakHashMap2 = L.f6624a;
        WindowInsets f9 = q0Var2.f();
        if (f9 == null) {
            return q0Var2;
        }
        WindowInsets b11 = U.B.b(view, f9);
        return !b11.equals(f9) ? q0.g(view, b11) : q0Var2;
    }

    @Override // p.w
    public boolean j(p.l lVar) {
        Window.Callback callback;
        if (lVar != lVar.k()) {
            return true;
        }
        x xVar = this.f13582a;
        if (!xVar.f13628S || (callback = xVar.f13657y.getCallback()) == null || xVar.d0) {
            return true;
        }
        callback.onMenuOpened(108, lVar);
        return true;
    }
}
