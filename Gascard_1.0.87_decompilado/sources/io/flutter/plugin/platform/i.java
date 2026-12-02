package io.flutter.plugin.platform;

import O2.AbstractC0282m7;
import O2.AbstractC0292n7;
import V4.AbstractActivityC0630d;
import V4.InterfaceC0633g;
import android.app.Activity;
import android.os.Build;
import android.view.Window;
import f5.EnumC0990m;
import n.H0;
import n0.U;
import n0.W;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f7919a;

    /* renamed from: b, reason: collision with root package name */
    public final V0.a f7920b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0633g f7921c;

    /* renamed from: d, reason: collision with root package name */
    public H0 f7922d;

    /* renamed from: e, reason: collision with root package name */
    public int f7923e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7924f = false;

    public i(AbstractActivityC0630d abstractActivityC0630d, V0.a aVar, AbstractActivityC0630d abstractActivityC0630d2) {
        q qVar = new q(1, this);
        this.f7919a = abstractActivityC0630d;
        this.f7920b = aVar;
        aVar.f4559M = qVar;
        this.f7921c = abstractActivityC0630d2;
        this.f7923e = 1280;
    }

    public final void a(H0 h0) {
        AbstractC0292n7 u6;
        Window window = this.f7919a.getWindow();
        window.getDecorView();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            u6 = new W(window);
        } else if (i6 >= 30) {
            u6 = new W(window);
        } else if (i6 >= 26) {
            u6 = new U(window);
        } else {
            u6 = new U(window);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        EnumC0990m enumC0990m = (EnumC0990m) h0.f11848L;
        if (enumC0990m != null) {
            int i8 = AbstractC1062h.f7918c[enumC0990m.ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    u6.b(false);
                }
            } else {
                u6.b(true);
            }
        }
        Integer num = (Integer) h0.f11847H;
        if (num != null && i7 < 35) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = (Boolean) h0.f11849M;
        if (bool != null && i7 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i7 >= 26) {
            EnumC0990m enumC0990m2 = (EnumC0990m) h0.f11851X;
            if (enumC0990m2 != null) {
                int i9 = AbstractC1062h.f7918c[enumC0990m2.ordinal()];
                if (i9 != 1) {
                    if (i9 == 2) {
                        u6.a(false);
                    }
                } else {
                    u6.a(true);
                }
            }
            Integer num2 = (Integer) h0.f11850Q;
            if (num2 != null && i7 < 35) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = (Integer) h0.f11852Y;
        if (num3 != null && i7 >= 28 && i7 < 35) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = (Boolean) h0.f11853Z;
        if (bool2 != null && i7 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f7922d = h0;
    }

    public final void b() {
        boolean z3 = this.f7924f;
        Activity activity = this.f7919a;
        if (z3) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
            AbstractC0282m7.a(activity.getWindow(), false);
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(this.f7923e);
        }
        H0 h0 = this.f7922d;
        if (h0 != null) {
            a(h0);
        }
    }
}
