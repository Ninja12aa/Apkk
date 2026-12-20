package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import com.google.api.client.http.HttpStatusCodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class e {

    static class a {
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    public interface b {
    }

    public static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final d[] f2757a;

        public c(d[] dVarArr) {
            this.f2757a = dVarArr;
        }

        public d[] a() {
            return this.f2757a;
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f2758a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2759b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f2760c;

        /* renamed from: d, reason: collision with root package name */
        private final String f2761d;

        /* renamed from: e, reason: collision with root package name */
        private final int f2762e;

        /* renamed from: f, reason: collision with root package name */
        private final int f2763f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f2758a = str;
            this.f2759b = i10;
            this.f2760c = z10;
            this.f2761d = str2;
            this.f2762e = i11;
            this.f2763f = i12;
        }

        public String a() {
            return this.f2758a;
        }

        public int b() {
            return this.f2763f;
        }

        public int c() {
            return this.f2762e;
        }

        public String d() {
            return this.f2761d;
        }

        public int e() {
            return this.f2759b;
        }

        public boolean f() {
            return this.f2760c;
        }
    }

    /* renamed from: androidx.core.content.res.e$e, reason: collision with other inner class name */
    public static final class C0028e implements b {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.core.provider.e f2764a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2765b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2766c;

        /* renamed from: d, reason: collision with root package name */
        private final String f2767d;

        public C0028e(androidx.core.provider.e eVar, int i10, int i11, String str) {
            this.f2764a = eVar;
            this.f2766c = i10;
            this.f2765b = i11;
            this.f2767d = str;
        }

        public int a() {
            return this.f2766c;
        }

        public androidx.core.provider.e b() {
            return this.f2764a;
        }

        public String c() {
            return this.f2767d;
        }

        public int d() {
            return this.f2765b;
        }
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < obtainTypedArray.length(); i11++) {
                    int resourceId = obtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), w.d.f35345h);
        String string = obtainAttributes.getString(w.d.f35346i);
        String string2 = obtainAttributes.getString(w.d.f35350m);
        String string3 = obtainAttributes.getString(w.d.f35351n);
        int resourceId = obtainAttributes.getResourceId(w.d.f35347j, 0);
        int integer = obtainAttributes.getInteger(w.d.f35348k, 1);
        int integer2 = obtainAttributes.getInteger(w.d.f35349l, 500);
        String string4 = obtainAttributes.getString(w.d.f35352o);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new C0028e(new androidx.core.provider.e(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), w.d.f35353p);
        int i10 = obtainAttributes.getInt(obtainAttributes.hasValue(w.d.f35362y) ? w.d.f35362y : w.d.f35355r, HttpStatusCodes.STATUS_CODE_BAD_REQUEST);
        boolean z10 = 1 == obtainAttributes.getInt(obtainAttributes.hasValue(w.d.f35360w) ? w.d.f35360w : w.d.f35356s, 0);
        int i11 = obtainAttributes.hasValue(w.d.f35363z) ? w.d.f35363z : w.d.f35357t;
        String string = obtainAttributes.getString(obtainAttributes.hasValue(w.d.f35361x) ? w.d.f35361x : w.d.f35358u);
        int i12 = obtainAttributes.getInt(i11, 0);
        int i13 = obtainAttributes.hasValue(w.d.f35359v) ? w.d.f35359v : w.d.f35354q;
        int resourceId = obtainAttributes.getResourceId(i13, 0);
        String string2 = obtainAttributes.getString(i13);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
