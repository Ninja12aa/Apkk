package l;

import C0.AbstractC0038a;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import m.MenuItemC1571j;

/* renamed from: l.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1511b {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f10563A;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ C1512c f10566D;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f10567a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10574h;

    /* renamed from: i, reason: collision with root package name */
    public int f10575i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f10576k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f10577l;

    /* renamed from: m, reason: collision with root package name */
    public int f10578m;

    /* renamed from: n, reason: collision with root package name */
    public char f10579n;

    /* renamed from: o, reason: collision with root package name */
    public int f10580o;

    /* renamed from: p, reason: collision with root package name */
    public char f10581p;

    /* renamed from: q, reason: collision with root package name */
    public int f10582q;

    /* renamed from: r, reason: collision with root package name */
    public int f10583r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f10584s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10585t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f10586u;

    /* renamed from: v, reason: collision with root package name */
    public int f10587v;

    /* renamed from: w, reason: collision with root package name */
    public int f10588w;

    /* renamed from: x, reason: collision with root package name */
    public String f10589x;

    /* renamed from: y, reason: collision with root package name */
    public String f10590y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f10591z;

    /* renamed from: B, reason: collision with root package name */
    public ColorStateList f10564B = null;

    /* renamed from: C, reason: collision with root package name */
    public PorterDuff.Mode f10565C = null;

    /* renamed from: b, reason: collision with root package name */
    public int f10568b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f10569c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f10570d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f10571e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10572f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10573g = true;

    public C1511b(C1512c c1512c, Menu menu) {
        this.f10566D = c1512c;
        this.f10567a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f10566D.f10596c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e6) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e6);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z2 = false;
        menuItem.setChecked(this.f10584s).setVisible(this.f10585t).setEnabled(this.f10586u).setCheckable(this.f10583r >= 1).setTitleCondensed(this.f10577l).setIcon(this.f10578m);
        int i5 = this.f10587v;
        if (i5 >= 0) {
            menuItem.setShowAsAction(i5);
        }
        String str = this.f10590y;
        C1512c c1512c = this.f10566D;
        if (str != null) {
            if (c1512c.f10596c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c1512c.f10597d == null) {
                c1512c.f10597d = C1512c.a(c1512c.f10596c);
            }
            Object obj = c1512c.f10597d;
            String str2 = this.f10590y;
            MenuItemOnMenuItemClickListenerC1510a menuItemOnMenuItemClickListenerC1510a = new MenuItemOnMenuItemClickListenerC1510a();
            menuItemOnMenuItemClickListenerC1510a.f10561a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC1510a.f10562b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC1510a.f10560c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC1510a);
            } catch (Exception e6) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e6);
                throw inflateException;
            }
        }
        if (this.f10583r >= 2 && (menuItem instanceof MenuItemC1571j)) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) menuItem;
            menuItemC1571j.f10827x = (menuItemC1571j.f10827x & (-5)) | 4;
        }
        String str3 = this.f10589x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, C1512c.f10592e, c1512c.f10594a));
            z2 = true;
        }
        int i6 = this.f10588w;
        if (i6 > 0) {
            if (z2) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i6);
            }
        }
        CharSequence charSequence = this.f10591z;
        boolean z6 = menuItem instanceof MenuItemC1571j;
        if (z6) {
            ((MenuItemC1571j) menuItem).c(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0038a.q(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f10563A;
        if (z6) {
            ((MenuItemC1571j) menuItem).e(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0038a.y(menuItem, charSequence2);
        }
        char c6 = this.f10579n;
        int i7 = this.f10580o;
        if (z6) {
            ((MenuItemC1571j) menuItem).setAlphabeticShortcut(c6, i7);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0038a.o(menuItem, c6, i7);
        }
        char c7 = this.f10581p;
        int i8 = this.f10582q;
        if (z6) {
            ((MenuItemC1571j) menuItem).setNumericShortcut(c7, i8);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0038a.u(menuItem, c7, i8);
        }
        PorterDuff.Mode mode = this.f10565C;
        if (mode != null) {
            if (z6) {
                ((MenuItemC1571j) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0038a.t(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f10564B;
        if (colorStateList != null) {
            if (z6) {
                ((MenuItemC1571j) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0038a.s(menuItem, colorStateList);
            }
        }
    }
}
