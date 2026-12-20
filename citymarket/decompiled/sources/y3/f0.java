package y3;

import android.content.Context;
import com.genexus.android.core.controls.GxButton;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.core.controls.GxRadioGroupThemeable;
import com.genexus.android.core.controls.GxTextBlockTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class f0 {
    public static String a(String str, e3.p0 p0Var) {
        return v1.a(str, p0Var);
    }

    public static e3.h b(e3.b0 b0Var, String str) {
        return e3.i.a(b0Var, str, true);
    }

    public static k3.w c(e3.h hVar, e3.t0 t0Var) {
        if (hVar == null) {
            return null;
        }
        k3.w wVar = new k3.w(hVar);
        wVar.E1(hVar.getCaption());
        if (t0Var == null) {
            return wVar;
        }
        for (int i10 = 0; i10 < t0Var.f27215d.size(); i10++) {
            e3.p0 p0Var = (e3.p0) t0Var.f27215d.get(i10);
            if (u3.g0.f34456a.getDefinition().f(p0Var.a()) != null) {
                int size = p0Var.c().size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (wVar.Y0().equalsIgnoreCase((String) p0Var.c().get(i11))) {
                        wVar.G1(p0Var);
                    }
                }
            }
        }
        return wVar;
    }

    public static String d(List list, List list2) {
        StringBuilder sb2 = new StringBuilder();
        if (list != null && list2 != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                sb2.append((CharSequence) e((String) list.get(i10), (String) list2.get(i10)));
            }
            if (sb2.length() > 0) {
                sb2 = sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return sb2.toString();
    }

    private static StringBuilder e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        sb2.append("&");
        return sb2;
    }

    public static List f(k3.w wVar, Context context) {
        ArrayList arrayList = new ArrayList();
        com.genexus.android.core.controls.k kVar = new com.genexus.android.core.controls.k(context, null, wVar);
        kVar.setTag(wVar.Y0());
        kVar.setHint(wVar.l1());
        arrayList.add(context.getResources().getText(i2.w.f29193q0));
        arrayList.add(context.getResources().getText(i2.w.Z));
        arrayList.add(context.getResources().getText(i2.w.f29182l));
        return arrayList;
    }

    public static List g(k3.w wVar, Context context) {
        e3.v l10;
        ArrayList arrayList = new ArrayList();
        new com.genexus.android.core.controls.u(context, null, wVar).setTag(wVar.Y0());
        arrayList.add(context.getResources().getText(i2.w.f29193q0));
        if (wVar.b1().e().W() && (l10 = u3.g0.f34456a.getDefinition().l(wVar.d1().c())) != null) {
            Iterator it = l10.m0().iterator();
            while (it.hasNext()) {
                arrayList.add(((e3.x) it.next()).a());
            }
        }
        return arrayList;
    }

    public static void h(GxButton gxButton, GxButton gxButton2, int i10, int i11) {
        gxButton.g(i10, -1, -1);
        gxButton2.g(i11, -1, -1);
    }

    public static void i(GxLinearLayout gxLinearLayout, GxLinearLayout gxLinearLayout2, GxTextBlockTextView gxTextBlockTextView, GxTextBlockTextView gxTextBlockTextView2, GxRadioGroupThemeable gxRadioGroupThemeable, GxButton gxButton, GxButton gxButton2) {
        p3.j i10 = u3.g0.f34475t.i("Table");
        if (i10 != null && gxLinearLayout != null) {
            gxLinearLayout.setThemeClass(i10);
        }
        p3.j i11 = u3.g0.f34475t.i("Attribute");
        if (i11 != null && gxLinearLayout2 != null) {
            gxLinearLayout2.setThemeClass(i11);
        }
        p3.j i12 = u3.g0.f34475t.i("Attribute");
        if (i12 != null && gxTextBlockTextView != null) {
            gxTextBlockTextView.setThemeClass(i12);
        }
        p3.j i13 = u3.g0.f34475t.i("TextBlock");
        if (i13 != null && gxTextBlockTextView2 != null) {
            gxTextBlockTextView2.setThemeClass(i13);
        }
        p3.j i14 = u3.g0.f34475t.i("TextBlock");
        if (i14 != null && gxRadioGroupThemeable != null) {
            gxRadioGroupThemeable.setThemeClass(i14);
        }
        p3.j i15 = u3.g0.f34475t.i("Button");
        if (i15 == null || gxButton == null || gxButton2 == null) {
            return;
        }
        gxButton.setThemeClass(i15);
        gxButton2.setThemeClass(i15);
    }
}
