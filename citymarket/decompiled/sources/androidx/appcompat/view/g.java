package androidx.appcompat.view;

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
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.k1;
import androidx.appcompat.widget.r0;
import androidx.core.view.v;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final Class[] f1237e;

    /* renamed from: f, reason: collision with root package name */
    static final Class[] f1238f;

    /* renamed from: a, reason: collision with root package name */
    final Object[] f1239a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f1240b;

    /* renamed from: c, reason: collision with root package name */
    Context f1241c;

    /* renamed from: d, reason: collision with root package name */
    private Object f1242d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final Class[] f1243c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        private Object f1244a;

        /* renamed from: b, reason: collision with root package name */
        private Method f1245b;

        public a(Object obj, String str) {
            this.f1244a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f1245b = cls.getMethod(str, f1243c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f1245b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f1245b.invoke(this.f1244a, menuItem)).booleanValue();
                }
                this.f1245b.invoke(this.f1244a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a, reason: collision with root package name */
        private Menu f1246a;

        /* renamed from: b, reason: collision with root package name */
        private int f1247b;

        /* renamed from: c, reason: collision with root package name */
        private int f1248c;

        /* renamed from: d, reason: collision with root package name */
        private int f1249d;

        /* renamed from: e, reason: collision with root package name */
        private int f1250e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f1251f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f1252g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f1253h;

        /* renamed from: i, reason: collision with root package name */
        private int f1254i;

        /* renamed from: j, reason: collision with root package name */
        private int f1255j;

        /* renamed from: k, reason: collision with root package name */
        private CharSequence f1256k;

        /* renamed from: l, reason: collision with root package name */
        private CharSequence f1257l;

        /* renamed from: m, reason: collision with root package name */
        private int f1258m;

        /* renamed from: n, reason: collision with root package name */
        private char f1259n;

        /* renamed from: o, reason: collision with root package name */
        private int f1260o;

        /* renamed from: p, reason: collision with root package name */
        private char f1261p;

        /* renamed from: q, reason: collision with root package name */
        private int f1262q;

        /* renamed from: r, reason: collision with root package name */
        private int f1263r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f1264s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f1265t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f1266u;

        /* renamed from: v, reason: collision with root package name */
        private int f1267v;

        /* renamed from: w, reason: collision with root package name */
        private int f1268w;

        /* renamed from: x, reason: collision with root package name */
        private String f1269x;

        /* renamed from: y, reason: collision with root package name */
        private String f1270y;

        /* renamed from: z, reason: collision with root package name */
        private String f1271z;

        public b(Menu menu) {
            this.f1246a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f1241c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f1264s).setVisible(this.f1265t).setEnabled(this.f1266u).setCheckable(this.f1263r >= 1).setTitleCondensed(this.f1257l).setIcon(this.f1258m);
            int i10 = this.f1267v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f1271z != null) {
                if (g.this.f1241c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f1271z));
            }
            if (this.f1263r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).t(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).h(true);
                }
            }
            String str = this.f1269x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f1237e, g.this.f1239a));
                z10 = true;
            }
            int i11 = this.f1268w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                v.a(menuItem, bVar);
            }
            v.c(menuItem, this.B);
            v.h(menuItem, this.C);
            v.b(menuItem, this.f1259n, this.f1260o);
            v.f(menuItem, this.f1261p, this.f1262q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                v.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                v.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f1253h = true;
            i(this.f1246a.add(this.f1247b, this.f1254i, this.f1255j, this.f1256k));
        }

        public SubMenu b() {
            this.f1253h = true;
            SubMenu addSubMenu = this.f1246a.addSubMenu(this.f1247b, this.f1254i, this.f1255j, this.f1256k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f1253h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f1241c.obtainStyledAttributes(attributeSet, f.j.f27724y1);
            this.f1247b = obtainStyledAttributes.getResourceId(f.j.A1, 0);
            this.f1248c = obtainStyledAttributes.getInt(f.j.C1, 0);
            this.f1249d = obtainStyledAttributes.getInt(f.j.D1, 0);
            this.f1250e = obtainStyledAttributes.getInt(f.j.E1, 0);
            this.f1251f = obtainStyledAttributes.getBoolean(f.j.B1, true);
            this.f1252g = obtainStyledAttributes.getBoolean(f.j.f27729z1, true);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void g(AttributeSet attributeSet) {
            k1 u10 = k1.u(g.this.f1241c, attributeSet, f.j.F1);
            this.f1254i = u10.n(f.j.I1, 0);
            this.f1255j = (u10.k(f.j.L1, this.f1248c) & (-65536)) | (u10.k(f.j.M1, this.f1249d) & 65535);
            this.f1256k = u10.p(f.j.N1);
            this.f1257l = u10.p(f.j.O1);
            this.f1258m = u10.n(f.j.G1, 0);
            this.f1259n = c(u10.o(f.j.P1));
            this.f1260o = u10.k(f.j.W1, 4096);
            this.f1261p = c(u10.o(f.j.Q1));
            this.f1262q = u10.k(f.j.f27601a2, 4096);
            this.f1263r = u10.s(f.j.R1) ? u10.a(f.j.R1, false) : this.f1250e;
            this.f1264s = u10.a(f.j.J1, false);
            this.f1265t = u10.a(f.j.K1, this.f1251f);
            this.f1266u = u10.a(f.j.H1, this.f1252g);
            this.f1267v = u10.k(f.j.f27607b2, -1);
            this.f1271z = u10.o(f.j.S1);
            this.f1268w = u10.n(f.j.T1, 0);
            this.f1269x = u10.o(f.j.V1);
            String o10 = u10.o(f.j.U1);
            this.f1270y = o10;
            boolean z10 = o10 != null;
            if (z10 && this.f1268w == 0 && this.f1269x == null) {
                this.A = (androidx.core.view.b) e(o10, g.f1238f, g.this.f1240b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = u10.p(f.j.X1);
            this.C = u10.p(f.j.f27613c2);
            if (u10.s(f.j.Z1)) {
                this.E = r0.e(u10.k(f.j.Z1, -1), this.E);
            } else {
                this.E = null;
            }
            if (u10.s(f.j.Y1)) {
                this.D = u10.c(f.j.Y1);
            } else {
                this.D = null;
            }
            u10.w();
            this.f1253h = false;
        }

        public void h() {
            this.f1247b = 0;
            this.f1248c = 0;
            this.f1249d = 0;
            this.f1250e = 0;
            this.f1251f = true;
            this.f1252g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f1237e = clsArr;
        f1238f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f1241c = context;
        Object[] objArr = {context};
        this.f1239a = objArr;
        this.f1240b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r15 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r15 == 3) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r15.equals(r8) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r8 = null;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b9, code lost:
    
        r15 = r13.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r15.equals("group") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r0.d() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r15 = r0.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r15 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r15.a() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (r15.equals("menu") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        if (r7 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r15.equals("group") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        r0.f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        if (r15.equals("item") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
    
        r0.g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        if (r15.equals("menu") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
    
        c(r13, r14, r0.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b7, code lost:
    
        r8 = r15;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c5, code lost:
    
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        r8 = null;
        r6 = false;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
    
        if (r6 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        if (r15 == 1) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
    }

    Object b() {
        if (this.f1242d == null) {
            this.f1242d = a(this.f1241c);
        }
        return this.f1242d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof x.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f1241c.getResources().getLayout(i10);
                    c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (IOException e10) {
                    throw new InflateException("Error inflating menu XML", e10);
                }
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }
}
