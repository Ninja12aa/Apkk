package l;

import B.AbstractC0025m0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import m.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1376b {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f11432A;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ C1377c f11435D;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f11436a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11443h;

    /* renamed from: i, reason: collision with root package name */
    public int f11444i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f11445k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f11446l;

    /* renamed from: m, reason: collision with root package name */
    public int f11447m;

    /* renamed from: n, reason: collision with root package name */
    public char f11448n;

    /* renamed from: o, reason: collision with root package name */
    public int f11449o;

    /* renamed from: p, reason: collision with root package name */
    public char f11450p;

    /* renamed from: q, reason: collision with root package name */
    public int f11451q;

    /* renamed from: r, reason: collision with root package name */
    public int f11452r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f11453s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11454t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f11455u;

    /* renamed from: v, reason: collision with root package name */
    public int f11456v;

    /* renamed from: w, reason: collision with root package name */
    public int f11457w;

    /* renamed from: x, reason: collision with root package name */
    public String f11458x;

    /* renamed from: y, reason: collision with root package name */
    public String f11459y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f11460z;

    /* renamed from: B, reason: collision with root package name */
    public ColorStateList f11433B = null;

    /* renamed from: C, reason: collision with root package name */
    public PorterDuff.Mode f11434C = null;

    /* renamed from: b, reason: collision with root package name */
    public int f11437b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f11438c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f11439d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f11440e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11441f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11442g = true;

    public C1376b(C1377c c1377c, Menu menu) {
        this.f11435D = c1377c;
        this.f11436a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f11435D.f11465c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e5) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e5);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.MenuItem$OnMenuItemClickListener, java.lang.Object, l.a] */
    public final void b(MenuItem menuItem) {
        boolean z3;
        C1377c c1377c = this.f11435D;
        Context context = c1377c.f11465c;
        MenuItem enabled = menuItem.setChecked(this.f11453s).setVisible(this.f11454t).setEnabled(this.f11455u);
        boolean z4 = false;
        if (this.f11452r >= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        enabled.setCheckable(z3).setTitleCondensed(this.f11446l).setIcon(this.f11447m);
        int i6 = this.f11456v;
        if (i6 >= 0) {
            menuItem.setShowAsAction(i6);
        }
        if (this.f11459y != null) {
            if (!context.isRestricted()) {
                if (c1377c.f11466d == null) {
                    c1377c.f11466d = C1377c.a(context);
                }
                Object obj = c1377c.f11466d;
                String str = this.f11459y;
                ?? obj2 = new Object();
                obj2.f11430a = obj;
                Class<?> cls = obj.getClass();
                try {
                    obj2.f11431b = cls.getMethod(str, MenuItemOnMenuItemClickListenerC1375a.f11429c);
                    menuItem.setOnMenuItemClickListener(obj2);
                } catch (Exception e5) {
                    StringBuilder q6 = AbstractC0025m0.q("Couldn't resolve menu item onClick handler ", str, " in class ");
                    q6.append(cls.getName());
                    InflateException inflateException = new InflateException(q6.toString());
                    inflateException.initCause(e5);
                    throw inflateException;
                }
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        if (this.f11452r >= 2 && (menuItem instanceof i)) {
            i iVar = (i) menuItem;
            iVar.f11667x = (iVar.f11667x & (-5)) | 4;
        }
        String str2 = this.f11458x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, C1377c.f11461e, c1377c.f11463a));
            z4 = true;
        }
        int i7 = this.f11457w;
        if (i7 > 0) {
            if (!z4) {
                menuItem.setActionView(i7);
            } else {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            }
        }
        CharSequence charSequence = this.f11460z;
        boolean z6 = menuItem instanceof i;
        if (z6) {
            ((i) menuItem).c(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            E2.a.t(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f11432A;
        if (z6) {
            ((i) menuItem).e(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            E2.a.B(menuItem, charSequence2);
        }
        char c6 = this.f11448n;
        int i8 = this.f11449o;
        if (z6) {
            ((i) menuItem).setAlphabeticShortcut(c6, i8);
        } else if (Build.VERSION.SDK_INT >= 26) {
            E2.a.q(menuItem, c6, i8);
        }
        char c7 = this.f11450p;
        int i9 = this.f11451q;
        if (z6) {
            ((i) menuItem).setNumericShortcut(c7, i9);
        } else if (Build.VERSION.SDK_INT >= 26) {
            E2.a.x(menuItem, c7, i9);
        }
        PorterDuff.Mode mode = this.f11434C;
        if (mode != null) {
            if (z6) {
                ((i) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                E2.a.w(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f11433B;
        if (colorStateList != null) {
            if (z6) {
                ((i) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                E2.a.v(menuItem, colorStateList);
            }
        }
    }
}
