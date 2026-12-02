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
import androidx.appcompat.view.menu.h;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.p0;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.MenuItemCompat;
import c.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final Class[] f867e;

    /* renamed from: f, reason: collision with root package name */
    static final Class[] f868f;

    /* renamed from: a, reason: collision with root package name */
    final Object[] f869a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f870b;

    /* renamed from: c, reason: collision with root package name */
    Context f871c;

    /* renamed from: d, reason: collision with root package name */
    private Object f872d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final Class[] f873c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        private Object f874a;

        /* renamed from: b, reason: collision with root package name */
        private Method f875b;

        public a(Object obj, String str) {
            this.f874a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f875b = cls.getMethod(str, f873c);
            } catch (Exception e6) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e6);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f875b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f875b.invoke(this.f874a, menuItem)).booleanValue();
                }
                this.f875b.invoke(this.f874a, menuItem);
                return true;
            } catch (Exception e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b {
        ActionProvider A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a, reason: collision with root package name */
        private Menu f876a;

        /* renamed from: b, reason: collision with root package name */
        private int f877b;

        /* renamed from: c, reason: collision with root package name */
        private int f878c;

        /* renamed from: d, reason: collision with root package name */
        private int f879d;

        /* renamed from: e, reason: collision with root package name */
        private int f880e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f881f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f882g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f883h;

        /* renamed from: i, reason: collision with root package name */
        private int f884i;

        /* renamed from: j, reason: collision with root package name */
        private int f885j;

        /* renamed from: k, reason: collision with root package name */
        private CharSequence f886k;

        /* renamed from: l, reason: collision with root package name */
        private CharSequence f887l;

        /* renamed from: m, reason: collision with root package name */
        private int f888m;

        /* renamed from: n, reason: collision with root package name */
        private char f889n;

        /* renamed from: o, reason: collision with root package name */
        private int f890o;

        /* renamed from: p, reason: collision with root package name */
        private char f891p;

        /* renamed from: q, reason: collision with root package name */
        private int f892q;

        /* renamed from: r, reason: collision with root package name */
        private int f893r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f894s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f895t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f896u;

        /* renamed from: v, reason: collision with root package name */
        private int f897v;

        /* renamed from: w, reason: collision with root package name */
        private int f898w;

        /* renamed from: x, reason: collision with root package name */
        private String f899x;

        /* renamed from: y, reason: collision with root package name */
        private String f900y;

        /* renamed from: z, reason: collision with root package name */
        private String f901z;

        public b(Menu menu) {
            this.f876a = menu;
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
                Constructor<?> constructor = Class.forName(str, false, e.this.f871c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e6) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e6);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z6;
            MenuItem enabled = menuItem.setChecked(this.f894s).setVisible(this.f895t).setEnabled(this.f896u);
            boolean z7 = false;
            if (this.f893r >= 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            enabled.setCheckable(z6).setTitleCondensed(this.f887l).setIcon(this.f888m);
            int i6 = this.f897v;
            if (i6 >= 0) {
                menuItem.setShowAsAction(i6);
            }
            if (this.f901z != null) {
                if (!e.this.f871c.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new a(e.this.b(), this.f901z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f893r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof h) {
                    ((h) menuItem).h(true);
                }
            }
            String str = this.f899x;
            if (str != null) {
                menuItem.setActionView((View) e(str, e.f867e, e.this.f869a));
                z7 = true;
            }
            int i7 = this.f898w;
            if (i7 > 0) {
                if (!z7) {
                    menuItem.setActionView(i7);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            ActionProvider actionProvider = this.A;
            if (actionProvider != null) {
                MenuItemCompat.a(menuItem, actionProvider);
            }
            MenuItemCompat.c(menuItem, this.B);
            MenuItemCompat.g(menuItem, this.C);
            MenuItemCompat.b(menuItem, this.f889n, this.f890o);
            MenuItemCompat.f(menuItem, this.f891p, this.f892q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                MenuItemCompat.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                MenuItemCompat.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f883h = true;
            i(this.f876a.add(this.f877b, this.f884i, this.f885j, this.f886k));
        }

        public SubMenu b() {
            this.f883h = true;
            SubMenu addSubMenu = this.f876a.addSubMenu(this.f877b, this.f884i, this.f885j, this.f886k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f883h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = e.this.f871c.obtainStyledAttributes(attributeSet, j.f5632o1);
            this.f877b = obtainStyledAttributes.getResourceId(j.f5642q1, 0);
            this.f878c = obtainStyledAttributes.getInt(j.f5652s1, 0);
            this.f879d = obtainStyledAttributes.getInt(j.f5657t1, 0);
            this.f880e = obtainStyledAttributes.getInt(j.f5662u1, 0);
            this.f881f = obtainStyledAttributes.getBoolean(j.f5647r1, true);
            this.f882g = obtainStyledAttributes.getBoolean(j.f5637p1, true);
            obtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            boolean z6;
            p0 u6 = p0.u(e.this.f871c, attributeSet, j.f5667v1);
            this.f884i = u6.n(j.f5682y1, 0);
            this.f885j = (u6.k(j.B1, this.f878c) & (-65536)) | (u6.k(j.C1, this.f879d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            this.f886k = u6.p(j.D1);
            this.f887l = u6.p(j.E1);
            this.f888m = u6.n(j.f5672w1, 0);
            this.f889n = c(u6.o(j.F1));
            this.f890o = u6.k(j.M1, 4096);
            this.f891p = c(u6.o(j.G1));
            this.f892q = u6.k(j.Q1, 4096);
            int i6 = j.H1;
            if (u6.s(i6)) {
                this.f893r = u6.a(i6, false) ? 1 : 0;
            } else {
                this.f893r = this.f880e;
            }
            this.f894s = u6.a(j.f5687z1, false);
            this.f895t = u6.a(j.A1, this.f881f);
            this.f896u = u6.a(j.f5677x1, this.f882g);
            this.f897v = u6.k(j.R1, -1);
            this.f901z = u6.o(j.I1);
            this.f898w = u6.n(j.J1, 0);
            this.f899x = u6.o(j.L1);
            String o6 = u6.o(j.K1);
            this.f900y = o6;
            if (o6 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6 && this.f898w == 0 && this.f899x == null) {
                this.A = (ActionProvider) e(o6, e.f868f, e.this.f870b);
            } else {
                if (z6) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = u6.p(j.N1);
            this.C = u6.p(j.S1);
            int i7 = j.P1;
            if (u6.s(i7)) {
                this.E = c0.d(u6.k(i7, -1), this.E);
            } else {
                this.E = null;
            }
            int i8 = j.O1;
            if (u6.s(i8)) {
                this.D = u6.c(i8);
            } else {
                this.D = null;
            }
            u6.w();
            this.f883h = false;
        }

        public void h() {
            this.f877b = 0;
            this.f878c = 0;
            this.f879d = 0;
            this.f880e = 0;
            this.f881f = true;
            this.f882g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f867e = clsArr;
        f868f = clsArr;
    }

    public e(Context context) {
        super(context);
        this.f871c = context;
        Object[] objArr = {context};
        this.f869a = objArr;
        this.f870b = objArr;
    }

    private Object a(Object obj) {
        if (obj instanceof Activity) {
            return obj;
        }
        if (obj instanceof ContextWrapper) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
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
    
        r7 = false;
        r8 = null;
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
    
        r6 = false;
        r7 = false;
        r8 = null;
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
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
    }

    Object b() {
        if (this.f872d == null) {
            this.f872d = a(this.f871c);
        }
        return this.f872d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i6, Menu menu) {
        if (!(menu instanceof SupportMenu)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f871c.getResources().getLayout(i6);
                    c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (IOException e6) {
                    throw new InflateException("Error inflating menu XML", e6);
                }
            } catch (XmlPullParserException e7) {
                throw new InflateException("Error inflating menu XML", e7);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }
}
