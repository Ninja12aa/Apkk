package n1;

import o1.InterfaceC1660a;

/* renamed from: n1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1630b implements InterfaceC1636h {

    /* renamed from: d, reason: collision with root package name */
    public static final C1630b f11279d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1630b f11280e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1630b f11281f;

    /* renamed from: g, reason: collision with root package name */
    public static final C1630b f11282g;

    /* renamed from: h, reason: collision with root package name */
    public static final C1630b f11283h;

    /* renamed from: i, reason: collision with root package name */
    public static final C1630b f11284i;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11285b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11286c;

    static {
        int i5 = 0;
        f11279d = new C1630b("NONE", i5);
        f11280e = new C1630b("FULL", i5);
        int i6 = 1;
        f11281f = new C1630b("FLAT", i6);
        f11282g = new C1630b("HALF_OPENED", i6);
        int i7 = 2;
        f11283h = new C1630b("FOLD", i7);
        f11284i = new C1630b("HINGE", i7);
    }

    public /* synthetic */ C1630b(String str, int i5) {
        this.f11285b = i5;
        this.f11286c = str;
    }

    public String toString() {
        switch (this.f11285b) {
            case 0:
                return (String) this.f11286c;
            case 1:
                return (String) this.f11286c;
            case 2:
                return (String) this.f11286c;
            default:
                return super.toString();
        }
    }

    public C1630b(InterfaceC1660a interfaceC1660a) {
        this.f11285b = 3;
        int i5 = C1641m.f11308b;
        this.f11286c = interfaceC1660a;
    }
}
