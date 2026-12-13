package o;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p.n;
import p.o;
import p.s;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f14454A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f14455B;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ h f14458E;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f14459a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14466h;

    /* renamed from: i, reason: collision with root package name */
    public int f14467i;

    /* renamed from: j, reason: collision with root package name */
    public int f14468j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f14469k;
    public CharSequence l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public char f14470n;

    /* renamed from: o, reason: collision with root package name */
    public int f14471o;

    /* renamed from: p, reason: collision with root package name */
    public char f14472p;

    /* renamed from: q, reason: collision with root package name */
    public int f14473q;

    /* renamed from: r, reason: collision with root package name */
    public int f14474r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14475s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14476t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f14477u;

    /* renamed from: v, reason: collision with root package name */
    public int f14478v;

    /* renamed from: w, reason: collision with root package name */
    public int f14479w;

    /* renamed from: x, reason: collision with root package name */
    public String f14480x;

    /* renamed from: y, reason: collision with root package name */
    public String f14481y;

    /* renamed from: z, reason: collision with root package name */
    public o f14482z;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f14456C = null;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f14457D = null;

    /* renamed from: b, reason: collision with root package name */
    public int f14460b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f14461c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f14462d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f14463e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14464f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14465g = true;

    public g(h hVar, Menu menu) {
        this.f14458E = hVar;
        this.f14459a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f14458E.f14487c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e9) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e9);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z8 = false;
        menuItem.setChecked(this.f14475s).setVisible(this.f14476t).setEnabled(this.f14477u).setCheckable(this.f14474r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i9 = this.f14478v;
        if (i9 >= 0) {
            menuItem.setShowAsAction(i9);
        }
        String str = this.f14481y;
        h hVar = this.f14458E;
        if (str != null) {
            if (hVar.f14487c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (hVar.f14488d == null) {
                hVar.f14488d = h.a(hVar.f14487c);
            }
            Object obj = hVar.f14488d;
            String str2 = this.f14481y;
            f fVar = new f();
            fVar.f14452a = obj;
            Class<?> cls = obj.getClass();
            try {
                fVar.f14453b = cls.getMethod(str2, f.f14451c);
                menuItem.setOnMenuItemClickListener(fVar);
            } catch (Exception e9) {
                StringBuilder l = h.e.l("Couldn't resolve menu item onClick handler ", str2, " in class ");
                l.append(cls.getName());
                InflateException inflateException = new InflateException(l.toString());
                inflateException.initCause(e9);
                throw inflateException;
            }
        }
        if (this.f14474r >= 2) {
            if (menuItem instanceof n) {
                n nVar = (n) menuItem;
                nVar.f14851K = (nVar.f14851K & (-5)) | 4;
            } else if (menuItem instanceof s) {
                s sVar = (s) menuItem;
                try {
                    Method method = sVar.f14878d;
                    O.a aVar = sVar.f14877c;
                    if (method == null) {
                        sVar.f14878d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    sVar.f14878d.invoke(aVar, Boolean.TRUE);
                } catch (Exception e10) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
                }
            }
        }
        String str3 = this.f14480x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, h.f14483e, hVar.f14485a));
            z8 = true;
        }
        int i10 = this.f14479w;
        if (i10 > 0) {
            if (z8) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i10);
            }
        }
        o oVar = this.f14482z;
        if (oVar != null) {
            if (menuItem instanceof O.a) {
                ((O.a) menuItem).a(oVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f14454A;
        boolean z9 = menuItem instanceof O.a;
        if (z9) {
            ((O.a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            M.a.f(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f14455B;
        if (z9) {
            ((O.a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            M.a.j(menuItem, charSequence2);
        }
        char c3 = this.f14470n;
        int i11 = this.f14471o;
        if (z9) {
            ((O.a) menuItem).setAlphabeticShortcut(c3, i11);
        } else if (Build.VERSION.SDK_INT >= 26) {
            M.a.e(menuItem, c3, i11);
        }
        char c9 = this.f14472p;
        int i12 = this.f14473q;
        if (z9) {
            ((O.a) menuItem).setNumericShortcut(c9, i12);
        } else if (Build.VERSION.SDK_INT >= 26) {
            M.a.i(menuItem, c9, i12);
        }
        PorterDuff.Mode mode = this.f14457D;
        if (mode != null) {
            if (z9) {
                ((O.a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                M.a.h(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f14456C;
        if (colorStateList != null) {
            if (z9) {
                ((O.a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                M.a.g(menuItem, colorStateList);
            }
        }
    }
}
