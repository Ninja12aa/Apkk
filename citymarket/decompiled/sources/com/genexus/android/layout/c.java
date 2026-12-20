package com.genexus.android.layout;

import com.genexus.android.core.controls.b1;
import com.genexus.android.core.controls.c1;
import com.genexus.android.websockets.WebSocketClient;
import g3.q;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.StringUtils;
import u3.g0;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f7692a = x3.v.g("Class", "Enabled", "SetFocus", "Visible", "Caption", "BackColor", "Background");

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b1 f7693a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ y3.a0 f7694b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7695c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ q.b f7696d;

        a(b1 b1Var, y3.a0 a0Var, String str, q.b bVar) {
            this.f7693a = b1Var;
            this.f7694b = a0Var;
            this.f7695c = str;
            this.f7696d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7693a.setExecutionContext(this.f7694b);
            c.h(this.f7693a, this.f7695c, this.f7696d);
        }
    }

    public static q.b d(final y3.a0 a0Var, final b1 b1Var, final String str, final List list) {
        if (b1Var == null || str == null) {
            return null;
        }
        return (q.b) g0.f34458c.d(new x3.s() { // from class: com.genexus.android.layout.a
            @Override // x3.s
            public final Object run() {
                q.b i10;
                i10 = c.i(b1.this, a0Var, str, list);
                return i10;
            }
        });
    }

    public static q.b e(final y3.a0 a0Var, final b1 b1Var, final String str) {
        if (b1Var == null || str == null) {
            return null;
        }
        return (q.b) g0.f34458c.d(new x3.s() { // from class: com.genexus.android.layout.b
            @Override // x3.s
            public final Object run() {
                q.b j10;
                j10 = c.j(b1.this, a0Var, str);
                return j10;
            }
        });
    }

    private static q.b f(b1 b1Var, String str, List list) {
        if ("SetFocus".equalsIgnoreCase(str)) {
            b1Var.setFocus(true);
            return null;
        }
        if (!"ScrollIntoView".equalsIgnoreCase(str)) {
            return b1Var.z(str, list);
        }
        new y(b1Var.getView()).i(list.size() >= 1 ? ((q.b) list.get(0)).l() : null, list.size() == 2 ? ((q.b) list.get(1)).l() : null);
        return null;
    }

    private static q.b g(b1 b1Var, String str) {
        return str.equalsIgnoreCase("Class") ? q.b.H(b1Var.getThemeClass()) : str.equalsIgnoreCase("Visible") ? q.b.t(b1Var.isVisible()) : str.equalsIgnoreCase("Enabled") ? q.b.t(b1Var.isEnabled()) : str.equalsIgnoreCase("Caption") ? q.b.G(b1Var.getCaption()) : b1Var.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(b1 b1Var, String str, q.b bVar) {
        d3.l lVar;
        String str2;
        if (str.equalsIgnoreCase("Class")) {
            p3.j i10 = g0.f34475t.i(bVar.l());
            if (i10 != null) {
                b1Var.setThemeClass(i10);
                return;
            }
            return;
        }
        if (str.equalsIgnoreCase("Visible")) {
            b1Var.setVisible(bVar.b().booleanValue());
            b1Var.requestLayout();
            return;
        }
        if (str.equalsIgnoreCase("Enabled")) {
            b1Var.setEnabled(bVar.b().booleanValue());
            return;
        }
        if (str.equalsIgnoreCase("SetFocus")) {
            b1Var.setFocus(true);
            return;
        }
        if (str.equalsIgnoreCase("Caption")) {
            b1Var.setCaption(bVar.l().trim());
            return;
        }
        if (str.equalsIgnoreCase("BackColor")) {
            lVar = (d3.l) b1Var.y(d3.l.class);
            if (lVar == null) {
                return;
            } else {
                str2 = "background_color";
            }
        } else {
            if (str.equalsIgnoreCase("Background")) {
                d3.l lVar2 = (d3.l) b1Var.y(d3.l.class);
                if (lVar2 != null) {
                    lVar2.j("background_image", bVar.l());
                    return;
                }
                return;
            }
            if (!str.equalsIgnoreCase("ForeColor")) {
                if (!str.equalsIgnoreCase("GxValue")) {
                    b1Var.B(str, bVar);
                    return;
                }
                c1 c1Var = (c1) b1Var.y(c1.class);
                if (c1Var != null) {
                    c1Var.setGxValue(bVar.l());
                    return;
                }
                return;
            }
            lVar = (d3.l) b1Var.y(d3.l.class);
            if (lVar == null) {
                return;
            } else {
                str2 = "color";
            }
        }
        k(lVar, str2, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ q.b i(b1 b1Var, y3.a0 a0Var, String str, List list) {
        b1Var.setExecutionContext(a0Var);
        return f(b1Var, str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ q.b j(b1 b1Var, y3.a0 a0Var, String str) {
        b1Var.setExecutionContext(a0Var);
        return g(b1Var, str);
    }

    private static void k(d3.l lVar, String str, q.b bVar) {
        lVar.j(str, n(bVar.l()));
    }

    public static void l(y3.a0 a0Var, b1 b1Var, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            m(a0Var, b1Var, (String) entry.getKey(), (q.b) entry.getValue());
        }
    }

    public static boolean m(y3.a0 a0Var, b1 b1Var, String str, q.b bVar) {
        if (b1Var == null || str == null || bVar == null) {
            return false;
        }
        g0.f34458c.h(new a(b1Var, a0Var, str, bVar));
        return true;
    }

    private static String n(String str) {
        if (!x3.v.d(str) || str.startsWith("#")) {
            return str;
        }
        try {
            String hexString = Integer.toHexString(Double.valueOf(Double.parseDouble(str)).intValue());
            int length = hexString.length();
            return "#" + (length < 6 ? StringUtils.repeat(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, 6 - length) : "") + hexString;
        } catch (NumberFormatException unused) {
            g0.f34465j.b("Error reading color from : " + str);
            return str;
        }
    }
}
