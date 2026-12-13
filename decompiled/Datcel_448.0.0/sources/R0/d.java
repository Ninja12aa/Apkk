package R0;

import android.util.Pair;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import v0.C1342E;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f5684a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5685b;

    /* renamed from: c, reason: collision with root package name */
    public final d f5686c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f5687d = new LinkedList();

    public d(d dVar, String str, String str2) {
        this.f5686c = dVar;
        this.f5684a = str;
        this.f5685b = str2;
    }

    public static int g(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return -1;
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e9) {
            throw C1342E.b(null, e9);
        }
    }

    public static long h(XmlPullParser xmlPullParser, String str, long j9) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j9;
        }
        try {
            return Long.parseLong(attributeValue);
        } catch (NumberFormatException e9) {
            throw C1342E.b(null, e9);
        }
    }

    public static int i(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            throw new e(str, 0);
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e9) {
            throw C1342E.b(null, e9);
        }
    }

    public abstract Object b();

    public final Object c(String str) {
        int i9 = 0;
        while (true) {
            LinkedList linkedList = this.f5687d;
            if (i9 >= linkedList.size()) {
                d dVar = this.f5686c;
                if (dVar == null) {
                    return null;
                }
                return dVar.c(str);
            }
            Pair pair = (Pair) linkedList.get(i9);
            if (((String) pair.first).equals(str)) {
                return pair.second;
            }
            i9++;
        }
    }

    public boolean d(String str) {
        return false;
    }

    public final Object e(XmlPullParser xmlPullParser) {
        boolean z8 = false;
        int i9 = 0;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            d dVar = null;
            if (eventType == 1) {
                return null;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (this.f5685b.equals(name)) {
                    j(xmlPullParser);
                    z8 = true;
                } else if (z8) {
                    if (i9 > 0) {
                        i9++;
                    } else if (d(name)) {
                        j(xmlPullParser);
                    } else {
                        boolean equals = "QualityLevel".equals(name);
                        String str = this.f5684a;
                        if (equals) {
                            dVar = new g(this, str, "QualityLevel");
                        } else if ("Protection".equals(name)) {
                            dVar = new f(this, str, "Protection");
                        } else if ("StreamIndex".equals(name)) {
                            dVar = new i(this, str);
                        }
                        if (dVar == null) {
                            i9 = 1;
                        } else {
                            a(dVar.e(xmlPullParser));
                        }
                    }
                }
            } else if (eventType != 3) {
                if (eventType == 4 && z8 && i9 == 0) {
                    k(xmlPullParser);
                }
            } else if (!z8) {
                continue;
            } else if (i9 > 0) {
                i9--;
            } else {
                String name2 = xmlPullParser.getName();
                f(xmlPullParser);
                if (!d(name2)) {
                    return b();
                }
            }
            xmlPullParser.next();
        }
    }

    public abstract void j(XmlPullParser xmlPullParser);

    public final void l(Object obj, String str) {
        this.f5687d.add(Pair.create(str, obj));
    }

    public void a(Object obj) {
    }

    public void f(XmlPullParser xmlPullParser) {
    }

    public void k(XmlPullParser xmlPullParser) {
    }
}
