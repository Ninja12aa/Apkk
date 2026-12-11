package l;

import X2.AbstractC0322s4;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import i.AbstractC1449a;
import java.io.IOException;
import m.MenuC1570i;
import n.K;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: l.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1512c extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class[] f10592e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f10593f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f10594a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f10595b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f10596c;

    /* renamed from: d, reason: collision with root package name */
    public Object f10597d;

    static {
        Class[] clsArr = {Context.class};
        f10592e = clsArr;
        f10593f = clsArr;
    }

    public C1512c(Context context) {
        super(context);
        this.f10596c = context;
        Object[] objArr = {context};
        this.f10594a = objArr;
        this.f10595b = objArr;
    }

    public static Object a(Object obj) {
        return obj instanceof Activity ? obj : obj instanceof ContextWrapper ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v58 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        ?? r42;
        int i5;
        XmlResourceParser xmlResourceParser2;
        boolean z2;
        ColorStateList colorStateList;
        int resourceId;
        C1511b c1511b = new C1511b(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r42 = 1;
            i5 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z6 = false;
        boolean z7 = false;
        String str = null;
        while (!z6) {
            if (eventType == r42) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i5) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z7 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        z2 = r42;
                        z7 = false;
                        str = null;
                        eventType = xmlResourceParser2.next();
                        r42 = z2;
                        i5 = 2;
                        z7 = z7;
                    } else if (name2.equals("group")) {
                        c1511b.f10568b = 0;
                        c1511b.f10569c = 0;
                        c1511b.f10570d = 0;
                        c1511b.f10571e = 0;
                        c1511b.f10572f = r42;
                        c1511b.f10573g = r42;
                    } else if (name2.equals("item")) {
                        if (!c1511b.f10574h) {
                            c1511b.f10574h = r42;
                            c1511b.b(c1511b.f10567a.add(c1511b.f10568b, c1511b.f10575i, c1511b.j, c1511b.f10576k));
                        }
                    } else if (name2.equals("menu")) {
                        xmlResourceParser2 = xmlResourceParser;
                        z2 = r42;
                        z6 = z2;
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
                z2 = r42;
            } else {
                if (!z7) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    C1512c c1512c = c1511b.f10566D;
                    if (equals) {
                        TypedArray obtainStyledAttributes = c1512c.f10596c.obtainStyledAttributes(attributeSet, AbstractC1449a.f9968l);
                        c1511b.f10568b = obtainStyledAttributes.getResourceId(r42, 0);
                        c1511b.f10569c = obtainStyledAttributes.getInt(3, 0);
                        c1511b.f10570d = obtainStyledAttributes.getInt(4, 0);
                        c1511b.f10571e = obtainStyledAttributes.getInt(5, 0);
                        c1511b.f10572f = obtainStyledAttributes.getBoolean(2, r42);
                        c1511b.f10573g = obtainStyledAttributes.getBoolean(0, r42);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = c1512c.f10596c;
                            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1449a.f9969m);
                            c1511b.f10575i = obtainStyledAttributes2.getResourceId(2, 0);
                            c1511b.j = (obtainStyledAttributes2.getInt(5, c1511b.f10569c) & (-65536)) | (obtainStyledAttributes2.getInt(6, c1511b.f10570d) & 65535);
                            c1511b.f10576k = obtainStyledAttributes2.getText(7);
                            c1511b.f10577l = obtainStyledAttributes2.getText(8);
                            c1511b.f10578m = obtainStyledAttributes2.getResourceId(0, 0);
                            String string = obtainStyledAttributes2.getString(9);
                            c1511b.f10579n = string == null ? (char) 0 : string.charAt(0);
                            c1511b.f10580o = obtainStyledAttributes2.getInt(16, 4096);
                            String string2 = obtainStyledAttributes2.getString(10);
                            c1511b.f10581p = string2 == null ? (char) 0 : string2.charAt(0);
                            c1511b.f10582q = obtainStyledAttributes2.getInt(20, 4096);
                            if (obtainStyledAttributes2.hasValue(11)) {
                                c1511b.f10583r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c1511b.f10583r = c1511b.f10571e;
                            }
                            c1511b.f10584s = obtainStyledAttributes2.getBoolean(3, false);
                            c1511b.f10585t = obtainStyledAttributes2.getBoolean(4, c1511b.f10572f);
                            c1511b.f10586u = obtainStyledAttributes2.getBoolean(1, c1511b.f10573g);
                            c1511b.f10587v = obtainStyledAttributes2.getInt(21, -1);
                            c1511b.f10590y = obtainStyledAttributes2.getString(12);
                            c1511b.f10588w = obtainStyledAttributes2.getResourceId(13, 0);
                            c1511b.f10589x = obtainStyledAttributes2.getString(15);
                            String string3 = obtainStyledAttributes2.getString(14);
                            boolean z8 = string3 != null;
                            if (z8 && c1511b.f10588w == 0 && c1511b.f10589x == null) {
                                if (c1511b.a(string3, f10593f, c1512c.f10595b) != null) {
                                    throw new ClassCastException();
                                }
                            } else if (z8) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            c1511b.f10591z = obtainStyledAttributes2.getText(17);
                            c1511b.f10563A = obtainStyledAttributes2.getText(22);
                            if (obtainStyledAttributes2.hasValue(19)) {
                                c1511b.f10565C = K.c(obtainStyledAttributes2.getInt(19, -1), c1511b.f10565C);
                            } else {
                                c1511b.f10565C = null;
                            }
                            if (obtainStyledAttributes2.hasValue(18)) {
                                if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC0322s4.a(context, resourceId)) == null) {
                                    colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                }
                                c1511b.f10564B = colorStateList;
                            } else {
                                c1511b.f10564B = null;
                            }
                            obtainStyledAttributes2.recycle();
                            c1511b.f10574h = false;
                            xmlResourceParser2 = xmlResourceParser;
                            z2 = true;
                        } else if (name3.equals("menu")) {
                            z2 = true;
                            c1511b.f10574h = true;
                            SubMenu addSubMenu = c1511b.f10567a.addSubMenu(c1511b.f10568b, c1511b.f10575i, c1511b.j, c1511b.f10576k);
                            c1511b.b(addSubMenu.getItem());
                            xmlResourceParser2 = xmlResourceParser;
                            b(xmlResourceParser2, attributeSet, addSubMenu);
                        } else {
                            xmlResourceParser2 = xmlResourceParser;
                            z2 = true;
                            str = name3;
                            z7 = true;
                        }
                        eventType = xmlResourceParser2.next();
                        r42 = z2;
                        i5 = 2;
                        z7 = z7;
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
                z2 = r42;
            }
            eventType = xmlResourceParser2.next();
            r42 = z2;
            i5 = 2;
            z7 = z7;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i5, Menu menu) {
        if (!(menu instanceof MenuC1570i)) {
            super.inflate(i5, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z2 = false;
        try {
            try {
                xmlResourceParser = this.f10596c.getResources().getLayout(i5);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof MenuC1570i) {
                    MenuC1570i menuC1570i = (MenuC1570i) menu;
                    if (!menuC1570i.f10795m) {
                        menuC1570i.s();
                        z2 = true;
                    }
                }
                b(xmlResourceParser, asAttributeSet, menu);
                if (z2) {
                    ((MenuC1570i) menu).r();
                }
                xmlResourceParser.close();
            } catch (IOException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            } catch (XmlPullParserException e7) {
                throw new InflateException("Error inflating menu XML", e7);
            }
        } catch (Throwable th) {
            if (z2) {
                ((MenuC1570i) menu).r();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
