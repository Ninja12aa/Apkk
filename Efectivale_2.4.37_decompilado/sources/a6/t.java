package a6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.markers.KMappedMarker;
import okhttp3.internal._HeadersCommonKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t implements Iterable, KMappedMarker {

    /* renamed from: e, reason: collision with root package name */
    public static final b f337e = new b(null);

    /* renamed from: f, reason: collision with root package name */
    public static final t f338f = new t(new String[0]);

    /* renamed from: b, reason: collision with root package name */
    private final String[] f339b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f340a = new ArrayList(20);

        public final a a(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            return _HeadersCommonKt.commonAdd(this, str, str2);
        }

        public final a b(t tVar) {
            s5.h.f(tVar, "headers");
            return _HeadersCommonKt.commonAddAll(this, tVar);
        }

        public final a c(String str) {
            s5.h.f(str, "line");
            int R = kotlin.text.l.R(str, ':', 1, false, 4, null);
            if (R != -1) {
                String substring = str.substring(0, R);
                s5.h.e(substring, "substring(...)");
                String substring2 = str.substring(R + 1);
                s5.h.e(substring2, "substring(...)");
                d(substring, substring2);
                return this;
            }
            if (str.charAt(0) == ':') {
                String substring3 = str.substring(1);
                s5.h.e(substring3, "substring(...)");
                d("", substring3);
                return this;
            }
            d("", str);
            return this;
        }

        public final a d(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            return _HeadersCommonKt.commonAddLenient(this, str, str2);
        }

        public final t e() {
            return _HeadersCommonKt.commonBuild(this);
        }

        public final String f(String str) {
            s5.h.f(str, "name");
            return _HeadersCommonKt.commonGet(this, str);
        }

        public final List g() {
            return this.f340a;
        }

        public final a h(String str) {
            s5.h.f(str, "name");
            return _HeadersCommonKt.commonRemoveAll(this, str);
        }

        public final a i(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            return _HeadersCommonKt.commonSet(this, str, str2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        public final t a(String... strArr) {
            s5.h.f(strArr, "namesAndValues");
            return _HeadersCommonKt.commonHeadersOf((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        private b() {
        }
    }

    public t(String[] strArr) {
        s5.h.f(strArr, "namesAndValues");
        this.f339b = strArr;
    }

    public static final t e(String... strArr) {
        return f337e.a(strArr);
    }

    public final String a(String str) {
        s5.h.f(str, "name");
        return _HeadersCommonKt.commonHeadersGet(this.f339b, str);
    }

    public final String[] b() {
        return this.f339b;
    }

    public final String c(int i6) {
        return _HeadersCommonKt.commonName(this, i6);
    }

    public final a d() {
        return _HeadersCommonKt.commonNewBuilder(this);
    }

    public boolean equals(Object obj) {
        return _HeadersCommonKt.commonEquals(this, obj);
    }

    public final String f(int i6) {
        return _HeadersCommonKt.commonValue(this, i6);
    }

    public final List g(String str) {
        s5.h.f(str, "name");
        return _HeadersCommonKt.commonValues(this, str);
    }

    public int hashCode() {
        return _HeadersCommonKt.commonHashCode(this);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return _HeadersCommonKt.commonIterator(this);
    }

    public final int size() {
        return this.f339b.length / 2;
    }

    public String toString() {
        return _HeadersCommonKt.commonToString(this);
    }
}
