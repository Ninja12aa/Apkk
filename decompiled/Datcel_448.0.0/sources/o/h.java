package o;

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
import j.AbstractC0847a;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p.o;
import q.AbstractC1125m0;

/* loaded from: classes.dex */
public final class h extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class[] f14483e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f14484f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f14485a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f14486b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f14487c;

    /* renamed from: d, reason: collision with root package name */
    public Object f14488d;

    static {
        Class[] clsArr = {Context.class};
        f14483e = clsArr;
        f14484f = clsArr;
    }

    public h(Context context) {
        super(context);
        this.f14487c = context;
        Object[] objArr = {context};
        this.f14485a = objArr;
        this.f14486b = objArr;
    }

    public static Object a(Object obj) {
        return obj instanceof Activity ? obj : obj instanceof ContextWrapper ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        ?? r42;
        int i9;
        XmlResourceParser xmlResourceParser2;
        boolean z8;
        ColorStateList colorStateList;
        int resourceId;
        g gVar = new g(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r42 = 1;
            i9 = 2;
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
        boolean z9 = false;
        boolean z10 = false;
        String str = null;
        while (!z9) {
            if (eventType == r42) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i9) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z10 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        z8 = r42;
                        z10 = false;
                        str = null;
                        eventType = xmlResourceParser2.next();
                        r42 = z8;
                        i9 = 2;
                        z10 = z10;
                    } else if (name2.equals("group")) {
                        gVar.f14460b = 0;
                        gVar.f14461c = 0;
                        gVar.f14462d = 0;
                        gVar.f14463e = 0;
                        gVar.f14464f = r42;
                        gVar.f14465g = r42;
                    } else if (name2.equals("item")) {
                        if (!gVar.f14466h) {
                            o oVar = gVar.f14482z;
                            if (oVar == null || !oVar.f14870b.hasSubMenu()) {
                                gVar.f14466h = r42;
                                gVar.b(gVar.f14459a.add(gVar.f14460b, gVar.f14467i, gVar.f14468j, gVar.f14469k));
                            } else {
                                gVar.f14466h = r42;
                                gVar.b(gVar.f14459a.addSubMenu(gVar.f14460b, gVar.f14467i, gVar.f14468j, gVar.f14469k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        xmlResourceParser2 = xmlResourceParser;
                        z8 = r42;
                        z9 = z8;
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
                z8 = r42;
            } else {
                if (!z10) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    h hVar = gVar.f14458E;
                    if (equals) {
                        TypedArray obtainStyledAttributes = hVar.f14487c.obtainStyledAttributes(attributeSet, AbstractC0847a.f13289p);
                        gVar.f14460b = obtainStyledAttributes.getResourceId(r42, 0);
                        gVar.f14461c = obtainStyledAttributes.getInt(3, 0);
                        gVar.f14462d = obtainStyledAttributes.getInt(4, 0);
                        gVar.f14463e = obtainStyledAttributes.getInt(5, 0);
                        gVar.f14464f = obtainStyledAttributes.getBoolean(2, r42);
                        gVar.f14465g = obtainStyledAttributes.getBoolean(0, r42);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = hVar.f14487c;
                            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13290q);
                            gVar.f14467i = obtainStyledAttributes2.getResourceId(2, 0);
                            gVar.f14468j = (obtainStyledAttributes2.getInt(5, gVar.f14461c) & (-65536)) | (obtainStyledAttributes2.getInt(6, gVar.f14462d) & 65535);
                            gVar.f14469k = obtainStyledAttributes2.getText(7);
                            gVar.l = obtainStyledAttributes2.getText(8);
                            gVar.m = obtainStyledAttributes2.getResourceId(0, 0);
                            String string = obtainStyledAttributes2.getString(9);
                            gVar.f14470n = string == null ? (char) 0 : string.charAt(0);
                            gVar.f14471o = obtainStyledAttributes2.getInt(16, 4096);
                            String string2 = obtainStyledAttributes2.getString(10);
                            gVar.f14472p = string2 == null ? (char) 0 : string2.charAt(0);
                            gVar.f14473q = obtainStyledAttributes2.getInt(20, 4096);
                            if (obtainStyledAttributes2.hasValue(11)) {
                                gVar.f14474r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                gVar.f14474r = gVar.f14463e;
                            }
                            gVar.f14475s = obtainStyledAttributes2.getBoolean(3, false);
                            gVar.f14476t = obtainStyledAttributes2.getBoolean(4, gVar.f14464f);
                            gVar.f14477u = obtainStyledAttributes2.getBoolean(1, gVar.f14465g);
                            gVar.f14478v = obtainStyledAttributes2.getInt(21, -1);
                            gVar.f14481y = obtainStyledAttributes2.getString(12);
                            gVar.f14479w = obtainStyledAttributes2.getResourceId(13, 0);
                            gVar.f14480x = obtainStyledAttributes2.getString(15);
                            String string3 = obtainStyledAttributes2.getString(14);
                            boolean z11 = string3 != null;
                            if (z11 && gVar.f14479w == 0 && gVar.f14480x == null) {
                                gVar.f14482z = (o) gVar.a(string3, f14484f, hVar.f14486b);
                            } else {
                                if (z11) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                gVar.f14482z = null;
                            }
                            gVar.f14454A = obtainStyledAttributes2.getText(17);
                            gVar.f14455B = obtainStyledAttributes2.getText(22);
                            if (obtainStyledAttributes2.hasValue(19)) {
                                gVar.f14457D = AbstractC1125m0.c(obtainStyledAttributes2.getInt(19, -1), gVar.f14457D);
                            } else {
                                gVar.f14457D = null;
                            }
                            if (obtainStyledAttributes2.hasValue(18)) {
                                if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = J.d.c(context, resourceId)) == null) {
                                    colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                }
                                gVar.f14456C = colorStateList;
                            } else {
                                gVar.f14456C = null;
                            }
                            obtainStyledAttributes2.recycle();
                            gVar.f14466h = false;
                            xmlResourceParser2 = xmlResourceParser;
                            z8 = true;
                        } else if (name3.equals("menu")) {
                            z8 = true;
                            gVar.f14466h = true;
                            SubMenu addSubMenu = gVar.f14459a.addSubMenu(gVar.f14460b, gVar.f14467i, gVar.f14468j, gVar.f14469k);
                            gVar.b(addSubMenu.getItem());
                            xmlResourceParser2 = xmlResourceParser;
                            b(xmlResourceParser2, attributeSet, addSubMenu);
                        } else {
                            xmlResourceParser2 = xmlResourceParser;
                            z8 = true;
                            str = name3;
                            z10 = true;
                        }
                        eventType = xmlResourceParser2.next();
                        r42 = z8;
                        i9 = 2;
                        z10 = z10;
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
                z8 = r42;
            }
            eventType = xmlResourceParser2.next();
            r42 = z8;
            i9 = 2;
            z10 = z10;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i9, Menu menu) {
        if (!(menu instanceof p.l)) {
            super.inflate(i9, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z8 = false;
        try {
            try {
                xmlResourceParser = this.f14487c.getResources().getLayout(i9);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof p.l) {
                    p.l lVar = (p.l) menu;
                    if (!lVar.f14816C) {
                        lVar.w();
                        z8 = true;
                    }
                }
                b(xmlResourceParser, asAttributeSet, menu);
                if (z8) {
                    ((p.l) menu).v();
                }
                xmlResourceParser.close();
            } catch (IOException e9) {
                throw new InflateException("Error inflating menu XML", e9);
            } catch (XmlPullParserException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            }
        } catch (Throwable th) {
            if (z8) {
                ((p.l) menu).v();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
