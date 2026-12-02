package kotlin.text;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f13350a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f13351b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f13352c;

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f13353d;

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f13354e;

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f13355f;

    /* renamed from: g, reason: collision with root package name */
    public static final Charset f13356g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile Charset f13357h;

    /* renamed from: i, reason: collision with root package name */
    private static volatile Charset f13358i;

    static {
        Charset forName = Charset.forName("UTF-8");
        s5.h.e(forName, "forName(...)");
        f13351b = forName;
        Charset forName2 = Charset.forName("UTF-16");
        s5.h.e(forName2, "forName(...)");
        f13352c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        s5.h.e(forName3, "forName(...)");
        f13353d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        s5.h.e(forName4, "forName(...)");
        f13354e = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        s5.h.e(forName5, "forName(...)");
        f13355f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        s5.h.e(forName6, "forName(...)");
        f13356g = forName6;
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f13358i;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32BE");
            s5.h.e(forName, "forName(...)");
            f13358i = forName;
            return forName;
        }
        return charset;
    }

    public final Charset b() {
        Charset charset = f13357h;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32LE");
            s5.h.e(forName, "forName(...)");
            f13357h = forName;
            return forName;
        }
        return charset;
    }
}
