package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.annotation.DoNotInline;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class FontResourcesParserCompat {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface FamilyResourceEntry {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FetchStrategy {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        static int a(TypedArray typedArray, int i6) {
            return typedArray.getType(i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements FamilyResourceEntry {

        /* renamed from: a, reason: collision with root package name */
        private final c[] f2678a;

        public b(c[] cVarArr) {
            this.f2678a = cVarArr;
        }

        public c[] a() {
            return this.f2678a;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f2679a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2680b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f2681c;

        /* renamed from: d, reason: collision with root package name */
        private final String f2682d;

        /* renamed from: e, reason: collision with root package name */
        private final int f2683e;

        /* renamed from: f, reason: collision with root package name */
        private final int f2684f;

        public c(String str, int i6, boolean z6, String str2, int i7, int i8) {
            this.f2679a = str;
            this.f2680b = i6;
            this.f2681c = z6;
            this.f2682d = str2;
            this.f2683e = i7;
            this.f2684f = i8;
        }

        public String a() {
            return this.f2679a;
        }

        public int b() {
            return this.f2684f;
        }

        public int c() {
            return this.f2683e;
        }

        public String d() {
            return this.f2682d;
        }

        public int e() {
            return this.f2680b;
        }

        public boolean f() {
            return this.f2681c;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d implements FamilyResourceEntry {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.core.provider.e f2685a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2686b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2687c;

        /* renamed from: d, reason: collision with root package name */
        private final String f2688d;

        public d(androidx.core.provider.e eVar, int i6, int i7, String str) {
            this.f2685a = eVar;
            this.f2687c = i6;
            this.f2686b = i7;
            this.f2688d = str;
        }

        public int a() {
            return this.f2687c;
        }

        public androidx.core.provider.e b() {
            return this.f2685a;
        }

        public String c() {
            return this.f2688d;
        }

        public int d() {
            return this.f2686b;
        }
    }

    private static int a(TypedArray typedArray, int i6) {
        return a.a(typedArray, i6);
    }

    public static FamilyResourceEntry b(XmlPullParser xmlPullParser, Resources resources) {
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

    public static List c(Resources resources, int i6) {
        if (i6 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i7 = 0; i7 < obtainTypedArray.length(); i7++) {
                    int resourceId = obtainTypedArray.getResourceId(i7, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i6)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    private static FamilyResourceEntry d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static FamilyResourceEntry e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), p.d.f14306h);
        String string = obtainAttributes.getString(p.d.f14307i);
        String string2 = obtainAttributes.getString(p.d.f14311m);
        String string3 = obtainAttributes.getString(p.d.f14312n);
        int resourceId = obtainAttributes.getResourceId(p.d.f14308j, 0);
        int integer = obtainAttributes.getInteger(p.d.f14309k, 1);
        int integer2 = obtainAttributes.getInteger(p.d.f14310l, 500);
        String string4 = obtainAttributes.getString(p.d.f14313o);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new d(new androidx.core.provider.e(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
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
        return new b((c[]) arrayList.toArray(new c[0]));
    }

    private static c f(XmlPullParser xmlPullParser, Resources resources) {
        boolean z6;
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), p.d.f14314p);
        int i6 = p.d.f14323y;
        if (!obtainAttributes.hasValue(i6)) {
            i6 = p.d.f14316r;
        }
        int i7 = obtainAttributes.getInt(i6, 400);
        int i8 = p.d.f14321w;
        if (!obtainAttributes.hasValue(i8)) {
            i8 = p.d.f14317s;
        }
        if (1 == obtainAttributes.getInt(i8, 0)) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i9 = p.d.f14324z;
        if (!obtainAttributes.hasValue(i9)) {
            i9 = p.d.f14318t;
        }
        int i10 = p.d.f14322x;
        if (!obtainAttributes.hasValue(i10)) {
            i10 = p.d.f14319u;
        }
        String string = obtainAttributes.getString(i10);
        int i11 = obtainAttributes.getInt(i9, 0);
        int i12 = p.d.f14320v;
        if (!obtainAttributes.hasValue(i12)) {
            i12 = p.d.f14315q;
        }
        int resourceId = obtainAttributes.getResourceId(i12, 0);
        String string2 = obtainAttributes.getString(i12);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new c(string2, i7, z6, string, i11, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlPullParser.next();
            if (next != 2) {
                if (next == 3) {
                    i6--;
                }
            } else {
                i6++;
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
