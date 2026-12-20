package y2;

import android.R;
import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.CheckBox;
import com.genexus.android.core.activities.k;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.z0;
import d4.j;
import d4.o;
import e3.e0;
import e3.p0;
import e3.r;
import e3.t0;
import f3.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k3.d0;
import k3.g0;
import k3.n;
import k3.v;
import k3.w;
import r3.f;
import r3.l;
import u3.q;
import x2.h1;
import y3.l0;
import y3.t1;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static int f36219a;

    /* renamed from: b, reason: collision with root package name */
    private static int f36220b;

    public static boolean A(c1 c1Var, r3.b bVar) {
        if (!c1Var.o()) {
            return false;
        }
        String gxTag = c1Var.getGxTag();
        String gxValue = c1Var.getGxValue();
        if (gxTag == null || gxValue == null) {
            return false;
        }
        return bVar.b(c1Var.getGxTag(), gxValue);
    }

    public static void B(List list, r3.b bVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1 c1Var = (c1) n5.d.a(c1.class, (View) it.next());
            if (c1Var != null) {
                A(c1Var, bVar);
            }
        }
    }

    public static void C(v vVar, d0 d0Var) {
        D(vVar.r(), d0Var.c(), d0Var.a());
    }

    public static void D(g0 g0Var, int i10, int i11) {
        if (g0Var == null) {
            u3.g0.f34465j.i("setBounds", "No layout in set bounds");
        } else {
            g0Var.A(i10, i11);
        }
    }

    public static void E(c1 c1Var, r3.b bVar) {
        F(c1Var, bVar, null);
    }

    private static void F(c1 c1Var, r3.b bVar, ArrayList arrayList) {
        String gxTag = c1Var.getGxTag();
        com.genexus.android.core.controls.d e10 = e(c1Var);
        if (e10 != null) {
            w definition = e10.getDefinition();
            if (definition.b1().d() && definition.b1().Z0() != 8 && gxTag.endsWith("item(0)")) {
                gxTag = "value";
            } else if (arrayList != null) {
                gxTag = definition.a1(arrayList);
                c1Var.setGxTag(gxTag);
            }
        }
        if (gxTag == null) {
            return;
        }
        c1Var.setGxValue(bVar.k(gxTag));
    }

    public static void a(Activity activity, h hVar, int i10, int i11, boolean z10) {
        u3.g0.f34465j.b("cache ID_ANDROID_CONTENT " + hVar.toString() + " h: " + i10 + " w: " + i11);
        if (hVar == h.PORTRAIT) {
            f36219a = i10;
            if (z10) {
                f36219a = i10 - n(activity);
            }
        }
        if (hVar == h.LANDSCAPE) {
            f36220b = i10;
            if (z10) {
                f36220b = i10 - n(activity);
            }
        }
        u3.g0.f34465j.b("cache ID_ANDROID_CONTENT " + hVar.toString() + " ph: " + f36219a + " lh: " + f36220b);
    }

    public static void b() {
        f36219a = 0;
        f36220b = 0;
        u3.g0.f34465j.b("cache ID_ANDROID_CONTENT empty  ph: " + f36219a + " lh: " + f36220b);
    }

    public static f c(l lVar) {
        e3.h hVar = new e3.h(new e3.d(null));
        hVar.b("Name", "value");
        t0 t0Var = new t0("ValueCollection");
        t0Var.e().add(hVar);
        f fVar = new f(t0Var);
        for (int i10 = 0; i10 < lVar.size(); i10++) {
            r3.b f10 = r3.d.f(t0Var);
            f10.b("value", lVar.get(i10));
            fVar.add(f10);
        }
        return fVar;
    }

    public static boolean d(o oVar, com.genexus.android.core.controls.grids.h hVar, r3.b bVar, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, boolean z10, boolean z11, n nVar) {
        for (KeyEvent.Callback callback : hVar.d()) {
            if (callback instanceof c1) {
                c1 c1Var = (c1) callback;
                ArrayList arrayList = new ArrayList();
                F(c1Var, r3.e.b(bVar, arrayList, c1Var.getGxTag()), arrayList);
                if (c1Var.o()) {
                    z10 = true;
                }
            } else if (callback instanceof z0) {
                z0 z0Var = (z0) callback;
                z0Var.setEntity(bVar);
                z0Var.setOnClickListener(onClickListener);
            } else if (callback instanceof j) {
                y((j) callback, oVar, bVar, true);
            }
            com.genexus.android.core.controls.d dVar = (com.genexus.android.core.controls.d) n5.d.a(com.genexus.android.core.controls.d.class, callback);
            if (dVar != null && w(dVar, (short) 1, (short) 0)) {
                dVar.setOnClickListener(onClickListener2);
                dVar.setEntity(bVar);
            }
        }
        CheckBox e10 = hVar.e();
        if (z11) {
            e10.setVisibility(0);
            e10.setChecked(bVar.S());
            if (e10.getTag() == null) {
                e10.setTag(bVar);
            }
        } else if (e10 != null) {
            e10.setVisibility(8);
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.genexus.android.core.controls.d e(c1 c1Var) {
        if (c1Var instanceof com.genexus.android.core.controls.d) {
            return (com.genexus.android.core.controls.d) c1Var;
        }
        if (c1Var instanceof View) {
            return (com.genexus.android.core.controls.d) n5.d.a(com.genexus.android.core.controls.d.class, ((View) c1Var).getParent());
        }
        return null;
    }

    private static int f(Activity activity) {
        return Build.VERSION.SDK_INT >= 30 ? g(activity) : h(activity);
    }

    private static int g(Activity activity) {
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int displayCutout;
        Insets insetsIgnoringVisibility;
        int i10;
        int i11;
        currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        displayCutout = WindowInsets.Type.displayCutout();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(displayCutout);
        i10 = insetsIgnoringVisibility.bottom;
        i11 = insetsIgnoringVisibility.top;
        return i10 - i11;
    }

    private static int h(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getMetrics(new DisplayMetrics());
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i10 = point.y;
        u3.g0.f34465j.b(" Display get size " + i10);
        Point point2 = new Point();
        defaultDisplay.getRealSize(point2);
        int i11 = point2.y;
        int i12 = u3.g0.f34458c.i();
        int a10 = u3.g0.f34458c.a();
        u3.g0.f34465j.b("Smallest width (dips): " + u3.g0.f34458c.j());
        u3.g0.f34465j.b("Screen size (dips): " + i12 + "x" + a10);
        u3.g0.f34465j.b("Screen size (pixels): " + u3.g0.f34458c.f(i12) + "x" + u3.g0.f34458c.f(a10));
        int l10 = l(activity);
        int n10 = n(activity);
        u3.g0.f34465j.b(" Display cut out data total: " + i11 + " height: " + i10 + " navBar: " + l10 + " statusBar: " + n10);
        int i13 = ((i11 - i10) - l10) - n10;
        q qVar = u3.g0.f34465j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" Display difference ");
        sb2.append(i13);
        qVar.b(sb2.toString());
        return i13;
    }

    private static int i(Activity activity, e0 e0Var) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getMetrics(displayMetrics);
        int height = defaultDisplay.getHeight();
        int n10 = n(activity);
        int i10 = 0;
        if (e0Var != null && e0Var.b()) {
            n10 = 0;
        }
        if (u(activity)) {
            if (e0Var != null && e0Var.b()) {
                height += n(activity);
            }
            height -= Math.max(f(activity), n(activity));
        } else {
            i10 = n10;
        }
        int z10 = z(activity, e0Var, height - i10);
        u3.g0.f34465j.v("WindowDisplay Height", String.valueOf(z10));
        return z10;
    }

    private static int j(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getWidth();
    }

    public static CharSequence k(r3.b bVar, String str, e3.h hVar) {
        CharSequence d10;
        String k10 = bVar.k(str);
        return (hVar == null || (d10 = l0.d(k10, hVar)) == null) ? k10 : d10;
    }

    private static int l(Activity activity) {
        int identifier = activity.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier <= 0 || !v(activity)) {
            return 0;
        }
        return activity.getResources().getDimensionPixelSize(identifier);
    }

    public static int m(Activity activity, e0 e0Var) {
        return n(activity) + o(activity, e0Var);
    }

    public static int n(Activity activity) {
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int navigationBars;
        int displayCutout;
        Insets insetsIgnoringVisibility;
        int i10;
        int i11;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        if (Build.VERSION.SDK_INT < 30) {
            return dimensionPixelSize;
        }
        u3.g0.f34465j.b("status bar height: " + dimensionPixelSize);
        currentWindowMetrics = ((WindowManager) activity.getSystemService("window")).getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        navigationBars = WindowInsets.Type.navigationBars();
        displayCutout = WindowInsets.Type.displayCutout();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(navigationBars | displayCutout);
        i10 = insetsIgnoringVisibility.top;
        if (i10 <= 0) {
            return dimensionPixelSize;
        }
        i11 = insetsIgnoringVisibility.top;
        u3.g0.f34465j.b("new status bar height: " + i11);
        return i11;
    }

    public static int o(Activity activity, e0 e0Var) {
        if (e0Var == null || !e0Var.e()) {
            return 0;
        }
        TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{i2.q.f29045b});
        int dimension = (int) obtainStyledAttributes.getDimension(0, 0.0f);
        obtainStyledAttributes.recycle();
        return dimension == 0 ? u3.g0.f34458c.f(48) : dimension;
    }

    public static int p(Activity activity, e0 e0Var) {
        int i10;
        int i11 = activity.getResources().getConfiguration().orientation;
        if (i11 != 2 || f36220b == 0) {
            i10 = 0;
        } else {
            u3.g0.f34465j.b(" use cache ID_ANDROID_CONTENT  landscape height " + f36220b);
            i10 = f36220b;
        }
        if (i11 == 1 && f36219a != 0) {
            u3.g0.f34465j.b(" use cache ID_ANDROID_CONTENT  portrait height " + f36219a);
            i10 = f36219a;
        }
        if (i10 <= 0) {
            View findViewById = activity.getWindow().findViewById(R.id.content);
            if (findViewById != null) {
                i10 = findViewById.getHeight();
            }
            if (i10 != 0) {
                return z(activity, e0Var, i10);
            }
            u3.g0.f34465j.d("Calling getDisplayHeight , no cache height.");
            return i(activity, e0Var);
        }
        if (e0Var != null && e0Var.b()) {
            i10 += n(activity);
            u3.g0.f34465j.b(" use cache ID_ANDROID_CONTENT  portrait height plus action bar " + i10);
        }
        return z(activity, e0Var, i10);
    }

    public static int q(Activity activity, e0 e0Var) {
        View findViewById = activity.getWindow().findViewById(R.id.content);
        int height = findViewById != null ? findViewById.getHeight() : 0;
        if (height == 0) {
            return p(activity, e0Var);
        }
        u3.g0.f34465j.b(" getWindowHeightForDahsboardTabs remove status bar to ID_ANDROID_CONTENT if necessary " + height);
        return z(activity, e0Var, height);
    }

    public static d0 r(Activity activity, e0 e0Var) {
        return new d0(s(activity), p(activity, e0Var));
    }

    public static int s(Activity activity) {
        View findViewById = activity.getWindow().findViewById(R.id.content);
        int width = findViewById != null ? findViewById.getWidth() : 0;
        return width == 0 ? j(activity) : width;
    }

    public static boolean t(h hVar) {
        u3.g0.f34465j.b("has cache window " + hVar.toString());
        if (hVar == h.PORTRAIT && f36219a > 0) {
            return true;
        }
        if (hVar == h.LANDSCAPE && f36220b > 0) {
            return true;
        }
        u3.g0.f34465j.b("has cache window not found. false " + hVar.toString());
        return false;
    }

    private static boolean u(Activity activity) {
        q qVar;
        String str;
        if (Build.VERSION.SDK_INT < 26) {
            qVar = u3.g0.f34465j;
            str = " No cutout before oreo";
        } else {
            if (activity.getResources().getConfiguration().orientation != 2) {
                int f10 = f(activity);
                if (f10 < 0) {
                    return false;
                }
                u3.g0.f34465j.b(" Device has cutout. difference is  " + f10);
                return true;
            }
            qVar = u3.g0.f34465j;
            str = " No cutout ORIENTATION_LANDSCAPE";
        }
        qVar.b(str);
        return false;
    }

    private static boolean v(Activity activity) {
        boolean hasPermanentMenuKey = ViewConfiguration.get(activity.getBaseContext()).hasPermanentMenuKey();
        int identifier = activity.getResources().getIdentifier("config_showNavigationBar", "bool", "android");
        return !hasPermanentMenuKey || (identifier > 0 && activity.getResources().getBoolean(identifier));
    }

    public static boolean w(com.genexus.android.core.controls.d dVar, short s10, short s11) {
        w definition = dVar.getDefinition();
        if (!definition.u1(s10, s11)) {
            return false;
        }
        r d12 = definition.d1();
        if (d12 == null || d12.a().size() == 0 || (s10 == 1 && !definition.P0())) {
            return definition.j1() != null && definition.P0();
        }
        return true;
    }

    public static void x(h1 h1Var, View view, r3.b bVar) {
        if (view instanceof com.genexus.android.core.controls.d) {
            com.genexus.android.core.controls.d dVar = (com.genexus.android.core.controls.d) view;
            w definition = dVar.getDefinition();
            r d12 = definition.d1();
            p0 j12 = definition.j1();
            if (j12 != null && definition.P0()) {
                k.o(h1Var, bVar, j12);
            } else {
                if (d12 == null || d12.a().size() <= 0) {
                    return;
                }
                t1.v(h1Var, (String) d12.a().get(0), dVar.getGxValue());
            }
        }
    }

    public static void y(j jVar, o oVar, r3.b bVar, boolean z10) {
        f fVar;
        int lastIndexOf;
        String dataSourceMember = jVar.getDataSourceMember();
        if (u3.g0.f34473r.i(dataSourceMember)) {
            if (z10 && (lastIndexOf = dataSourceMember.lastIndexOf(46)) >= 0) {
                dataSourceMember = dataSourceMember.substring(lastIndexOf + 1);
            }
            Object a10 = bVar.a(dataSourceMember);
            l lVar = (l) n5.d.a(l.class, a10);
            fVar = lVar != null ? c(lVar) : (f) n5.d.a(f.class, a10);
        } else {
            fVar = null;
        }
        jVar.c(fVar != null ? oVar == null ? o.b(fVar, 2) : o.p(oVar, fVar) : o.c(false));
    }

    private static int z(Activity activity, e0 e0Var, int i10) {
        int o10 = o(activity, e0Var);
        if (e0Var != null && e0Var.b()) {
            o10 = 0;
        }
        return i10 - o10;
    }
}
