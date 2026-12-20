package y3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class s2 {

    /* renamed from: a, reason: collision with root package name */
    private static final HashMap f36332a;

    /* renamed from: b, reason: collision with root package name */
    private static final Set f36333b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f36332a = linkedHashMap;
        linkedHashMap.put("DateBox", com.genexus.android.core.controls.n.class);
        linkedHashMap.put("EmailTextBox", com.genexus.android.core.controls.r.class);
        linkedHashMap.put("PhoneNumericTextBox", com.genexus.android.core.controls.t.class);
        linkedHashMap.put("EnumCombo", com.genexus.android.core.controls.u.class);
        linkedHashMap.put("NumericTextBox", com.genexus.android.core.controls.s.class);
        linkedHashMap.put("PhotoEditor", k4.a.class);
        linkedHashMap.put("VideoView", k4.a.class);
        linkedHashMap.put("AudioView", k4.a.class);
        f36333b = x3.v.g("Edit", "Image");
    }

    public static void a(String str, Class cls) {
        f36332a.put(str, cls);
    }

    private static com.genexus.android.core.controls.c1 b(Context context, d5.c cVar, k3.w wVar, String str) {
        Class<?> cls = (Class) f36332a.get(str);
        if (str.equals("PhotoEditor") && wVar.W0().R("@EnableZoom")) {
            try {
                cls = Class.forName("com.genexus.coreusercontrols.image.GxAdvancedImage");
            } catch (ClassNotFoundException unused) {
            }
        }
        return (com.genexus.android.core.controls.c1) j5.v.d(cls, context, cVar, wVar);
    }

    public static com.genexus.android.core.controls.c1 c(Context context, d5.c cVar, k3.w wVar) {
        if (wVar.W0() == null) {
            return null;
        }
        if (f36333b.contains(wVar.W0().N0())) {
            return null;
        }
        return (com.genexus.android.core.controls.c1) n5.d.a(com.genexus.android.core.controls.c1.class, j5.v.c(context, cVar, wVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static View d(Context context, d5.c cVar, k3.w wVar, ArrayList arrayList) {
        com.genexus.android.core.controls.c1 c1Var;
        p3.j i10;
        View g10 = g(context, cVar, wVar, arrayList);
        if (g10 != null) {
            return g10;
        }
        String Y0 = wVar.Y0();
        if (!g4.e.o(wVar)) {
            String X0 = wVar.X0();
            if (f36332a.containsKey(X0)) {
                c1Var = b(context, cVar, wVar, X0);
                if (c1Var == null) {
                    c1Var = new com.genexus.android.core.controls.q(context, cVar, wVar);
                }
                View view = (View) c1Var;
                view.setTag(Y0);
                i10 = u3.g0.f34475t.i("Attribute");
                if (i10 != null) {
                    com.genexus.android.core.controls.g1 g1Var = (com.genexus.android.core.controls.g1) n5.d.a(com.genexus.android.core.controls.g1.class, c1Var);
                    if (g1Var != null) {
                        g1Var.setThemeClass(i10);
                    } else {
                        d3.g gVar = (d3.g) n5.d.a(d3.g.class, c1Var);
                        if (gVar != null) {
                            gVar.C(i10);
                        }
                    }
                }
                arrayList.add(c1Var);
                return view;
            }
        }
        c1Var = null;
        if (c1Var == null) {
        }
        View view2 = (View) c1Var;
        view2.setTag(Y0);
        i10 = u3.g0.f34475t.i("Attribute");
        if (i10 != null) {
        }
        arrayList.add(c1Var);
        return view2;
    }

    public static void e(Context context, d5.c cVar, LinearLayout linearLayout, r3.b bVar, k3.w wVar, ArrayList arrayList, View.OnClickListener onClickListener) {
        if (!j(wVar)) {
            TextView textView = new TextView(context);
            textView.setText(wVar.getCaption());
            linearLayout.addView(textView);
        }
        e3.p0 j12 = wVar.j1();
        k3.m W0 = wVar.W0();
        String N0 = W0 != null ? W0.N0() : "";
        if (j12 == null || N0.equalsIgnoreCase("Dynamic Combo Box")) {
            linearLayout.addView(d(context, cVar, wVar, arrayList));
            return;
        }
        View view = (LinearLayout) LayoutInflater.from(context).inflate(i2.u.f29139i, (ViewGroup) linearLayout, false);
        view.setTag(wVar.Y0());
        view.setOnClickListener(onClickListener);
        ((LinearLayout) view.findViewById(i2.t.I)).addView(d(context, cVar, wVar, arrayList));
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i2.t.f29130z);
        com.genexus.android.core.controls.h hVar = new com.genexus.android.core.controls.h(context);
        hVar.setTag(wVar.Y0());
        hVar.setOnClickListener(onClickListener);
        linearLayout2.addView(hVar);
        linearLayout.addView(view);
    }

    public static void f(Context context, d5.c cVar, LinearLayout linearLayout, short s10, r3.b bVar, k3.w wVar, ArrayList arrayList, View.OnClickListener onClickListener, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        if (!j(wVar)) {
            linearLayout.addView(textView);
        }
        if (wVar.j1() == null) {
            linearLayout.addView(d(context, cVar, wVar, arrayList));
            return;
        }
        View view = (LinearLayout) LayoutInflater.from(context).inflate(i2.u.f29139i, (ViewGroup) linearLayout, false);
        view.setTag(wVar.Y0());
        view.setOnClickListener(onClickListener);
        ((LinearLayout) view.findViewById(i2.t.I)).addView(d(context, cVar, wVar, arrayList));
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i2.t.f29130z);
        com.genexus.android.core.controls.h hVar = new com.genexus.android.core.controls.h(context);
        hVar.setTag(wVar.Y0());
        hVar.setOnClickListener(onClickListener);
        linearLayout2.addView(hVar);
        linearLayout.addView(view);
    }

    private static View g(Context context, d5.c cVar, k3.w wVar, ArrayList arrayList) {
        Object h10 = h(context, cVar, wVar);
        if (h10 == null) {
            return null;
        }
        arrayList.add(h10);
        return (View) h10;
    }

    private static com.genexus.android.core.controls.c1 h(Context context, d5.c cVar, k3.w wVar) {
        com.genexus.android.core.controls.c1 c10;
        if (wVar == null || (c10 = c(context, cVar, wVar)) == null) {
            return null;
        }
        c10.setGxTag(wVar.Y0());
        return c10;
    }

    public static com.genexus.android.core.controls.a0 i(View view) {
        if (view instanceof com.genexus.android.core.controls.a0) {
            return (com.genexus.android.core.controls.a0) view;
        }
        if (!(view instanceof com.genexus.android.core.controls.d)) {
            return null;
        }
        com.genexus.android.core.controls.d dVar = (com.genexus.android.core.controls.d) view;
        if (dVar.getAttribute() == null || !(dVar.getAttribute() instanceof com.genexus.android.core.controls.a0)) {
            return null;
        }
        return (com.genexus.android.core.controls.a0) dVar.getAttribute();
    }

    private static boolean j(k3.w wVar) {
        return wVar.o1().equals("None");
    }

    private static void k(com.genexus.android.core.controls.a1 a1Var) {
        e3.v l10;
        k3.w definition = a1Var.getDefinition();
        if (definition == null || !definition.b1().e().W() || (l10 = u3.g0.f34456a.getDefinition().l(definition.d1().c())) == null) {
            return;
        }
        a1Var.setComboValues(l10.m0());
    }

    public static void l(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.genexus.android.core.controls.c1 c1Var = (com.genexus.android.core.controls.c1) it.next();
            if (c1Var instanceof com.genexus.android.core.controls.a1) {
                k((com.genexus.android.core.controls.a1) c1Var);
            }
        }
    }
}
