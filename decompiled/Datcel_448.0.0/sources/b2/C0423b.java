package b2;

import c2.InterfaceC0519a;

/* renamed from: b2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0423b implements InterfaceC0429h {

    /* renamed from: c, reason: collision with root package name */
    public static final C0423b f9361c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0423b f9362d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0423b f9363e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0423b f9364f;

    /* renamed from: t, reason: collision with root package name */
    public static final C0423b f9365t;

    /* renamed from: u, reason: collision with root package name */
    public static final C0423b f9366u;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9367a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9368b;

    static {
        int i9 = 0;
        f9361c = new C0423b("NONE", i9);
        f9362d = new C0423b("FULL", i9);
        int i10 = 1;
        f9363e = new C0423b("FLAT", i10);
        f9364f = new C0423b("HALF_OPENED", i10);
        int i11 = 2;
        f9365t = new C0423b("FOLD", i11);
        f9366u = new C0423b("HINGE", i11);
    }

    public /* synthetic */ C0423b(String str, int i9) {
        this.f9367a = i9;
        this.f9368b = str;
    }

    public String toString() {
        switch (this.f9367a) {
            case 0:
                return (String) this.f9368b;
            case 1:
                return (String) this.f9368b;
            case 2:
                return (String) this.f9368b;
            default:
                return super.toString();
        }
    }

    public C0423b(InterfaceC0519a interfaceC0519a) {
        this.f9367a = 3;
        int i9 = C0435n.f9392b;
        this.f9368b = interfaceC0519a;
    }
}
