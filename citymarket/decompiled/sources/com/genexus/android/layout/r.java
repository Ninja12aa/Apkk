package com.genexus.android.layout;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.genexus.android.core.controls.GxButton;
import com.genexus.android.core.controls.GxImageViewStatic;
import com.genexus.android.core.controls.GxSectionLink;
import com.genexus.android.core.controls.GxTextBlockTextView;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.h1;
import com.genexus.android.core.controls.s0;
import com.genexus.android.core.controls.t0;
import com.genexus.android.core.controls.v0;
import com.google.common.net.HttpHeaders;
import e3.c0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import k3.e0;
import u3.g0;
import y3.i1;
import y3.s2;
import y3.t1;
import y3.v1;

/* loaded from: classes.dex */
public abstract class r {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.ViewGroup, com.genexus.android.core.controls.t0, com.google.android.material.textfield.TextInputLayout] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.genexus.android.core.controls.c1] */
    private static c1 a(Context context, d5.c cVar, k3.w wVar) {
        GxTextView gxTextView;
        boolean z10;
        boolean z11;
        GxTextView gxTextView2;
        KeyEvent.Callback d10 = s2.d(context, cVar, wVar, new ArrayList());
        if (d10 == null || !(d10 instanceof c1)) {
            GxTextView gxTextView3 = new GxTextView(context, wVar);
            gxTextView3.setGravity(wVar.Q0());
            gxTextView = gxTextView3;
            if (Build.VERSION.SDK_INT >= 26) {
                gxTextView3.setJustificationMode(wVar.m1());
                gxTextView = gxTextView3;
            }
        } else {
            gxTextView = ((c1) d10).getEditControl();
        }
        if (!"Float".equalsIgnoreCase(wVar.o1()) || (gxTextView instanceof EditText)) {
            boolean z12 = gxTextView instanceof com.genexus.android.core.controls.q;
            gxTextView2 = gxTextView;
            if (z12) {
                com.genexus.android.core.controls.q qVar = (com.genexus.android.core.controls.q) gxTextView;
                if (qVar.X() && qVar.e0()) {
                    z10 = true;
                    z11 = true;
                } else {
                    z10 = false;
                    z11 = false;
                }
                gxTextView2 = gxTextView;
                if ("Float".equalsIgnoreCase(wVar.o1()) || z10) {
                    ?? t0Var = new t0(context, qVar);
                    t0Var.addView(qVar, new LinearLayout.LayoutParams(-1, -1));
                    t0Var.setPasswordVisibilityToggleEnabled(z11);
                    t0Var.setHintEnabled("Float".equalsIgnoreCase(wVar.o1()));
                    gxTextView2 = t0Var;
                    if (z11) {
                        qVar.setTypeface(Typeface.DEFAULT);
                        gxTextView2 = t0Var;
                    }
                }
            }
        } else {
            wVar.J1("Top");
            gxTextView2 = gxTextView;
        }
        return gxTextView2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, com.genexus.android.core.controls.a0] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.widget.TextView, com.genexus.android.core.controls.GxTextView] */
    private static c1 b(Context context, d5.c cVar, k3.w wVar, short s10) {
        char c10;
        com.genexus.android.core.controls.j jVar;
        m4.k kVar;
        c1 viewControl;
        if ("Float".equalsIgnoreCase(wVar.o1())) {
            wVar.J1("Top");
        }
        c1 c11 = s2.c(context, cVar, wVar);
        if (c11 != null) {
            viewControl = c11.getViewControl();
            if (viewControl != c11 && (viewControl instanceof GxTextView)) {
                ((GxTextView) viewControl).setGravity(wVar.Q0());
            }
            if (s10 != 1 || viewControl == null || !viewControl.getClass().getSimpleName().equals("RatingControl")) {
                return viewControl;
            }
            try {
                viewControl.getClass().getDeclaredMethod("prepareForList", new Class[0]).invoke(viewControl, new Object[0]);
                return viewControl;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return viewControl;
            }
        }
        String X0 = wVar.X0();
        X0.hashCode();
        switch (X0.hashCode()) {
            case -2102751365:
                if (X0.equals("AudioView")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -1941502433:
                if (X0.equals("PhotoEditor")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case -1406842887:
                if (X0.equals("WebView")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -957993568:
                if (X0.equals("VideoView")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                com.genexus.android.core.controls.j jVar2 = new com.genexus.android.core.controls.j(context, wVar);
                jVar2.setGravity(wVar.Q0());
                jVar = jVar2;
                break;
            case 1:
                ?? a0Var = new com.genexus.android.core.controls.a0(context, wVar);
                a0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                jVar = a0Var;
                break;
            case 2:
                boolean equalsIgnoreCase = (wVar.d1() != null ? wVar.d1().c() : "").equalsIgnoreCase("GeneXus.Html");
                v0 v0Var = new v0(context, cVar, wVar);
                v0Var.setMode(equalsIgnoreCase);
                if (s10 == 1) {
                    v0Var.setEnabled(false);
                    v0Var.setClickable(false);
                    v0Var.setLongClickable(false);
                    v0Var.setFocusable(false);
                    v0Var.setFocusableInTouchMode(false);
                }
                if (equalsIgnoreCase) {
                    v0Var.setBackgroundColor(androidx.core.content.a.getColor(context, R.color.transparent));
                }
                break;
            case 3:
                kVar = new m4.k(context, cVar, wVar);
                break;
            default:
                ?? gxTextView = new GxTextView(context, cVar, wVar);
                gxTextView.setGravity(wVar.Q0());
                if (Build.VERSION.SDK_INT >= 26) {
                    gxTextView.setJustificationMode(wVar.m1());
                }
                kVar = gxTextView;
                if (g0.f34456a.j()) {
                    g0.f34465j.b("text block default align right in RTL " + wVar.getName());
                    gxTextView.setGravity(wVar.R0());
                    kVar = gxTextView;
                }
                break;
        }
        return viewControl;
    }

    private static View c(Context context, d5.c cVar, k3.w wVar, short s10, short s11) {
        ImageView imageView;
        if (wVar.b1() == null) {
            return new GxTextView(context, wVar);
        }
        boolean u12 = wVar.u1(s10, s11);
        c1 b10 = u12 ? b(context, cVar, wVar, s10) : a(context, cVar, wVar);
        ImageView d10 = (!u12 || (s10 == 1 && !wVar.P0())) ? null : d(context, wVar, b10);
        if (!wVar.x1(s10, s11) || (b10 instanceof com.genexus.android.core.controls.g)) {
            imageView = null;
        } else {
            imageView = new ImageView(context);
            y4.c.e(imageView);
        }
        return new com.genexus.android.core.controls.d(context, cVar, wVar, new GxTextView(context, (k3.w) null), (View) b10, d10 != null ? d10 : imageView != null ? imageView : null, u12);
    }

    private static ImageView d(Context context, k3.w wVar, c1 c1Var) {
        e3.r d12 = wVar.d1();
        if (wVar.j1() != null && wVar.P0()) {
            ImageView imageView = new ImageView(context);
            imageView.setPadding(0, 0, g0.f34458c.f(8), 0);
            y4.c.d(imageView);
            return imageView;
        }
        if (d12 != null && d12.a().size() > 0 && !(c1Var instanceof h1)) {
            for (String str : d12.a()) {
                if (t1.s(str)) {
                    ImageView imageView2 = new ImageView(context);
                    y4.c.b(imageView2, str);
                    return imageView2;
                }
            }
        }
        return null;
    }

    public static o e(Context context, k3.v vVar, d5.c cVar) {
        return vVar == null ? new l(context, null) : (vVar.r().e2() && g0.f34456a.c().c("RootFlex")) ? (o) g0.f34456a.c().a("RootFlex", new Object[]{context, vVar, cVar}) : new l(context, vVar, cVar);
    }

    public static View f(Context context, d5.c cVar, k3.w wVar, short s10, short s11) {
        View g10 = g(context, cVar, wVar, s10, s11);
        k(g10, wVar, true);
        l(wVar, g10);
        i(g10, wVar);
        j(g10, wVar, s10, s11);
        return g10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v17, types: [u3.m] */
    /* JADX WARN: Type inference failed for: r7v13, types: [com.genexus.android.core.controls.GxImageViewStatic, g4.k] */
    private static View g(Context context, d5.c cVar, k3.w wVar, short s10, short s11) {
        View bVar;
        l4.a aVar;
        Object obj;
        String type = wVar.getType();
        if (wVar instanceof k3.t) {
            return new GxButton(context, cVar, (k3.t) wVar);
        }
        if (!type.equalsIgnoreCase("Data")) {
            if (type.equalsIgnoreCase("Group")) {
                return new com.genexus.android.core.controls.x(context, cVar, (k3.o) wVar);
            }
            if (type.equalsIgnoreCase("Image")) {
                String g10 = l3.i.g(wVar.k("@image"));
                ?? gxImageViewStatic = new GxImageViewStatic(context, cVar, wVar);
                g0.f34462g.j(context, gxImageViewStatic, g10);
                aVar = gxImageViewStatic;
            } else {
                if (!type.equalsIgnoreCase("uc")) {
                    if (type.equalsIgnoreCase("Tab")) {
                        l4.a aVar2 = new l4.a(context, cVar, (e0) wVar);
                        aVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                        return aVar2;
                    }
                    if (type.equalsIgnoreCase("Table")) {
                        if (h(wVar)) {
                            s0 s0Var = new s0(context);
                            s0Var.setGravity(wVar.Q0());
                            f4.a.a();
                            return s0Var;
                        }
                        k3.g0 g0Var = (k3.g0) wVar;
                        if (g0Var.e2() && g0.f34456a.c().c("Flex")) {
                            obj = g0.f34456a.c().a("Flex", new Object[]{context, wVar, cVar});
                        } else {
                            bVar = new GxLayout(context, g0Var, cVar);
                        }
                    } else {
                        if (type.equalsIgnoreCase("TextBlock")) {
                            GxTextBlockTextView gxTextBlockTextView = new GxTextBlockTextView(context, wVar);
                            gxTextBlockTextView.setCaption(wVar.getCaption());
                            gxTextBlockTextView.setGravity(wVar.Q0());
                            if (Build.VERSION.SDK_INT >= 26) {
                                gxTextBlockTextView.setJustificationMode(wVar.m1());
                            }
                            if (!g0.f34456a.j()) {
                                return gxTextBlockTextView;
                            }
                            g0.f34465j.b("text block align right in RTL " + wVar.getName());
                            gxTextBlockTextView.setGravity(wVar.R0());
                            return gxTextBlockTextView;
                        }
                        if (type.equalsIgnoreCase("Grid")) {
                            return new s4.h(context, cVar, (k3.n) wVar);
                        }
                        if (type.equalsIgnoreCase("Component")) {
                            return new s4.b(context, (k3.k) wVar);
                        }
                        if (type.equalsIgnoreCase("OneContent")) {
                            k3.l lVar = (k3.l) wVar;
                            if (!lVar.P1().equalsIgnoreCase(HttpHeaders.LINK)) {
                                return new s4.b(context, lVar);
                            }
                            GxSectionLink gxSectionLink = (GxSectionLink) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i2.u.f29150t, (ViewGroup) null);
                            gxSectionLink.setDefinition(lVar);
                            return gxSectionLink;
                        }
                        if (!type.equalsIgnoreCase("AllContent")) {
                            throw new IllegalArgumentException("Unknown layout item type: " + type);
                        }
                        if (wVar instanceof k3.i) {
                            ((k3.i) wVar).M1(s11);
                        }
                        c0 o10 = wVar.p1().o();
                        if (!(o10 instanceof e3.t)) {
                            throw new IllegalArgumentException("DataView is not an instance of DetailDefinition.");
                        }
                        List b10 = i1.b((e3.t) o10, s11);
                        if (b10.size() == 1) {
                            bVar = new s4.b(context, i1.a(wVar.p1(), wVar.s1(), b10));
                        } else {
                            e0 e10 = i1.e(wVar.p1(), wVar.s1(), b10);
                            l4.a aVar3 = new l4.a(context, cVar, e10);
                            k3.j jVar = (k3.j) wVar.s1();
                            e10.A(jVar.O1(), jVar.M1());
                            aVar = aVar3;
                        }
                    }
                    return bVar;
                }
                obj = j5.v.c(context, cVar, wVar);
            }
            return aVar;
        }
        c1 c1Var = (c1) c(context, cVar, wVar, s10, s11);
        c1Var.setGxTag(wVar.Y0());
        obj = c1Var;
        return (View) obj;
    }

    public static boolean h(k3.w wVar) {
        return wVar.getType().equalsIgnoreCase("Table") && wVar.getName().equalsIgnoreCase("GoogleAdsControl");
    }

    private static void i(View view, k3.w wVar) {
        if (!(view instanceof com.genexus.android.core.controls.d)) {
            view.setTag(wVar.getName());
        }
        view.setVisibility(wVar.A1() ? 0 : 4);
        if (wVar.y1()) {
            return;
        }
        view.setEnabled(wVar.y1());
    }

    private static void j(View view, k3.w wVar, short s10, short s11) {
        n3.c t12 = wVar.t1(s10, s11);
        if (t12 != null) {
            v1.e(view, t12);
        }
    }

    public static void k(View view, k3.w wVar, boolean z10) {
        View gridView;
        view.setTag(s.f7720a, wVar);
        if (z10) {
            view.setTag(s.f7723d, Boolean.TRUE);
        }
        if (view instanceof com.genexus.android.core.controls.d) {
            gridView = ((com.genexus.android.core.controls.d) view).getAttribute();
        } else if (!(view instanceof s4.h)) {
            return;
        } else {
            gridView = ((s4.h) view).getGridView();
        }
        k(gridView, wVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void l(k3.w wVar, View view) {
        p3.j themeClass = wVar.getThemeClass();
        if (!(view instanceof g1) || themeClass == null) {
            return;
        }
        m.b((g1) view, themeClass);
    }
}
