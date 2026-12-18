package kotlin.text;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f13347a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f13348b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f13349c;

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f13350d;

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f13351e;

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f13352f;

    /* renamed from: g, reason: collision with root package name */
    public static final Charset f13353g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile Charset f13354h;

    /* renamed from: i, reason: collision with root package name */
    private static volatile Charset f13355i;

    static {
        Charset forName = Charset.forName("UTF-8");
        s5.h.e(forName, "forName(...)");
        f13348b = forName;
        Charset forName2 = Charset.forName("UTF-16");
        s5.h.e(forName2, "forName(...)");
        f13349c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        s5.h.e(forName3, "forName(...)");
        f13350d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        s5.h.e(forName4, "forName(...)");
        f13351e = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        s5.h.e(forName5, "forName(...)");
        f13352f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        s5.h.e(forName6, "forName(...)");
        f13353g = forName6;
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f13355i;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32BE");
            s5.h.e(forName, "forName(...)");
            f13355i = forName;
            return forName;
        }
        return charset;
    }

    public final Charset b() {
        Charset charset = f13354h;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32LE");
            s5.h.e(forName, "forName(...)");
            f13354h = forName;
            return forName;
        }
        return charset;
    }
}
