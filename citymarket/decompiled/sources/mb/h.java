package mb;

import java.lang.ref.SoftReference;

/* loaded from: classes3.dex */
public class h implements he.f {

    /* renamed from: q, reason: collision with root package name */
    static final h f31320q = new h();

    /* renamed from: a, reason: collision with root package name */
    private SoftReference[] f31321a = new SoftReference[2];

    /* renamed from: b, reason: collision with root package name */
    private SoftReference[] f31322b = new SoftReference[2];

    /* renamed from: c, reason: collision with root package name */
    private SoftReference[] f31323c = new SoftReference[2];

    /* renamed from: d, reason: collision with root package name */
    private int f31324d = -1;

    /* renamed from: e, reason: collision with root package name */
    private int f31325e = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f31326f = -1;

    /* renamed from: g, reason: collision with root package name */
    private int f31327g = 2;

    /* renamed from: h, reason: collision with root package name */
    private int f31328h = 2;

    /* renamed from: i, reason: collision with root package name */
    private int f31329i = 2;

    /* renamed from: j, reason: collision with root package name */
    private SoftReference[] f31330j = new SoftReference[2];

    /* renamed from: k, reason: collision with root package name */
    private SoftReference[] f31331k = new SoftReference[2];

    /* renamed from: l, reason: collision with root package name */
    private int f31332l = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f31333m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f31334n = 2;

    /* renamed from: o, reason: collision with root package name */
    private int f31335o = 2;

    /* renamed from: p, reason: collision with root package name */
    private int f31336p = 0;

    @Override // he.f
    public boolean a(String str, String str2) {
        boolean z10 = str2 == null || str2.length() == 0;
        if (str.equalsIgnoreCase("+XPath") && (z10 || str2.equals("3.0"))) {
            try {
                for (Class<?> cls : q0.b("org.apache.xpath.domapi.XPathEvaluatorImpl", q0.a(), true).getInterfaces()) {
                    cls.getName();
                }
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        if (str.startsWith("+")) {
            str = str.substring(1);
        }
        if ((!str.equalsIgnoreCase("Core") || (!z10 && !str2.equals("1.0") && !str2.equals("2.0") && !str2.equals("3.0"))) && ((!str.equalsIgnoreCase("XML") || (!z10 && !str2.equals("1.0") && !str2.equals("2.0") && !str2.equals("3.0"))) && ((!str.equalsIgnoreCase("XMLVersion") || (!z10 && !str2.equals("1.0") && !str2.equals("1.1"))) && (!str.equalsIgnoreCase("LS") || (!z10 && !str2.equals("3.0")))))) {
            if (!str.equalsIgnoreCase("ElementTraversal")) {
                return false;
            }
            if (!z10 && !str2.equals("1.0")) {
                return false;
            }
        }
        return true;
    }
}
