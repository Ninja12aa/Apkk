package l;

import O2.AbstractC0192d7;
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
import com.google.android.libraries.barhopper.RecognitionOptions;
import i.AbstractC1040a;
import java.io.IOException;
import m.h;
import n.K;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1377c extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class[] f11461e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f11462f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f11463a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f11464b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f11465c;

    /* renamed from: d, reason: collision with root package name */
    public Object f11466d;

    static {
        Class[] clsArr = {Context.class};
        f11461e = clsArr;
        f11462f = clsArr;
    }

    public C1377c(Context context) {
        super(context);
        this.f11465c = context;
        Object[] objArr = {context};
        this.f11463a = objArr;
        this.f11464b = objArr;
    }

    public static Object a(Object obj) {
        if (obj instanceof Activity) {
            return obj;
        }
        if (obj instanceof ContextWrapper) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        int i6;
        XmlPullParser xmlPullParser2;
        char charAt;
        char charAt2;
        boolean z3;
        ColorStateList colorStateList;
        int resourceId;
        C1376b c1376b = new C1376b(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i6 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z4 = false;
        boolean z6 = false;
        String str = null;
        while (!z4) {
            if (eventType != 1) {
                if (eventType != i6) {
                    if (eventType == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z6 && name2.equals(str)) {
                            xmlPullParser2 = xmlPullParser;
                            z6 = false;
                            str = null;
                            eventType = xmlPullParser2.next();
                            i6 = 2;
                            z4 = z4;
                            z6 = z6;
                        } else if (name2.equals("group")) {
                            c1376b.f11437b = 0;
                            c1376b.f11438c = 0;
                            c1376b.f11439d = 0;
                            c1376b.f11440e = 0;
                            c1376b.f11441f = true;
                            c1376b.f11442g = true;
                        } else if (name2.equals("item")) {
                            if (!c1376b.f11443h) {
                                c1376b.f11443h = true;
                                c1376b.b(c1376b.f11436a.add(c1376b.f11437b, c1376b.f11444i, c1376b.j, c1376b.f11445k));
                            }
                        } else if (name2.equals("menu")) {
                            xmlPullParser2 = xmlPullParser;
                            z4 = true;
                        }
                    }
                    xmlPullParser2 = xmlPullParser;
                    z4 = z4;
                } else {
                    if (!z6) {
                        String name3 = xmlPullParser.getName();
                        boolean equals = name3.equals("group");
                        Context context = this.f11465c;
                        if (equals) {
                            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1040a.f7692l);
                            c1376b.f11437b = obtainStyledAttributes.getResourceId(1, 0);
                            c1376b.f11438c = obtainStyledAttributes.getInt(3, 0);
                            c1376b.f11439d = obtainStyledAttributes.getInt(4, 0);
                            c1376b.f11440e = obtainStyledAttributes.getInt(5, 0);
                            c1376b.f11441f = obtainStyledAttributes.getBoolean(2, true);
                            c1376b.f11442g = obtainStyledAttributes.getBoolean(0, true);
                            obtainStyledAttributes.recycle();
                        } else {
                            if (name3.equals("item")) {
                                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1040a.f7693m);
                                c1376b.f11444i = obtainStyledAttributes2.getResourceId(2, 0);
                                c1376b.j = (obtainStyledAttributes2.getInt(5, c1376b.f11438c) & (-65536)) | (obtainStyledAttributes2.getInt(6, c1376b.f11439d) & 65535);
                                c1376b.f11445k = obtainStyledAttributes2.getText(7);
                                c1376b.f11446l = obtainStyledAttributes2.getText(8);
                                c1376b.f11447m = obtainStyledAttributes2.getResourceId(0, 0);
                                String string = obtainStyledAttributes2.getString(9);
                                if (string == null) {
                                    charAt = 0;
                                } else {
                                    charAt = string.charAt(0);
                                }
                                c1376b.f11448n = charAt;
                                c1376b.f11449o = obtainStyledAttributes2.getInt(16, RecognitionOptions.AZTEC);
                                String string2 = obtainStyledAttributes2.getString(10);
                                if (string2 == null) {
                                    charAt2 = 0;
                                } else {
                                    charAt2 = string2.charAt(0);
                                }
                                c1376b.f11450p = charAt2;
                                c1376b.f11451q = obtainStyledAttributes2.getInt(20, RecognitionOptions.AZTEC);
                                if (obtainStyledAttributes2.hasValue(11)) {
                                    c1376b.f11452r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                                } else {
                                    c1376b.f11452r = c1376b.f11440e;
                                }
                                c1376b.f11453s = obtainStyledAttributes2.getBoolean(3, false);
                                c1376b.f11454t = obtainStyledAttributes2.getBoolean(4, c1376b.f11441f);
                                c1376b.f11455u = obtainStyledAttributes2.getBoolean(1, c1376b.f11442g);
                                c1376b.f11456v = obtainStyledAttributes2.getInt(21, -1);
                                c1376b.f11459y = obtainStyledAttributes2.getString(12);
                                c1376b.f11457w = obtainStyledAttributes2.getResourceId(13, 0);
                                c1376b.f11458x = obtainStyledAttributes2.getString(15);
                                String string3 = obtainStyledAttributes2.getString(14);
                                if (string3 != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 && c1376b.f11457w == 0 && c1376b.f11458x == null) {
                                    if (c1376b.a(string3, f11462f, this.f11464b) != null) {
                                        throw new ClassCastException();
                                    }
                                } else if (z3) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c1376b.f11460z = obtainStyledAttributes2.getText(17);
                                c1376b.f11432A = obtainStyledAttributes2.getText(22);
                                if (obtainStyledAttributes2.hasValue(19)) {
                                    c1376b.f11434C = K.c(obtainStyledAttributes2.getInt(19, -1), c1376b.f11434C);
                                } else {
                                    c1376b.f11434C = null;
                                }
                                if (obtainStyledAttributes2.hasValue(18)) {
                                    if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC0192d7.a(context, resourceId)) == null) {
                                        colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                    }
                                    c1376b.f11433B = colorStateList;
                                } else {
                                    c1376b.f11433B = null;
                                }
                                obtainStyledAttributes2.recycle();
                                c1376b.f11443h = false;
                                xmlPullParser2 = xmlPullParser;
                            } else if (name3.equals("menu")) {
                                c1376b.f11443h = true;
                                SubMenu addSubMenu = c1376b.f11436a.addSubMenu(c1376b.f11437b, c1376b.f11444i, c1376b.j, c1376b.f11445k);
                                c1376b.b(addSubMenu.getItem());
                                xmlPullParser2 = xmlPullParser;
                                b(xmlPullParser2, attributeSet, addSubMenu);
                            } else {
                                xmlPullParser2 = xmlPullParser;
                                str = name3;
                                z6 = true;
                            }
                            eventType = xmlPullParser2.next();
                            i6 = 2;
                            z4 = z4;
                            z6 = z6;
                        }
                    }
                    xmlPullParser2 = xmlPullParser;
                    z4 = z4;
                }
                eventType = xmlPullParser2.next();
                i6 = 2;
                z4 = z4;
                z6 = z6;
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i6, Menu menu) {
        if (!(menu instanceof h)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z3 = false;
        try {
            try {
                xmlResourceParser = this.f11465c.getResources().getLayout(i6);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof h) {
                    h hVar = (h) menu;
                    if (!hVar.f11635m) {
                        hVar.s();
                        z3 = true;
                    }
                }
                b(xmlResourceParser, asAttributeSet, menu);
                if (z3) {
                    ((h) menu).r();
                }
                xmlResourceParser.close();
            } catch (IOException e5) {
                throw new InflateException("Error inflating menu XML", e5);
            } catch (XmlPullParserException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            }
        } catch (Throwable th) {
            if (z3) {
                ((h) menu).r();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
