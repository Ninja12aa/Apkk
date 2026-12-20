package ha;

import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f28722a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f28723b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f28724c;

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f28725d;

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f28726e;

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f28727f;

    /* renamed from: g, reason: collision with root package name */
    public static final Charset f28728g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile Charset f28729h;

    /* renamed from: i, reason: collision with root package name */
    private static volatile Charset f28730i;

    static {
        Charset forName = Charset.forName("UTF-8");
        aa.k.e(forName, "forName(\"UTF-8\")");
        f28723b = forName;
        Charset forName2 = Charset.forName("UTF-16");
        aa.k.e(forName2, "forName(\"UTF-16\")");
        f28724c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        aa.k.e(forName3, "forName(\"UTF-16BE\")");
        f28725d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        aa.k.e(forName4, "forName(\"UTF-16LE\")");
        f28726e = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        aa.k.e(forName5, "forName(\"US-ASCII\")");
        f28727f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        aa.k.e(forName6, "forName(\"ISO-8859-1\")");
        f28728g = forName6;
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f28730i;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        aa.k.e(forName, "forName(\"UTF-32BE\")");
        f28730i = forName;
        return forName;
    }

    public final Charset b() {
        Charset charset = f28729h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        aa.k.e(forName, "forName(\"UTF-32LE\")");
        f28729h = forName;
        return forName;
    }
}
