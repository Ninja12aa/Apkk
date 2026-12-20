package p221o;

import E0.AbstractC0581b;
import E0.C0594o;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.datastore.preferences.protobuf.C1443e;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParserException;
import p237p.c;
import p253q.J;
import p253q.d0;

/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f33779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f33780f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f33781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f33782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f33783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33784d;

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class<?>[] f33785c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f33786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f33787b;

        public a(Object obj, String str) {
            this.f33786a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f33787b = cls.getMethod(str, f33785c);
            } catch (Exception e10) {
                StringBuilder sbQ = C1443e.q("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbQ.append(cls.getName());
                InflateException inflateException = new InflateException(sbQ.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f33787b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f33786a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    public class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public CharSequence f33788A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public CharSequence f33789B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Menu f33793a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33800h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f33801i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f33802j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f33803k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f33804l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f33805m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f33806n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f33807o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f33808p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f33809q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f33810r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f33811s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f33812t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f33813u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f33814v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f33815w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f33816x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f33817y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public AbstractC0581b f33818z;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public ColorStateList f33790C = null;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public PorterDuff.Mode f33791D = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33794b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33795c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33796d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33797e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f33798f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f33799g = true;

        public b(Menu menu) {
            this.f33793a = menu;
        }

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f33783c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        public final void b(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f33811s).setVisible(this.f33812t).setEnabled(this.f33813u).setCheckable(this.f33810r >= 1).setTitleCondensed(this.f33804l).setIcon(this.f33805m);
            int i10 = this.f33814v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            String str = this.f33817y;
            g gVar = g.this;
            if (str != null) {
                if (gVar.f33783c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                if (gVar.f33784d == null) {
                    gVar.f33784d = g.a(gVar.f33783c);
                }
                menuItem.setOnMenuItemClickListener(new a(gVar.f33784d, this.f33817y));
            }
            if (this.f33810r >= 2) {
                if (menuItem instanceof h) {
                    h hVar = (h) menuItem;
                    hVar.f11162x = (hVar.f11162x & (-5)) | 4;
                } else if (menuItem instanceof c) {
                    c cVar = (c) menuItem;
                    try {
                        Method method = cVar.f34151e;
                        p365x0.b bVar = cVar.f34150d;
                        if (method == null) {
                            cVar.f34151e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f34151e.invoke(bVar, Boolean.TRUE);
                    } catch (Exception e10) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
                    }
                }
            }
            String str2 = this.f33816x;
            if (str2 != null) {
                menuItem.setActionView((View) a(str2, g.f33779e, gVar.f33781a));
                z10 = true;
            }
            int i11 = this.f33815w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC0581b abstractC0581b = this.f33818z;
            if (abstractC0581b != null) {
                if (menuItem instanceof p365x0.b) {
                    ((p365x0.b) menuItem).b(abstractC0581b);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.f33788A;
            boolean z11 = menuItem instanceof p365x0.b;
            if (z11) {
                ((p365x0.b) menuItem).setContentDescription(charSequence);
            } else {
                C0594o.h(menuItem, charSequence);
            }
            CharSequence charSequence2 = this.f33789B;
            if (z11) {
                ((p365x0.b) menuItem).setTooltipText(charSequence2);
            } else {
                C0594o.m(menuItem, charSequence2);
            }
            char c10 = this.f33806n;
            int i12 = this.f33807o;
            if (z11) {
                ((p365x0.b) menuItem).setAlphabeticShortcut(c10, i12);
            } else {
                C0594o.g(menuItem, c10, i12);
            }
            char c11 = this.f33808p;
            int i13 = this.f33809q;
            if (z11) {
                ((p365x0.b) menuItem).setNumericShortcut(c11, i13);
            } else {
                C0594o.k(menuItem, c11, i13);
            }
            PorterDuff.Mode mode = this.f33791D;
            if (mode != null) {
                if (z11) {
                    ((p365x0.b) menuItem).setIconTintMode(mode);
                } else {
                    C0594o.j(menuItem, mode);
                }
            }
            ColorStateList colorStateList = this.f33790C;
            if (colorStateList != null) {
                if (z11) {
                    ((p365x0.b) menuItem).setIconTintList(colorStateList);
                } else {
                    C0594o.i(menuItem, colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f33779e = clsArr;
        f33780f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f33783c = context;
        Object[] objArr = {context};
        this.f33781a = objArr;
        this.f33782b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [o.g] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r10;
        int i10;
        ?? r11;
        ColorStateList colorStateList;
        b bVar = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            r10 = 1;
            i10 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == r10) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i10) {
                if (!z11) {
                    String name2 = xmlResourceParser.getName();
                    boolean zEquals = name2.equals("group");
                    g gVar = g.this;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = gVar.f33783c.obtainStyledAttributes(attributeSet, p142j.a.f30503q);
                        bVar.f33794b = ObtainStyledAttributes.getResourceId(r10, 0);
                        bVar.f33795c = ObtainStyledAttributes.getInt(3, 0);
                        bVar.f33796d = ObtainStyledAttributes.getInt(4, 0);
                        bVar.f33797e = ObtainStyledAttributes.getInt(5, 0);
                        bVar.f33798f = ObtainStyledAttributes.getBoolean(2, r10);
                        bVar.f33799g = ObtainStyledAttributes.getBoolean(0, r10);
                        ObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        d0 d0VarF = d0.f(gVar.f33783c, attributeSet, p142j.a.f30504r);
                        TypedArray typedArray = d0VarF.f34760b;
                        bVar.f33801i = typedArray.getResourceId(2, 0);
                        bVar.f33802j = (typedArray.getInt(5, bVar.f33795c) & (-65536)) | (typedArray.getInt(6, bVar.f33796d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        bVar.f33803k = typedArray.getText(7);
                        bVar.f33804l = typedArray.getText(8);
                        bVar.f33805m = typedArray.getResourceId(0, 0);
                        String string = typedArray.getString(9);
                        bVar.f33806n = string == null ? (char) 0 : string.charAt(0);
                        bVar.f33807o = typedArray.getInt(16, 4096);
                        String string2 = typedArray.getString(10);
                        bVar.f33808p = string2 == null ? (char) 0 : string2.charAt(0);
                        bVar.f33809q = typedArray.getInt(20, 4096);
                        if (typedArray.hasValue(11)) {
                            bVar.f33810r = typedArray.getBoolean(11, false) ? 1 : 0;
                        } else {
                            bVar.f33810r = bVar.f33797e;
                        }
                        bVar.f33811s = typedArray.getBoolean(3, false);
                        bVar.f33812t = typedArray.getBoolean(4, bVar.f33798f);
                        bVar.f33813u = typedArray.getBoolean(1, bVar.f33799g);
                        bVar.f33814v = typedArray.getInt(21, -1);
                        bVar.f33817y = typedArray.getString(12);
                        bVar.f33815w = typedArray.getResourceId(13, 0);
                        bVar.f33816x = typedArray.getString(15);
                        String string3 = typedArray.getString(14);
                        boolean z12 = string3 != null;
                        if (z12 && bVar.f33815w == 0 && bVar.f33816x == null) {
                            bVar.f33818z = (AbstractC0581b) bVar.a(string3, f33780f, gVar.f33782b);
                        } else {
                            if (z12) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            bVar.f33818z = null;
                        }
                        bVar.f33788A = typedArray.getText(17);
                        bVar.f33789B = typedArray.getText(22);
                        if (typedArray.hasValue(19)) {
                            bVar.f33791D = J.c(typedArray.getInt(19, -1), bVar.f33791D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            bVar.f33791D = null;
                        }
                        if (typedArray.hasValue(18)) {
                            bVar.f33790C = d0VarF.a(18);
                        } else {
                            bVar.f33790C = colorStateList;
                        }
                        d0VarF.h();
                        bVar.f33800h = false;
                        r11 = 1;
                    } else if (name2.equals("menu")) {
                        r11 = 1;
                        bVar.f33800h = true;
                        SubMenu subMenuAddSubMenu = bVar.f33793a.addSubMenu(bVar.f33794b, bVar.f33801i, bVar.f33802j, bVar.f33803k);
                        bVar.b(subMenuAddSubMenu.getItem());
                        b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        r11 = 1;
                        str = name2;
                        z11 = true;
                    }
                }
                r11 = r10;
                z10 = z10;
            } else if (eventType != 3) {
                r11 = r10;
                z10 = z10;
            } else {
                String name3 = xmlResourceParser.getName();
                if (z11 && name3.equals(str)) {
                    r11 = r10;
                    z11 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        bVar.f33794b = 0;
                        bVar.f33795c = 0;
                        bVar.f33796d = 0;
                        bVar.f33797e = 0;
                        bVar.f33798f = r10;
                        bVar.f33799g = r10;
                    } else if (name3.equals("item")) {
                        if (!bVar.f33800h) {
                            AbstractC0581b abstractC0581b = bVar.f33818z;
                            if (abstractC0581b == null || !abstractC0581b.a()) {
                                bVar.f33800h = r10;
                                bVar.b(bVar.f33793a.add(bVar.f33794b, bVar.f33801i, bVar.f33802j, bVar.f33803k));
                            } else {
                                bVar.f33800h = r10;
                                bVar.b(bVar.f33793a.addSubMenu(bVar.f33794b, bVar.f33801i, bVar.f33802j, bVar.f33803k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        ?? r12 = r10;
                        z10 = r12 == true ? 1 : 0;
                        r11 = r12;
                    }
                    r11 = r10;
                    z10 = z10;
                }
            }
            eventType = xmlResourceParser.next();
            r10 = r11;
            i10 = 2;
            z10 = z10;
            z11 = z11;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i10, Menu menu) {
        if (!(menu instanceof p365x0.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f33783c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof f) {
                    f fVar = (f) menu;
                    if (!fVar.f11124p) {
                        fVar.w();
                        z10 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((f) menu).v();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((f) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
